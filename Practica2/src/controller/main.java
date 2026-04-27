package controller;

import model.canchas;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		operaciones pi=new operaciones();
		boolean estado=true;
		char op;
		while(estado) {
			new view.mensajes().escribir(0);
			op = pi.in.nextLine().charAt(0);
			switch(op) {
			case 'A':
			case 'a':
				pi.RegistrarCancha();
				break;
			case 'B':
			case 'b':
				pi.ReservarCancha(pi.propiedad.toArray(new canchas[0]));
				break;
			case 'C':
			case 'c':
				pi.LiberarCancha(pi.propiedad.toArray(new canchas[0]));
				break;
			case 'D':
			case 'd':
				pi.listarCanchas(pi.propiedad.toArray(new canchas[0]));
				break;
			case 'X':
			case 'x':
				new view.mensajes().escribir(1);
				estado=false;
				break;
			default:
				new view.mensajes().escribir(2);
				break;
			}
		}

	}

}
