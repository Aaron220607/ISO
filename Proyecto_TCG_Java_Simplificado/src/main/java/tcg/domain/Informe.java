package tcg.domain;

public class Informe {
    private int idInforme;
    private int idIncidencia;
    private int idRevisor;
    private String causa;

    public Informe(int idInforme,int idIncidencia,int idRevisor,String causa) {
        this.idInforme = idInforme;
        this.idIncidencia = idIncidencia;
        this.idRevisor = idRevisor;
        this.causa = causa;
    }

    public int getIdInforme() {
        return idInforme;
    }

    public int getIdIncidencia() {
        return idIncidencia;
    }

    public int getIdRevisor() {
        return idRevisor;
    }

    public String getCausa() {
        return causa;
    }

    public void setCausa(String causa) {
        this.causa = causa;
    }
}
