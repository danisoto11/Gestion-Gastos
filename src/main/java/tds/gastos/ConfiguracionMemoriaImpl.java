package tds.gastos;

import tds.gastos.negocio.controlador.ControladorGastos;
import tds.gastos.repositorio.impl.RepositorioCategoriasMemoriaImpl;
import tds.gastos.repositorio.impl.RepositorioGastosMemoriaImpl;

public class ConfiguracionMemoriaImpl extends Configuracion {

	private ControladorGastos controladorGastos;

	public ConfiguracionMemoriaImpl() {
		this.controladorGastos = new ControladorGastos(new RepositorioGastosMemoriaImpl(), new RepositorioCategoriasMemoriaImpl());
	}
	
	@Override
	public ControladorGastos getControladorGastos() {
		return controladorGastos;
	}

}
