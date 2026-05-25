import java.util.concurrent.*;

class MyCallable implements Callable<Integer> {

    public Integer call() throws Exception {

        return 10 + 20;
    }
}

class CallableDemo {

    public static void main(String[] args) {

        ExecutorService ex =
        Executors.newFixedThreadPool(2);

        MyCallable task = new MyCallable();

        try {

            Future<Integer> result =
            ex.submit(task);

            System.out.println(
            "Result = " + result.get());

        } catch(Exception e) {

            System.out.println(e);
        }

        ex.shutdown();
    }
}