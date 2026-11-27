
package br.escola.bibliotec_gabrielcampos.controller.web;

// Importa as entidades utilizadas pelo Controller.
import br.escola.bibliotec_gabrielcampos.model.Categoria;
import br.escola.bibliotec_gabrielcampos.model.Livro;

// Importa os Services responsáveis pelas regras de negócio.
import br.escola.bibliotec_gabrielcampos.service.CategoriaService;
import br.escola.bibliotec_gabrielcampos.service.LivroService;

// Importa recursos de validação.
import jakarta.validation.Valid;

// Importa as ferramentas do Spring MVC.
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

// Importa as anotações para receber requisições.
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

// Permite enviar mensagens após redirecionamentos.
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Define esta classe como Controller.
@Controller

// Todas as rotas desta classe começam com /livros.
@RequestMapping("/livros")
public class LivroController {

    // Services utilizados pelo Controller.
    private final LivroService livroService;
    private final CategoriaService categoriaService;

    // Injeta os Services pelo construtor.
    public LivroController(
            LivroService livroService,
            CategoriaService categoriaService) {

        this.livroService = livroService;
        this.categoriaService = categoriaService;
    }

    // Abre a página que apresenta todos os livros.
    @GetMapping
    public String listar(Model model) {

        // Envia os livros para a página HTML.
        model.addAttribute("livros", livroService.listarTodos());

        // Retorna a página de listagem.
        return "livros/lista";
    }

    // Abre o formulário para cadastrar um novo livro.
    @GetMapping("/novo")
    public String novo(Model model) {

        // Cria um novo objeto Livro.
        Livro livro = new Livro();

        // Cria uma categoria vazia para permitir o uso de categoria.id no select.
        livro.setCategoria(new Categoria());

        // Envia o livro para o formulário.
        model.addAttribute("livro", livro);

        // Prepara o formulário com a lista de categorias.
        return formulario(model);
    }

    // Recebe e processa os dados enviados pelo formulário.
    @PostMapping
    public String salvar(
            @Valid @ModelAttribute("livro") Livro livro,
            BindingResult resultado,
            Model model,
            RedirectAttributes redirectAttributes) {

        // Verifica se o usuário realmente selecionou uma categoria.
        if (livro.getCategoria() == null
                || livro.getCategoria().getId() == null) {

            // Apresenta uma mensagem de erro no campo categoria.
            resultado.rejectValue(
                    "categoria.id",
                    "categoria.obrigatoria",
                    "Escolha uma categoria"
            );
        }

        // Se houver erros, retorna ao formulário sem perder os dados.
        if (resultado.hasErrors()) {
            return formulario(model);
        }

        // Salva o livro utilizando o Service.
        livroService.salvar(livro);

        // Envia uma mensagem de sucesso para a próxima página.
        redirectAttributes.addFlashAttribute(
                "mensagem",
                "Livro salvo com sucesso!"
        );

        // Redireciona para a listagem.
        return "redirect:/livros";
    }

    // Prepara os dados necessários para abrir o formulário.
    private String formulario(Model model) {

        // Busca todas as categorias para preencher o select.
        model.addAttribute(
                "categorias",
                categoriaService.listarTodas()
        );

        // Retorna a página do formulário.
        return "livros/form";
    }
}
