package LiveLock;


public class LiveLockExample {

    public static void main(String[] args) {
        AdminRight right = new AdminRight();

        User p1 = new User("User-1", right);
        User p2 = new User("User-2", right);

        new Thread(() -> p1.eat(p2)).start();
        new Thread(() -> p2.eat(p1)).start();
    }
}