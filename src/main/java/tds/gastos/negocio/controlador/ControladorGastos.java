package tds.gastos.negocio.controlador;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import tds.gastos.negocio.modelo.Gasto;
import tds.gastos.negocio.modelo.GastoIndividual;
import tds.gastos.negocio.modelo.Categoria;
import tds.gastos.repositorio.RepositorioCategorias;
import tds.gastos.repositorio.RepositorioGastos;
import tds.gastos.repositorio.excepciones.ElementoExistenteException;
import tds.gastos.repositorio.excepciones.ErrorPersistenciaException;
//import java.time.YearMonth;

public class ControladorGastos {
	
	private final RepositorioGastos repositorioGastos;
	private final RepositorioCategorias repositorioCategorias;
	
	public ControladorGastos(RepositorioGastos repGastos, RepositorioCategorias repCategorias) {
		this.repositorioGastos = repGastos;
		this.repositorioCategorias = repCategorias;
	}
	
	// GASTOS
	public boolean registrarGasto(double cantidad, LocalDate fecha, String descripcion, Categoria categoria) {
		Gasto gasto = new GastoIndividual(cantidad, fecha, descripcion, categoria);
		try {
			repositorioGastos.addGasto(gasto);
			return true;
		} catch (ElementoExistenteException | ErrorPersistenciaException e) {
			return false;
		}
		// ALERTA
	}

	public boolean eliminarGasto(Gasto gasto) {
		if (!repositorioGastos.getGastos().contains(gasto))
			return false;
		try {
			repositorioGastos.removeGasto(gasto);
			return true;
		} catch (ErrorPersistenciaException e) {
			return false;
		}
	}

	public boolean editarGasto(Gasto gasto, double cantidad, LocalDate fecha, String descripcion, Categoria categoria) {
		if (!repositorioGastos.getGastos().contains(gasto))
			return false;
		gasto.editarGasto(cantidad, fecha, descripcion, categoria);
		try {
			repositorioGastos.updateGasto(gasto);
			return true;
		} catch (ErrorPersistenciaException e) {
			return false;
		}
		//ALERTA
	}
	
	public List<Gasto> getGastos() {
		return List.copyOf(repositorioGastos.getGastos());
	}
	
	// CATEGORIAS
	public boolean registrarCategoria(String nombre) {
		Categoria categoria = new Categoria(nombre);
		try {
			repositorioCategorias.addCategoria(categoria);
			return true;
		} catch (ElementoExistenteException | ErrorPersistenciaException e) {
			return false;
		}
	}
	public Set<Categoria> getCategorias() {
		return Set.copyOf(repositorioCategorias.getCategorias());
	}
	// FILTROS
	public boolean filtrarGastos() {
		return false;
	}
	
}
