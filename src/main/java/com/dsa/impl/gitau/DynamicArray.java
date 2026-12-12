import com.dsa.contracts.MyList;

public class DynamicArray<T> implements MyList<T> {
    public static final int INITIALSIZE = 4;
    private Object[] data;
    private int size;

    public DynamicArray(){
        this.data = new Object[INITIALSIZE];
        this.size = 0; 
    }
    @Overide
    public void add(T item){
        // if list objecct is full then call grow
        if (size == data.length){
            grow();
        } 
        // add item and inctreament size
        data[size] = item;
        size++;
    }

    @Overide
    public void add(int index, T item ){

        checkBounds(index)
        if (size == data.length){
            grow();
        }
        for(int i = size -1; i == index; i--){
            data[i + 1] = data[i];
        }
        data[index] = item;
        size ++;
    }
    @Overide
    public T  get(int index){
        checkBounds(index)
        return data[index];
    }

    @Overide
    public T   set(int item, T item){
        checkBounds(index)
        T item prev_item = data[index];
        data[index] = item;
        return prev_item;
    }



    public void grow(){
        int NEW_CAPACITY = data.length * 2;
        Object[] biggerList = new Object[NEW_CAPACITY];
        for(int i = 0; i <= data.length -1; i++){
            biggerList[i] = data[i];
        }
        data = biggerList;
    }

    public void checkBounds(int index){
        if(index < 0 || index > size){
            throw new IndexOutofBoundsException(
                "Index " + index + " is out of bounds size is " + size
            );
        }
    }
}