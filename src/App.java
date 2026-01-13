import java.util.Scanner;

public class App {
    private static final Object lock = new Object();
    private static int threadCount;
    private static int currentThread = 1;

    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите количество потоков для запуска: ");
        threadCount = scanner.nextInt();
        Thread[] threads = new Thread[threadCount];

        Runnable task = () -> {
            String threadName = Thread.currentThread().getName();
            int myLetter = Integer.parseInt(threadName.substring(7));


            synchronized (lock) {
                while (currentThread != myLetter) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }

                System.out.println("Поток " + myLetter);

                currentThread = (currentThread % threadCount) + 1;

                lock.notifyAll();
            }

        };

        for (int i = 0; i < threadCount; i++) {
            threads[i] = new Thread(task, "Thread " + (i + 1));
        }

        for (int i = 0; i < threadCount; i++) {
            threads[i].start();
        }


    }
}