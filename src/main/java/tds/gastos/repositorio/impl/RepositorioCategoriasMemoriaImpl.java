package tds.gastos.repositorio.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import tds.gastos.negocio.modelo.Categoria;
import tds.gastos.repositorio.RepositorioCategorias;
import tds.gastos.repositorio.excepciones.ElementoExistenteException;
import tds.gastos.repositorio.excepciones.ElementoNoEncontradoException;
import tds.gastos.repositorio.excepciones.ErrorPersistenciaException;

public class RepositorioCategoriasMemoriaImpl implements RepositorioCategorias {

	private List<Categoria> categorias = new ArrayList<>();

	@Override
	public List<Categoria> getCategorias() {
		return categorias;
	}

	@Override
	public Categoria findByNombre(String nombre) throws ElementoNoEncontradoException {
		Optional<Categoria> categoria = categorias.stream()
					.filter(cat -> cat.getNombre().equals(nombre))
					.findFirst();

		if (categoria.isEmpty())
			throw new ElementoNoEncontradoException("La categoría " + nombre + " no existe");
		return categoria.get();
	}

	@Override
	public void addCategoria(Categoria categoria) throws ElementoExistenteException, ErrorPersistenciaException {
		if (categorias.contains(categoria))
			throw new ElementoExistenteException("La categoría " + categoria.getNombre() + " ya existe");
		categorias.add(categoria);
	}

	@Override
	public void removeCategoria(Categoria categoria) throws ErrorPersistenciaException {
		categorias.remove(categoria);
	}
}
