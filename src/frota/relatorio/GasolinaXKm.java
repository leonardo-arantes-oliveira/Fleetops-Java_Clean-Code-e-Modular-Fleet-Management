package frota.relatorio;
import frota.dominio.Viagem;
import frota.dominio.Veiculo;


public class GasolinaXKm {
    public double [] gasolinaXKm(Viagem[] viagens,Veiculo[] veiculos){
        double[] custoGasDistancia = new double [viagens.length] ;
        for (int i=0;i<viagens.length;i++){
            double somaDistancias = 0;
            double[] distancias = viagens[i].getDistancia();
            for (int j = 0; j < distancias.length; j++) {
                somaDistancias += distancias[j];
            }
            custoGasDistancia[i]= (somaDistancias / veiculos[i].getConsumo() )*  viagens[i].getCostGas();
        }
        //resgatar o valor do custo da gasolina na viagem
        //resgatar o total de km da viagem
        //return um por outro
        return custoGasDistancia;
    }
}
