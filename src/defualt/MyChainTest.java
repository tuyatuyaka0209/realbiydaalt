package defualt;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MyChainTest {

    @Test
    void testAddAndToArray() {
        MyChain list = new MyChain();
        list.add(1);
        list.add(2);
        list.add(3);

        Object[] expected = {1, 2, 3};
        assertArrayEquals(expected, list.toArray(), "toArray() буруу байна!");
    }

    @Test
    void testAddRange() {
        MyChain list = new MyChain();
        Object[] data = {10, 20, 30};
        list.addRange(data);

        Object[] expected = {10, 20, 30};
        assertArrayEquals(expected, list.toArray(), "addRange() буруу байна!");
    }

    @Test
    void testUnion() {
        MyChain list1 = new MyChain();
        list1.add(1);
        list1.add(2);
        list1.add(3);

        MyChain list2 = new MyChain();
        list2.add(3);
        list2.add(4);
        list2.add(5);

        MyChain result = list1.union(list2);

        Object[] expected = {1, 2, 3, 4, 5};
        assertArrayEquals(expected, result.toArray(), "union() буруу байна!");
    }

    @Test
    void testIntersection() {
        MyChain list1 = new MyChain();
        list1.add(1);
        list1.add(2);
        list1.add(3);

        MyChain list2 = new MyChain();
        list2.add(2);
        list2.add(3);
        list2.add(4);

        MyChain result = list1.intersection(list2);

        Object[] expected = {2, 3};
        assertArrayEquals(expected, result.toArray(), "intersection() буруу байна!");
    }

    @Test
    void testEmptyUnionAndIntersection() {
        MyChain list1 = new MyChain();
        MyChain list2 = new MyChain();

        MyChain union = list1.union(list2);
        MyChain inter = list1.intersection(list2);

        assertEquals(0, union.toArray().length, "хоосон жагсаалтын union буруу байна!");
        assertEquals(0, inter.toArray().length, "хоосон жагсаалтын intersection буруу байна!");
    }
}
