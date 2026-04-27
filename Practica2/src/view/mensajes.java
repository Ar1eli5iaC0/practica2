package view;

public class mensajes {
	public mensajes() {
		
	}
	public void escribir(int num) {
		switch(num) {
		case 0:
			System.out.print("SPORTCENTER SOLUTION\r\n"
					+ "REGISTRAR CANCHA-----[A]\r\n"
					+ "RESERVAR CANCHA------[B]\r\n"
					+ "LIBERAR CANCHA-------[C]\r\n"
					+ "LISTAR CANCHAS-------[D]\r\n"
					+ "SALIR----------------[X]\r\n"
					+ "Elija una opción: ");
			break;
		case 1:
			System.out.println("Gracias por usar este programa");
			break;
		case 2:
			System.out.println("error esa opcion no esta disponible");
			break;
		case 3:
			System.out.print("Ingrese el codigo de la cancha: ");
			break;
		case 4:
			System.out.print("Ingrese el nombre de la cancha: ");
			break;
		case 5:
			System.out.print("Ingrese la ubicacion de la cancha: ");
			break;
		case 6:
			System.out.print("Ingrese el costo por hora de la cancha: ");
			break;
		case 7:
			System.out.print("Se a alcansado el limite de 50 canchas ya no se pueden registrar mas");
			break;
		case 8:
			System.out.print("Canchas disponibles: ");
			break;
		case 9:
			System.out.print("Cantidad de canchas ocupadas: ");
			break;
		case 10:
			System.out.print("Ingrese el nombre de la cancha a reservar: ");
			break;
		case 11:
			System.out.print("Ingrese el nombre de la cancha a liberar: ");
			break;
		case 12:
			System.out.println("Cancha reservada");
			break;
		case 13: 
			System.out.println("Cancha liberada");
			break;
		case 14:
			System.out.println("Cancha no encontrada");
			break;
		case 15:
			System.out.println("La cancha ya esta reservada");
			break;
		default:
			System.out.println("Si aparece este mensaje es porque cometi un error al implementar este metodo");
			break;
		}
	}

}
