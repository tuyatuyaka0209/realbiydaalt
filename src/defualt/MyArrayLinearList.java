package defualt;

import java.util.Scanner;

public class MyArrayLinearList {
	private int[] elements;
	private int size;

	public MyArrayLinearList(int capacity) {
		elements = new int[capacity];
		size = 0;
	}

	public void add(int value) {
		if (size == elements.length) {
			System.out.println("Жагсаалт дүүрсэн.");
			return;
		}
		elements[size++] = value;
	}

	public void printList() {
		if (size == 0) {
			System.out.println("Жагсаалт хоосон байна.");
			return;
		}
		System.out.print("Жагсаалт: ");
		for (int i = 0; i < size; i++) {
			System.out.print(elements[i] + " ");
		}
		System.out.println();
	}

	public int max() {
		if (size == 0)
			throw new IllegalStateException("Жагсаалт хоосон байна.");
		int max = elements[0];
		for (int i = 1; i < size; i++) {
			if (elements[i] > max)
				max = elements[i];
		}
		return max;
	}

	public int min() {
		if (size == 0)
			throw new IllegalStateException("Жагсаалт хоосон байна.");
		int min = elements[0];
		for (int i = 1; i < size; i++) {
			if (elements[i] < min)
				min = elements[i];
		}
		return min;
	}

	public int sum() {
		int total = 0;
		for (int i = 0; i < size; i++)
			total += elements[i];
		return total;
	}

	public double average() {
		if (size == 0)
			throw new IllegalStateException("Жагсаалт хоосон байна.");
		return (double) sum() / size;
	}

	public void removeOdd() {
		int[] temp = new int[elements.length];
		int newSize = 0;
		for (int i = 0; i < size; i++) {
			if (elements[i] % 2 == 0) {
				temp[newSize++] = elements[i];
			}
		}
		elements = temp;
		size = newSize;
	}

	public void sort() {
		for (int i = 0; i < size - 1; i++) {
			for (int j = 0; j < size - i - 1; j++) {
				if (elements[j] > elements[j + 1]) {
					int temp = elements[j];
					elements[j] = elements[j + 1];
					elements[j + 1] = temp;
				}
			}
		}
	}

	public int size() {
		return size;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		MyArrayLinearList list = new MyArrayLinearList(100);

		System.out.print("Жагсаалтанд нэмэх тоонуудын тоог оруул: ");
		int n = sc.nextInt();

		for (int i = 0; i < n; i++) {
			System.out.print("Элемент " + (i + 1) + ": ");
			int val = sc.nextInt();
			list.add(val);
		}

		list.printList();
		System.out.println("Хамгийн их: " + list.max());
		System.out.println("Хамгийн бага: " + list.min());
		System.out.println("Нийлбэр: " + list.sum());
		System.out.println("Дундаж: " + list.average());

		list.removeOdd();
		System.out.print("Сондгойг устгасны дараа: ");
		list.printList();

		list.sort();
		System.out.print("Эрэмбэлсний дараа: ");
		list.printList();
	}
}