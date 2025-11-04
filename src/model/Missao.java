package model;

public class Missao {
    private int idMissao;
    private int idPersonagem;
    private String nomeMissao;
    private String descricao;
    private String recompensa;
    private String status; // <- adicionado

    public Missao() { }

    public Missao(int idMissao, int idPersonagem, String nomeMissao, String descricao, String recompensa, String status) {
        this.idMissao = idMissao;
        this.idPersonagem = idPersonagem;
        this.nomeMissao = nomeMissao;
        this.descricao = descricao;
        this.recompensa = recompensa;
        this.status = status;
    }

    // Getters e Setters
    public int getIdMissao() { return idMissao; }
    public void setIdMissao(int idMissao) { this.idMissao = idMissao; }

    public int getIdPersonagem() { return idPersonagem; }
    public void setIdPersonagem(int idPersonagem) { this.idPersonagem = idPersonagem; }

    public String getNomeMissao() { return nomeMissao; }
    public void setNomeMissao(String nomeMissao) { this.nomeMissao = nomeMissao; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getRecompensa() { return recompensa; }
    public void setRecompensa(String recompensa) { this.recompensa = recompensa; }

    public String getStatus() { return status; }  // <- adicionado
    public void setStatus(String status) { this.status = status; } // <- adicionado
}
