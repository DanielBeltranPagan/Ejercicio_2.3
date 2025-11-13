public class Main {

    public static void main(String[] args) {
        HiloPrioridad h1 = new HiloPrioridad("Hilo1");
        HiloPrioridad h2 = new HiloPrioridad("Hilo2");
        HiloPrioridad h3 = new HiloPrioridad("Hilo3");

        // Asignar prioridades (1 = mínima, 10 = máxima)
        h1.setPriority(Thread.MIN_PRIORITY);  // 1
        h2.setPriority(Thread.NORM_PRIORITY); // 5
        h3.setPriority(Thread.MAX_PRIORITY);  // 10

        h1.start();
        h2.start();
        h3.start();

        try {
            h1.join();
            h2.join();
            h3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\nConteo final:");
        System.out.println(h1.getName() + ": " + h1.getContador());
        System.out.println(h2.getName() + ": " + h2.getContador());
        System.out.println(h3.getName() + ": " + h3.getContador());
    }
}

class HiloPrioridad extends Thread {
    private long contador = 0;

    public HiloPrioridad(String nombre) {
        super(nombre);
    }

    public long getContador() {
        return contador;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10_000_000; i++) {
            contador++;
        }
        System.out.println(getName() + " ha terminado.");
    }
}
