package frota.dominio;

public class Veiculo {
    private double consumo;
    private String categoriaVeiculo;

    public void setCategoriaVeiculo(String categoriaVeiculo){
        this.categoriaVeiculo = categoriaVeiculo;
    }
    public String getCategoriaVeiculo(){
        return categoriaVeiculo;
    }







    public void setConsumo(float consumo){
        this.consumo=consumo;
    }
    public double getConsumo(){
        return consumo;
    }
}
