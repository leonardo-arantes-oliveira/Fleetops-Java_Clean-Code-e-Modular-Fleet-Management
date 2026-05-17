package frota.relatorio;
import frota.dominio.Viagem;

public class TotalOutrosCustos {
    public double[] resgatarOutrosCustos(Viagem[] viagem){
        if(viagem == null || viagem.length == 0){
            System.out.println("Erro no programa,Sua lista de viagens está nula sem faltando valores");
            return new double[0];
        }
        double[] somaDespesasViagem = new double[viagem.length];
        for (int i = 0; i < viagem.length; i++) {
            double [] despesas = viagem[i].getOutrasDespesas();
            for(int j=0;j<despesas.length;j++) {
                somaDespesasViagem[i] += despesas[j];
            }
        }
        return somaDespesasViagem;
    }
    public void somaOutrosCustos(Viagem[] viagem,TotalOutrosCustos resgatarOutrosCustos){
        double [] somaDespesasViagem = resgatarOutrosCustos(viagem);
        if(viagem == null || viagem.length == 0){
            System.out.println("Erro no programa,Sua lista de viagens está nula sem faltando valores");
            return;
        }
        for (int i = 0; i < viagem.length; i++) {
            double [] despesas = viagem[i].getOutrasDespesas();
            for(int j=0;j<despesas.length;j++) {
                System.out.println("Despesa" + (j+1) + " --> " + despesas[j]);
            }
            System.out.println("O TOTAL DE DESPESAS da viagem "+(i+1)+" foi de --> R$ "+ somaDespesasViagem[i]);
        }
    }
}
