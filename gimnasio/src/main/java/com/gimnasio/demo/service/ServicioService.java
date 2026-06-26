package com.gimnasio.demo.service;


import com.gimnasio.demo.domain.Servicio;
import com.gimnasio.demo.repository.ServicioRepository;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ServicioService {

    // El repositorio es final para asegurar la inmutabilidad
    private final ServicioRepository ServicioRepository;

    public ServicioService(ServicioRepository ServicioRepository) {
        this.ServicioRepository = ServicioRepository;
 
    }

    @Transactional(readOnly = true)
    public List<Servicio> getServicios(boolean activo) {
        if (activo) { //Sólo activos...            
            return ServicioRepository.findByActivoTrue();
        }
        return ServicioRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Servicio> getServicio(Integer idServicio) {
        return ServicioRepository.findById(idServicio);
    }


    @Transactional
    public void delete(Integer idServicio) {
        // Verifica si la categoría existe antes de intentar eliminarlo
        if (!ServicioRepository.existsById(idServicio)) {
            // Lanza una excepción para indicar que el usuario no fue encontrado
            throw new IllegalArgumentException("La categoría con ID " + idServicio + " no existe.");
        }
        try {
            ServicioRepository.deleteById(idServicio);
        } catch (DataIntegrityViolationException e) {
            // Lanza una nueva excepción para encapsular el problema de integridad de datos
            throw new IllegalStateException("No se puede eliminar la Servicio. Tiene datos asociados.", e);
        }
    }
}
