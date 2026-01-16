import java.util.Scanner;

public class App {
    private static final Object lock = new Object();
    private static int threadCount;
    private static int currentThread = 1;
    private static int repeatCount = 0;

    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите количество потоков для запуска: ");
        threadCount = scanner.nextInt();
        System.out.print("Введите количество повторов, для бесконечного повторения введите 0: ");
        repeatCount = scanner.nextInt();
        Thread[] threads = new Thread[threadCount];



        Runnable task = () -> {
            String threadName = Thread.currentThread().getName();
            int myLetter = Integer.parseInt(threadName.substring(7));

            if (repeatCount > 0) {
                for (int i = 0; i < repeatCount; i++) {
                    runTask(myLetter);
                }
            } else if (repeatCount == 0) {
                while (true) {
                    runTask(myLetter);
                }
            }
        };

        for (int i = 0; i < threadCount; i++) {
            threads[i] = new Thread(task, "Thread " + (i + 1));
        }

        for (int i = 0; i < threadCount; i++) {
            threads[i].start();
        }


    }

    private static void runTask(int myLetter) {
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
    }
}