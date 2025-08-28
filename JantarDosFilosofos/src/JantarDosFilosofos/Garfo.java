package JantarDosFilosofos;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class Garfo {
    private final Semaphore semaforo = new Semaphore(1);
    
    private void comer (int id, int tempoMinimo, int espera) {
        System.out.println(id + ": Comendo...");
        try {
            Thread.sleep((int) ((Math.random() * espera) + tempoMinimo) * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    @SuppressWarnings("finally")
	public boolean tentarPegar (int id, String ladoAtual, Garfo proximoGarfo, int tempoMinimo, int baseEspera, int fome) {
        String ladoOposto = ladoAtual == "esquerda" ? "direita" : "esquerda";
        int espera = proximoGarfo == null ? baseEspera + fome : 0;
        boolean comeu = false;
        
        try {
            if (semaforo.tryAcquire((int) ((Math.random() * espera) + tempoMinimo), TimeUnit.SECONDS)) {
                try {
                    System.out.println(id + ": pegou o garfo da " + ladoAtual);
                    
                    if (proximoGarfo == null) {
                        comer(id, tempoMinimo, espera);
                        comeu = true;
                    } else {
                        comeu = proximoGarfo.tentarPegar(id, ladoOposto, null, tempoMinimo, baseEspera, fome);
                    }
                } finally {
                    System.out.println(id + ": devolveu o garfo da " + ladoAtual);
                    semaforo.release();
                }
            } else {
                if (proximoGarfo == null) {
                    System.out.println(id + ": Cansou de esperar o garfo da " + ladoAtual);
                } else {
                    System.out.println(id + ": tentou pegar o garfo da " + ladoAtual + " mas já estava ocupado.");
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            return comeu;
        }
    }
}

