
package com.gimnasio.demo.repository;

import com.gimnasio.demo.domain.Reserva;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public class ReservaRepository extends JpaRepository<Reserva, Integer> {
    public List<Reserva> findByActivoTrue();
}