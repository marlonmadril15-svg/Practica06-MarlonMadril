package model;

public class Curso {
	private double[][] est = new double[30][12];

	public double[][] getEst() {
		return est;
	}

	public int estado(double promedio) {
		if (promedio >= 70) {
			return 1;
		} else if (promedio >= 65) {
			return 2;
		} else {
			return 3;
		}
	}

	public String nombreEstado(int estado) {
		if (estado == 1) {
			return "APROBADO";
		} else if (estado == 2) {
			return "SUSPENSO";
		} else {
			return "REPROBADO";
		}
	}
}
