package Classes.Modelos;

public class Cargo {
    private int id;
    private String nome;
    private double salario;

    public Cargo(int id, String nome, double salario) {
        this.id = id;
        this.nome = nome;
        this.salario = salario;
    }

    public Cargo(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalario() {
        return salario;
    }
    public void setSalario(double salario) {
        this.salario = salario;
    }


    @Override
    public String toString(){
        return "Cargo: " + nome +
                " | Salário: " + salario;
    }
}


