package br.escola.bibliotec_gabrielcampos.controller.web;

import br.escola.bibliotec_gabrielcampos.model.Leitor;
import br.escola.bibliotec_gabrielcampos.model.TipoLeitor;
import br.escola.bibliotec_gabrielcampos.service.LeitorService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/leitores")
public class LeitorController {

    private final LeitorService leitorService;

    public LeitorController(LeitorService leitorService) {
        this.leitorService = leitorService;
    }

    @ModelAttribute("tipos")
    public TipoLeitor[] tipos() {
        return TipoLeitor.values();
    }

    @GetMapping
    public String listar(Model model) {

        model.addAttribute(
                "leitores",
                leitorService.listarTodos()
        );

        return "leitores/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {

        model.addAttribute("leitor", new Leitor());

        return "leitores/form";
    }

    @PostMapping
    public String salvar(
            @Valid @ModelAttribute("leitor") Leitor leitor,
            BindingResult resultado,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (leitorService.matriculaJaExiste(leitor)) {

            resultado.rejectValue(
                    "matricula",
                    "matricula.duplicada",
                    "Já existe um leitor com esta matrícula"
            );
        }

        if (resultado.hasErrors()) {
            return "leitores/form";
        }

        leitorService.salvar(leitor);

        redirectAttributes.addFlashAttribute(
                "mensagem",
                "Leitor salvo com sucesso!"
        );

        return "redirect:/leitores";
    }

    @GetMapping("/{id}/editar")
    public String editar(
            @PathVariable Long id,
            Model model) {

        Optional<Leitor> leitor =
                leitorService.buscarPorId(id);

        if (leitor.isEmpty()) {
            return "redirect:/leitores";
        }

        model.addAttribute("leitor", leitor.get());

        return "leitores/form";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        leitorService.excluir(id);

        redirectAttributes.addFlashAttribute(
                "mensagem",
                "Leitor excluído com sucesso!"
        );

        return "redirect:/leitores";
    }
}
