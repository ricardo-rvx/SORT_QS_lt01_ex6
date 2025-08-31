package controller;

import quick.sorts.libQSort;
import sortRic.Sorts;

public class OpController {
	public OpController() {
		super();
	}
	Sorts s = new Sorts();
	libQSort qs = new libQSort();
	public double bubbleTempo(int[] vetor) {
		double tempoInicio = System.nanoTime();
		s.bubble(vetor);
		double tempoFim = System.nanoTime();
		double tempoTotal = (tempoFim - tempoInicio) / Math.pow(10, 9);
		return tempoTotal;
	}
	
	public double mergeTempo(int[] vetor) {
		double tempoInicio = System.nanoTime();
		s.merge(vetor, 0, vetor.length - 1);
		double tempoFim = System.nanoTime();
		double tempoTotal = (tempoFim - tempoInicio) / Math.pow(10, 9);
		return tempoTotal;
	}
	
	public double quickTempo(int[] vetor) {
		double tempoInicio = System.nanoTime();
		qs.quick(vetor, 0, vetor.length - 1);
		double tempoFim = System.nanoTime();
		double tempoTotal = (tempoFim - tempoInicio) / Math.pow(10, 9);
		return tempoTotal;
	}
}
