package producerconsumer;

public class ProducerConsumerDemo {

    public static void main(String[] args) throws InterruptedException {
        SharedResource sharedResource = new SharedResource();

        Thread thread1 = new Thread(
                ()->{
                    try {
                        sharedResource.producer();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

        );

        Thread thread2 = new Thread(
                ()->{
                    try {
                        sharedResource.consumer();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

        );

        thread2.start();
        Thread.sleep(1000);
        thread1.start();

    }

}
