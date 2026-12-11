import com.example2.Coche;
import com.example2.Modelo;

void main() {
/**
 * creation o instancion de primer objeto de tipo persona
 * 
 * como se crea o instancia un objeto?
 * 
 * utilisado un operador llamado new prefijo de un constructor
 * (metodo que tiene el mismo de la clase)	
 */
	
	/* La sentencia siguiente crea un objeto al cual no es posible acceder
	 * porque no se le ha asignado a ninguna variable la direccion, la referencia, 
	 * de la zona de memoria donde ha sido creado el objeto, por una parte, y 
	 * por otra, el objeto creado tendria una vida muy efimera porque el mecanismo
	 * de recoleccion de basura (garbage collector) de la JVM entraria y eliminaria
	 * el objeto del HEAP al no estar siendo referenciado por nadie. */
	new Persona();

	Persona persona1 = new Persona();

	persona1.nombre = "Belen";
	persona1.primerApellido = "Penas";
	
	IO.print("Nombre del objeto personal: " + persona1.nombre);
	
	Persona persona2 = new Persona("Vivian", 1.65);
	Persona persona3 = new Persona("Vivian", 1.65);
	if (persona2 == persona3)
		IO.println("Las referencias apunta a la misma zona de memoria");
	else 
		IO.println("La referencias apuntan a zona direntes en la memoria");
		
	/**
	 * quiero imprimir en la consola las propiedadesdel objeto que se le ha asignado a la variable de referencia persona3
	 */
	
	IO.println("imprimiendo persona3");
	IO.println(persona3.toString());
	
	// comparar persona 2 y persona3, es decir, el contenido para ver si son iguales
	
	if (persona2.equals(persona3))
		IO.println("El mismo contento");
	else {
		IO.println("No tiene el mismo");
	}
	/*
	 * los modificatores de acseso
	 * 1. public
	 * 2. private
	 * 3. protected
	 * 4. package private

	 */
	Coche coche1 = new Coche();
	
	//asignarle un nombre propitario del coche
	/* el modificador de acceso privado (private) implica que el elemento (variable miembro o metodo de la clase)
	 * solamente puede ser accidido dentro de la propia clase, fuera de la clase NI tan siquiera por un instancia de la 
	 * misma clase
	 */
	
	/*IMPORTANTE !!!
	 * 
	 * una clase bien disenada es aquella que todas sus propiedades con modificador de acceso private y que solamente se relaciona con el
	 * mundo exterior a traves de metodos publico, denominados getter and setter, que accede a dichas propiedades privadas
	 */
	
	coche1.setMarca("BMW");
	
	/*para establecer el propietario del coche
	 * 
	 * VARIANTE #1. Instanciando un obketo Persona, previamente
	 * y pasado como parametro al metodo publico setPropietario
	 */
	Persona propietarioCoche1 = new Persona();
	
	// Intentamos agregar un nombre al propietario del coche1
	propietarioCoche1.nombre = "Eliso";
	
	coche1.setPropietario(propietarioCoche1);
	
	// definir el modelo de coche1
	coche1.setModelo(Modelo.MERCEDES);
	
	IO.println("Datos del coche 1");
	IO.print(coche1);
	
	/*
	 * VARIANTE #2. Pasado directamente el objeto persona al metodo
	 * setPropietario, SIN instanciar o crear el objeto previamente
	 */
	Coche coche2 = new Coche();
	coche2.setPropietario(new Persona("Julian", 1.70));
	
/*cuando se va a declarar una variable, si el compilador puede inferir el tipo de dato
 * de dicha variable, es preferible a especificar explicitamente el tipo de dato, y aqui les presentamos
 * la palabra reservada var, que no es JAVA 8 sino de versiones posteriores
 */
	
	var coche3 = new Coche();
}