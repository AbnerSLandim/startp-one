
package br.com.startupone.controller;

import br.com.startupone.service.AlertaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/alertas")
public class AlertaController {

    private final AlertaService alertaService;

    public AlertaController(AlertaService alertaService) {
        this.alertaService = alertaService;
    }

    @GetMapping
    public String listar(
            @RequestParam(required = false) String status,
            Model model
    ) {

        if (status == null || status.isBlank()) {
            model.addAttribute(
                    "alertas",
                    alertaService.listarTodos()
            );
        } else {
            model.addAttribute(
                    "alertas",
                    alertaService.listarPorStatus(status)
            );
        }

        model.addAttribute("statusSelecionado", status);

        return "alertas/lista";
    }

    @PostMapping("/{id}/resolver")
    public String resolver(@PathVariable Long id) {

        alertaService.resolver(id);

        return "redirect:/alertas";
    }
}
