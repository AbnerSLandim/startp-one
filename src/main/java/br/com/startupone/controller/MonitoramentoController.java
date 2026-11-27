
package br.com.startupone.controller;

import br.com.startupone.model.LeituraSensor;
import br.com.startupone.repository.ColmeiaRepository;
import br.com.startupone.service.GeradorLeiturasService;
import br.com.startupone.service.LeituraSensorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/monitoramento")
public class MonitoramentoController {

    private final LeituraSensorService leituraSensorService;
    private final GeradorLeiturasService geradorLeiturasService;
    private final ColmeiaRepository colmeiaRepository;

    public MonitoramentoController(
            LeituraSensorService leituraSensorService,
            GeradorLeiturasService geradorLeiturasService,
            ColmeiaRepository colmeiaRepository
    ) {
        this.leituraSensorService = leituraSensorService;
        this.geradorLeiturasService = geradorLeiturasService;
        this.colmeiaRepository = colmeiaRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("leituras", leituraSensorService.listarTodas());
        model.addAttribute("colmeias", colmeiaRepository.findAll());
        return "monitoramento/lista";
    }

    @GetMapping("/colmeia/{id}")
    public String listarPorColmeia(@PathVariable Long id, Model model) {
        var colmeia = colmeiaRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Colmeia não encontrada.")
                );

        model.addAttribute(
                "leituras",
                leituraSensorService.listarPorColmeia(id)
        );
        model.addAttribute("colmeias", colmeiaRepository.findAll());
        model.addAttribute("colmeiaSelecionada", colmeia);

        return "monitoramento/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("leitura", new LeituraSensor());
        model.addAttribute("colmeias", colmeiaRepository.findAll());
        return "monitoramento/form";
    }

    @PostMapping("/salvar")
    public String salvar(
            @Valid @ModelAttribute("leitura") LeituraSensor leitura,
            BindingResult resultado,
            Model model
    ) {
        if (resultado.hasErrors()) {
            model.addAttribute("colmeias", colmeiaRepository.findAll());
            return "monitoramento/form";
        }

        leitura.setSimulada(true);
        leituraSensorService.salvar(leitura);

        return "redirect:/monitoramento";
    }

    @PostMapping("/simular")
    public String simular(@RequestParam Long colmeiaId) {
        geradorLeiturasService.gerarLeitura(colmeiaId);
        return "redirect:/monitoramento";
    }
}
