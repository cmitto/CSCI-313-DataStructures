public class MyDataStructures{
    public static void main(String[] args) {
        // ArrayStack<String> test = new ArrayStack<>();
        // test.push("10");
        // test.push("20");
        // test.push("30");
        // test.printStack();
        // test.pop();
        // test.pop();
        // test.printStack();

        // LinkedStack<Integer> test = new LinkedStack<>();
        // test.push(10);
        // test.push(20);
        // System.out.println(test.peek());
        // test.pop();
        // test.push(40);
        // test.push(50);
        // test.printStack();

        // LinkedQueue<Integer> test = new LinkedQueue<>();
        // test.enQ(10);
        // test.enQ(20);
        // test.enQ(30);
        // test.printQueue();
        // test.deQ();
        // test.printQueue();

        // ArrayQueue<Integer> test = new ArrayQueue<>();
        // test.enQ(1);
        // test.enQ(2);
        // test.enQ(3);
        // test.printQueue();
        // System.out.println(test.getFront());
        // test.deQ();
        // test.printQueue();
        // System.out.println(test.getFront());

        // BST<Integer> tree = new BST<>();
        // tree.insert(10);
        // tree.insert(20);
        // tree.insert(30);
        // tree.insert(15);
        // tree.postOrder();

        AVLTree<Integer> tree = new AVLTree<>();
        tree.insert(10);
        tree.insert(15);
        tree.insert(20);
        tree.insert(35);
        tree.insert(17);
        tree.preOrder();

    }
}