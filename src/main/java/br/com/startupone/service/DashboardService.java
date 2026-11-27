
package br.com.startupone.service;

import br.com.startupone.repository.ApiarioRepository;
import br.com.startupone.repository.ColmeiaRepository;
import br.com.startupone.repository.InspecaoRepository;
import br.com.startupone.repository.LeituraSensorRepository;
import br.com.startupone.repository.AlertaRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final ApiarioRepository apiarioRepository;
    private final ColmeiaRepository colmeiaRepository;
    private final InspecaoRepository inspecaoRepository;
    private final LeituraSensorRepository leituraSensorRepository;
    private final AlertaRepository alertaRepository;

    public DashboardService(
            ApiarioRepository apiarioRepository,
            ColmeiaRepository colmeiaRepository,
            InspecaoRepository inspecaoRepository,
            LeituraSensorRepository leituraSensorRepository,
            AlertaRepository alertaRepository
    ) {
        this.apiarioRepository = apiarioRepository;
        this.colmeiaRepository = colmeiaRepository;
        this.inspecaoRepository = inspecaoRepository;
        this.leituraSensorRepository = leituraSensorRepository;
        this.alertaRepository = alertaRepository;
    }

    public long contarApiarios() {
        return apiarioRepository.count();
    }

    public long contarColmeias() {
        return colmeiaRepository.count();
    }

    public long contarInspecoes() {
        return inspecaoRepository.count();
    }

    public long contarLeituras() {
        return leituraSensorRepository.count();
    }

    public long contarAlertasPendentes() {
        return alertaRepository.countByStatus("PENDENTE");
    }

    public long contarAlertasResolvidos() {
        return alertaRepository.countByStatus("RESOLVIDO");
    }
}
