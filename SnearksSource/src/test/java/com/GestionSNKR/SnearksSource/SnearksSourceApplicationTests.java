package com.GestionSNKR.SnearksSource;

import com.GestionSNKR.SnearksSource.repository.BlogsRepository;
import com.GestionSNKR.SnearksSource.repository.ProductoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class SnearksSourceApplicationTests {

	@Autowired
	private ProductoRepository productoRepository;

	@Autowired
	private BlogsRepository blogsRepository;

	@Test
	void contextLoads() {
	}

	@Test
	@Transactional
	void precargaCatalogoDePerfumesConCategoriasStockYProximosLanzamientos() {
		var perfumes = productoRepository.findAll();
		var categorias = perfumes.stream()
				.map(producto -> producto.getTipoCategoriaNombre())
				.collect(Collectors.toSet());

		assertEquals(12, perfumes.size());
		assertEquals(Set.of("Árabe", "Diseñador", "Nicho"), categorias);
		perfumes.forEach(perfume -> {
			assertTrue(perfume.getDescripcion() != null && !perfume.getDescripcion().isBlank(),
					perfume.getNombreModelo() + " debe tener descripción");
			assertTrue(perfume.getLinkImagen() != null && !perfume.getLinkImagen().isBlank(),
					perfume.getNombreModelo() + " debe tener imagen de perfume: " + perfume.getLinkImagen());
			assertTrue(!perfume.getTallasDisponibles().isEmpty()
							&& perfume.getTallasDisponibles().values().stream().allMatch(stock -> stock > 0),
					perfume.getNombreModelo() + " debe tener stock por presentación");
		});

		var proximosPerfumes = blogsRepository.findAll();
		assertEquals(6, proximosPerfumes.size());
		assertFalse(proximosPerfumes.isEmpty());
		assertTrue(proximosPerfumes.stream().allMatch(post ->
				post.getNombre_post().startsWith("Próximamente:")
						&& post.getContenido_post() != null
						&& !post.getContenido_post().isBlank()));
	}
}
