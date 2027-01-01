public class IntDeque {
    private int size;
    private int[] array;

    private int front;

    // no-argument constructor
    public IntDeque(){
        size = 0;
        front = 0;
        array = new int[1];
    }

    // custom constructor
    public IntDeque(int capacity){
        size = 0;
        front = 0;
        array = new int[Math.max(1, capacity)];
    }

    private void resize(){
        int[] buffer = new int[array.length * 2];
        for (int i = 0; i < size; i++) {
            buffer[i] = array[(front + i) % array.length];
        }
        array = buffer;
        front = 0;
    }

    // adds x at the beginning
    public void addFirst(int x){
        if (size == array.length) {
            resize();
        }
        front = (front - 1 + array.length) % array.length;
        array[front] = x;
        size++;
    }

    // returns the first element
    public int peekFirst(){
        if (size == 0) {
            throw new IllegalStateException("Deque is empty");
        }
        return array[front];
    }

    // removes and returns the first element
    public int removeFirst(){
        int x = peekFirst();
        front = (front + 1) % array.length;
        size--;
        return x;
    }

    // adds x at the end
    public void addLast(int x){
        if (size == array.length) {
            resize();
        }
        array[(front + size) % array.length] = x;
        size++;
    }

    // returns the last element
    public int peekLast(){
        if (size == 0) {
            throw new IllegalStateException("Deque is empty");
        }
        return array[(front + size - 1) % array.length];
    }

    // removes and returns the last element
    public int removeLast(){
        int x = peekLast();
        size--;
        return x;
    }

    public boolean isEmpty(){
        return size==0;
    }

    public int getSize() {
        return size;
    }

    // returns a copy of the deque as an array
    // so that the first element is at position 0
    // and the last element is at position size-1
    public int[] toArray(){
        int[] result = new int[size];
        for (int i = 0; i < size; i++) {
            result[i] = array[(front + i) % array.length];
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                s.append(", ");
            }
            s.append(array[(front + i) % array.length]);
        }
        s.append("]");
        return s.toString();
    }
}
