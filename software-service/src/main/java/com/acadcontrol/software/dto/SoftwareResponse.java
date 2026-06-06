package com.acadcontrol.software.dto;

import com.acadcontrol.software.entity.StatusSoftware;
import com.acadcontrol.software.entity.TipoSoftware;

import java.time.LocalDate;

public class SoftwareResponse {

    private Long id;
    private String nome;
    private String versao;
    private String urlDownload;
    private TipoSoftware tipo;
    private String objetivo;
    private String disciplinasRelacionadas;
    private LocalDate dataCadastro;
    private StatusSoftware status;

    public SoftwareResponse(Long id, String nome, String versao, String urlDownload,
                            TipoSoftware tipo, String objetivo, String disciplinasRelacionadas,
                            LocalDate dataCadastro, StatusSoftware status) {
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
}