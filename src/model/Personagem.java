package model;

public class Personagem {
    private int id;
    private String nome, classe, raca, genero, imagePath;
    private int nivel, idade;
    private int dinheiro; // novo campo

    public Personagem(int id, String nome, String classe, String raca, int nivel, String genero, int idade, String imagePath, int dinheiro) {
        this.id = id;
        this.nome = nome;
        this.classe = classe;
        this.raca = raca;
        this.nivel = nivel;
        this.genero = genero;
        this.idade = idade;
        this.imagePath = imagePath;
        this.dinheiro = dinheiro;
    }

    public Personagem(String nome, String classe, String raca, int nivel, String genero, int idade, String imagePath, int dinheiro) {
        this(0, nome, classe, raca, nivel, genero, idade, imagePath, dinheiro);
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

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }


    public int getDinheiro() {
        return dinheiro;
    }

    public void setDinheiro(int dinheiro) {
        this.dinheiro = dinheiro;
    }
}
