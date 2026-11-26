package com.dest1.localizaSenai.repositories;

import com.dest1.localizaSenai.entities.Localiza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LocalizaRepository extends JpaRepository<Localiza, Integer> {
}
