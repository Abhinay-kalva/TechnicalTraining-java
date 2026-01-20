
class odd extends Thread {

    synchronized public void run() {

        for (int i = 1; i < 10; i = i + 2) {
            System.out.println(Thread.currentThread().getName());
            System.out.println("odd number: " + i);
        }
    }
}

class even extends Thread {

    synchronized public void run() {

        for (int i = 0; i < 10; i = i + 2) {
            System.out.println(Thread.currentThread().getName());
            System.out.println("even number: " + i);
        }
    }
}

class oddEvenThread {

    public static void main(String[] args) {
        odd o1 = new odd();
        even e1 = new even();
        o1.setName("odd thread");
        e1.setName("even thread");
        // o1.setPriority(1);
        // e1.setPriority(10);
        o1.start();
        e1.start();
    }
}

