package view;

import java.util.concurrent.Semaphore;

import controller.controller;

public class principal {

	public static void main(String[] args) {
		Semaphore semaphore = new Semaphore(1);
		for (int i = 0; i < 4; i++) {
			Thread pessoa = new controller(semaphore);
			pessoa.start();

		}

	}

}
