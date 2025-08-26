public class ArrayStack<T> {
    private T[] data;
    private int maxSize = 10;
    private int top = -1;

    public ArrayStack(){
        data = (T[]) new Object[maxSize];
    }

    public boolean isEmpty(){
        return top == -1; 
    }

    public T peek() throws exception{
        if (isEmpty()) throw new exception();
        return data[top];
    }

    public T pop() throws exception{
        if (isEmpty()) throw new exception();
        return data[top--];
    }

    public void push(T x){
        if (top == maxSize){
            T[] temp = (T[]) new Object[maxSize*2];
            for (int i=0;i<=top;i++){
                temp[i] = data[i];
            }
            data = temp;
            maxSize*=2;
        }
        data[++top] = x;
    }

    public void printStack(){
        for(int i = 0; i <= top;i++){
            System.out.println(data[i]);
        }
    }

}
