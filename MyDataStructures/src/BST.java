public class BST<T extends Comparable<T>> {
    private BNode<T> root;

    public BST(){
        root = null;
    }


    public boolean isEmpty(){
        return root == null;
    }


    public void insert(T x){
        root = insert(x,root);
    }
    private BNode<T> insert(T x, BNode<T> t){
        if (t == null) t = new BNode<T>(x);
        else{
            if(x.compareTo(t.data) < 0) t.left = insert(x, t.left);
            else if(x.compareTo(t.data )> 0) t.right = insert(x, t.right);
        }
        return t;
    }


    public boolean search(T x) {
        return search(x, root);
    }
    private boolean search(T x, BNode<T> t) {
        if (t == null) return false;
        if (x.compareTo(t.data) == 0) return true;
        if (x.compareTo(t.data) < 0)
            return search(x, t.left);
        else
            return search(x, t.right);
    }


    public T findMin() throws exception{
        if (isEmpty()) throw new exception();
        BNode<T> t = root;
        while (t.left !=null){
            t = t.left;
        }
        return t.data;
    }
    
    public T findMax() throws exception{
        if (isEmpty()) throw new exception();
        BNode<T> t = root;
        while (t.right !=null){
            t = t.right;
        }
        return t.data;
    }
    private BNode<T> findMax(BNode<T> node) {
        while (node.right != null) {
            node = node.right;
        }
        return node;
    }


    public void delete(T x) throws exception{
        if (isEmpty()) throw new exception();
        root = delete(x,root);
    }
    private BNode<T> delete(T x, BNode<T> t){
        if(t == null) return null;
        if(x.compareTo( t.data) <0) t.left = delete(x,t.left);
        else if (x.compareTo(t.data) > 0) t.right = delete(x,t.right);
        else{
            if (t.left == null) return t.right;
            else if(t.right == null) return t.left;
            else{
                BNode<T> maxNode = findMax(t.left);
                t.data = maxNode.data;
                t.left = delete(t.data, t.left);
            }
        }
        return t;
    }

    public void preOrder(){preOrder(root);}
    private void preOrder(BNode<T> t){
        if(t!=null){
            System.out.println(t.data);
            preOrder(t.left);
            preOrder(t.right);
        }
    }
    public void inOrder(){inOrder(root);}
    private void inOrder(BNode<T> t){
        if(t!=null){
            inOrder(t.left);
            System.out.println(t.data);
            inOrder(t.right);
        }
    }
    public void postOrder(){postOrder(root);}
    private void postOrder(BNode<T> t){
        if(t!=null){
            postOrder(t.left);
            postOrder(t.right);
            System.out.println(t.data);
        }
    }

}
