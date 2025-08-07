package com.aluracursos.literalura.catalogo.service;

import com.aluracursos.literalura.catalogo.dto.LibroDto;
import com.aluracursos.literalura.catalogo.dto.ResultadoBusqueda;
import com.aluracursos.literalura.catalogo.dto.AutorDto;
import com.aluracursos.literalura.catalogo.model.Autor;
import com.aluracursos.literalura.catalogo.model.Libro;
import com.aluracursos.literalura.catalogo.repository.AutorRepository;
import com.aluracursos.literalura.catalogo.repository.LibroRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ProcesadorDeLibros {

    private final ConsultaApi consultaApi;
    private final ObjectMapper mapper;
    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;

    public ProcesadorDeLibros(ConsultaApi consultaApi,
                              LibroRepository libroRepository,
                              AutorRepository autorRepository) {
        this.consultaApi = consultaApi;
        this.mapper = new ObjectMapper();
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    public void buscarYMostrarLibro(String titulo) {
        String json = consultaApi.buscarLibroPorTitulo(titulo);

        try {
            ResultadoBusqueda resultado = mapper.readValue(json, ResultadoBusqueda.class);

            Optional<LibroDto> libroOpt = resultado.getResults().stream().findFirst();

            if (libroOpt.isPresent()) {
                LibroDto dto = libroOpt.get();
                Libro libro = convertirYGuardar(dto);
                System.out.println("✅ Libro guardado exitosamente:");
                System.out.println(libro);
            } else {
                System.out.println("❌ No se encontró ningún libro con ese título.");
            }

        } catch (IOException e) {
            System.out.println("❌ Error al procesar la respuesta JSON: " + e.getMessage());
        }
    }

    private Libro convertirYGuardar(LibroDto dto) {
        Libro libro = new Libro();

        libro.setTitulo(dto.getTitle());
        libro.setIdioma(dto.getIdiomas().isEmpty() ? "N/D" : dto.getIdiomas().get(0));
        libro.setNumeroDeDescargas(dto.getNumeroDeDescargas());

        // Convertir autor
        Autor autorEntidad = new Autor();
        if (!dto.getAuthors().isEmpty()) {
            AutorDto autorDto = dto.getAuthors().get(0);
            // Verificar si ya existe por nombre
            Autor autorExistente = autorRepository.findByNombre(autorDto.getNombre());

            if (autorExistente != null) {
                autorEntidad = autorExistente;
            } else {
                autorEntidad.setNombre(autorDto.getNombre());
                autorEntidad.setAnioNacimiento(autorDto.getAnioNacimiento());
                autorEntidad.setAnioFallecimiento(autorDto.getAnioFallecimiento());
                autorEntidad = autorRepository.save(autorEntidad);
            }
        }

        libro.setAutor(autorEntidad);
        return libroRepository.save(libro);
    }
    public void mostrarLibrosGuardados() {
        List<Libro> libros = libroRepository.findAll();
        if (libros.isEmpty()) {
            System.out.println("📭 No hay libros guardados todavía.");
        } else {
            System.out.println("📚 Libros guardados:");
            libros.forEach(System.out::println);
        }
    }

    public void mostrarLibrosPorIdioma(String idioma) {
        List<Libro> libros = libroRepository.findByIdiomaIgnoreCase(idioma);
        if (libros.isEmpty()) {
            System.out.println("🔍 No se encontraron libros en idioma: " + idioma);
        } else {
            System.out.println("🌐 Libros en idioma '" + idioma + "':");
            libros.forEach(System.out::println);
        }
    }

    public void mostrarAutoresGuardados() {
        List<Autor> autores = autorRepository.findAll();
        if (autores.isEmpty()) {
            System.out.println("👤 No hay autores registrados aún.");
        } else {
            System.out.println("👨‍💼 Autores registrados:");
            autores.forEach(System.out::println);
        }
    }

    public void mostrarAutoresVivosEnAnio(int anio) {
        List<Autor> autores = autorRepository
                .findByAnioNacimientoLessThanEqualAndAnioFallecimientoGreaterThanEqual(anio, anio);

        if (autores.isEmpty()) {
            System.out.println("❌ Ningún autor vivo en el año " + anio);
        } else {
            System.out.println("🎂 Autores vivos en " + anio + ":");
            autores.forEach(System.out::println);
        }
    }
    public void mostrarCantidadLibrosPorIdioma(String idioma) {
        long cantidad = libroRepository.countByIdiomaIgnoreCase(idioma);
        System.out.printf("🌐 Hay %d libros en idioma '%s'%n", cantidad, idioma);
    }

}
