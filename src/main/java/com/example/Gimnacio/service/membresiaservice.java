package com.example.Gimnacio.service;

import com.example.Gimnacio.model.cliente;
import com.example.Gimnacio.model.membresia;
import com.example.Gimnacio.repository.clienterepository;
import com.example.Gimnacio.repository.membresiaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class membresiaservice {
    @Autowired
    private membresiaRepository membresiaRepository;
    @Autowired
    private clienterepository clienterepository;

    public String registrarmembresia ( String descripcion ,Double costo,Long clienteId){
        cliente clien= clienterepository.findById(clienteId).orElse(null);
        if (clien==null){
            return" No existe ningun cliente con el id "+clienteId;
        }
        membresia nuevamembresia = new membresia();
        nuevamembresia.setDescripcion(descripcion);
        nuevamembresia.setCosto(costo);
        nuevamembresia.setCliente(clien);
        membresiaRepository.save(nuevamembresia);
        return " Membresia "+ descripcion+ " Guardada con exito para el cliente "+ clien.getNombre();
    }
    public List<membresia>obtenertodaslasmembresias(){
        return membresiaRepository.findAll();
    }
}
