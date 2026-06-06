package com.acadcontrol.software.dto;

import com.acadcontrol.software.entity.TipoSoftware;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class SoftwareRequest {

    @NotBlank
    private String nome;

    @NotBlank
    private String versao;

    @NotBlank
    private String urlDownload;

    @NotNull
    private TipoSoftware tipo;

    @NotBlank
    private String objetivo;

    @NotBlank
    private String disciplinasRelacionadas;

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
}