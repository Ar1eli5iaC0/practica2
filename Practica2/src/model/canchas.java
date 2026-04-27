package model;

import libreria_generica.generic;

public class canchas {
	generic<String,String> gen; 
	generic<Double,?> gen2;
	public canchas(String codigo, String cancha, String ubicacion, double costo, String estado) {
		this.gen=new generic(codigo, cancha,ubicacion,estado);
		this.gen2=new generic(costo);
	}
	public String getEstado() {
		return gen.getAttribute4();
	}
	public void setEstado(String estado) {
		this.gen.setAttribute4(estado);
	}
	public String getCodigo() {
		return gen.getAttribute1();
	}
	public String getCancha() {
		return gen.getAttribute2();
	}
	public String getUbicacion() {
		return gen.getAttribute3();
	}
	public double getCosto() {
		return gen2.getAttribute1();
	}
	public void informacion() {
		System.out.println("Cancha: "+getCancha()+
				" Ubicacion: "+getUbicacion()+
				" Costo por hora: "+getCosto()+
				" Codigo: "+getCodigo()+
				" Estado" + getEstado());
	}
	

}
