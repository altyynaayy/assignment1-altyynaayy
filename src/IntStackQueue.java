public class IntStackQueue implements IntQueue{
    private IntStack s1, s2;

    public IntStackQueue(){
        s1 = new IntArrayStack();
        s2 = new IntArrayStack();
    }

    private void move(){
        if (s2.empty()) {
            while (!s1.empty()) {
                s2.push(s1.pop());
            }
        }
    }

    @Override
    public void enqueue(int x) {
        s1.push(x);
    }

    @Override
    public int dequeue() {
        if (empty()) {
            throw new IllegalStateException("Queue is empty");
        }
        move();
        return s2.pop();
    }

    @Override
    public int peek() {
        if (empty()) {
            throw new IllegalStateException("Queue is empty");
        }
        move();
        return s2.peek();
    }

    @Override
    public boolean empty() {
        return s1.empty() && s2.empty();
    }

    @Override
    public String toString() {
        IntStack all = new IntArrayStack();
        IntStack temp = new IntArrayStack();
        while (!s2.empty()) {
            int x = s2.pop();
            all.push(x);
            temp.push(x);
        }
        while (!temp.empty()) {
            s2.push(temp.pop());
        }
        while (!s1.empty()) {
            temp.push(s1.pop());
        }
        while (!temp.empty()) {
            int x = temp.pop();
            all.push(x);
            s1.push(x);
        }
        return all.toString();
    }

    static void main() {
        IntQueue q = new IntStackQueue();
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        System.out.println(q);
        System.out.println(q.dequeue());
        System.out.println(q.peek());
    }

}
