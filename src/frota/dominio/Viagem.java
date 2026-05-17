package frota.dominio;
import frota.dominio.Veiculo;
import java.util.Arrays;

public class Viagem{
    private double [] distancia;
    private double[] outrasDespesas;
    private float costGas;

    public void setCostGas(float costGas){
        this.costGas = costGas;
    }
    public float getCostGas(){
        return costGas;
    }

    public void setDistancia(double [] distancia){
        if(distancia==null){
            System.out.println("Distância inválida");
            return;
        }
        this.distancia = Arrays.copyOf(distancia,distancia.length);
    }
    public double [] getDistancia(){
        if(this.distancia==null){
            return null;
        }
        return Arrays.copyOf(this.distancia,this.distancia.length);
    }
    public void setOutrasDespesas(double [] outrasDespesas){
        if(outrasDespesas != null){
        this.outrasDespesas = Arrays.copyOf(outrasDespesas,outrasDespesas.length);
        return;}
    }
    public double [] getOutrasDespesas(){
        if(this.outrasDespesas == null){
            return null;
        }
        return Arrays.copyOf(this.outrasDespesas,this.outrasDespesas.length);
    }
}
