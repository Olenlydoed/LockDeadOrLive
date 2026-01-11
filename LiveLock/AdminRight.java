package LiveLock;

class AdminRight {
    private boolean isFree = true;

    public synchronized boolean isFree() {
        return isFree;
    }

    public synchronized void take() {
        isFree = false;
    }

    public synchronized void put() {
        isFree = true;
    }
}