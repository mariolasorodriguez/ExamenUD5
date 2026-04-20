package mandosPrincipal;

import mandos.*;

import java.util.Arrays;

public class catalogoMandos {
	public static void main(String[] args) {
		
		MandoDistancia[] catalogo = new MandoDistancia[5];
		
		catalogo[0] = new MandoTv("LG View", 15.99, "Antena 3");
		catalogo[1] = new MandoMinicadena("Sony", 10.99);
		catalogo[2] = new MandoAspiradora("Karcher", 34.99);
		catalogo[3] = new MandoAireAc("Daikin", 45.99, 26.5);
		catalogo[4] = new MandoTv("Samsung SmartTV", 12.99, "La 1");
		
		System.out.println("=== Catalogo ordenado por modelo: ===");
		 Arrays.sort(catalogo);
	        for (MandoDistancia mando : catalogo) {
	            System.out.println(mando.toString());
	        }
	        
	    
	    System.out.println("\n === Pruebas de dispositivos: === ");
	    for (MandoDistancia mando : catalogo) {
	    	
	    	mando.encenderMando();
	    	
	    	try {
	    		 if (mando instanceof MandoTv) {
	                 MandoTv tv = (MandoTv) mando;
	                 tv.setCanal("Telecinco");            
	                 tv.subirVolumen();          
	                 tv.bajarVolumen();
	                 System.out.println("TV Canal: " + tv.getCanal() + " | Volumen: " + tv.getVolumen());

	             } else if (mando instanceof MandoMinicadena) {
	                 MandoMinicadena mc = (MandoMinicadena) mando;
	                 mc.subirVolumen();           
	                 mc.bajarVolumen();          
	                 System.out.println("MiniCadena Volumen: " + mc.getVolumen());

	             } else if (mando instanceof MandoAspiradora) {
	                 MandoAspiradora asp = (MandoAspiradora) mando;
	                 asp.subirVelocidad();          
	                 asp.bajarVelocidad();          
	                 System.out.println("Aspiradora Velocidad: " + asp.getVelocidadAspiracion());

	             } else if (mando instanceof MandoAireAc) {
	                 MandoAireAc aire = (MandoAireAc) mando;
	                 aire.cambiarModoFuncionamiento();       
	                 aire.setTemperatura(24.0);
	                 aire.subirVelocidad();         
	                 aire.bajarVelocidad();        
	                 System.out.println("Aire Modo: " + aire.getModoAire()
	                         + " | Temp: " + aire.getTemperatura() + "°C"
	                         + " | Velocidad: " + aire.getVelocidadVentilador());
	             }

	             System.out.println(mando.toString());
	    	} catch (MandoApagadoException e) {
                System.out.println(e.getMessage());
	    	}
                
                System.out.println(mando.toString());

	    }

	}
}
