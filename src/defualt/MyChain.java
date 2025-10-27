package defualt;

import java.util.Scanner;

class ChainNode {
    Object element;
    ChainNode next;

    public ChainNode(Object element, ChainNode next) {
        this.element = element;
        this.next = next;
    }
}

class Chain {
    protected ChainNode firstNode;
    protected int size;

    public Chain() {
        firstNode = null;
        size = 0;
    }

    public void add(Object element) {
        ChainNode newNode = new ChainNode(element, null);
        if (firstNode == null) {
            firstNode = newNode;
        } else {
            ChainNode current = firstNode;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    public boolean contains(Object element) {
        ChainNode current = firstNode;
        while (current != null) {
            if (current.element.equals(element)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }
}

public class MyChain extends Chain {

    public MyChain() {
        super();
    }

    public Object[] toArray() {
        Object[] array = new Object[size];
        ChainNode current = firstNode;
        int i = 0;
        while (current != null) {
            array[i++] = current.element;
            current = current.next;
        }
        return array;
    }

    public void addRange(Object[] elements) {
        for (Object element : elements) {
            this.add(element);
        }
    }

    public MyChain union(MyChain other) {
        MyChain result = new MyChain();

        ChainNode current = this.firstNode;
        while (current != null) {
            result.add(current.element);
            current = current.next;
        }

        current = other.firstNode;
        while (current != null) {
            if (!result.contains(current.element)) {
                result.add(current.element);
            }
            current = current.next;
        }

        return result;
    }

    public MyChain intersection(MyChain other) {
        MyChain result = new MyChain();
        ChainNode current = this.firstNode;

        while (current != null) {
            if (other.contains(current.element) && !result.contains(current.element)) {
                result.add(current.element);
            }
            current = current.next;
        }

        return result;
    }

    public void print() {
        ChainNode current = firstNode;
        while (current != null) {
            System.out.print(current.element + " ");
            current = current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        MyChain list1 = new MyChain();
        System.out.print("List1-ийн элементүүдийн тоо: ");
        int n1 = sc.nextInt();
        System.out.println("List1-ийн элементүүдийг оруулна уу:");
        for (int i = 0; i < n1; i++) {
            list1.add(sc.nextInt());
        }

        MyChain list2 = new MyChain();
        System.out.print("List2-ийн элементүүдийн тоо: ");
        int n2 = sc.nextInt();
        System.out.println("List2-ийн элементүүдийг оруулна уу:");
        for (int i = 0; i < n2; i++) {
            list2.add(sc.nextInt());
        }

        System.out.print("List1: ");
        list1.print();
        System.out.print("List2: ");
        list2.print();

        Object[] arr = list1.toArray();
        System.out.print("List1 -> Array: ");
        for (Object o : arr)
            System.out.print(o + " ");
        System.out.println();

        MyChain unionList = list1.union(list2);
        System.out.print("Union: ");
        unionList.print();

        MyChain interList = list1.intersection(list2);
        System.out.print("Intersection: ");
        interList.print();

        sc.close();
    }
}
