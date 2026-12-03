package ProducerConsumer;

public class Task2Main {
    public static void main(String[] args) throws InterruptedException {
        RingBuffer<String> buffer1 = new RingBuffer<>(10);
        RingBuffer<String> buffer2 = new RingBuffer<>(10);

        // 1. П'ять потоків-демонів генерують повідомлення в перший буфер
        for (int i = 1; i <= 5; i++) {
            final int producerId = i;
            Thread producer = new Thread(() -> {
                int msgCounter = 1;
                try {
                    while (true) {
                        String message = "Потік № " + producerId + " згенерував повідомлення " + msgCounter++;
                        buffer1.put(message);
                        Thread.sleep(10); // невелика затримка для наочності чергування
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            producer.setDaemon(true);
            producer.start();
        }

        // 2. Два потоки-демони перекладають повідомлення з першого буфера у другий
        for (int i = 1; i <= 2; i++) {
            final int translatorId = i;
            Thread translator = new Thread(() -> {
                try {
                    while (true) {
                        String originalMsg = buffer1.take();
                        String translatedMsg = "Потік № " + translatorId + " переклав повідомлення [" + originalMsg + "]";
                        buffer2.put(translatedMsg);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            translator.setDaemon(true);
            translator.start();
        }

        // 3. Основний потік вичитує та друкує 100 повідомлень із другого буфера
        for (int i = 1; i <= 100; i++) {
            String finalMsg = buffer2.take();
            System.out.println(i + ". " + finalMsg);
        }

        // Після завершення циклу main завершується, і всі потоки-демони зупиняються автоматично
    }
}
