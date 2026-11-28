
package circlegame;

import java.util.NoSuchElementException;


public class CircleGame {

    
    private static class Node {
        int value;
        Node prev;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    private Node current;      
    private int size;          
    private boolean reversed;  

    
    private Node forward(Node node) {
        return reversed ? node.prev : node.next;
    }

    
    private Node backward(Node node) {
        return reversed ? node.next : node.prev;
    }

   
    public CircleGame() {
    }

    
    public CircleGame(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("values must not be null");
        }
        for (int value : values) {
            Node node = new Node(value);
            if (current == null) {
                node.next = node;
                node.prev = node;
                current = node;
            } else {
                Node last = current.prev;   // clockwise end of the circle
                node.prev = last;
                node.next = current;
                last.next = node;
                current.prev = node;
            }
            size++;
        }
    }

    
    public int size() {
        return size;
    }

    
    public boolean isEmpty() {
        return size == 0;
    }

    
    public int current() {
        if (current == null) {
            throw new NoSuchElementException("circle is empty");
        }
        return current.value;
    }

    
    public void insertAfter(int value) {
        Node node = new Node(value);
        if (current == null) {
            node.next = node;
            node.prev = node;
            current = node;
        } else {
            Node a = current;
            Node b = forward(current);
            if (!reversed) {
                node.prev = a;
                node.next = b;
                a.next = node;
                b.prev = node;
            } else {
                node.next = a;
                node.prev = b;
                a.prev = node;
                b.next = node;
            }
        }
        size++;
    }

    
    public void move(int steps) {
        if (current == null) {
            throw new NoSuchElementException("circle is empty");
        }
        int k = Math.floorMod(steps, size);
        for (int i = 0; i < k; i++) {
            current = forward(current);
        }
    }

    
    public void reverse() {
        reversed = !reversed;
    }

    
    public int[] toArray() {
        int[] out = new int[size];
        Node p = current;
        for (int i = 0; i < size; i++) {
            out[i] = p.value;
            p = forward(p);
        }
        return out;
    }

    
    public int removeCurrent() {
        
        if (current == null) {
            throw new java.util.NoSuchElementException("Circle is empty");
        }

        int value = current.value;

        if (current.next == current) {
            current = null;
        } else {
            Node nextCurrent = forward(current);

            current.prev.next = current.next;
            current.next.prev = current.prev;
            current.next = null;
            current.prev = null;
            
            current = nextCurrent;
        }
          size--;
        return value;
        
    }

    
    public int[] eliminateAll() {
        // TODO
        if (current == null) {
            return new int[0];
        }

        int count = 0;
        Node temp = current;
        do {
            count++;
            temp = temp.next;
        } while (temp != current);

        int[] result = new int[count];
        int index = 0;

        while (current != null) {
            int v = removeCurrent();
            result[index++] = v;

            if (current == null) {
                break;
            }

            if (v < 0) {
                reverse();
            }

            move(Math.abs(v));
        }
        return result;
        
    }
}