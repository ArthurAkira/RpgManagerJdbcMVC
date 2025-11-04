package model;

public class Inventario {
    private int id;
    private int idPersonagem;
    private String nomeItem;
    private String tipo;
    private String raridade;
    private int quantidade;

    public Inventario() { }

    public Inventario(int id, int idPersonagem, String nomeItem, String tipo, String raridade, int quantidade) {
        this.id = id;
        this.idPersonagem = idPersonagem;
        this.nomeItem = nomeItem;
        this.tipo = tipo;
        this.raridade = raridade;
        this.quantidade = quantidade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdPersonagem() {
        return idPersonagem;
    }

    public void setIdPersonagem(int idPersonagem) {
        this.idPersonagem = idPersonagem;
    }

    public String getNomeItem() {
        return nomeItem;
    }

    public void setNomeItem(String nomeItem) {
        this.nomeItem = nomeItem;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getRaridade() {
        return raridade;
    }

    public void setRaridade(String raridade) {
        this.raridade = raridade;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
    // getters e setters...
}
