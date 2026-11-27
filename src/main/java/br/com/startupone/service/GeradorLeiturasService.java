
package br.com.startupone.service;

import br.com.startupone.model.Colmeia;
import br.com.startupone.model.LeituraSensor;
import br.com.startupone.repository.ColmeiaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class GeradorLeiturasService {

    private final LeituraSensorService leituraSensorService;
    private final ColmeiaRepository colmeiaRepository;

    public GeradorLeiturasService(
            LeituraSensorService leituraSensorService,
            ColmeiaRepository colmeiaRepository
    ) {
        this.leituraSensorService = leituraSensorService;
        this.colmeiaRepository = colmeiaRepository;
    }

    public LeituraSensor gerarLeitura(Long colmeiaId) {

        Colmeia colmeia = colmeiaRepository.findById(colmeiaId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Colmeia não encontrada.")
                );

        ThreadLocalRandom random = ThreadLocalRandom.current();

        LeituraSensor leitura = new LeituraSensor();

        leitura.setColmeia(colmeia);

        leitura.setTemperaturaCelsius(
                BigDecimal.valueOf(random.nextDouble(30.0, 40.0))
                        .setScale(2, RoundingMode.HALF_UP)
        );

        leitura.setUmidadePercentual(
                BigDecimal.valueOf(random.nextDouble(40.0, 90.0))
                        .setScale(2, RoundingMode.HALF_UP)
        );

        leitura.setPesoKg(
                BigDecimal.valueOf(random.nextDouble(20.0, 50.0))
                        .setScale(2, RoundingMode.HALF_UP)
        );

        leitura.setDataHora(LocalDateTime.now());
        leitura.setSimulada(true);

        return leituraSensorService.salvar(leitura);
    }
}
