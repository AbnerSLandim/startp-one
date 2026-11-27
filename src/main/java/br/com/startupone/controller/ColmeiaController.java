
package br.com.startupone.controller;

import br.com.startupone.model.Colmeia;
import br.com.startupone.service.ApiarioService;
import br.com.startupone.service.ColmeiaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/colmeias")
public class ColmeiaController {

    private final ColmeiaService colmeiaService;
    private final ApiarioService apiarioService;

    public ColmeiaController(
            ColmeiaService colmeiaService,
            ApiarioService apiarioService
    ) {
        this.colmeiaService = colmeiaService;
        this.apiarioService = apiarioService;
    }

    private void carregarApiarios(Model model) {
        model.addAttribute("apiarios", apiarioService.listarTodos());
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("colmeias", colmeiaService.listarTodas());
        return "colmeias/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("colmeia", new Colmeia());
        carregarApiarios(model);
        return "colmeias/form";
    }

    @PostMapping("/salvar")
    public String salvar(
            @Valid @ModelAttribute("colmeia") Colmeia colmeia,
            BindingResult resultado,
            Model model
    ) {

        if (colmeia.getApiario() == null ||
                colmeia.getApiario().getId() == null) {
            resultado.rejectValue("apiario", "required", "Selecione um apiário.");
        }

        if (resultado.hasErrors()) {
            carregarApiarios(model);
            return "colmeias/form";
        }

        colmeiaService.salvar(colmeia);
        return "redirect:/colmeias";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("colmeia", colmeiaService.buscarPorId(id));
        carregarApiarios(model);
        return "colmeias/form";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id) {
        colmeiaService.excluir(id);
        return "redirect:/colmeias";
    }
}
