package mandos;

/**
 * Excepción personalizada que se lanza cuando se intenta realizar una
 * operación con un mando sin estar encendido.
 */
public class MandoApagadoException extends Exception {
	
	/**
     * Constructor por defecto que establece el mensaje de error estándar
     * requerido por las especificaciones del catálogo.
     */
	public MandoApagadoException() {
        super("Error: El mando está apagado.");
    }

}
