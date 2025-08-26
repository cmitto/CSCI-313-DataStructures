public class LinkedStack<T>{
    protected Node<T> top;

    public LinkedStack(){
        top = null;
    }

    public void push(T x){
        top = new Node<T>(x,top);
    }
    public boolean isEmpty(){
        return top == null;
    }

    public T peek() throws exception{
        if (isEmpty()) throw new exception();
        return top.data;
    }

    public T pop() throws exception{
        if (isEmpty()) throw new exception();
        T temp = top.data;
        top = top.next;
        return temp;
    }

    public void printStack(){
        Node<T> current = top;
        while (current != null){
            System.out.println(current.data);
            current = current.next;
        }
    }
}