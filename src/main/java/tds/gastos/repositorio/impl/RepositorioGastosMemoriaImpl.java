package tds.gastos.repositorio.impl;

import java.util.ArrayList;
import java.util.List;

import tds.gastos.negocio.modelo.Gasto;
import tds.gastos.repositorio.RepositorioGastos;
import tds.gastos.repositorio.excepciones.ElementoExistenteException;
import tds.gastos.repositorio.excepciones.ErrorPersistenciaException;

public class RepositorioGastosMemoriaImpl implements RepositorioGastos {

	private List<Gasto> gastos = new ArrayList<>();

	@Override
	public List<Gasto> getGastos() {
		return gastos;
	}

	@Override
	public void addGasto(Gasto gasto) throws ElementoExistenteException, ErrorPersistenciaException {
		if (gastos.contains(gasto))
			throw new ElementoExistenteException("El gasto ya está registrado");
		gastos.add(gasto);
	}

	@Override
	public void removeGasto(Gasto gasto) throws ErrorPersistenciaException {
		gastos.remove(gasto);
	}

	// En memoria el gasto ya está modificado, no hay nada que guardar
	@Override
	public Gasto updateGasto(Gasto gasto) throws ErrorPersistenciaException {
		return gasto;
	}
}
