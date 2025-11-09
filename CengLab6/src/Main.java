//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Queue qA = new Queue();
        Queue qB = new Queue();
        Queue qC = new Queue();

        System.out.println("ADD QUEUE(ENQUEUE)");
        qA.enqueue(10);
        qA.enqueue(20);
        qA.enqueue(30);
        qB.enqueue(10);
        qB.enqueue(20);
        qB.enqueue(30);
        qC.enqueue(10);
        qC.enqueue(30);
        qC.enqueue(20);

        qA.display();
        qB.display();
        qC.display();

        System.out.println("QUEUE COMPARISON");
        System.out.println("is qA and qB the same?: " + qA.areEqual(qA,qB));
        System.out.println("is qA and qC the same?: " + qA.areEqual(qA,qC));

        qC.enqueue(40);
        System.out.println("New size qC is: " + qC.size);
        System.out.println("is qA and qC the same?: " + qA.areEqual(qA,qC));

        System.out.println("REMOVE NODE(DEQUEUE)");
        int dequeueValue = qA.dequeue();
        System.out.println("Deleted node from qA: " + dequeueValue);
        qA.display();
        dequeueValue = qB.dequeue();
        System.out.println("Deleted node from qB: " + dequeueValue);
        System.out.println("is qA and qB the same?: " + qA.areEqual(qA,qB));


    }
}