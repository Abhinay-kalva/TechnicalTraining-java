
class RunnableThread implements Runnable {

    @Override 
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
        }
        System.out.println(Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        RunnableThread r1 = new RunnableThread();
        Thread t1 = new Thread(r1);
        t1.setName("hello");
        t1.start();
    }
}
