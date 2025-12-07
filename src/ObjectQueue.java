/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class ObjectQueue {
    private int[] data;   // encapsulated data
    private int front;
    private int rear;

    // Constructor
    public ObjectQueue(int size) {
        data = new int[size];
        front = 0;
        rear = -1;
    }

    // Enqueue operation
    public void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue Full! Cannot enqueue " + value);
            return;
        }
        data[++rear] = value;
        System.out.println(value + " enqueued.");
    }

    // Dequeue operation
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Empty! Nothing to dequeue.");
            return -1;
        }
        return data[front++];
    }

    // Peek
    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }
        return data[front];
    }

    // Check if empty
    public boolean isEmpty() {
        return front > rear;
    }

    // Check if full
    public boolean isFull() {
        return rear == data.length - 1;
    }

    // Display contents
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        System.out.print("Queue contents: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }
}
