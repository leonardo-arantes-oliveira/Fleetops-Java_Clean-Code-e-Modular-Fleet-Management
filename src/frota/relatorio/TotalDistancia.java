package frota.relatorio;

import frota.dominio.Viagem;

public class TotalDistancia {
    public double [] resgatarSomaDistancias(Viagem[] viagem){
                if (viagem == null || viagem.length == 0) {
                    System.out.println("Erro no programa,A lista de Viagens veio vazia ou invalida");
                    return new double[0];
                }
                double[] totalDistanciaViagem = new double[viagem.length];
                for (int i = 0; i < viagem.length; i++) {
                    if (viagem[i] == null) {
                        System.out.println("Erro na  de Viagens,um valor dentro dela é nulo ou invalido");
                        return new double[0];
                    }
                    double[] distancias = viagem[i].getDistancia();
                    for (int j = 0; j< distancias.length; j++) {
                        totalDistanciaViagem[i] += distancias[j];
                    }
                };
                return totalDistanciaViagem;
    }
    public void imprimirTotalDistancias(Viagem[] viagem) {
        if (viagem == null || viagem.length == 0) {
            System.out.println("Erro no programa,A lista de Viagens veio vazia ou invalida");
            return;
        }
        double[] totalDistanciaViagem = new double[viagem.length];
        for (int i = 0; i < viagem.length; i++) {
            if (viagem[i] == null) {
                System.out.println("Erro na lista de Viagens,um valor dentro dela é nulo ou invalido");
                return;
            }
            double[] distancias = viagem[i].getDistancia();
            for (int j = 0; j< distancias.length; j++) {
                System.out.println("A Distância " + (j+1) + " é de --> " + distancias[j]+" Km");
                totalDistanciaViagem[i] += distancias[j];
            }
            System.out.println("O TOTAL DE DISTANCIAS da viagem "+(i+1) +"  foi de --> " + totalDistanciaViagem[i]+" KM");
        }
    }
}
