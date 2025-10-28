import java.util.Stack;

public class Queue<T> {
        private static class Node<T> {
            T data;
            Node<T> next;

            Node(T data) {
                this.data = data;
                this.next = null;
            }
        }

        private Node<T> front;
        private Node<T> rear;
        private int size;

        public Queue() {
            this.front = null;
            this.rear = null;
            this.size = 0;
        }

        public void enqueue(T item) {
            Node<T> newNode = new Node<>(item);
            if (is_empty()) {
                front = newNode;
                rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
            size++;
        }

        public T dequeue() {
            if (is_empty()) {
                throw new IllegalStateException("Queue is empty");
            }
            T data = front.data;
            front = front.next;
            if (front == null) { // If queue becomes empty after dequeue
                rear = null;
            }
            size--;
            return data;
        }

        public T peek() {
            if (is_empty()) {
                throw new IllegalStateException("Queue is empty");
            }
            return front.data;
        }

        public boolean is_empty() {
            return front == null;
        }

        public int size() {
            return size;
        }
        public void print() {
            Node<T> temp = front;
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    public static void main(String[] args) {
            Queue<Integer> myQueue = new Queue<>();
            myQueue.enqueue(1);
            myQueue.enqueue(2);
            myQueue.print();
            System.out.println(myQueue.is_empty());
            System.out.println(myQueue.peek());
            myQueue.print();
            System.out.println(myQueue.dequeue());
            myQueue.print();
    }
}
