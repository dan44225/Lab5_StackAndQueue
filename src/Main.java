/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class Main {
    public static void main(String[] args) {

        System.out.println("=== STACK (OBJECT IMPLEMENTATION) ===");
        ObjectStack s = new ObjectStack(5);
        s.push(10);
        s.push(20);
        s.push(30);
        s.display();
        System.out.println("Peek: " + s.peek());
        System.out.println("Popped: " + s.pop());
        s.display();

        System.out.println("\n=== QUEUE (OBJECT IMPLEMENTATION) ===");
        ObjectQueue q = new ObjectQueue(5);
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.display();
        System.out.println("Peek: " + q.peek());
        System.out.println("Dequeued: " + q.dequeue());
        q.display();
    }
}
