package com.alura.forohub.domain.topico;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
    // Aquí Spring Data JPA hará todo el trabajo sucio por nosotros
}