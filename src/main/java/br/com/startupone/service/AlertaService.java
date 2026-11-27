
package br.com.startupone.service;

import br.com.startupone.model.Alerta;
import br.com.startupone.model.LeituraSensor;
import br.com.startupone.repository.AlertaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AlertaService {

    private final AlertaRepository alertaRepository;

    public AlertaService(AlertaRepository alertaRepository) {
        this.alertaRepository = alertaRepository;
    }

    public List<Alerta> listarTodos() {
        return alertaRepository.findAllByOrderByDataHoraDesc();
    }

    public List<Alerta> listarPorStatus(String status) {
        return alertaRepository.findByStatusOrderByDataHoraDesc(status);
    }

    @Transactional
    public void analisarLeitura(LeituraSensor leitura) {

        BigDecimal temperatura = leitura.getTemperaturaCelsius();
        BigDecimal umidade = leitura.getUmidadePercentual();
        BigDecimal peso = leitura.getPesoKg();

        if (temperatura.compareTo(new BigDecimal("32")) < 0) {
            gerarAlerta(leitura, "TEMPERATURA", "ALTO",
                    "Temperatura abaixo do recomendado: "
                            + temperatura + " °C.");

        } else if (temperatura.compareTo(new BigDecimal("36")) > 0) {
            gerarAlerta(leitura, "TEMPERATURA", "ALTO",
                    "Temperatura acima do recomendado: "
                            + temperatura + " °C.");
        }

        if (umidade.compareTo(new BigDecimal("50")) < 0) {
            gerarAlerta(leitura, "UMIDADE", "MEDIO",
                    "Umidade abaixo do recomendado: "
                            + umidade + "%.");

        } else if (umidade.compareTo(new BigDecimal("80")) > 0) {
            gerarAlerta(leitura, "UMIDADE", "MEDIO",
                    "Umidade acima do recomendado: "
                            + umidade + "%.");
        }

        if (peso.compareTo(new BigDecimal("20")) < 0) {
            gerarAlerta(leitura, "PESO", "ALTO",
                    "Peso abaixo do limite configurado: "
                            + peso + " kg.");

        } else if (peso.compareTo(new BigDecimal("50")) > 0) {
            gerarAlerta(leitura, "PESO", "MEDIO",
                    "Peso acima do limite configurado: "
                            + peso + " kg.");
        }
    }

    private void gerarAlerta(
            LeituraSensor leitura,
            String tipo,
            String severidade,
            String mensagem
    ) {

        boolean jaExiste = alertaRepository
                .existsByLeituraSensor_IdAndTipo(
                        leitura.getId(),
                        tipo
                );

        if (jaExiste) {
            return;
        }

        Alerta alerta = new Alerta();

        alerta.setTipo(tipo);
        alerta.setSeveridade(severidade);
        alerta.setMensagem(mensagem);
        alerta.setDataHora(LocalDateTime.now());
        alerta.setStatus("PENDENTE");
        alerta.setLeituraSensor(leitura);

        alertaRepository.save(alerta);
    }

    @Transactional
    public void resolver(Long id) {

        Alerta alerta = alertaRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Alerta não encontrado.")
                );

        alerta.setStatus("RESOLVIDO");

        alertaRepository.save(alerta);
    }
}