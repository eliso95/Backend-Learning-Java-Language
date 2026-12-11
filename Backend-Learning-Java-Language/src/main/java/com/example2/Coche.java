package com.example2;

import com.example.Persona;

public class Coche {

	/*Propietario del coche va a ser una persona */
	
	
	private Persona propietario;
	private String marca;

	
	// we used secons clic, then - sourser, after - getter and setter
	public Persona getPropietario() {
		return propietario;
	}

	public void setPropietario(Persona propietario) {
		/*this es una palabra reservada que hace referencia al ovjeto 
		 * aqtual. this, pues este objeto
		 */
		this.propietario = propietario;
	}
	
	
	// again getter and setter
	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	@Override
	public String toString() {
		return "Coche [propietario=" + propietario + ", marca=" + marca + ", getPropietario()=" + getPropietario()
				+ ", getMarca()=" + getMarca() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ ", toString()=" + super.toString() + "]";
	}
	
	
	
	//in this case we are making rigvt clic, then - sourse, after toString
	
	
	
}
