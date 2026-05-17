package frota.test;

//Imports da classe Dominio
import frota.dominio.Motorista;
import frota.dominio.Veiculo;
import frota.dominio.Viagem;

//imports da classe relatorio
import frota.relatorio.*;


public class Main{
public static void main(String[]args) {
    //Criando meu exemplo
    //VIAGEM 1,COM O MOTORISTA 1,COM O VEICULO 1
    //Motoristas
    Motorista motorista1 = new Motorista();
    motorista1.setId(1);
    motorista1.setName("Leonardo");
    motorista1.setAge(20);
    motorista1.setCnhTier('E');
    motorista1.setWage(8_654.87);


    //Viagens
    Viagem viagem1 = new Viagem();
    double[] distanciaDaViagem1 = {150.5, 320.0, 80.3, 400.2, 50.0  };
    double[] despesasDaViagem1 = {45.50, 12.00, 120.00};
    viagem1.setDistancia(distanciaDaViagem1);
    viagem1.setOutrasDespesas(despesasDaViagem1);
    viagem1.setCostGas(6.12f);
    //Veiculos
    Veiculo veiculo1 = new Veiculo();
    veiculo1.setCategoriaVeiculo("Caminhão");
    veiculo1.setConsumo(2.2f);
    //
// ==========================================
// VIAGEM 2, COM O MOTORISTA 2, COM O VEICULO 2
// ==========================================
// Motoristas
    Motorista motorista2 = new Motorista();
    motorista2.setId(2);
    motorista2.setName("Amanda Silveira");
    motorista2.setAge(25);
    motorista2.setCnhTier('D');
    motorista2.setWage(9_200.50);

// Viagens
    Viagem viagem2 = new Viagem();
    double[] distanciaDaViagem2 = {600.0, 450.2, 300.8};
    double[] despesasDaViagem2 = {150.00, 85.40, 210.00, 45.00};
    viagem2.setDistancia(distanciaDaViagem2);
    viagem2.setOutrasDespesas(despesasDaViagem2);
    viagem2.setCostGas(5.89f);

// Veiculos
    Veiculo veiculo2 = new Veiculo();
    veiculo2.setCategoriaVeiculo("Caminhão Trucado");
    veiculo2.setConsumo(3.5f);


// ==========================================
// VIAGEM 3, COM O MOTORISTA 3, COM O VEICULO 3
// ==========================================
// Motoristas (Atenção: Idade menor que 21 e CNH 'B')
    Motorista motorista3 = new Motorista();
    motorista3.setId(3);
    motorista3.setName("Carlos Eduardo");
    motorista3.setAge(19);
    motorista3.setCnhTier('B');
    motorista3.setWage(3_100.00);

// Viagens
    Viagem viagem3 = new Viagem();
    double[] distanciaDaViagem3 = {45.0, 80.2, 120.0, 30.5};
    double[] despesasDaViagem3 = {20.00, 15.50};
    viagem3.setDistancia(distanciaDaViagem3);
    viagem3.setOutrasDespesas(despesasDaViagem3);
    viagem3.setCostGas(6.12f);

// Veiculos
    Veiculo veiculo3 = new Veiculo();
    veiculo3.setCategoriaVeiculo("Furgão de Entrega");
    veiculo3.setConsumo(8.5f);


// ==========================================
// VIAGEM 4, COM O MOTORISTA 4, COM O VEICULO 4
// ==========================================
// Motoristas (Atenção: Idade negativa para testar o seu IF de validação!)
    Motorista motorista4 = new Motorista();
    motorista4.setId(4);
    motorista4.setName("Roberto Alves");
    motorista4.setAge(35);
    motorista4.setCnhTier('E');
    motorista4.setWage(11_500.00);

// Viagens
    Viagem viagem4 = new Viagem();
    double[] distanciaDaViagem4 = {1200.0, 980.5};
    double[] despesasDaViagem4 = {450.00, 320.00, 110.50};
    viagem4.setDistancia(distanciaDaViagem4);
    viagem4.setOutrasDespesas(despesasDaViagem4);
    viagem4.setCostGas(5.75f);

// Veiculos
    Veiculo veiculo4 = new Veiculo();
    veiculo4.setCategoriaVeiculo("Carreta Bi-Trem");
    veiculo4.setConsumo(1.8f);


// ==========================================
// VIAGEM 5, COM O MOTORISTA 5, COM O VEICULO 5
// ==========================================
// Motoristas
    Motorista motorista5 = new Motorista();
    motorista5.setId(5);
    motorista5.setName("Juliana Mendes");
    motorista5.setAge(32);
    motorista5.setCnhTier('C');
    motorista5.setWage(7_800.00);

// Viagens
    Viagem viagem5 = new Viagem();
    double[] distanciaDaViagem5 = {250.0, 180.0, 310.4, 95.0};
    double[] despesasDaViagem5 = {60.00, 42.30};
    viagem5.setDistancia(distanciaDaViagem5);
    viagem5.setOutrasDespesas(despesasDaViagem5);
    viagem5.setCostGas(5.99f);
    System.out.println();
// Veiculos
    Veiculo veiculo5 = new Veiculo();
    veiculo5.setCategoriaVeiculo("Caminhão Toco");
    veiculo5.setConsumo(4.2f);

    Viagem [] viagens = {viagem1,viagem2,viagem3,viagem4,viagem5};
    Motorista [] motoristas = {motorista1,motorista2,motorista3,motorista4,motorista5};
    Veiculo [] veiculos = {veiculo1,veiculo2,veiculo3,veiculo4,veiculo5};

    //Exercicio de fato
    //um programa q vc escolhe qual motorista faz qual viagem e com qual veiculo
    //e calcula todos os custos.
    CustoEfetivoTotalViagem custoEfetivoTotalViagem= new CustoEfetivoTotalViagem();
    GasolinaXKm gasolinaXKm = new GasolinaXKm();
    RelatorioGeral relatorioGeral = new RelatorioGeral();
    TotalDistancia totalDistancia = new TotalDistancia();
    TotalOutrosCustos totalOutrosCustos = new TotalOutrosCustos();

    relatorioGeral.imprimirRelatorio(veiculos,motoristas,viagens,totalOutrosCustos,totalDistancia,gasolinaXKm,custoEfetivoTotalViagem);

}
}