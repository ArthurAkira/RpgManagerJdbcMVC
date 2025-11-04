package model;

public class Atributo {

    private int personagemId;
    private int forca,destreza,inteligencia,constituicao,carisma;

    public Atributo(int personagemId, int forca, int destreza, int inteligencia, int constituicao, int carisma) {
        this.personagemId = personagemId;
        this.forca = forca;
        this.destreza = destreza;
        this.inteligencia = inteligencia;
        this.constituicao = constituicao;
        this.carisma = carisma;
    }

    public Atributo() {

    }


    public int getPersonagemId() {
        return personagemId;
    }

    public void setPersonagemId(int personagemId) {
        this.personagemId = personagemId;
    }

    public int getForca() {
        return forca;
    }

    public void setForca(int forca) {
        this.forca = forca;
    }

    public int getDestreza() {
        return destreza;
    }

    public void setDestreza(int destreza) {
        this.destreza = destreza;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public void setInteligencia(int inteligencia) {
        this.inteligencia = inteligencia;
    }

    public int getConstituicao() {
        return constituicao;
    }

    public void setConstituicao(int constituicao) {
        this.constituicao = constituicao;
    }

    public int getCarisma() {
        return carisma;
    }

    public void setCarisma(int carisma) {
        this.carisma = carisma;
    }
}
