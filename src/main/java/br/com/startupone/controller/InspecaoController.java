
package br.com.startupone.controller;

import br.com.startupone.model.Inspecao;
import br.com.startupone.service.ColmeiaService;
import br.com.startupone.service.InspecaoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/inspecoes")
public class InspecaoController {

    private final InspecaoService inspecaoService;
    private final ColmeiaService colmeiaService;

    public InspecaoController(
            InspecaoService inspecaoService,
            ColmeiaService colmeiaService
    ) {
        this.inspecaoService = inspecaoService;
        this.colmeiaService = colmeiaService;
    }

    private void carregarColmeias(Model model) {
        model.addAttribute("colmeias", colmeiaService.listarTodas());
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("inspecoes", inspecaoService.listarTodas());
        return "inspecoes/lista";
    }

    @GetMapping("/colmeia/{colmeiaId}")
    public String historico(
            @PathVariable Long colmeiaId,
            Model model
    ) {
        model.addAttribute(
                "inspecoes",
                inspecaoService.listarPorColmeia(colmeiaId)
        );

        model.addAttribute(
                "colmeia",
                colmeiaService.buscarPorId(colmeiaId)
        );

        return "inspecoes/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("inspecao", new Inspecao());
        carregarColmeias(model);
        return "inspecoes/form";
    }

    @PostMapping("/salvar")
    public String salvar(
            @Valid @ModelAttribute("inspecao") Inspecao inspecao,
            BindingResult resultado,
            Model model
    ) {

        if (inspecao.getColmeia() == null ||
                inspecao.getColmeia().getId() == null) {
            resultado.rejectValue(
                    "colmeia",
                    "required",
                    "Selecione uma colmeia."
            );
        }

        if (resultado.hasErrors()) {
            carregarColmeias(model);
            return "inspecoes/form";
        }

        inspecaoService.salvar(inspecao);
        return "redirect:/inspecoes";
    }

    @GetMapping("/{id}/editar")
    public String editar(
            @PathVariable Long id,
            Model model
    ) {
        model.addAttribute("inspecao", inspecaoService.buscarPorId(id));
        carregarColmeias(model);
        return "inspecoes/form";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id) {
        inspecaoService.excluir(id);
        return "redirect:/inspecoes";
    }
}
