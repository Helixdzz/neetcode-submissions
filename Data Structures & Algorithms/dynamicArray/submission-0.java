class DynamicArray {
private int []arr;
private int length;
private int capacity;

//constructor to initialize the dynamic array
    public DynamicArray(int capacity) {
this.capacity = capacity;
this.length = 0;
this.arr = new int[this.capacity];
}

//get value at the i-th index
    public int get(int i) {
    return arr[i];
    }

//insert value n at the i-nth index
    public void set(int i, int n) {
    arr[i] = n;
    }

//insert n in the last position of the array
    public void pushback(int n) {
        if (length == capacity) {
            resize();
        }
        arr[length] = n;
        length++;
    }

//remove the last element in the array
    public int popback() {
        if (length > 0){
            //soft delete the last elemente
            length--;
        }
        return arr[length];
    }


//resize the array
    private void resize() {
        capacity *= 2;
        int[] newArr = new int[capacity];
        for (int i = 0; i < length; i++){
            newArr[i] = arr[i];
        }
        arr = newArr;
    }


//get the size of the array
    public int getSize() {
        return length;
    }

//get the capacity of the array
    public int getCapacity() {
        return capacity;
    }
}
