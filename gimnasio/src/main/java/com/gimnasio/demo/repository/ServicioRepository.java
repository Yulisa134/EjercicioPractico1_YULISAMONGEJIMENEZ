package com.gimnasio.demo.repository;

import com.gimnasio.demo.domain.Servicio;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServicioRepository extends JpaRepository<Servicio, Integer> {
    public List<Servicio> findByActivoTrue();
}