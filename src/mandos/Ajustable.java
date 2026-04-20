package mandos;

/**
 * Interfaz que define el comportamiento de los mandos que suben y bajan volumen
 */
public interface Ajustable {
	
	/**
	 * Metodo que sube el volumen en un nivel que se fijara cuando se implemente por una clase
	 * @throws MandoApagadoException si se intenta subir con el mando apagado
	 */
	public void subirVolumen() throws MandoApagadoException;
	
	/**
	 * Metodo que baja el volumen en un nivel que se fijara cuando se implemente por una clase
	 * @throws MandoApagadoException si se intenta bajar con el mando apagado
	 */
	public void bajarVolumen() throws MandoApagadoException;
}
