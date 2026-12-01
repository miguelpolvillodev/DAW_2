package com.ejemplo.streams;

import java.util.ArrayList;
import java.util.List;

import com.ejemplo.streams.model.Author;
import com.ejemplo.streams.model.Book;
import com.ejemplo.streams.model.Gender;


public class Test {
	public static void main(String[] args) {
		Author miguelCervantes = new Author("Miguel", "de Cervantes", 56, Gender.MALE);
		Author gabrielGarciaMarquez = new Author("Gabriel", "García Márquez", 87, Gender.MALE);
		Author jorgeLuisBorges = new Author("Jorge", "Luis Borges", 86, Gender.MALE);
		Author marioVargasLlosa = new Author("Mario", "Vargas Llosa", 88, Gender.MALE);
		Author isabelAllende = new Author("Isabel", "Allende", 72, Gender.FEMALE);
		Author juliaNavarro = new Author("Julia", "Navarro", 60, Gender.FEMALE);
		Author carmenPosadas = new Author("Carmen", "Posadas", 67, Gender.FEMALE);
		Author lauraEsquivel = new Author("Laura", "Esquivel", 70, Gender.FEMALE);

		// Crear un ArrayList de libros
		List<Book> library = new ArrayList<>();

		// Agregar 20 libros al ArrayList con los autores
		library.add(new Book("Don Quijote de la Mancha", miguelCervantes));
		library.add(new Book("Cien años de soledad", gabrielGarciaMarquez));
		library.add(new Book("Ficciones", jorgeLuisBorges));
		library.add(new Book("La fiesta ajena", marioVargasLlosa));
		library.add(new Book("La casa de los espíritus", isabelAllende));

		library.add(new Book("El amante japonés", isabelAllende));
		library.add(new Book("La chica del tren", juliaNavarro));
		library.add(new Book("Las uvas de la ira", marioVargasLlosa));
		library.add(new Book("El código Da Vinci", gabrielGarciaMarquez));
		library.add(new Book("La sombra de los otros", juliaNavarro));

		library.add(new Book("El secreto", carmenPosadas));
		library.add(new Book("La lluvia en los zapatos", carmenPosadas));
		library.add(new Book("Esquivel", lauraEsquivel));
		library.add(new Book("El jardín de los finzi-Contini", jorgeLuisBorges));
		library.add(new Book("El alquimista", marioVargasLlosa));

		library.add(new Book("Como agua para chocolate", lauraEsquivel));
		library.add(new Book("Los pilares de la tierra", gabrielGarciaMarquez));
		library.add(new Book("Poesía completa", jorgeLuisBorges));
		library.add(new Book("El otoño del patriarca", gabrielGarciaMarquez));

		// imprimir la lista de autores
		System.out.println("imprimir la lista de autores");
		library.stream()
		.map(b -> b.getAuthor())
		.forEach(System.out::println);

		// imprimir la lista de autores únicos
		System.out.println("imprimir la lista de autores únicos");
		library.stream()
		.map(b -> b.getAuthor())
		.distinct()
		.forEach(System.out::println);

		// contar autores únicos
		System.out.println("contar autores únicos");
		System.out.println(library.stream()
				.map(b -> b.getAuthor())
				.distinct().count());

		// Contar autores únicos menores de 60 años
		System.out.println(library.stream()
				.map(Book::getAuthor)
				.filter(a -> a.getAge() < 60)
				.distinct().count());
		// Contar autoras únicas
		System.out.println("contar autoras únicas");
		System.out.println(library.stream()
				.map(b -> b.getAuthor())
				.filter(a -> a.getGender() == Gender.FEMALE)
				.distinct()
				.count());
		// Mostrar el nombre y la edad de autores cuyo nombre
		// tenga menos de 6 caracteres
		System.out.println("nombre y edad de autores < 6 caract");
		library.stream()
		.map(b -> b.getAuthor())
		.filter(a -> a.getName().length() < 6)
		.distinct()
		.forEach(System.out::println);

		// Mostrar el nombre y el apellido de autoras cuyo nombre
		// y apellidos conjuntamente tengan menos de 25 caracteres
		System.out.println("mostrar nombre y apellido autoras < 25 carac");
		library.stream()
		.map(b -> b.getAuthor())
		.filter(a -> a.getGender() == Gender.FEMALE)
		.filter(a -> (a.getName().length() + a.getSurname().length()) < 25)
		.distinct() 
		.forEach(System.out::println);

	}
}