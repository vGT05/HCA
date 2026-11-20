package Classes.Modelos;

public class Funcionario {
    private String nome;
    private long cpf;
    private long fone;
    private int cargoId;

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public long getCpf() {
        return cpf;
    }
    public void setCpf(long cpf) {
        this.cpf = cpf;
    }

    public long getFone() {
        return fone;
    }
    public void setFone(long fone) {
        this.fone = fone;
    }

    public int getCargoId() {
        return cargoId;
    }
    public void setCargoId(int cargoId) {
        this.cargoId = cargoId;
    }

    public Funcionario(String nome, long cpf, long fone, int cargoId) {
        this.nome = nome;
        this.cpf = cpf;
        this.fone = fone;
        this.cargoId = cargoId;
    }
}
