package com.acadcontrol.software.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "software", schema = "software")
public class Software {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String versao;

    @Column(name = "url_download", nullable = false)
    private String urlDownload;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoSoftware tipo;

    @Column(nullable = false, length = 1000)
    private String objetivo;

    @Column(name = "disciplinas_relacionadas", nullable = false, length = 1000)
    private String disciplinasRelacionadas;

    @Column(name = "data_cadastro", nullable = false)
    private LocalDate dataCadastro;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusSoftware status = StatusSoftware.ATIVO;

    public Software() {
    }

    public Software(Long id, String nome, String versao, String urlDownload, TipoSoftware tipo,
                    String objetivo, String disciplinasRelacionadas, LocalDate dataCadastro,
                    StatusSoftware status) {
        this.id = id;
        this.nome = nome;
        this.versao = versao;
        this.urlDownload = urlDownload;
        this.tipo = tipo;
        this.objetivo = objetivo;
        this.disciplinasRelacionadas = disciplinasRelacionadas;
        this.dataCadastro = dataCadastro;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getVersao() {
        return versao;
    }

    public String getUrlDownload() {
        return urlDownload;
    }

    public TipoSoftware getTipo() {
        return tipo;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public String getDisciplinasRelacionadas() {
        return disciplinasRelacionadas;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public StatusSoftware getStatus() {
        return status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setVersao(String versao) {
        this.versao = versao;
    }

    public void setUrlDownload(String urlDownload) {
        this.urlDownload = urlDownload;
    }

    public void setTipo(TipoSoftware tipo) {
        this.tipo = tipo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public void setDisciplinasRelacionadas(String disciplinasRelacionadas) {
        this.disciplinasRelacionadas = disciplinasRelacionadas;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public void setStatus(StatusSoftware status) {
        this.status = status;
    }
}