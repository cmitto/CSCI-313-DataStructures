public class LinkedQueue<T>{
    protected Node<T> front;
    protected Node<T> rear;

    public LinkedQueue(){
        front = null;
        rear = null;
    }

    public boolean isEmpty(){
        return (front == null);
    }
    
    public void enQ(T x){
        if (isEmpty()) front = rear = new Node<T>(x);
        else rear = rear.next = new Node<T>(x);
    }
    
    public T deQ() throws exception{
        if (isEmpty()) throw new exception();
        T temp = front.data;
        if (front == rear) rear = null;
        front = front.next;
        return temp;
    }

    public void printQueue(){
        Node<T> current = front;
        while (current != null){
            System.out.println(current.data);
            current = current.next;
        }
    }
}