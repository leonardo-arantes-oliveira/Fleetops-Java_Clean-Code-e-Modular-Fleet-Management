Markdown
# FleetOps: Sistema de Gestão de Frota e Custos de Viagem

[![Java Version](https://img.shields.io/badge/Java-17%2B-orange.svg)](https://www.oracle.com/java/)
[![Architecture](https://img.shields.io/badge/Architecture-Clean%20Code%20%7C%20SRP-blue.svg)]()

Um sistema robusto em Java para gerenciamento de frotas logísticas, projetado com foco em **Clean Code**, **Princípios SOLID** e **Separação de Conceitos (SoC)**. A aplicação simula o controle de motoristas, veículos e consolida o Custo Efetivo Total (CET) de viagens complexas.

---

## 🚀 Arquitetura e Princípios de Software Aplicados

Este projeto foi construído utilizando as melhores práticas de design de software do mercado. Abaixo estão os princípios aplicados e os motivos pelos quais eles tornam este código superior:

### 1. Princípio da Responsabilidade Única (SRP - SOLID)
Cada classe no sistema possui uma, e apenas uma, razão para mudar.
* **Camada de Domínio (`frota.dominio`):** Classes como `Motorista`, `Veiculo` e `Viagem` são responsáveis apenas por reter dados e garantir a integridade do seu próprio estado (regras de validação).
* **Camada de Relatórios (`frota.relatorio`):** Classes como `GasolinaXKm` e `TotalOutrosCustos` isolam a lógica matemática de cálculo.
* *Por que isso é melhor?* Evita a criação de "Classes Deus" (God Classes). Se a fórmula de cálculo do combustível mudar, a classe `Veiculo` permanece intacta. Isso reduz drasticamente a introdução de bugs por efeitos colaterais.

### 2. Defesa de Encapsulamento e Imutabilidade Interna
Nas classes de domínio, os atributos são estritamente privados (`private`). Além disso, na classe `Viagem`, os métodos `getDistancia()` e `getOutrasDespesas()` utilizam **cópias defensivas**:
```java
public double[] getDistancia() {
    if(this.distancia == null) return null;
    return Arrays.copyOf(this.distancia, this.distancia.length);
}
Por que isso é melhor? Impede que referências de arrays internos sejam modificadas externamente fora dos métodos validadores (setters), garantindo a segurança dos dados em memória.

3. Validação Fail-Fast (Falha Rápida)
Os métodos validadores barram dados inconsistentes logo no início da execução, utilizando cláusulas de guarda (return antecipado).

Exemplo: O setAge impede idades inválidas menores que 18 ou maiores que 100 anos; o setCnhTier restringe as categorias estritamente para as permitidas ('A', 'B', 'C', 'D', 'E').

Por que isso é melhor? Evita que o sistema processe dados corrompidos ou chegue a um estado imprevisível mais adiante.

4. Alta Coesão e Baixo Acoplamento
As classes de relatórios (ex: CustoEfetivoTotalViagem) dependem de abstrações/comportamentos de outras classes (TotalOutrosCustos, GasolinaXKm) injetados via parâmetro, em vez de tentarem fazer tudo sozinhas.

Por que isso é melhor? Facilita a manutenção. Se precisarmos alterar a forma como os "Outros Custos" são calculados, alteramos apenas uma classe, sem quebrar o relatório geral.

📦 Estrutura do Projeto
Plaintext
src/
└── frota/
    ├── dominio/
    │   ├── Motorista.java        # Dados do condutor e validação de CNH/Salário
    │   ├── Utilitarios.java      # Constantes globais do domínio (Ex: Salário Mínimo)
    │   ├── Veiculo.java          # Dados técnicos do veículo (consumo/categoria)
    │   └── Viagem.java           # Registro de distâncias, custos de combustível e taxas
    ├── relatorio/
    │   ├── CustoEfetivoTotalViagem.java # Agrupador financeiro da viagem
    │   ├── GasolinaXKm.java            # Cálculo específico de consumo por distância
    │   ├── RelatorioGeral.java         # Output visual/Console dos dados integrados
    │   ├── TotalDistancia.java         # Consolidação de quilometragem
    │   └── TotalOutrosCustos.java      # Consolidação de despesas extras
    └── test/
        └── Main.java             # Ponto de entrada, cargas de teste e execução
🛠️ Como Executar o Projeto
Certifique-se de ter o JDK 17 ou superior instalado.

Clone o repositório:

Bash
git clone [https://github.com/leonardo-arantes-oliveira/Fleetops-Java_Clean-Code-e-Modular-Fleet-Management](https://github.com//leonardo-arantes-oliveira/Fleetops-Java_Clean-Code-e-Modular-Fleet-Management)
Navegue até o diretório raiz do projeto e compile as classes:

Bash
javac -d bin src/frota/dominio/*.java src/frota/relatorio/*.java src/frota/test/*.java
Execute a classe Main:

Bash
java -cp bin frota.test.Main
Desenvolvido Leonardo Arantes De Oliveira - Praticando Clean Code e POO avançada.
