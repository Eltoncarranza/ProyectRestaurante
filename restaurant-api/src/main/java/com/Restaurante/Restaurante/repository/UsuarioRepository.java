package com.Restaurante.Restaurante.repository;

import com.Restaurante.Restaurante.Entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
