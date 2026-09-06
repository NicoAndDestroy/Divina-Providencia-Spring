package com.divinaprovidencia.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * Entidad que representa un alojamiento dentro del sistema
 * Divina Providencia.
 *
 * Esta clase se relaciona con la tabla "alojamientos"
 * de la base de datos MySQL.
 */
@Entity
@Table(name = "alojamientos")
public class Alojamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_alojamiento")
    private Integer idAlojamiento;

    @NotBlank(message = "El nombre es obligatorio.")
@Size(
    max = 100,
    message = "El nombre no puede superar los 100 caracteres."
)
@Column(name = "nombre", nullable = false, length = 100)
private String nombre;

    @NotBlank(message = "La descripción es obligatoria.")
    @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    @NotNull(message = "La capacidad es obligatoria.")
    @Min(value = 1, message = "La capacidad debe ser mínimo de 1 persona.")
    @Column(name = "capacidad", nullable = false)
    private Integer capacidad;

    @NotNull(message = "El precio es obligatorio.")
@Positive(message = "El precio debe ser mayor que cero.")
@Digits(
    integer = 8,
    fraction = 2,
    message = "El precio permite máximo 8 dígitos enteros y 2 decimales."
)
@Column(name = "precio", nullable = false, precision = 10, scale = 2)
private BigDecimal precio;

    @Column(name = "id_usuario", nullable = false)
    private Integer idUsuario;

    /**
     * Constructor vacío requerido por JPA.
     */
    public Alojamiento() {
    }

    public Integer getIdAlojamiento() {
        return idAlojamiento;
    }

    public void setIdAlojamiento(Integer idAlojamiento) {
        this.idAlojamiento = idAlojamiento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }
}