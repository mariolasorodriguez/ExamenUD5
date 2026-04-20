package mandos;

/**
 * Clase que representa un mando de television
 * hereda de la clase abstracta MandoDistancia que es la base de los mandos
 * e implementa la interfaz Ajustable para subir y bajar volumen
 */
public class MandoTv extends MandoDistancia implements Ajustable {
	
	private final int VOLUMEN_PREDETERMINADO = 0;
	private final int CANTIDAD_VOLUMEN = 5;
	private final int VOLUMEN_MAXIMO = 100;
	
	private int volumen;
	private String canal;
	
	/**
	 * Constructor del mando de television
	 * @param modelo Modelo del mando
	 * @param precio Precio del mando
	 * @param estado Estado (encendido/apagado)
	 * @param canal canal del tv
	 */
	public MandoTv(String modelo, double precio, String canal) {
		super(modelo, precio);
		this.volumen = VOLUMEN_PREDETERMINADO;
		this.canal = "Sin canal";
	}
	
	// GETTERS Y SETTERS
	public String getCanal() {
		return canal;
	}
	
	public int getVolumen() {
		return volumen;
	}

	public void setCanal(String canal) {
		this.canal = canal;
	}

	public void setVolumen(int volumen) {
		this.volumen = volumen;
	}

	/**
	 * Metodo que sube el volumen de 5 en 5
	 * lanza una excepcion si el mando está apagado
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
	 * Metodo que baja el volumen de 5 en 5
	 * lanza una excepción si el mando está apagado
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
	 * Metodo toString que hereda el toString de la superclase y añade los parametros de la subclase
	 */
	@Override
	public String toString() {
		return super.toString() + 
				"\n Volumen: " + this.volumen + " Canal: " + this.canal;
	}

	/**
	 * Metodo que compara el objeto actual para ordenarlo
	 */
	@Override
	public int compareTo(MandoDistancia o) {
		return 0;
	}

	
	
	
	

	
	
	

}
