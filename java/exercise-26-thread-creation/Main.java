class MessageTask implements Runnable {
    private final String message;

    MessageTask(String message) {
        this.message = message;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(message + " - " + i);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Thread first = new Thread(new MessageTask("First thread"));
        Thread second = new Thread(new MessageTask("Second thread"));

        first.start();
        second.start();
    }
}
