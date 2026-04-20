package mandos;

/**
 * Interfaz que regula el comportamiento de los mandos que pueden subir y bajar velocidad
 */
public interface Acelerable {
	
	/**
	 * Metodo que acelera la velocidad en un nivel que se fijara cuando lo implemente una clase
	 * @throws MandoApagadoException si se intenta subir con el mando apagado
	 */
	public void subirVelocidad() throws MandoApagadoException;

	/**
	 * Metodo que decelera la velocidad en un nivel que se fijara cuando lo implemente una clase
	 * @throws MandoApagadoException si se intenta decelerar con el mando apagado
	 */
	public void bajarVelocidad() throws MandoApagadoException;
}
