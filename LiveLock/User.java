package LiveLock;


class User {

    private final String name;
    private final AdminRight right;

    public User(String name, AdminRight right) {
        this.name = name;
        this.right = right;
    }

    public void eat(User other) {
        while (true) {
            if (right.isFree()) {
                System.out.println(name + " tries to take right");
                right.take();

                if (other.isHungry()) {
                    System.out.println(name + " gives right to " + other.name);
                    right.put();
                    continue;
                }

                System.out.println(name + " is Administrator now");
                break;
            }
        }
    }

    public boolean isHungry() {
        return true;
    }
}
