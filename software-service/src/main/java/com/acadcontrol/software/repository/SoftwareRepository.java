package com.acadcontrol.software.repository;

import com.acadcontrol.software.entity.Software;
import com.acadcontrol.software.entity.StatusSoftware;
import com.acadcontrol.software.entity.TipoSoftware;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SoftwareRepository extends JpaRepository<Software, Long> {

    boolean existsByNomeAndVersao(String nome, String versao);

    List<Software> findByStatus(StatusSoftware status);

    List<Software> findByTipo(TipoSoftware tipo);
}