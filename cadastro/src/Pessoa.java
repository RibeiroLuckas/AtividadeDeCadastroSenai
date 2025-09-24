import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

class Pessoa {
    private int id;
    private String nome;
    private String sobrenome;
    private String genero;
    private LocalDate dataNascimento;

    public Pessoa(int id, String nome, String sobrenome, String genero, LocalDate dataNascimento) {
        this.id = id;
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.genero = genero;
        this.dataNascimento = dataNascimento;
    }

    public int getIdade() {
        return Period.between(this.dataNascimento, LocalDate.now()).getYears();
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Nome: " + nome + " " + sobrenome +
                " | Gênero: " + genero +
                " | Nascimento: " + dataNascimento.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) +
                " | Idade: " + getIdade();
    }
}