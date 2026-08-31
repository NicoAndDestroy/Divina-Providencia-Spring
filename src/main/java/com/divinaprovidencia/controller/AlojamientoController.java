package com.divinaprovidencia.controller;

import com.divinaprovidencia.model.Alojamiento;
import com.divinaprovidencia.service.AlojamientoService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Controlador web encargado de gestionar las solicitudes
 * relacionadas con los alojamientos.
 */
@Controller
public class AlojamientoController {

    private final AlojamientoService alojamientoService;

    /**
     * Spring inyecta automáticamente el servicio
     * mediante el constructor.
     *
     * @param alojamientoService servicio de alojamientos
     */
    public AlojamientoController(
            AlojamientoService alojamientoService
    ) {
        this.alojamientoService = alojamientoService;
    }

    /**
     * Muestra el listado de alojamientos.
     *
     * @param model modelo enviado a la vista
     * @return nombre de la plantilla Thymeleaf
     */
    @GetMapping("/alojamientos")
    public String listar(Model model) {

        model.addAttribute(
                "alojamientos",
                alojamientoService.listarTodos()
        );

        return "alojamientos/lista";
    }

    /**
     * Muestra el formulario para registrar un alojamiento.
     *
     * @param model modelo enviado a la vista
     * @return formulario de alojamiento
     */
    @GetMapping("/alojamientos/nuevo")
    public String mostrarFormularioNuevo(Model model) {

        Alojamiento alojamiento = new Alojamiento();

        alojamiento.setIdUsuario(1);

        model.addAttribute(
                "alojamiento",
                alojamiento
        );

        return "alojamientos/formulario";
    }

    /**
     * Procesa el formulario de registro o actualización.
     *
     * @param alojamiento datos enviados por el formulario
     * @param resultado resultado de las validaciones
     * @return redirección o formulario con errores
     */
    @PostMapping("/alojamientos/guardar")
    public String guardar(
            @Valid @ModelAttribute("alojamiento")
            Alojamiento alojamiento,
            BindingResult resultado
    ) {

        if (resultado.hasErrors()) {
            return "alojamientos/formulario";
        }

        alojamientoService.guardar(alojamiento);

        return "redirect:/alojamientos";
    }

    /**
     * Muestra el formulario con los datos de un alojamiento
     * existente para poder editarlo.
     *
     * @param id identificador del alojamiento
     * @param model modelo enviado a la vista
     * @return formulario de alojamiento
     */
    @GetMapping("/alojamientos/editar/{id}")
    public String editar(
            @PathVariable Integer id,
            Model model
    ) {

        Alojamiento alojamiento =
                alojamientoService.buscarPorId(id)
                        .orElseThrow(
                                () -> new IllegalArgumentException(
                                        "Alojamiento no encontrado: " + id
                                )
                        );

        model.addAttribute(
                "alojamiento",
                alojamiento
        );

        return "alojamientos/formulario";
    }

    /**
     * Elimina un alojamiento por su identificador.
     *
     * @param id identificador del alojamiento
     * @return redirección al listado
     */
    @GetMapping("/alojamientos/eliminar/{id}")
    public String eliminar(
            @PathVariable Integer id
    ) {

        alojamientoService.eliminar(id);

        return "redirect:/alojamientos";
    }
}