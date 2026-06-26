
package com.gimnasio.demo.service;

import com.gimnasio.demo.domain.Reserva;
import com.gimnasio.demo.repository.ReservaRepository;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ReservaService {

    // El repositorio es final para asegurar la inmutabilidad
    private final ReservaRepository ReservaRepository;

    public ReservaService(ReservaRepository ReservaRepository) {
        this.ReservaRepository = ReservaRepository;
    }

    @Transactional(readOnly = true)
    public List<Reserva> getReservas(boolean activo) {
        if (activo) { //Sólo activos...            
            return ReservaRepository.findByActivoTrue();
        }
        return ReservaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Reserva> getReserva(Integer idReserva) {
        return ReservaRepository.findById(idReserva);
    }

    @Transactional
    public void delete(Integer idReserva) {
        // Verifica si la categoría existe antes de intentar eliminarlo
        if (!ReservaRepository.existsById(idReserva)) {
            // Lanza una excepción para indicar que el usuario no fue encontrado
            throw new IllegalArgumentException("La categoría con ID " + idReserva + " no existe.");
        }
        try {
            ReservaRepository.deleteById(idReserva);
        } catch (DataIntegrityViolationException e) {
            // Lanza una nueva excepción para encapsular el problema de integridad de datos
            throw new IllegalStateException("No se puede eliminar la Reserva. Tiene datos asociados.", e);
        }
    }
}
