package view;

import java.util.Arrays;
import java.util.Random;

import quick.sorts.libQSort;
import sortRic.Sorts;
import controller.OpController;
public class Main {

	public static void main(String[] args) {
		OpController op = new OpController();
		Sorts sort = new Sorts();
		libQSort qs = new libQSort();
		int[] vetor = new int[1500];
		for (int i = 0; i < 1500; i++) {
			vetor[i] = vetor.length-i;
		}
		System.out.println("Bubble -> "+op.bubbleTempo(vetor)+" s.");
		System.out.println("Merge -> "+op.mergeTempo(vetor)+" s.");
		System.out.println("Quick -> "+op.quickTempo(vetor)+" s.");
	}

}
