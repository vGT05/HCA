package Classes.Modelos;

public class Cargo {
    private int id;
    private double salario;
    private String gerente;
    private String recepcionista;
    private String concierge;
    private String camareira;
    private String chef;
    private String manutencao;
    private String seguranca;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public double getSalario() {
        return salario;
    }
    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getGerente() {
        return gerente;
    }
    public void setGerente(String gerente) {
        this.gerente = gerente;
    }

    public String getRecepcionista() {
        return recepcionista;
    }
    public void setRecepcionista(String recepcionista) {
        this.recepcionista = recepcionista;
    }

    public String getConcierge() {
        return concierge;
    }
    public void setConcierge(String concierge) {
        this.concierge = concierge;
    }

    public String getCamareira() {
        return camareira;
    }
    public void setCamareira(String camareira) {
        this.camareira = camareira;
    }

    public String getChef() {
        return chef;
    }
    public void setChef(String chef) {
        this.chef = chef;
    }

    public String getManutencao() {
        return manutencao;
    }
    public void setManutencao(String manutencao) {
        this.manutencao = manutencao;
    }

    public String getSeguranca() {
        return seguranca;
    }
    public void setSeguranca(String seguranca) {
        this.seguranca = seguranca;
    }

    public Cargo(int id, double salario, String gerente, String recepcionista, String concierge, String camareira, String chef, String manutencao, String seguranca) {
        this.id = id;
        this.salario = salario;
        this.gerente = gerente;
        this.recepcionista = recepcionista;
        this.concierge = concierge;
        this.camareira = camareira;
        this.chef = chef;
        this.manutencao = manutencao;
        this.seguranca = seguranca;
    }

    public Cargo(double salario, String gerente, String recepcionista, String concierge, String camareira, String chef, String manutencao, String seguranca) {
        this.salario = salario;
        this.gerente = gerente;
        this.recepcionista = recepcionista;
        this.concierge = concierge;
        this.camareira = camareira;
        this.chef = chef;
        this.manutencao = manutencao;
        this.seguranca = seguranca;
    }
}


