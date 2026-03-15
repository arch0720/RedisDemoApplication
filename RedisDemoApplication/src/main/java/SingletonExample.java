public class SingletonExample {

    private static SingletonExample instance=new SingletonExample();
    private SingletonExample() {}
    public static synchronized SingletonExample getInstance() {
        if (instance == null) {
            instance = new SingletonExample();
        }
        return instance;
    }
}
