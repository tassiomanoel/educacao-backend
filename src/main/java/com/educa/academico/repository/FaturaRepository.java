package com.educa.academico.repository;


import com.educa.academico.domain.entity.Fatura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FaturaRepository extends JpaRepository<Fatura, Long> {
    List<Fatura> findByResponsavelId(Long responsavelId);
    List<Fatura> findByResponsavelIdAndStatus(Long responsavelId, String status);
}
