package frota.relatorio;
import frota.dominio.Motorista;
import frota.dominio.Viagem;
import frota.dominio.Veiculo;

public class CustoEfetivoTotalViagem {
    public double[] custoEfetivoTotalViagem(TotalOutrosCustos outrosCustos, GasolinaXKm calculadoraGasolina, Viagem[] viagens, Veiculo[] veiculos){
        if(outrosCustos == null|| calculadoraGasolina == null){
            return new double[0];
        }
        double[] somaCustos = outrosCustos.resgatarOutrosCustos(viagens);
        double[] gastoGasolina= calculadoraGasolina.gasolinaXKm(viagens,veiculos);

        double [] custoEfetivoTotal = new double[viagens.length];
        for (int i = 0; i < viagens.length; i++) {
            custoEfetivoTotal[i] = somaCustos[i]+gastoGasolina[i];
        }
        return custoEfetivoTotal;
    };
}
