
package br.com.startupone.service;

import br.com.startupone.model.Colmeia;
import br.com.startupone.model.LeituraSensor;
import br.com.startupone.repository.ColmeiaRepository;
import br.com.startupone.repository.LeituraSensorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LeituraSensorService {

    private final LeituraSensorRepository leituraRepository;
    private final ColmeiaRepository colmeiaRepository;
    private final AlertaService alertaService;

    public LeituraSensorService(
            LeituraSensorRepository leituraRepository,
            ColmeiaRepository colmeiaRepository,
            AlertaService alertaService
    ) {
        this.leituraRepository = leituraRepository;
        this.colmeiaRepository = colmeiaRepository;
        this.alertaService = alertaService;
    }

    public List<LeituraSensor> listarTodas() {
        return leituraRepository.findAllByOrderByDataHoraDesc();
    }

    public List<LeituraSensor> listarPorColmeia(Long colmeiaId) {
        return leituraRepository.findByColmeia_IdOrderByDataHoraDesc(colmeiaId);
    }

    @Transactional
    public LeituraSensor salvar(LeituraSensor leitura) {

        if (leitura.getColmeia() == null ||
                leitura.getColmeia().getId() == null) {
            throw new IllegalArgumentException("Selecione uma colmeia.");
        }

        Colmeia colmeia = colmeiaRepository.findById(
                leitura.getColmeia().getId()
        ).orElseThrow(() ->
                new IllegalArgumentException("Colmeia não encontrada.")
        );

        leitura.setColmeia(colmeia);

        if (leitura.getDataHora() == null) {
            leitura.setDataHora(LocalDateTime.now());
        }

        // Primeiro salva a leitura no banco
        LeituraSensor leituraSalva = leituraRepository.save(leitura);

        // Depois analisa os indicadores e gera alertas
        alertaService.analisarLeitura(leituraSalva);

        return leituraSalva;
    }
}

