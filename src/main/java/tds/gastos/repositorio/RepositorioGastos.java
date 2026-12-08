package tds.gastos.repositorio;

import java.util.List;

import tds.gastos.negocio.modelo.Gasto;
import tds.gastos.repositorio.excepciones.ElementoExistenteException;
import tds.gastos.repositorio.excepciones.ErrorPersistenciaException;

public interface RepositorioGastos {

	/**
	 * Devuelve una lista con todos los gastos registrados
	 */
	List<Gasto> getGastos();

	/**
	 * Añade un gasto al repositorio
	 * 
	 * @throws ElementoExistenteException si el gasto ya está en el repositorio
	 */
	void addGasto(Gasto gasto) throws ElementoExistenteException, ErrorPersistenciaException;

	/**
	 * Elimina un gasto del repositorio. Si no estaba, no hace nada
	 */
	void removeGasto(Gasto gasto) throws ErrorPersistenciaException;

	/**
	 * Guarda los cambios de un gasto que ya está en el repositorio
	 */
	Gasto updateGasto(Gasto gasto) throws ErrorPersistenciaException;
}
