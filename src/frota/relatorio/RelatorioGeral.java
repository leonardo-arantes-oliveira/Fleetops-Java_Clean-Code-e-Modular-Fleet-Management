package frota.relatorio;

import frota.dominio.Motorista;
import frota.dominio.Veiculo;
import frota.dominio.Viagem;
import frota.test.Main;

public class RelatorioGeral {
    public void imprimirRelatorio(Veiculo[] veiculo, Motorista[] motorista, Viagem[] viagem,TotalOutrosCustos totalOutrosCustos,TotalDistancia totalDistancia ,GasolinaXKm custoEsperadoGasolina,CustoEfetivoTotalViagem custoTotal){
        //bloco imprimir dados motorista
        for(int i=0;i< motorista.length;i++) {
        System.out.println("----------------------------------------------");
            System.out.println("O ID do motorista "+(i+1)+" é:  -->    "+motorista[i].getId());
            System.out.println("O NOME  do motorista "+(i+1) +" é:  -->    "+motorista[i].getName());
            System.out.println("A IDADE do motorista "+(i+1) +" é:  -->    "+motorista[i].getAge());
            System.out.println("A CNH do motorista "+(i+1) +" é:  -->    "+motorista[i].getCnhTier());
            System.out.println("O SALÁRIO do motorista "+(i+1) +" é:  -->    "+motorista[i].getWage());
        System.out.println("----------------------------------------------");
        }
        //bloco imprimir dados do veiculo
        for(int i=0;i< veiculo.length;i++) {
        System.out.println("----------------------------------------------");
            System.out.println("A CATEGORIA do  veiculo "+(i+1) +" é:    -->    "+veiculo[i].getCategoriaVeiculo());
            System.out.printf("O Consumo da gasolina na viagem %d foi de: -->  %.2f Litros por quilometro\n", (i + 1), veiculo[i].getConsumo());
            System.out.println("----------------------------------------------");
        }
        //bloco imprimir os dados as viagens --> custos
        for(int i=0;i< viagem.length;i++) {
            System.out.println("O VALOR da gasolina na  viagem "+(i+1) +" foi de:   -->   "+viagem[i].getCostGas());
        }
        //Bloco imprimir dados das viagens --> distâncias
        totalDistancia.imprimirTotalDistancias(viagem);
        //Bloco imprimir Custo da gasolina
        custoEsperadoGasolina.gasolinaXKm(viagem,veiculo);
        //Bloco imprimir outros Custos
        totalOutrosCustos.somaOutrosCustos(viagem,totalOutrosCustos);
        //totalOutrosCustos.somaOutrosCustos(viagem, double[] somaDespesasViagem);
        custoTotal.custoEfetivoTotalViagem(totalOutrosCustos,custoEsperadoGasolina,viagem,veiculo);
        System.out.println("----------------------------------------------");
    }
}
