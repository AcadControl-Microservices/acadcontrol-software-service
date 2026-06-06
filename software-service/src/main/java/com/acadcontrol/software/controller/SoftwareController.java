package com.acadcontrol.software.controller;

import com.acadcontrol.software.dto.SoftwareRequest;
import com.acadcontrol.software.dto.SoftwareResponse;
import com.acadcontrol.software.entity.StatusSoftware;
import com.acadcontrol.software.entity.TipoSoftware;
import com.acadcontrol.software.service.SoftwareService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/softwares")
public class SoftwareController {

    private final SoftwareService softwareService;

    public SoftwareController(SoftwareService softwareService) {
        this.softwareService = softwareService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SoftwareResponse criar(@RequestBody @Valid SoftwareRequest request) {
        return softwareService.criar(request);
    }

    @GetMapping
    public List<SoftwareResponse> listar() {
        return softwareService.listar();
    }

    @GetMapping("/ativos")
    public List<SoftwareResponse> listarAtivos() {
        return softwareService.listarAtivos();
    }

    @GetMapping("/tipo/{tipo}")
    public List<SoftwareResponse> listarPorTipo(@PathVariable TipoSoftware tipo) {
        return softwareService.listarPorTipo(tipo);
    }

    @GetMapping("/{id}")
    public SoftwareResponse buscarPorId(@PathVariable Long id) {
        return softwareService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public SoftwareResponse atualizar(@PathVariable Long id, @RequestBody @Valid SoftwareRequest request) {
        return softwareService.atualizar(id, request);
    }

    @PatchMapping("/{id}/status/{status}")
    public SoftwareResponse alterarStatus(@PathVariable Long id, @PathVariable StatusSoftware status) {
        return softwareService.alterarStatus(id, status);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void inativar(@PathVariable Long id) {
        softwareService.inativar(id);
    }
}