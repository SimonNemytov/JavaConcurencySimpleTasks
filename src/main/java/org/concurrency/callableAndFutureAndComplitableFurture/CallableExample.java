package org.concurrency.callableAndFutureAndComplitableFurture;

import java.util.concurrent.*;

public class CallableExample {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService service = Executors.newSingleThreadExecutor();

        Callable<Integer> task = () -> {
            Thread.sleep(2000);
            return 1000;
        };
        Future<Integer> future = service.submit(task);

        System.out.println("Ждем ответа от банка...");
        System.out.println("Баланс получен: " + future.get());
        service.shutdown();
    }
}
