public class ArrayQueue<T> {
    private T[] data;
    private int front = 0;
    private int rear = -1;
    private int count = 0;
    private int maxSize = 10;

    public ArrayQueue(){
        data = (T[]) new Object[maxSize];
    }

    public boolean isEmpty(){
        return count == 0;
    }

    public T deQ() throws exception{
        if (isEmpty()) throw new exception();
        T temp = data[front];
        front = (front+1) %maxSize;
        count--;
        return temp;
    }

    public void enQ(T x){
        if (count == maxSize){
            maxSize*=2;
            T[] temp = (T[]) new Object[maxSize];
            for (int i = 0; i<count; i++){
                temp[i] = data[front];
                front = (front +1) % count;
            }
            front =0;
            rear = count-1;
            data = temp;
        }
        rear = (rear + 1 )% maxSize;
        data[rear] = x;
        count++;
    }

    public void printQueue(){
        int current = front;
        for(int i =0;i < count; i++){
            System.out.println(data[current]);
            current = (current+1) % maxSize;
        }
    }

    public T getFront(){
        return data[front];
    }
}
