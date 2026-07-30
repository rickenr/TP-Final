package com.tarjetas.api.inversion;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InversionRepository extends JpaRepository<Inversion, Long> {
    List<Inversion> findByClienteId(Long clienteId);
}
