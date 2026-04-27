package controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.canchas;

public class operaciones {
	public Scanner in=new Scanner(System.in);
	private canchas field;
	public List<canchas> propiedad = new ArrayList();
	public void RegistrarCancha() {
		String c,n,u,e;
		double cos;
		if(propiedad.size()<50) {
			new view.mensajes().escribir(3);
			c = in.nextLine();
			
			new view.mensajes().escribir(4);
			n = in.nextLine();
			
			new view.mensajes().escribir(5);
			u = in.nextLine();
			
			new view.mensajes().escribir(6);
			cos = in.nextDouble();
			in.nextLine();
			
			e= "Disponible";
			propiedad.add(new canchas(c,n,u,Double.valueOf(cos),e));
		}else {
			new view.mensajes().escribir(7);
		}
	}
	public void ReservarCancha(canchas...datos) {
		boolean fg=true;
		for(canchas c: datos) {
			if(c.getEstado().equals("Disponible")) {
				c.informacion();
			}
		}
		new view.mensajes().escribir(10);
		String lp= in.nextLine();
		
		for(canchas c:datos) {
			if(c.getCancha().equalsIgnoreCase(lp)) {
				if(c.getEstado().equals("Ocupado")){
					new view.mensajes().escribir(15);
					fg=false;
					break;
				}else {
					new view.mensajes().escribir(12);
					c.setEstado("Ocupado");
					fg=false;
					break;
				}
			}
		}
		if(fg) {
			new view.mensajes().escribir(14);
		}
		
	}public void LiberarCancha(canchas...datos) {
		boolean uh=true;
		for(canchas c: datos) {
			if(c.getEstado().equals("Ocupado")) {
				c.informacion();
			}
		}
		new view.mensajes().escribir(11);
		String io= in.nextLine();
		
		for(canchas c: datos) {
			if(c.getCancha().equalsIgnoreCase(io)) {
				new view.mensajes().escribir(13);
				uh=false;
				c.setEstado("Disponible");
				break;
			}
		}
		if(uh) {
			new view.mensajes().escribir(14);
		}
		
		
	}public void listarCanchas(canchas...datos) {
		int j=1,k=0,f=0;
		for(canchas c: datos) {
			if(c.getEstado().equals("Disponible")) {
				++k;
			}else if(c.getEstado().equals("Ocupado")){
				++f;
			}
			System.out.print("#"+j);
			c.informacion();
			++j;
		}
		new view.mensajes().escribir(8);
		System.out.print(k+"\t");
		new view.mensajes().escribir(9);
		System.out.println(f);
	}
	

}
