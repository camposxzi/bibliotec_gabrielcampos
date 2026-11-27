
package br.escola.bibliotec_gabrielcampos.model;

// Importa as ferramentas de relacionamento e mapeamento do JPA.
import jakarta.persistence.*;

// Importa as validações utilizadas nos atributos.
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

// Indica que esta classe representa uma tabela no banco de dados.
@Entity

// Define o nome da tabela que será criada no PostgreSQL.
@Table(name = "livro")
public class Livro {

    // Identificador único do livro, gerado automaticamente.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Título obrigatório, limitado a 150 caracteres.
    @Column(nullable = false, length = 150)
    @NotBlank(message = "O título é obrigatório")
    @Size(max = 150, message = "O título deve ter no máximo 150 caracteres")
    private String titulo;

    // Nome do autor, obrigatório e limitado a 100 caracteres.
    @Column(nullable = false, length = 100)
    @NotBlank(message = "O autor é obrigatório")
    @Size(max = 100, message = "O autor deve ter no máximo 100 caracteres")
    private String autor;

    // ISBN obrigatório, único no banco e com exatamente 13 dígitos.
    @Column(nullable = false, unique = true, length = 13)
    @NotBlank(message = "O ISBN é obrigatório")
    @Pattern(regexp = "\\d{13}", message = "O ISBN deve ter exatamente 13 dígitos")
    private String isbn;

    // Ano de publicação opcional, mas positivo quando informado.
    @Column(name = "ano_publicacao")
    @Positive(message = "O ano deve ser um número positivo")
    private Integer anoPublicacao;

    // Quantidade total de exemplares, obrigatória e no mínimo 1.
    @Column(name = "quantidade_total", nullable = false)
    @NotNull(message = "Informe a quantidade de exemplares")
    @Min(value = 1, message = "A quantidade deve ser de pelo menos 1")
    private Integer quantidadeTotal;

    // Quantidade disponível calculada pelo LivroService.
    @Column(name = "quantidade_disponivel", nullable = false)
    private Integer quantidadeDisponivel;

    // Relacionamento: vários livros podem pertencer a uma categoria.
    // A coluna categoria_id será a chave estrangeira.
    @ManyToOne(optional = false)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(Integer anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public Integer getQuantidadeTotal() {
        return quantidadeTotal;
    }

    public void setQuantidadeTotal(Integer quantidadeTotal) {
        this.quantidadeTotal = quantidadeTotal;
    }

    public Integer getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    public void setQuantidadeDisponivel(Integer quantidadeDisponivel) {
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    // Getters e setters permitem acessar e modificar os atributos.
    // Gere todos pelo IntelliJ usando Alt + Insert.
}
