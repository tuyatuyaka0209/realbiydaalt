package defualt;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class MyStackTest {

    MyStack stack;

    @BeforeEach
    void setup() {
        stack = new MyStack(5);
    }

    @Test
    void testInitialStackIsEmpty() {
        assertTrue(stack.isEmpty(), "Шинэ стек хоосон байх ёстой");
        assertFalse(stack.isFull(), "Шинэ стек дүүрэн байх ёсгүй");
        assertEquals(0, stack.size(), "Эхний хэмжээ 0 байх ёстой");
    }

    @Test
    void testPushAndSize() {
        stack.push("A");
        stack.push("B");
        assertEquals(2, stack.size(), "2 элемент нэмсний дараа хэмжээ 2 байх ёстой");
        assertFalse(stack.isEmpty());
    }

    @Test
    void testPushWhenFull() {
        MyStack s = new MyStack(2);
        s.push("X");
        s.push("Y");
        assertTrue(s.isFull(), "2 элементийн дараа дүүрсэн байх ёстой");
        s.push("Z"); // Дүүрсэн үед нэмэлт утга орж болохгүй
        assertEquals(2, s.size());
    }

    @Test
    void testPopReturnsCorrectElement() {
        stack.push("One");
        stack.push("Two");
        String popped = stack.pop();
        assertEquals("Two", popped, "Pop нь хамгийн сүүлд орсон элементийг буцаах ёстой");
        assertEquals(1, stack.size(), "Pop хийсний дараа хэмжээ 1 болох ёстой");
    }

    @Test
    void testPopWhenEmpty() {
        assertNull(stack.pop(), "Хоосон стекийн pop нь null буцаах ёстой");
        assertTrue(stack.isEmpty());
    }

    @Test
    void testSplitStack() {
        stack.push("A");
        stack.push("B");
        stack.push("C");
        stack.push("D");

        MyStack[] parts = stack.splitStack();
        MyStack first = parts[0];
        MyStack second = parts[1];

        assertEquals(2, first.size());
        assertEquals(2, second.size());
        assertEquals("A", first.stack[0]);
        assertEquals("C", second.stack[0]);
    }

    @Test
    void testCombineStack() {
        MyStack s1 = new MyStack(3);
        s1.push("A");
        s1.push("B");

        MyStack s2 = new MyStack(3);
        s2.push("C");
        s2.push("D");

        MyStack combined = MyStack.combineStack(s1, s2);

        assertEquals(4, combined.size(), "Нэгтгэсэн стект 4 элемент байх ёстой");
        assertEquals("A", combined.stack[0]);
        assertEquals("D", combined.stack[3]);
    }

    @Test
    void testIsEmptyAndFullLogic() {
        MyStack s = new MyStack(1);
        assertTrue(s.isEmpty());
        s.push("X");
        assertTrue(s.isFull());
    }
}
