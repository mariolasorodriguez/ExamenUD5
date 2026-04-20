package mandos;

import java.util.Objects;

/**
 * Clase abstracta que representa la base de cualquier mando a distancia
 * implementa la interfaz Comparable para permitir la ordenación
 */
public abstract class MandoDistancia implements Comparable<MandoDistancia> {
	
	protected String modelo;
	protected double precio;
	protected boolean estado;
	
	/**
	 * Constructor para los objetos MandoDistancia
	 * @param modelo modelo del mando
	 * @param precio precio del mando
	 * @param estado encendido/apagado (t/f) inicializado en false
	 */
	public MandoDistancia(String modelo, double precio) {
		this.modelo = modelo;
		this.precio = precio;
		this.estado = false;
	}

	
	// GETTERS Y SETTERS
	public String getModelo() {
		return modelo;
	}

	public double getPrecio() {
		return precio;
	}

	public boolean isEstado() {
		return estado;
	}
	
	
	/**
	 * Metodo que enciende el mando
	 * Abstracto, la implementación del metodo se delega a las clases hijas
	 */
	public abstract void encenderMando();
	
	
	/**
	 * Metodo que apaga el mando
	 * Abstracto, la implementación del metodo se delega a las clases hijas
	 */
	public abstract void apagarMando();

	
	/**
	 * Metodo que determina si dos objetos son iguales dentro del array, en este caso dos son iguales
	 * si el modelo es el mismo
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		MandoDistancia other = (MandoDistancia) obj;
		return Objects.equals(modelo, other.modelo);
	}

	
	/**
	 * Metodo toString para mostrar organizadamente el mando
	 */
	@Override
	public String toString() {
		return "Modelo: " + this.modelo +
				" | Precio: " + this.precio +
				" | Estado: " +  (estado ? "Encendido" : "Apagado");
	}
	
	/**
	 * Compara un objeto con otro para tener un orden en el catalogo por modelo
	 * @param anotherString  El objeto MandoDistancia con el que se va a comparar.
	 * @return Un valor negativo si este dispositivo es otro modelo, cero si tienen el mismo modelo,
	 */
	public int compareTo(String anotherString) {
		return modelo.compareTo(anotherString);
	}
	
	
	
	
	
	

	
	
	
	
	
}
