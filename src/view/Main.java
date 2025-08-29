package view;

import controller.ThreadRand;

public class Main {
	public static void main(String[] args) {
		int[][] mat = new int[3][5];
		for (int[] in : mat) {
			for (int i = 0; i < in.length; i++) {
				in[i] = (int) ((Math.random() * 100));
			}
		}
		{
			StringBuffer text = new StringBuffer();
			text.append("# Tabela:");

			for (int[] in : mat) {
				text.append("\n[");
				for (int on : in) {
					text.append(String.format("%02d", on));
					text.append(",");
				}
				text.deleteCharAt(text.length() - 1);
				text.append("]");
			}
			System.out.print(text.toString());
		}
		int i = 0;
		for (int[] in : mat) {
			ThreadRand t = new ThreadRand(i, in);
			t.start();
			i++;
		}
	}
}
