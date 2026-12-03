package ProducerConsumer;

public class RingBuffer<T> {
    private final Object[] buffer;
    private int head = 0; // індекс для читання (видобування)
    private int tail = 0; // індекс для запису (додавання)

    public RingBuffer(int capacity) {
        // +1 комірка, щоб розрізняти порожній (head == tail) і повний буфер
        this.buffer = new Object[capacity + 1];
    }

    public synchronized void put(T item) throws InterruptedException {
        // Якщо буфер повний — чекаємо, поки з'явиться місце
        while ((tail + 1) % buffer.length == head) {
            wait();
        }
        buffer[tail] = item;
        tail = (tail + 1) % buffer.length;
        notifyAll();
    }

    @SuppressWarnings("unchecked")
    public synchronized T take() throws InterruptedException {
        // Якщо буфер порожній (head == tail) — чекаємо на дані
        while (head == tail) {
            wait();
        }
        T item = (T) buffer[head];
        buffer[head] = null; // допомагаємо GC
        head = (head + 1) % buffer.length;
        notifyAll();
        return item;
    }
}
