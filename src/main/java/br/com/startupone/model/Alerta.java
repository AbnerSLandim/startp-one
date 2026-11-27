
package br.com.startupone.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name = "ALERTAS")
@SequenceGenerator(
        name = "SEQ_ALERTA",
        sequenceName = "SEQ_ALERTA",
        allocationSize = 1
)
public class Alerta {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "SEQ_ALERTA"
    )
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 50)
    private String tipo;

    @NotBlank
    @Column(nullable = false, length = 20)
    private String severidade;

    @NotBlank
    @Column(nullable = false, length = 500)
    private String mensagem;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime dataHora;

    @NotBlank
    @Column(nullable = false, length = 20)
    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "LEITURA_SENSOR_ID", nullable = false)
    private LeituraSensor leituraSensor;

    public Alerta() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getSeveridade() {
        return severidade;
    }

    public void setSeveridade(String severidade) {
        this.severidade = severidade;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LeituraSensor getLeituraSensor() {
        return leituraSensor;
    }

    public void setLeituraSensor(LeituraSensor leituraSensor) {
        this.leituraSensor = leituraSensor;
    }
}
