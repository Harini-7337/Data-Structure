class QueueNode {
    int data;
    QueueNode next;
    QueueNode(int value) {
        data = value;
        next = null;
    }
}

class QueueLinkedList {
    private QueueNode front, rear;
    QueueLinkedList() {
        front = rear = null;
    }

    public void enqueue(int value) {
        QueueNode newNode = new QueueNode(value);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        System.out.println(value + " enqueued into queue");
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Underflow!");
            return -1;
        }
        int removed = front.data;
        front = front.next;
        if (front == null)
            rear = null;
        return removed;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is Empty!");
            return -1;
        }
        return front.data;
    }

    public boolean isEmpty() {
        return (front == null);
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is Empty!");
        } else {
            QueueNode temp = front;
            System.out.print("Queue elements: ");
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }
}

public class QNode {
    public static void main(String[] args) {
        QueueLinkedList queue = new QueueLinkedList();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.display();
        System.out.println("Front element is: " + queue.peek());
        System.out.println("Dequeued element: " + queue.dequeue());
        queue.display();
    }
}
