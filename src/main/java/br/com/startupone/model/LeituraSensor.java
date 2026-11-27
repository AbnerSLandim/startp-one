
package br.com.startupone.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "LEITURAS_SENSORES")
@SequenceGenerator(
        name = "seq_leitura_sensor",
        sequenceName = "SEQ_LEITURA_SENSOR",
        allocationSize = 1
)
public class LeituraSensor {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "seq_leitura_sensor"
    )
    private Long id;

    @NotNull(message = "Informe a temperatura.")
    @DecimalMin(value = "-10.0", message = "Temperatura muito baixa.")
    @DecimalMax(value = "100.0", message = "Temperatura muito alta.")
    @Column(name = "TEMPERATURA_CELSIUS", nullable = false)
    private BigDecimal temperaturaCelsius;

    @NotNull(message = "Informe a umidade.")
    @DecimalMin(value = "0.0", message = "A umidade não pode ser menor que 0%.")
    @DecimalMax(value = "100.0", message = "A umidade não pode ultrapassar 100%.")
    @Column(name = "UMIDADE_PERCENTUAL", nullable = false)
    private BigDecimal umidadePercentual;

    @NotNull(message = "Informe o peso.")
    @DecimalMin(value = "0.0", message = "O peso não pode ser negativo.")
    @Column(name = "PESO_KG", nullable = false)
    private BigDecimal pesoKg;

    @Column(name = "DATA_HORA", nullable = false)
    private LocalDateTime dataHora;

    @Column(name = "SIMULADA", nullable = false)
    private boolean simulada = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COLMEIA_ID", nullable = false)
    @NotNull(message = "Selecione uma colmeia.")
    private Colmeia colmeia;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getTemperaturaCelsius() {
        return temperaturaCelsius;
    }

    public void setTemperaturaCelsius(BigDecimal temperaturaCelsius) {
        this.temperaturaCelsius = temperaturaCelsius;
    }

    public BigDecimal getUmidadePercentual() {
        return umidadePercentual;
    }

    public void setUmidadePercentual(BigDecimal umidadePercentual) {
        this.umidadePercentual = umidadePercentual;
    }

    public BigDecimal getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(BigDecimal pesoKg) {
        this.pesoKg = pesoKg;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public boolean isSimulada() {
        return simulada;
    }

    public void setSimulada(boolean simulada) {
        this.simulada = simulada;
    }

    public Colmeia getColmeia() {
        return colmeia;
    }

    public void setColmeia(Colmeia colmeia) {
        this.colmeia = colmeia;
    }
}
