package controller;

import java.util.concurrent.Semaphore;

public class controller extends Thread {

	private Semaphore semaphore;

	public controller(Semaphore _semaphore) {
		this.semaphore = _semaphore;
	}

	public void run() {
		corredor();
		porta();

	}

	private void corredor() {
		int velocidade = (int) ((Math.random() * 3) + 4);
		int percurso = 200;
		int percorrido = 0;

		try {
			while (percorrido < percurso) {
				sleep(1000);
				percorrido += velocidade;
				System.out.println("pessoa-"+ threadId()+ " percorreu "+ percorrido +"m");
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	private void porta() {
		int velocidadeTravesia = (int) ((Math.random() * 1001) + 1000);
		try {
			semaphore.acquire();
			sleep(velocidadeTravesia);
			System.out.println("\n pessoa-"+ threadId()+ " atravesou a porta \n");
		} catch (Exception e) {
			// TODO: handle exception
		}finally {
			semaphore.release();
		}
	}
}
