import java.util.concurrent.CountDownLatch;

class Foo {
    private CountDownLatch L1 = new CountDownLatch(1);
    private CountDownLatch L2 = new CountDownLatch(1);

    public void first(Runnable pFirst) {
        pFirst.run();
        L1.countDown();
    }

    public void second(Runnable pSec) {
        try {
            L1.await();
            pSec.run();
            L2.countDown();
        } catch (InterruptedException i) {
            i.printStackTrace();
        }
    }

    public void third(Runnable pThird) {
        try {
            L2.await();
            pThird.run();
        } catch (InterruptedException i) {
            i.printStackTrace();
        }
    }
}

public class PrintOrder {
    public static void main(String[] args) {
        Foo foo = new Foo();
        int[] arr = {1, 3, 2};
        Runnable r1 = () -> System.out.println("first");
        Runnable r2 = () -> System.out.println("second");
        Runnable r3 = () -> System.out.println("third");

        for (int each : arr) {
            if (each == 1)
                new Thread(() -> foo.first(r1)).start();
            else if (each == 2)
                new Thread(() -> foo.second(r2)).start();
            else
                new Thread(() -> foo.third(r3)).start();
        }
    }
}