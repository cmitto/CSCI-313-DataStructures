public class BNode<T extends Comparable<T>> {
    T data;
    BNode<T> left;
    BNode<T> right;

    public BNode(){
        this.data = null;
        this.left = null;
        this.right = null;
    }
    public BNode(T data){
        this.data = data;
        this.left = null;
        this.right = null;
    }
    public BNode(T data, BNode<T> left, BNode<T> right) {
        this.data = data;
        this.left = left;
        this.right = right;
    }
}
