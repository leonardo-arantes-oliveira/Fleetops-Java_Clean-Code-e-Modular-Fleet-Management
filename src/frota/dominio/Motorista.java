package frota.dominio;

public class Motorista {
    private int id;
    private int age;
    private String name;
    private double wage;
    private char cnhTier;

    public void setId(int id){
        this.id = id;
    }
    public int getId(){
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public void setAge(int age){
        if (age<18||age>100){
            System.out.println("IDADE INVALIDA");
            return;
        }
        this.age = age;
    }
    public int getAge(){
        return age;
    }

    public void setWage(double wage){
        if(wage<Utilitarios.MINIMAL_WAGE){
            System.out.println("Salário inválido,não pode ser menor que o Salário Mínimo"+Utilitarios.MINIMAL_WAGE);
        }
        this.wage = wage;
    }
    public double getWage(){
        return wage;
    }

    public void setCnhTier(char cnhTier){
        if(cnhTier != 'A'&& cnhTier != 'B'&& cnhTier != 'C'&& cnhTier != 'D'&& cnhTier != 'E'){
            System.out.println("Categoria Inválida");
            return;
        }
        this.cnhTier = cnhTier;
    }
    public char getCnhTier(){
        return cnhTier;
    }
}
