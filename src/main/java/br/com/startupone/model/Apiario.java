
package br.com.startupone.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Table(name = "APIARIOS")
public class Apiario {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "apiario_seq")
    @SequenceGenerator(
            name = "apiario_seq",
            sequenceName = "SEQ_APIARIO",
            allocationSize = 1
    )
    private Long id;

    @NotBlank(message = "O nome do apiário é obrigatório.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String nome;

    @NotBlank(message = "A localização é obrigatória.")
    @Size(max = 200)
    @Column(nullable = false, length = 200)
    private String localizacao;

    @NotBlank(message = "O responsável é obrigatório.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String responsavel;

    @Column(name = "DATA_CADASTRO", nullable = false)
    private LocalDate dataCadastro;

    public Apiario() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
}
