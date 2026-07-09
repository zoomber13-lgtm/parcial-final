package com.example.Gimnacio.service;

import com.example.Gimnacio.model.cliente;
import com.example.Gimnacio.repository.clienterepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class clienteservice {
    @Autowired
    private clienterepository clienterepository;

    public String registrarcliente(String nombre, String telefono, String correo, Integer edad, Integer peso) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return "El nombre es obligatorio";
        }
        if (telefono == null || telefono.trim().isEmpty()) {
            return "El telefono es obligatorio";
        }
        if (edad != null && edad < 18) {
            throw new RuntimeException("La edad del cliente no puede ser menor a 18");
        }
        if (peso == null || peso < 0) {
            return "El peso es obligatorio";
        }

        cliente nuevocliente = new cliente();
        nuevocliente.setNombre(nombre);
        nuevocliente.setTeléfono(telefono);
        nuevocliente.setCorreo(correo);
        nuevocliente.setEdad(edad);
        nuevocliente.setPeso(peso);

        clienterepository.save(nuevocliente);
        return " el cliente " + nombre + " Se ah guardado en la base de datos ";
    }

    public List<cliente> listarcliente() {
        return clienterepository.findAll();
    }

    public String actualizarcliente(Long id, String nuevonombre, String nuevocorreo, Integer nuevaedad, Integer nuevopeso) {
        return clienterepository.findById(id).map(clienteexistente -> {
            clienteexistente.setNombre(nuevonombre);
            clienteexistente.setCorreo(nuevocorreo);
            clienteexistente.setEdad(nuevaedad);
            clienteexistente.setPeso(nuevopeso);
            clienterepository.save(clienteexistente);
            return "El cliente con id " + id + " se ha actualizado";
        }).orElse(" error El cliente con id " + id + " no existe ");
    }

    public String eliminarcliente(Long id) {
        if (clienterepository.existsById(id)) {
            clienterepository.deleteById(id);
            return "El cliente se ha eliminado con exito";
        } else {
            return "El cliente no existe";
        }
    }
}
