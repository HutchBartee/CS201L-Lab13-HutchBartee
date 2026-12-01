public class Queue<E>{
    private final MyLinkedList<E> queue = new MyLinkedList<>();

    public int size(){return queue.size();}
    public void enqueue(E item){queue.addLast(item);}
    public E dequeue(){return queue.removeFirst();}
    public E peek(){return queue.peek();}

    public boolean isEmpty(){return queue.size() == 0;}
    public String toString(){return queue.toString();}
}
