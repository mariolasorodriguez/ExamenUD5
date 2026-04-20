package mandos;

/**
 * Clase que representa un mando de minicadena
 * hereda de la clase Abstracta MandoDistancia que es la base de los mandos
 * e implementa la interfaz Ajustable para subir y bajar volumen
 */
public class MandoMinicadena extends MandoDistancia implements Ajustable {
	
	private final int VOLUMEN_PREDETERMINADO = 0;
	private final int CANTIDAD_VOLUMEN = 10;
	private final int VOLUMEN_MAXIMO = 100;
	
	private int volumen;

	/**
	 * Constructor del mando de minicadena
	 * @param modelo modelo del mando
	 * @param precio precio del mando
	 * @param estado estado del mando (encendido/apagado)
	 */
	public MandoMinicadena(String modelo, double precio) {
		super(modelo, precio);
		this.volumen = VOLUMEN_PREDETERMINADO;
	}
	
	// GETTERS Y SETTERS
	public int getVolumen() {
		return volumen;
	}	

	
	/**
	 * Metodo que sube el volumen de 10 en 10
	 * lanza una excepción si se intenta subir el volumen con el mando apagado
	 */
	@Override
	public void subirVolumen() throws MandoApagadoException {
		if (!this.estado) {
            throw new MandoApagadoException();
        }

        this.volumen += CANTIDAD_VOLUMEN;
        if (this.volumen > VOLUMEN_MAXIMO) {
            this.volumen = VOLUMEN_MAXIMO;
        }
	}

	/**
	 * Metodo que baja el volumen de 10 en 10
	 * lanza una excepción si se intenta bajar el volumen con el mando apagado
	 */
	@Override
	public void bajarVolumen() throws MandoApagadoException {
		if (!this.estado) {
            throw new MandoApagadoException();
        }

        this.volumen -= CANTIDAD_VOLUMEN;
        if (this.volumen < VOLUMEN_PREDETERMINADO) {
            this.volumen = VOLUMEN_PREDETERMINADO;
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
	 * 	Metodo toString que hereda el toString de la superclase y añade los parametros de la subclase
	 */
	@Override
	public String toString() {
		return super.toString() +
				"\n Volumen: " + this.volumen;
	}

	
	/**
	 * Metodo que compara el objeto para ordenarlo
	 */
	@Override
	public int compareTo(MandoDistancia o) {
		return 0;
	}
	
	
	
	
	
	
}
