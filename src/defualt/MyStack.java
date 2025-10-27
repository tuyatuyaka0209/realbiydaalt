package defualt;
import java.util.Scanner;

public class MyStack {
    String[] stack;
    int top;
    int size;

    MyStack(int size) {
        this.size = size;
        stack = new String[size];
        top = -1;
    }

    boolean isEmpty() {
        return top == -1;
    }

    boolean isFull() {
        return top == size - 1;
    }

    void push(String value) {
        if (isFull()) {
            System.out.println("Стэк дүүрсэн байна!");
        } else {
            top++;
            stack[top] = value;
        }
    }

    String pop() {
        if (isEmpty()) {
            System.out.println("Стэк хоосон байна!");
            return null;
        } else {
            String value = stack[top];
            top--;
            return value;
        }
    }

    int size() {
        return top + 1;
    }

    void printStack() {
        if (isEmpty()) {
            System.out.println("⚠️ Стэк хоосон байна!");
        } else {
            System.out.print("Стэк: ");
            for (int i = 0; i <= top; i++) {
                System.out.print(stack[i] + " ");
            }
            System.out.println();
        }
    }

    void inputStack(Scanner sc) {
        System.out.print("Хэдэн элемент оруулах вэ? ");
        int n = sc.nextInt();
        sc.nextLine(); 
        
        for (int i = 0; i < n; i++) {
            if (isFull()) {
                System.out.println("Стэк дүүрсэн байна!");
                break;
            }
            System.out.print((i + 1) + "-р элемент: ");
            String val = sc.nextLine();
            push(val);
        }
    }

    MyStack[] splitStack() {
        int mid = size() / 2;
        MyStack first = new MyStack(mid);
        MyStack second = new MyStack(size() - mid);

        for (int i = 0; i < mid; i++) {
            first.push(stack[i]);
        }
        for (int i = mid; i <= top; i++) {
            second.push(stack[i]);
        }
        return new MyStack[]{first, second};
    }

    static MyStack combineStack(MyStack s1, MyStack s2) {
        MyStack combined = new MyStack(s1.size() + s2.size());
        for (int i = 0; i <= s1.top; i++) {
            combined.push(s1.stack[i]);
        }
        for (int i = 0; i <= s2.top; i++) {
            combined.push(s2.stack[i]);
        }
        return combined;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MyStack stack = new MyStack(20);

        while (true) {
            System.out.println("\n=== STACK МЕНЮ ===");
            System.out.println("1. Стекийг оруулах (inputStack)");
            System.out.println("2. Элемент нэмэх (push)");
            System.out.println("3. Элемент хасах (pop)");
            System.out.println("4. Стекийг хэвлэх");
            System.out.println("5. Хэмжээг харах");
            System.out.println("6. Хоёр хуваах");
            System.out.println("7. Хоёр стек нэгтгэх");
            System.out.println("0. Гарах");
            System.out.print(">> Сонголт: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 0) {
                System.out.println("Програм дууслаа!");
                break;
            }

            switch (choice) {
                case 1:
                    stack.inputStack(sc);
                    break;
                case 2:
                    System.out.print("Оруулах утга: ");
                    String val = sc.nextLine();
                    stack.push(val);
                    break;
                case 3:
                    System.out.println("Хасагдсан утга: " + stack.pop());
                    break;
                case 4:
                    stack.printStack();
                    break;
                case 5:
                    System.out.println("Стэкийн хэмжээ: " + stack.size());
                    break;
                case 6:
                    MyStack[] parts = stack.splitStack();
                    System.out.print("1-р стек: ");
                    parts[0].printStack();
                    System.out.print("2-р стек: ");
                    parts[1].printStack();
                    break;
                case 7:
                    System.out.println("2 дахь стек оруулах:");
                    MyStack s2 = new MyStack(10);
                    s2.inputStack(sc);
                    MyStack combined = combineStack(stack, s2);
                    System.out.print("Нэгтгэсэн стек: ");
                    combined.printStack();
                    break;
                default:
                    System.out.println("Буруу сонголт!");
            }
        }

        sc.close();
    }
}
