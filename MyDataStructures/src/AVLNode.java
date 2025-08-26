public class AVLNode<T extends Comparable<T>> {
    T data;
    AVLNode<T> left;
    AVLNode<T> right;
    int height;

    public AVLNode(){
        this.data = null;
        this.left = null;
        this.right = null;
        this.height = -1;
    }
    public AVLNode(T data){
        this.data = data;
        this.left = null;
        this.right = null;
        this.height = 0;
    }
    public AVLNode(T data, AVLNode<T> left, AVLNode<T> right){
        this.data = data;
        this.left = left;
        this.right = right;
    }
}
