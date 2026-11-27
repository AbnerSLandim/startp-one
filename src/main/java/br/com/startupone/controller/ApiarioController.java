
package br.com.startupone.controller;

import br.com.startupone.model.Apiario;
import br.com.startupone.service.ApiarioService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/apiarios")
public class ApiarioController {

    private final ApiarioService service;

    public ApiarioController(ApiarioService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("apiarios", service.listarTodos());
        return "apiarios/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("apiario", new Apiario());
        return "apiarios/form";
    }

    @PostMapping("/salvar")
    public String salvar(
            @Valid @ModelAttribute("apiario") Apiario apiario,
            BindingResult resultado
    ) {
        if (resultado.hasErrors()) {
            return "apiarios/form";
        }

        service.salvar(apiario);
        return "redirect:/apiarios";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("apiario", service.buscarPorId(id));
        return "apiarios/form";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id) {
        service.excluir(id);
        return "redirect:/apiarios";
    }
}