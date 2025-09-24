import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Administrador {
    private final List<Pessoa> pessoas = new ArrayList<>();
    private int proximoId = 1;

    public void cadastrar(String nome, String sobrenome, String genero, LocalDate dataNascimento) {
        Pessoa p = new Pessoa(proximoId++, nome, sobrenome, genero, dataNascimento);
        pessoas.add(p);
        System.out.println("Pessoa cadastrada com sucesso!");
    }

    public void listar() {
        if (pessoas.isEmpty()) {
            System.out.println("Nenhuma pessoa cadastrada.");
        } else {
            for (Pessoa p : pessoas) {
                System.out.println(p);
            }
        }
    }
}