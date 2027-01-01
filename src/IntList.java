public class IntList {
    int size;
    Node head;

    public IntList(){
        size = 0;
        head = null;
    }

    // creates a list from the elements of an array
    public IntList(int [] array){
        size = 0;
        head = null;
        addAll(array);
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public void addFirst(int x){
        head = new Node(x,head);
        size++;
    }

    public void addLast(int x){
        Node last = new Node(x,null);
        if (head==null){
            head = last;
        } else {
            Node i = head;
            while(i.next!=null){
                i=i.next;
            }
            i.next = last;
        }
        size++;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("head->");
        Node i = head;
        while(i!=null){
            s.append(i.x);
            s.append("->");
            i=i.next;
        }
        s.append("null");
        return s.toString();
    }

    private Node nodeAt(int i){
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index: " + i + ", size: " + size);
        }
        Node node = head;
        for (int j = 0; j < i; j++) {
            node = node.next;
        }
        return node;
    }

    public void add(int i, int x){
        if (i < 0 || i > size) {
            throw new IndexOutOfBoundsException("Index: " + i + ", size: " + size);
        }
        if (i == 0) {
            addFirst(x);
            return;
        }
        Node prev = nodeAt(i - 1);
        prev.next = new Node(x, prev.next);
        size++;
    }

    public int removeFirst(){
        return remove(0);
    }

    public int removeLast(){
        return remove(size - 1);
    }

    public int remove(int i){
        Node removed = nodeAt(i);
        if (i == 0) {
            head = head.next;
        } else {
            nodeAt(i - 1).next = removed.next;
        }
        size--;
        return removed.x;
    }

    public int get(int i){
        return nodeAt(i).x;
    }

    public int set(int i, int x){
        Node node = nodeAt(i);
        int old = node.x;
        node.x = x;
        return old;
    }

    // reverses the list in-place (re-arranges the links)
    public void reverse(){
        Node prev = null;
        Node current = head;
        while (current != null) {
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }

    // removes all elements that are equal to x
    public void removeElements(int x){
        while (head != null && head.x == x) {
            head = head.next;
            size--;
        }
        Node i = head;
        while (i != null && i.next != null) {
            if (i.next.x == x) {
                i.next = i.next.next;
                size--;
            } else {
                i = i.next;
            }
        }
    }

    // appends all elements from the array in the same order they appear in the array
    public void addAll(int [] array){
        if (array.length == 0) {
            return;
        }
        int start = 0;
        if (head == null) {
            addFirst(array[0]);
            start = 1;
        }
        Node last = nodeAt(size - 1);
        for (int i = start; i < array.length; i++) {
            last.next = new Node(array[i], null);
            last = last.next;
            size++;
        }
    }

    // coverts the list to an array of values
    public int[] toArray(){
        int[] result = new int[size];
        Node node = head;
        for (int i = 0; i < size; i++) {
            result[i] = node.x;
            node = node.next;
        }
        return result;
    }

    class Node{
        int x;
        Node next;
        Node(int x, Node next){
            this.x = x;
            this.next = next;
        }
    }

    static void main() {
        IntList list = new IntList();
        System.out.println(list);
        list.addFirst(5);
        list.addLast(7);
        list.addLast(3);
        System.out.println(list);
    }
}
