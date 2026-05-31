// ThreadsDemo.java — platform threads, join, a Java 21 virtual thread, and a visible race.
public class ThreadsDemo {
    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> System.out.println("  ran on " + Thread.currentThread());

        // platform (OS) thread
        Thread t = new Thread(task, "worker-1");
        t.start();
        t.join();                       // wait for completion

        // virtual thread (Java 21 headline): cheap, ideal for I/O-bound work
        Thread vt = Thread.ofVirtual().name("vthread-1").start(task);
        vt.join();

        // Shared counter WITHOUT synchronization -> data race (illustrative).
        var counter = new int[]{0};
        Runnable inc = () -> { for (int i = 0; i < 100_000; i++) counter[0]++; };
        Thread a = new Thread(inc), b = new Thread(inc);
        a.start(); b.start(); a.join(); b.join();
        System.out.println("counter (often < 200000 due to the race): " + counter[0]);
        System.out.println("Fixes: synchronized block, AtomicInteger, or don't share state.");
    }
}
