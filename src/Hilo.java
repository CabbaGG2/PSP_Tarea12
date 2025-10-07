import static java.lang.Character.getName;

public class Hilo implements Runnable {

    private final String tipo;

    public Hilo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public void run() {
        int suma = 0;
        for (int i = 1; i <= 1923; i++) {
            switch(tipo) {
                case "Pares":
                    if (i % 2 == 0) suma += i;
                    break;
                case "Impares":
                    if (i % 2 != 0) suma += i;
                    break;
                case "Multiplos3_4":
                    if(i % 10 == 3 || i % 10 == 4) suma += i;
                    break;
            }
        }
        System.out.println("La suma del hilo: " + Thread.currentThread().getName() + " es: " + suma);
    }
}
