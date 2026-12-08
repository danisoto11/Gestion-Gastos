package tds.gastos.repositorio;

import java.util.List;

import tds.gastos.negocio.modelo.Categoria;
import tds.gastos.repositorio.excepciones.ElementoExistenteException;
import tds.gastos.repositorio.excepciones.ElementoNoEncontradoException;
import tds.gastos.repositorio.excepciones.ErrorPersistenciaException;

public interface RepositorioCategorias {

	/**
	 * Devuelve una lista con todas las categorías
	 */
	List<Categoria> getCategorias();

	/**
	 * Busca una categoría por su nombre
	 * 
	 * @throws ElementoNoEncontradoException si no existe ninguna con ese nombre
	 */
	Categoria findByNombre(String nombre) throws ElementoNoEncontradoException;

	/**
	 * Añade una categoría al repositorio
	 * 
	 * @throws ElementoExistenteException si ya existe una categoría con ese nombre
	 */
	void addCategoria(Categoria categoria) throws ElementoExistenteException, ErrorPersistenciaException;

	/**
	 * Elimina una categoría del repositorio. Si no estaba, no hace nada
	 */
	void removeCategoria(Categoria categoria) throws ErrorPersistenciaException;
}
