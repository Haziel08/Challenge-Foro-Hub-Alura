package com.alura.forohub.domain.topico;

import jakarta.validation.constraints.NotBlank;

public record DatosRegistroTopico(
        @NotBlank(message = "El título es obligatorio")
        String titulo,

        @NotBlank(message = "El mensaje no puede estar vacío")
        String mensaje,

        @NotBlank(message = "Debe indicar un autor")
        String autor,

        @NotBlank(message = "El nombre del curso es obligatorio")
        String curso
) {
}