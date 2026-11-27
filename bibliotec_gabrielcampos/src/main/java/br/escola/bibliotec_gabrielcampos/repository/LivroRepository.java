
package br.escola.bibliotec_gabrielcampos.repository;

// Importa a entidade Livro.
import br.escola.bibliotec_gabrielcampos.model.Livro;

// Permite utilizar os métodos prontos do Spring Data JPA.
import org.springframework.data.jpa.repository.JpaRepository;

// Importa a lista utilizada nos resultados das consultas.
import java.util.List;

// Repository responsável pelas operações de banco de dados dos livros.
public interface LivroRepository extends JpaRepository<Livro, Long> {

    // Busca todos os livros e organiza os resultados pelo título em ordem alfabética.
    List<Livro> findAllByOrderByTituloAsc();

}
