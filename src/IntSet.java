public class IntSet {
    private int size;
    private int [] array;

    public IntSet(){
        size = 0;
        array = new int [1];
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    private int find(int x){
        int left = 0, right = size;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (array[mid] < x) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    // add x to the set
    public void add(int x){
        int pos = find(x);
        if (pos < size && array[pos] == x) {
            return;
        }
        if (size == array.length) {
            int[] buffer = new int[array.length * 2];
            for (int i = 0; i < size; i++) {
                buffer[i] = array[i];
            }
            array = buffer;
        }
        for (int i = size; i > pos; i--) {
            array[i] = array[i - 1];
        }
        array[pos] = x;
        size++;
    }

    // removes x from the set
    public void remove(int x){
        int pos = find(x);
        if (pos == size || array[pos] != x) {
            return;
        }
        for (int i = pos; i < size - 1; i++) {
            array[i] = array[i + 1];
        }
        size--;
    }

    // returns true if x belongs to the set
    // returns false otherwise
    public boolean contains(int x){
        int pos = find(x);
        return pos < size && array[pos] == x;
    }

    // returns true if this set is a subset of that set
    public boolean isSubsetOf(IntSet that){
        for (int i = 0; i < size; i++) {
            if (!that.contains(array[i])) {
                return false;
            }
        }
        return true;
    }

    // return the mathematical union of this set with that set
    public IntSet union(IntSet that){
        IntSet result = new IntSet();
        int i = 0, j = 0;
        while (i < this.size && j < that.size) {
            if (this.array[i] < that.array[j]) {
                result.add(this.array[i++]);
            } else if (this.array[i] > that.array[j]) {
                result.add(that.array[j++]);
            } else {
                result.add(this.array[i]);
                i++;
                j++;
            }
        }
        while (i < this.size) {
            result.add(this.array[i++]);
        }
        while (j < that.size) {
            result.add(that.array[j++]);
        }
        return result;
    }

    // return the mathematical union of this set with that set
    public IntSet intersection(IntSet that){
        IntSet result = new IntSet();
        int i = 0, j = 0;
        while (i < this.size && j < that.size) {
            if (this.array[i] < that.array[j]) {
                i++;
            } else if (this.array[i] > that.array[j]) {
                j++;
            } else {
                result.add(this.array[i]);
                i++;
                j++;
            }
        }
        return result;
    }

    // return the difference of this and that sets
    // this - that
    public IntSet difference(IntSet that){
        IntSet result = new IntSet();
        for (int i = 0; i < size; i++) {
            if (!that.contains(array[i])) {
                result.add(array[i]);
            }
        }
        return result;
    }

    // return the symmetric difference of this and that sets
    // this - that
    public IntSet symmetricDifference(IntSet that){
        return this.difference(that).union(that.difference(this));
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("{");
        for (int i = 0; i < size-1; i++) {
            s.append(array[i]+", ");
        }
        if (size>0){
            s.append(array[size-1]);
        }
        s.append("}");
        return s.toString();
    }

    // returns the minimum element of the set
    public int min(){
        if (size == 0) {
            throw new IllegalStateException("Set is empty");
        }
        return array[0];
    }

    // returns the maximum element of the set
    public int max(){
        if (size == 0) {
            throw new IllegalStateException("Set is empty");
        }
        return array[size - 1];
    }

    // returns the set as an int[] array
    public int[] toArray(){
        int[] result = new int[size];
        for (int i = 0; i < size; i++) {
            result[i] = array[i];
        }
        return result;
    }

    static void main() {
        IntSet a = new IntSet();
        IntSet b = new IntSet();
        for (int x : new int[]{9, 1, 5, 3, 7}) a.add(x);
        for (int x : new int[]{3, 4, 5, 8, 9}) b.add(x);
        System.out.println(a.union(b));
        System.out.println(a.intersection(b));
        System.out.println(a.difference(b));
        System.out.println(a.symmetricDifference(b));
    }
}
