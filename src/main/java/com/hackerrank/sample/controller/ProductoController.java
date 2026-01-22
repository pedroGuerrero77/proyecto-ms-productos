package com.hackerrank.sample.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hackerrank.sample.model.Producto;
import com.hackerrank.sample.service.ProductoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api")
@Tag(name = "Productos", description = "Operaciones sobre productos")
public class ProductoController {

	final private ProductoService service;

	public ProductoController(ProductoService service) {
		this.service = service;
	}

	@Operation(summary = "Listar productos", description = "Devuelve todos los productos disponibles")
	@GetMapping("/productos")
	public List<Producto> list() {
		return this.service.findAll();
	}

	@Operation(summary = "Obtener producto por ID", description = "Devuelve un producto específico")
	@GetMapping("/productos/{id}")
	public ResponseEntity<Producto> details(@PathVariable Long id) {
		Optional<Producto> productoOptional = this.service.findById(id);

		if (productoOptional.isPresent()) {
			return ResponseEntity.ok(productoOptional.orElseThrow());
		}
		return ResponseEntity.notFound().build();
	}

}
