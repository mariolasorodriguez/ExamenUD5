package mandos;

/**
 * Clase que representa un mando de aire acondicionado
 */
public class MandoAireAc extends MandoDistancia implements Acelerable {
	
	private final int VELOCIDAD_PREDETERMINADA = 0;
	private final int CANTIDAD_ACELERACION = 1;
	private final int VELOCIDAD_MAXIMA = 5;
	
	private final String MODO_CALOR = "CALOR";
	private final String MODO_FRIO = "FRIO";
	
	private String modoAire;
	private double temperatura;
	private int velocidadVentilador;
	
	/**
	 * Constructor de un mando de aire acondicionado
	 * @param modelo modelo del mando de aire acondicionado
	 * @param precio del mando
	 * @param estado (apagado/encendido)
	 * @param temperatura del aire acondicionado
	 */
	public MandoAireAc(String modelo, double precio, double temperatura) {
		super(modelo, precio);
		this.modoAire = MODO_FRIO;
		this.temperatura = temperatura;
		this.velocidadVentilador = VELOCIDAD_PREDETERMINADA;
	}
	
	// GETTERS Y SETTERS
	public double getTemperatura() {
		return temperatura;
	}

	public void setTemperatura(double temperatura) {
		this.temperatura = temperatura;
	}

	public String getModoAire() {
		return modoAire;
	}

	public int getVelocidadVentilador() {
		return velocidadVentilador;
	}
	

	/**
	 * Metodo que alterna el funcionamiento entre MODO VERANO o MODO INVIERNO (FRIO/CALOR)
	 */
	public void cambiarModoFuncionamiento() {
	  if (this.modoAire.equals(MODO_FRIO)) {
            this.modoAire = MODO_CALOR;
        } else {
            this.modoAire = MODO_FRIO;
        }
	}
	

	/**
	 * Metodo que sube la velocidad del ventilador
	 * lanza excepción si se intenta subir con el mando apagado
	 */
	@Override
	public void subirVelocidad() throws MandoApagadoException {
		if (!this.estado) {
            throw new MandoApagadoException();
        }

        this.velocidadVentilador += CANTIDAD_ACELERACION;
        if (this.velocidadVentilador > VELOCIDAD_MAXIMA) {
            this.velocidadVentilador = VELOCIDAD_MAXIMA;
        }
	}

	
	/**
	 * Metodo que baja la velocidad del ventilador
	 * lanza excepción si se intenta bajar con el mando apagado
	 */
	@Override
	public void bajarVelocidad() throws MandoApagadoException {
		if (!this.estado) {
            throw new MandoApagadoException();
        }

        this.velocidadVentilador -= CANTIDAD_ACELERACION;
        if (this.velocidadVentilador < VELOCIDAD_PREDETERMINADA) {
            this.velocidadVentilador = VELOCIDAD_PREDETERMINADA;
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
				"\n Modo del AC: " + this.modoAire + " | Temperatura: " + this.temperatura + " | Velocidad ventilador: " + this.velocidadVentilador;
	}


	/**
	 * Metodo que compara el objeto para ordenarlo
	 */
	@Override
	public int compareTo(MandoDistancia o) {
		return 0;
	}
	
	
	
	

}
