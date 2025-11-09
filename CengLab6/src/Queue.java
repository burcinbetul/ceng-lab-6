public class Queue {
    public Node front;
    public Node rear;
    public int size;

    public Queue(){
        front = null;
        rear = null;
        size = 0;
    }
    public void enqueue(int data){
        Node newNode = new Node(data);
        if(isEmpty()){
            front = newNode;
            rear = newNode;
        }
        else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }
    public int dequeue(){
        if(isEmpty()){
            System.out.println("Error the queue is empty.");
        }
        Node temp = this.front; //temporary variable. for deleting.
        front = front.next;
        if(front == null){
            rear = null;
        }
        size--;
        return temp.data;
    }
    public boolean areEqual(Queue q1,Queue q2){
        if(q1.size != q2.size) return false;
        Node current1 = q1.front;
        Node current2 = q2.front;
        while(current1 != null && current2 != null){
            if(current1.data != current2.data) return false;
            current1 = current1 .next;
            current2 = current2.next;
        }
        return true;
    }
    public void display(){
        if(isEmpty()){
            System.out.println("The queue is empty.");
            return;
        }
        Node temp = front;
        while(temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
        System.out.println();
    }
    public boolean isEmpty(){
        return front == null;
    }


}
