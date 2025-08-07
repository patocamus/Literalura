package com.aluracursos.literalura.catalogo;

import com.aluracursos.literalura.catalogo.service.ProcesadorDeLibros;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class CatalogoApplication implements CommandLineRunner {

	private final Scanner scanner = new Scanner(System.in);
	private final ProcesadorDeLibros procesador;

	public CatalogoApplication(ProcesadorDeLibros procesador) {
		this.procesador = procesador;
	}

	public static void main(String[] args) {
		SpringApplication.run(CatalogoApplication.class, args);
	}

	@Override
	public void run(String... args) {
		boolean continuar = true;

		while (continuar) {
			mostrarMenu();
			String opcion = scanner.nextLine();

			switch (opcion) {
				case "1":
					buscarLibroPorTitulo();
					break;
				case "2":
					mostrarLibrosBuscados();
					break;
				case "3":
					buscarLibrosPorIdioma();
					break;
				case "4":
					mostrarAutoresBuscados();
					break;
				case "5":
					buscarAutoresVivosEnAnio();
					break;
				case "6":
					mostrarEstadisticasPorIdioma();
					break;
				case "0":
					System.out.println("👋 Gracias por usar Literalura. ¡Hasta pronto!");
					continuar = false;
					break;
				default:
					System.out.println("❌ Opción no válida. Intente de nuevo.");
			}
		}
	}

	private void mostrarMenu() {
		System.out.println("\n📚 === Catálogo de Libros ===");
		System.out.println("1 - Buscar libro por título");
		System.out.println("2 - Mostrar libros buscados");
		System.out.println("3 - Mostrar libros por idioma");
		System.out.println("4 - Mostrar autores buscados");
		System.out.println("5 - Buscar autores vivos en un año");
		System.out.println("6 - Mostrar estadísticas de libros por idioma");
		System.out.println("0 - Salir");
		System.out.print("Seleccione una opción: ");
	}

	private void buscarLibroPorTitulo() {
		System.out.print("🔍 Ingrese el título del libro a buscar: ");
		String titulo = scanner.nextLine();
		procesador.buscarYMostrarLibro(titulo);
	}
	private void mostrarLibrosBuscados() {
		procesador.mostrarLibrosGuardados();
	}

	private void buscarLibrosPorIdioma() {
		System.out.print("🌐 Ingrese el idioma a buscar (ej: en, es, fr): ");
		String idioma = scanner.nextLine();
		procesador.mostrarLibrosPorIdioma(idioma);
	}

	private void mostrarAutoresBuscados() {
		procesador.mostrarAutoresGuardados();
	}

	private void buscarAutoresVivosEnAnio() {
		System.out.print("📅 Ingrese el año para consultar autores vivos: ");
		try {
			int anio = Integer.parseInt(scanner.nextLine());
			procesador.mostrarAutoresVivosEnAnio(anio);
		} catch (NumberFormatException e) {
			System.out.println("❌ Año inválido. Ingrese un número entero.");
		}
	}

	private void mostrarEstadisticasPorIdioma() {
		System.out.print("📊 Ingrese el idioma a consultar (ej: en, es, fr): ");
		String idioma = scanner.nextLine();
		procesador.mostrarCantidadLibrosPorIdioma(idioma);
	}

}