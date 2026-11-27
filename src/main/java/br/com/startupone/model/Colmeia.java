
package br.com.startupone.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Table(name = "COLMEIAS")
public class Colmeia {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "colmeia_seq")
    @SequenceGenerator(
            name = "colmeia_seq",
            sequenceName = "SEQ_COLMEIA",
            allocationSize = 1
    )
    private Long id;

    @NotBlank(message = "A identificação é obrigatória.")
    @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String identificacao;

    @NotBlank(message = "O tipo de abelha é obrigatório.")
    @Size(max = 100)
    @Column(name = "TIPO_ABELHA", nullable = false, length = 100)
    private String tipoAbelha;

    @NotNull(message = "A data de instalação é obrigatória.")
    @Column(name = "DATA_INSTALACAO", nullable = false)
    private LocalDate dataInstalacao;

    @NotBlank(message = "O status é obrigatório.")
    @Column(nullable = false, length = 30)
    private String status;

    @NotNull(message = "Selecione um apiário.")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "APIARIO_ID", nullable = false)
    private Apiario apiario;

    public Colmeia() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIdentificacao() {
        return identificacao;
    }

    public void setIdentificacao(String identificacao) {
        this.identificacao = identificacao;
    }

    public String getTipoAbelha() {
        return tipoAbelha;
    }

    public void setTipoAbelha(String tipoAbelha) {
        this.tipoAbelha = tipoAbelha;
    }

    public LocalDate getDataInstalacao() {
        return dataInstalacao;
    }

    public void setDataInstalacao(LocalDate dataInstalacao) {
        this.dataInstalacao = dataInstalacao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Apiario getApiario() {
        return apiario;
    }

    public void setApiario(Apiario apiario) {
        this.apiario = apiario;
    }
}
