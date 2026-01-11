class DeadLockExample {

    private static final Resource resource1 = new Resource();
    private static final Resource resource2 = new Resource();

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            synchronized (resource1) {
                System.out.println("Thread-1 locked resource1");
                sleep();
                synchronized (resource2) {
                    System.out.println("Thread-1 locked resource2");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (resource2) {
                System.out.println("Thread-2 locked resource2");
                sleep();
                synchronized (resource1) {
                    System.out.println("Thread-2 locked resource1");
                }
            }
        });

        t1.start();
        t2.start();
    }

    private static void sleep() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException ignored) {
        }
    }
}