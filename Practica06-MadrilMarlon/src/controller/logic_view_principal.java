package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import view.view_principal;

public class logic_view_principal implements ActionListener {
	private view_principal vp;

	public logic_view_principal(view_principal vp_) {
		this.vp = vp_;
		this.vp.btn_generar.addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == vp.btn_generar) {
			vp.txt_resultado.setText("");
			vp.btn_generar.setEnabled(false);
			new Thread(new Runnable() {
				public void run() {
					try {
						for (int i = 1; i <= 5; i++) {
							HiloDocente docente = new HiloDocente("DOCENTE " + i, vp);
							docente.start();
							docente.join();
						}
					} catch (InterruptedException ex) {
						ex.printStackTrace();
					}
					vp.btn_generar.setEnabled(true);
				}
			}).start();
		}
	}
}
