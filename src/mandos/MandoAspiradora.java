package mandos;

/**
 * Clase que representa un mando de aspiradora
 */
public class MandoAspiradora extends MandoDistancia implements Acelerable {
	
	private final int VELOCIDAD_PREDETERMINADA = 0;
	private final int CANTIDAD_ACELERACION = 1;
	private final int VELOCIDAD_MAXIMA = 3;
	
	private int velocidadAspiracion;

	/**
	 * Constructor para un mando de aspiradora
	 * @param modelo modelo de mando
	 * @param precio precio de mando
	 * @param estado (encendido/apagado)
	 */
	public MandoAspiradora(String modelo, double precio) {
		super(modelo, precio);
		this.velocidadAspiracion = VELOCIDAD_PREDETERMINADA;
	}


	// GETTERS AND SETTERS
	public int getVelocidadAspiracion() {
		return velocidadAspiracion;
	}

	
	/**
	 * Metodo que sube la velocidad de la aspiradora de 1 en 1, max 3
	 */
	@Override
	public void subirVelocidad() throws MandoApagadoException {
		if (!this.estado) {
            throw new MandoApagadoException();
        }

        this.velocidadAspiracion += CANTIDAD_ACELERACION;
        if (this.velocidadAspiracion > VELOCIDAD_MAXIMA) {
            this.velocidadAspiracion = VELOCIDAD_MAXIMA;
        }
	}

	/**
	 * Metodo que baja la velocidad de 1 en 1, vel minima 0
	 */
	@Override
	public void bajarVelocidad() throws MandoApagadoException {
		if (!this.estado) {
            throw new MandoApagadoException();
        }

        this.velocidadAspiracion -= CANTIDAD_ACELERACION;
        if (this.velocidadAspiracion < VELOCIDAD_PREDETERMINADA) {
            this.velocidadAspiracion = VELOCIDAD_PREDETERMINADA;
        }
	}

	/**
	 * Metodo que enciende el mando
	 */
	@Override
	public void encenderMando() {
		this.estado = true;
	}

	/**
	 * Metodo que apaga el mando
	 */
	@Override
	public void apagarMando() {
		this.estado = false;
	}
	
	
	/**
	 *  Metodo toString que hereda el toString de la superclase y añade los parametros de la subclase
	 */
	@Override
	public String toString() {
		return super.toString() +
				"\n Velocidad de Aspiración: " + this.velocidadAspiracion;
	}


	/**
	 * Metodo que compara el objeto para ordenarlo
	 */
	@Override
	public int compareTo(MandoDistancia o) {
		return 0;
	}
	
	
	
	
	
	
	

}
