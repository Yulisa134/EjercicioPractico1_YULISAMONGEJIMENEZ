package com.gimnasio.demo.Controller;

import com.gimnasio.demo.domain.Reserva;
import com.gimnasio.demo.service.ReservaService;
import jakarta.validation.Valid;
import java.util.Locale;
import java.util.Optional;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
 
@Controller
@RequestMapping("/Reserva")
public class ReservaController {
 
    private final ReservaService ReservaService;
    private final MessageSource messageSource;
 
    public ReservaController(ReservaService ReservaService, MessageSource messageSource) {
        this.ReservaService = ReservaService;
        this.messageSource = messageSource;
    }
 
    @GetMapping("/listado")
    public String listado(Model model) {
        var Reservas = ReservaService.getReservas(false);
        model.addAttribute("Reservas", Reservas);
        model.addAttribute("totalReservas", Reservas.size());
        return "/Reserva/listado";
    }
 
    @PostMapping("/guardar")
    public String guardar(@Valid Reserva Reserva, @RequestParam MultipartFile imagenFile, RedirectAttributes redirectAttributes) {
 
        ReservaService.save(Reserva, imagenFile);
        redirectAttributes.addFlashAttribute("todoOk", messageSource.getMessage("mensaje.actualizado", null, Locale.getDefault()));
 
        return "redirect:/Reserva/listado";
    }
 
    @PostMapping("/eliminar")
    public String eliminar(@RequestParam Integer idReserva, RedirectAttributes redirectAttributes) {
        String titulo = "todoOk";
        String detalle = "mensaje.eliminado";
        try {
            ReservaService.delete(idReserva);
        } catch (IllegalArgumentException e) {
            titulo = "error";
            detalle = "Reserva.error01";
        } catch (IllegalStateException e) {
            titulo = "error"; 
            detalle = "Reserva.error02";
        } catch (Exception e) {
            titulo = "error"; 
            detalle = "Reserva.error03";
        }
        redirectAttributes.addFlashAttribute(titulo, messageSource.getMessage(detalle, null, Locale.getDefault()));
        return "redirect:/Reserva/listado";
    }
 
    @GetMapping("/modificar/{idReserva}")
    public String modificar(@PathVariable("idReserva") Integer idReserva, Model model, RedirectAttributes redirectAttributes) {
        Optional<Reserva> ReservaOpt = ReservaService.getReserva(idReserva);
        if (ReservaOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", messageSource.getMessage("Reserva.error01", null, Locale.getDefault()));
            return "redirect:/Reserva/listado";
        }
        model.addAttribute("Reserva", ReservaOpt.get());
        return "/Reserva/modifica";
    }
}