
package br.com.startupone.controller;

import br.com.startupone.model.LeituraSensor;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;

public record DashboardLeituraDTO(
        String dataHora,
        String colmeia,
        BigDecimal temperatura,
        BigDecimal umidade,
        BigDecimal peso
) {

    public static DashboardLeituraDTO converter(LeituraSensor leitura) {

        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd/MM HH:mm:ss");

        return new DashboardLeituraDTO(
                leitura.getDataHora().format(formato),
                leitura.getColmeia().getIdentificacao(),
                leitura.getTemperaturaCelsius(),
                leitura.getUmidadePercentual(),
                leitura.getPesoKg()
        );
    }
}
