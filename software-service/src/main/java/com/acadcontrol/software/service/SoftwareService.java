package com.acadcontrol.software.service;

import com.acadcontrol.software.dto.SoftwareRequest;
import com.acadcontrol.software.dto.SoftwareResponse;
import com.acadcontrol.software.entity.Software;
import com.acadcontrol.software.entity.StatusSoftware;
import com.acadcontrol.software.entity.TipoSoftware;
import com.acadcontrol.software.repository.SoftwareRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SoftwareService {

    private final SoftwareRepository softwareRepository;

    public SoftwareService(SoftwareRepository softwareRepository) {
        this.softwareRepository = softwareRepository;
    }

    public SoftwareResponse criar(SoftwareRequest request) {

        if (softwareRepository.existsByNomeAndVersao(request.getNome(), request.getVersao())) {
            throw new RuntimeException("Já existe um software com este nome e versão");
        }

        Software software = new Software();
        software.setNome(request.getNome());
        software.setVersao(request.getVersao());
        software.setUrlDownload(request.getUrlDownload());
        software.setTipo(request.getTipo());
        software.setObjetivo(request.getObjetivo());
        software.setDisciplinasRelacionadas(request.getDisciplinasRelacionadas());
        software.setDataCadastro(LocalDate.now());
        software.setStatus(StatusSoftware.ATIVO);

        Software salvo = softwareRepository.save(software);

        return toResponse(salvo);
    }

    public List<SoftwareResponse> listar() {
        return softwareRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<SoftwareResponse> listarAtivos() {
        return softwareRepository.findByStatus(StatusSoftware.ATIVO)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<SoftwareResponse> listarPorTipo(TipoSoftware tipo) {
        return softwareRepository.findByTipo(tipo)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public SoftwareResponse buscarPorId(Long id) {
        Software software = softwareRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Software não encontrado"));

        return toResponse(software);
    }

    public SoftwareResponse atualizar(Long id, SoftwareRequest request) {
        Software software = softwareRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Software não encontrado"));

        software.setNome(request.getNome());
        software.setVersao(request.getVersao());
        software.setUrlDownload(request.getUrlDownload());
        software.setTipo(request.getTipo());
        software.setObjetivo(request.getObjetivo());
        software.setDisciplinasRelacionadas(request.getDisciplinasRelacionadas());

        Software atualizado = softwareRepository.save(software);

        return toResponse(atualizado);
    }

    public SoftwareResponse alterarStatus(Long id, StatusSoftware status) {
        Software software = softwareRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Software não encontrado"));

        software.setStatus(status);

        Software atualizado = softwareRepository.save(software);

        return toResponse(atualizado);
    }

    public void inativar(Long id) {
        Software software = softwareRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Software não encontrado"));

        software.setStatus(StatusSoftware.INATIVO);
        softwareRepository.save(software);
    }

    private SoftwareResponse toResponse(Software software) {
        return new SoftwareResponse(
                software.getId(),
                software.getNome(),
                software.getVersao(),
                software.getUrlDownload(),
                software.getTipo(),
                software.getObjetivo(),
                software.getDisciplinasRelacionadas(),
                software.getDataCadastro(),
                software.getStatus()
        );
    }
}