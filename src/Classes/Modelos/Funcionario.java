package Classes.Modelos;

public class Funcionario {
    private int id;
    private String nome;
    private String cpf;
    private String fone;
    private int cargoId;
    private boolean ativo;

    public Funcionario(int id, String nome, String cpf, String fone, int cargoId, boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.fone = fone;
        this.cargoId = cargoId;
        this.ativo = ativo;
    }

    public Funcionario(String nome, String cpf, String fone, int cargoId) {
        this.nome = nome;
        this.cpf = cpf;
        this.fone = fone;
        this.cargoId = cargoId;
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

    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getFone() {
        return fone;
    }
    public void setFone(String fone) {
        this.fone = fone;
    }

    public int getCargoId() {
        return cargoId;
    }
    public void setCargoId(int cargoId) {
        this.cargoId = cargoId;
    }

    public boolean isAtivo() {
        return ativo;
    }
    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    @Override
    public String toString(){
        return "Funcionário: " + nome +
                " | CPF: " + cpf +
                " | Telefone " + fone +
                " | ID do cargo: " + cargoId +
                " | Status: " + (ativo ? "Ativo" : "Desligado");
    }
}
