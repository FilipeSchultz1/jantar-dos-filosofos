package JantarDosFilosofos;

import java.util.Arrays;

public class Jantar {
	
	
	private int[] estatistica;

    public static void main(String[] args) {
    	int qnt = 5;
    	
    	
    	Filosofo[] mesa = new Filosofo[qnt];
    	Garfo[] talheres = new Garfo[qnt];
    	
    	
    	Jantar jantar = new Jantar(qnt);
    	
    	
    	for (int i = 0; i < qnt; i++) {
    		talheres[i] = new Garfo();
    	}
    	
    	
    	for (int i = 0; i < qnt; i++) {
    		mesa[i] = new Filosofo(i + 1, talheres[i], talheres[(i + 1) % qnt], jantar);
    		mesa[i].start();
    	}
    }

    
    public Jantar(int qnt) {
        this.estatistica = new int[qnt];
    }
    
   
    public synchronized void incrementarEstatistica(int index) {
    	this.estatistica[index]++;
    }
    
    
    public void getEstatistica() {
    	
    	 
    	int tamanhoVetor = this.estatistica.length;
    	
    	
    	double soma = 0;
    	
    	
    	int valorMinimo = 0;
    	int valorMaximo = 0;
    	
    	
    	for ( int i = 0; i < tamanhoVetor; i++) {
    		soma += this.estatistica[i];
    		if ( i == 0 ) {
    			valorMinimo = estatistica[i];
    			valorMaximo = estatistica[i];
    		} else {
    			if ( estatistica[i] < valorMinimo ) {
    				valorMinimo = estatistica[i];
    			}
    			if ( estatistica[i] > valorMaximo ) {
    				valorMaximo = estatistica[i];
    			}
    		}
    	}
    	
    	
    	double media = soma/tamanhoVetor;
    	
    	
    	double somaDesviosAoQuadrado = 0;
    	
    	
    	for ( int i = 0; i < tamanhoVetor; i++) {
    		somaDesviosAoQuadrado += Math.pow(this.estatistica[i] - media, 2);
    	}
    	
    	double variancia = somaDesviosAoQuadrado/tamanhoVetor;
    	double desvioPadrao = Math.sqrt(variancia);
    	
    	System.out.println("\n=============={Estatística}==" 
    			+ Arrays.toString(this.estatistica) + "==============\n"
    			+ " Média: " + String.format("%.2f", media)  + "\n"
    			+ " Amplitude: " + (valorMaximo - valorMinimo) + "\n"
    			+ " Desvio padrão: " + String.format("%.2f", desvioPadrao)  + "\n"
    			+ " Coeficiente de variação: " + String.format("%.2f", desvioPadrao/media*100)  + "%\n"
    			+ "==========================================================\n");
    }
}