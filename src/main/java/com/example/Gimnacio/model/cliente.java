package com.example.Gimnacio.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String nombre;
    private String teléfono;
    private String correo;
    private Integer edad;
    private Integer peso;

    public cliente() {
    }

    public cliente(String nombre, String telefono, String coreeo, Integer edad, Integer peso) {
        this.nombre = nombre;
        this.teléfono = telefono;
        this.correo = coreeo;
        this.edad = edad;
        this.peso = peso;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTeléfono() {
        return teléfono;
    }

    public void setTeléfono(String teléfono) {
        this.teléfono = teléfono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public Integer getPeso() {
        return peso;
    }

    public void setPeso(Integer peso) {
        this.peso = peso;
    }

    @Override
    public String toString() {
        return "cliente{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", teléfono='" + teléfono + '\'' +
                ", correo='" + correo + '\'' +
                ", edad=" + edad +
                ", peso=" + peso +
                '}';
    }
}

