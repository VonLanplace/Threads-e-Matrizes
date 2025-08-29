package controller;

public class ThreadRand extends Thread {
	int num;
	int[] vec;

	public ThreadRand(int num, int[] vec) {
		this.vec = vec;
		this.num = num;
	}

	@Override
	public void run() {
		go();
	}

	private void go() {
		int sum = 0;
		for (int val : vec) {
			sum += val;
		}
		System.out.print("\nThread " + num + " => Soma = " + sum);
	}
}
