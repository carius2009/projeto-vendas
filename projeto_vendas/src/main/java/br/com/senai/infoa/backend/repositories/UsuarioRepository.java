package br.com.senai.infoa.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senai.infoa.backend.models.Usuario;

public interface  UsuarioRepository extends JpaRepository<Usuario, Integer> {
    
}
