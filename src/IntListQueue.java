public class IntListQueue implements IntQueue{
    private IntList queue;

    IntListQueue(){
        queue = new IntList();
    }

    @Override
    public void enqueue(int x) {
        queue.addLast(x);
    }

    @Override
    public int dequeue() {
        if (empty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return queue.removeFirst();
    }

    @Override
    public int peek() {
        if (empty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return queue.get(0);
    }

    @Override
    public boolean empty() {
        return queue.isEmpty();
    }

    @Override
    public String toString() {
        return queue.toString();
    }

    static void main() {
        IntListQueue q = new IntListQueue();
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        System.out.println(q);
        System.out.println(q.dequeue());
        System.out.println(q.peek());
    }
}
