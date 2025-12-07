/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class ArrayQueue {
    private int maxSize;   
    private int front;       
    private int rear;        
    private int[] queue;     

    public ArrayQueue(int size) {
        maxSize = size;
        queue = new int[maxSize];
        front = 0;
        rear = -1;
    }

    public boolean isFull() {
        return rear == maxSize - 1;
    }

    public boolean isEmpty() {
        return front > rear;
    }

    public void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue is Full! Cannot enqueue " + value);
        } else {
            queue[++rear] = value;
            System.out.println(value + " enqueued.");
        }
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is Empty! Nothing to dequeue.");
            return -1;
        } else {
            int value = queue[front++];
            System.out.println(value + " dequeued.");
            return value;
        }
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty! No front element.");
            return -1;
        }
        return queue[front];
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        System.out.print("Queue contents: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }
}
