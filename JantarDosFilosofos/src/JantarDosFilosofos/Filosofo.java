package JantarDosFilosofos;

public class Filosofo extends Thread {
    private final int id;
    private final Garfo garfoEsquerdo;
    private final Garfo garfoDireito;
    private final Jantar jantar;
    private final int tempoMinimo = 1;
    private final int baseEspera = 5;
    private int fome = 0;

    public Filosofo(int id, Garfo garfoEsquerdo, Garfo garfoDireito, Jantar jantar) {
        this.id = id;
        this.garfoEsquerdo = garfoEsquerdo;
        this.garfoDireito = garfoDireito;
        this.jantar = jantar;
    }

    @Override
    public void run() {
        System.out.println(id + ": Sentou na mesa...");
        while (true) {
            filosofar();
            tentarComer();
        }
    }

    private void filosofar() {
        System.out.println(id + ": Filosofando...");
        try {
            Thread.sleep((int) ((Math.random() * (baseEspera - fome)) + tempoMinimo) * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void tentarComer() {
        Garfo primeiroGarfo;
        Garfo segundoGarfo;
        String ladoEscolhido;
        boolean comeu;

        if (Math.random() >= 0.5) {
            primeiroGarfo = garfoDireito;
            segundoGarfo = garfoEsquerdo;
            ladoEscolhido = "direita";
        } else {
            primeiroGarfo = garfoEsquerdo;
            segundoGarfo = garfoDireito;
            ladoEscolhido = "esquerda";
        }

        comeu = primeiroGarfo.tentarPegar(id, ladoEscolhido, segundoGarfo, tempoMinimo, baseEspera, fome);

        if (!comeu) {
            if (fome < baseEspera) {
                fome++;
            }
        } else {
            jantar.incrementarEstatistica(id - 1);
            fome = 0;
            jantar.getEstatistica();
        }

        System.out.println(id + ": nível de fome = " + fome);
    }
}

