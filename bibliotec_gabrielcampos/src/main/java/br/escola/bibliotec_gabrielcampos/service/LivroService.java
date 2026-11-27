
package br.escola.bibliotec_gabrielcampos.service;

// Importa a entidade Livro.
import br.escola.bibliotec_gabrielcampos.model.Livro;

// Importa o Repository responsável pelo acesso ao banco.
import br.escola.bibliotec_gabrielcampos.repository.LivroRepository;

// Identifica esta classe como um Service do Spring.
import org.springframework.stereotype.Service;

// Importa List para trabalhar com vários livros.
import java.util.List;

// Classe responsável pelas regras de negócio dos livros.
@Service
public class LivroService {

    // Repository utilizado para acessar os dados dos livros.
    private final LivroRepository livroRepository;

    // Injeta o Repository pelo construtor.
    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    // Retorna todos os livros cadastrados em ordem alfabética.
    public List<Livro> listarTodos() {
        return livroRepository.findAllByOrderByTituloAsc();
    }

    // Salva um livro aplicando as regras de negócio.
    public void salvar(Livro livro) {

        // Remove espaços desnecessários do início e do final do título.
        livro.setTitulo(livro.getTitulo().trim());

        // Remove espaços desnecessários do início e do final do autor.
        livro.setAutor(livro.getAutor().trim());

        // Verifica se o livro está sendo cadastrado pela primeira vez.
        if (livro.getId() == null) {

            // No cadastro, todos os exemplares começam disponíveis.
            livro.setQuantidadeDisponivel(livro.getQuantidadeTotal());

        } else {

            // Na edição, busca os dados atuais do livro no banco.
            Livro atual = livroRepository.findById(livro.getId()).orElseThrow();

            // Calcula quantos exemplares estão emprestados.
            int emprestados = atual.getQuantidadeTotal()
                    - atual.getQuantidadeDisponivel();

            // Calcula a nova quantidade disponível, preservando os empréstimos.
            livro.setQuantidadeDisponivel(
                    livro.getQuantidadeTotal() - emprestados
            );
        }

        // Salva o livro no banco de dados.
        livroRepository.save(livro);
    }
}
