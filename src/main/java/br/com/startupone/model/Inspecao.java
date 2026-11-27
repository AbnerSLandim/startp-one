
package br.com.startupone.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Table(name = "INSPECOES")
public class Inspecao {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "inspecao_seq")
    @SequenceGenerator(
            name = "inspecao_seq",
            sequenceName = "SEQ_INSPECAO",
            allocationSize = 1
    )
    private Long id;

    @NotNull(message = "A data da inspeção é obrigatória.")
    @Column(name = "DATA_INSPECAO", nullable = false)
    private LocalDate dataInspecao;

    @NotNull(message = "Informe a quantidade de quadros ocupados.")
    @Min(value = 0, message = "A quantidade não pode ser negativa.")
    @Max(value = 30, message = "A quantidade máxima é 30.")
    @Column(name = "QUADROS_OCUPADOS", nullable = false)
    private Integer quadrosOcupados;

    @NotBlank(message = "Informe a condição da rainha.")
    @Column(name = "CONDICAO_RAINHA", nullable = false, length = 50)
    private String condicaoRainha;

    @NotBlank(message = "Informe a disponibilidade de alimento.")
    @Column(name = "DISPONIBILIDADE_ALIMENTO", nullable = false, length = 50)
    private String disponibilidadeAlimento;

    @Size(max = 1000)
    @Column(length = 1000)
    private String observacoes;

    @NotBlank(message = "Selecione uma avaliação geral.")
    @Column(name = "AVALIACAO_GERAL", nullable = false, length = 30)
    private String avaliacaoGeral;

    @NotNull(message = "Selecione uma colmeia.")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COLMEIA_ID", nullable = false)
    private Colmeia colmeia;

    public Inspecao() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataInspecao() {
        return dataInspecao;
    }

    public void setDataInspecao(LocalDate dataInspecao) {
        this.dataInspecao = dataInspecao;
    }

    public Integer getQuadrosOcupados() {
        return quadrosOcupados;
    }

    public void setQuadrosOcupados(Integer quadrosOcupados) {
        this.quadrosOcupados = quadrosOcupados;
    }

    public String getCondicaoRainha() {
        return condicaoRainha;
    }

    public void setCondicaoRainha(String condicaoRainha) {
        this.condicaoRainha = condicaoRainha;
    }

    public String getDisponibilidadeAlimento() {
        return disponibilidadeAlimento;
    }

    public void setDisponibilidadeAlimento(String disponibilidadeAlimento) {
        this.disponibilidadeAlimento = disponibilidadeAlimento;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public String getAvaliacaoGeral() {
        return avaliacaoGeral;
    }

    public void setAvaliacaoGeral(String avaliacaoGeral) {
        this.avaliacaoGeral = avaliacaoGeral;
    }

    public Colmeia getColmeia() {
        return colmeia;
    }

    public void setColmeia(Colmeia colmeia) {
        this.colmeia = colmeia;
    }
}
