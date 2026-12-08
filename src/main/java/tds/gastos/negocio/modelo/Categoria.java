package tds.gastos.negocio.modelo;

import java.util.Objects;

public class Categoria {
	private String nombre;
	
	
	public Categoria (String nombre) {
		if(nombre.isBlank()) throw new IllegalArgumentException("La categoria no puede ser vacía.");
		this.nombre = nombre;
	}

	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public int hashCode() {
		return Objects.hash(nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Categoria other = (Categoria) obj;
		return Objects.equals(nombre, other.nombre);
	}
}
