public class IntArrayStack implements IntStack{
    private IntArray stack;

    public IntArrayStack(){
        stack = new IntArray();
    }

    @Override
    public void push(int x) {
        stack.addLast(x);
    }

    @Override
    public int pop() {
        if (empty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return stack.removeLast();
    }

    @Override
    public int peek() {
        if (empty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return stack.get(stack.getSize() - 1);
    }

    @Override
    public boolean empty() {
        return stack.isEmpty();
    }

    @Override
    public String toString() {
        return stack.toString();
    }

    static void main() {
        IntArrayStack s = new IntArrayStack();
        s.push(1);
        s.push(2);
        s.push(3);
        System.out.println(s);
        System.out.println(s.pop());
        System.out.println(s.peek());
    }
}
