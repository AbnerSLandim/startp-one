
package br.com.startupone.controller;

import br.com.startupone.service.DashboardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/dashboard")
    public String dashboard(
            @RequestParam(required = false) Long colmeiaId,
            Model model
    ) {

        // Indicadores gerais
        model.addAttribute(
                "totalApiarios",
                dashboardService.contarApiarios()
        );

        model.addAttribute(
                "totalColmeias",
                dashboardService.contarColmeias()
        );

        model.addAttribute(
                "totalInspecoes",
                dashboardService.contarInspecoes()
        );

        model.addAttribute(
                "totalLeituras",
                dashboardService.contarLeituras()
        );

        model.addAttribute(
                "alertasPendentes",
                dashboardService.contarAlertasPendentes()
        );

        model.addAttribute(
                "alertasResolvidos",
                dashboardService.contarAlertasResolvidos()
        );

        // Lista de colmeias para o filtro
        model.addAttribute(
                "colmeias",
                dashboardService.listarColmeias()
        );

        model.addAttribute("colmeiaSelecionada", colmeiaId);

        // Busca e converte as leituras para os gráficos
        List<DashboardLeituraDTO> leituras =
                dashboardService.buscarLeiturasRecentes(colmeiaId)
                        .stream()
                        .map(DashboardLeituraDTO::converter)
                        .toList();

        model.addAttribute("leiturasGrafico", leituras);

        return "dashboard";
    }
}
