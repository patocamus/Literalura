package com.aluracursos.literalura.catalogo.repository;

import com.aluracursos.literalura.catalogo.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AutorRepository extends JpaRepository<Autor, Long> {

    Autor findByNombre(String nombre);

    // Autores vivos en un año determinado
    List<Autor> findByAnioNacimientoLessThanEqualAndAnioFallecimientoGreaterThanEqual(
            Integer finNacimiento, Integer inicioFallecimiento
    );
}
