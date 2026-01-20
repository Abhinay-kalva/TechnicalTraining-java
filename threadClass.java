
class threadClass extends Thread {

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
        }
    }

    public static void main(String[] args) {
        threadClass t1 = new threadClass();
        t1.start();
    }
}
