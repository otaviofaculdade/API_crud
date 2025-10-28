package model;

public class Tarefa {

    // atributos
    private Long id;
    private String nome;
    private String descricao;
    private Boolean concluida;

    // construtor vazio (necessário para frameworks como Gson)
    public Tarefa() {
    }

    // construtor com todos os campos
    public Tarefa(Long id, String nome, String descricao, Boolean concluida) {
        this.id = id;
        this.nome= nome;
        this.descricao = descricao;
        this.concluida = concluida;
    }

    // construtor sem o id (para inserções, onde o id é auto-gerado)
    public Tarefa(String nome, String descricao, Boolean concluida) {
        this.nome = nome;
        this.descricao = descricao;
        this.concluida = concluida;
    }

    // getters e setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Boolean getConcluida() {
        return concluida;
    }

    public void setConcluida(Boolean concluida) {
        this.concluida = concluida;
    }

    // toString para facilitar a depuração
    @Override
    public String toString() {
        return "Tarefa [id=" + id +
                ", nome=" + nome +
                ", descricao=" + descricao +
                ", concluida=" + concluida + "]";
    }
}