package controller;

import model.Curso;
import view.view_principal;

public class HiloDocente extends Thread {
	private String nombre;
	private Curso curso = new Curso();
	private view_principal vp;

	public HiloDocente(String nombre, view_principal vp) {
		this.nombre = nombre;
		this.vp = vp;
	}

	@Override
	public void run() {
		double[][] est = curso.getEst();
		double sumaTotal = 0;
		int aprobados = 0, suspensos = 0, reprobados = 0;

		for (int e = 0; e < est.length; e++) {
			double suma = 0;
			for (int n = 0; n < 10; n++) {
				double nota = Math.random() * 10;
				while (nota <= 2) {
					nota = Math.random() * 10;
				}
				est[e][n] = nota;
				suma += nota;
			}
			est[e][10] = (suma / 10) * 10;
			est[e][11] = curso.estado(est[e][10]);
			sumaTotal += est[e][10];

			if (est[e][11] == 1) {
				aprobados++;
			} else if (est[e][11] == 2) {
				suspensos++;
			} else {
				reprobados++;
			}
		}

		StringBuilder tabla = new StringBuilder();
		tabla.append(nombre + "\n\n");
		tabla.append(String.format("%-14s", "ESTUDIANTE"));
		for (int n = 1; n <= 10; n++) {
			tabla.append(String.format("%-7s", "NOTA" + n));
		}
		tabla.append(String.format("%-10s%s%n", "PROMEDIO", "ESTADO"));

		for (int e = 0; e < est.length; e++) {
			tabla.append(String.format("%-14s", "estudiante" + (e + 1)));
			for (int n = 0; n < 10; n++) {
				tabla.append(String.format("%-7.2f", est[e][n]));
			}
			tabla.append(String.format("%-10.1f%s%n", est[e][10], curso.nombreEstado((int) est[e][11])));
		}

		int total = est.length;
		tabla.append(String.format("%nPromedio total:    %.1f/100%n", sumaTotal / total));
		tabla.append(String.format("%% de Aprobados:    %.0f%%%n", aprobados * 100.0 / total));
		tabla.append(String.format("%% de Suspensos:    %.0f%%%n", suspensos * 100.0 / total));
		tabla.append(String.format("%% de Reprobados:   %.0f%%%n", reprobados * 100.0 / total));
		tabla.append("\n**************************************************************************************************\n\n");

		vp.txt_resultado.append(tabla.toString());
	}
}
