package com.example.Gimnacio.repository;

import com.example.Gimnacio.model.cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface clienterepository extends JpaRepository<cliente, Long> {
}
