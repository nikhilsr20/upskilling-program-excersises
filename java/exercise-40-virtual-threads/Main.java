import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int count = 100_000;
        List<Thread> threads = new ArrayList<>();
        long start = System.currentTimeMillis();

        for (int i = 0; i < count; i++) {
            int taskId = i;
            threads.add(Thread.startVirtualThread(() -> {
                if (taskId < 5) {
                    System.out.println("Virtual thread task " + taskId);
                }
            }));
        }

        for (Thread thread : threads) {
            thread.join();
        }

        long end = System.currentTimeMillis();
        System.out.println("Completed " + count + " virtual threads in " + (end - start) + " ms");
    }
}
