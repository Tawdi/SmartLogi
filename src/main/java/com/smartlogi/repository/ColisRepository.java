package com.smartlogi.repository;

import com.smartlogi.entity.Colis;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ColisRepository extends JpaRepository<Colis, String> {
    List<Colis> findByLivreurId(String livreurId);
}
