package tds.gastos;

import tds.gastos.negocio.controlador.ControladorGastos;

/**
 * Guarda los controladores de la aplicación.
 * 
 * App elige una subclase concreta (por ejemplo, {@link ConfiguracionMemoriaImpl})
 * y la registra con setInstancia. El resto de clases la obtienen con getInstancia().
 */
public abstract class Configuracion {

	private static Configuracion instancia;
	
	/**
	 * Solo debe ser invocado desde App
	 */
	static void setInstancia(Configuracion impl) {
		Configuracion.instancia = impl;
	}
	
	public static Configuracion getInstancia() {
		return Configuracion.instancia;
	}
	
	public abstract ControladorGastos getControladorGastos();
	
}
