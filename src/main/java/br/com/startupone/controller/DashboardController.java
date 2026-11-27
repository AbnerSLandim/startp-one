
package br.com.startupone.controller;

import br.com.startupone.service.DashboardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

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

        return "dashboard";
    }
}
