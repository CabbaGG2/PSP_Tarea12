//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Hilo hiloPares = new Hilo("Pares");
        Hilo hiloImpares = new Hilo("Impares");
        Hilo hiloMultiplos3_4 = new Hilo("Multiplos3_4");
        Thread threadPares = new Thread(hiloPares, "HiloPares");
        Thread threadImpares = new Thread(hiloImpares, "HiloImpares");
        Thread threadMultiplos3_4 = new Thread(hiloMultiplos3_4, "HiloMultiplos3_4");
        threadPares.start();
        threadImpares.start();
        threadMultiplos3_4.start();

    }

}