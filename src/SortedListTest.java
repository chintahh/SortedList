import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class SortedListTest
{
    private SortedList list;

    @Before
    public void setUp()
    {
        list = new SortedList();
    }

    private void addAll(String... words)
    {
        for (String w : words)
        {
            list.add(w);
        }
    }

    @Test
    public void testEmptyList()
    {
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
        assertEquals("[]", list.toString());
        assertEquals(-1, list.binarySearch("anything"));
    }

    @Test
    public void testAddKeepsSortedOrderFromUnsortedInput()
    {
        addAll("mango", "apple", "zebra", "kiwi", "banana", "peach");
        assertEquals("[apple, banana, kiwi, mango, peach, zebra]", list.toString());
        assertEquals(6, list.size());
    }

    @Test
    public void testAddReturnsInsertionIndex()
    {
        assertEquals(0, list.add("mango"));
        assertEquals(0, list.add("apple"));   // before mango
        assertEquals(2, list.add("zebra"));   // at the end
        assertEquals(2, list.add("peach"));   // between mango and zebra
    }

    @Test
    public void testAddAlreadySortedAndReverseSorted()
    {
        addAll("a", "b", "c", "d");
        assertEquals("[a, b, c, d]", list.toString());
        list.clear();
        addAll("d", "c", "b", "a");
        assertEquals("[a, b, c, d]", list.toString());
    }

    @Test
    public void testDuplicatesAreKeptTogether()
    {
        addAll("pear", "apple", "pear", "pear");
        assertEquals("[apple, pear, pear, pear]", list.toString());
    }

    @Test
    public void testBinarySearchFindsEveryElement()
    {
        addAll("mango", "apple", "zebra", "kiwi", "banana", "peach", "fig");
        for (int i = 0; i < list.size(); i++)
        {
            assertEquals(i, list.binarySearch(list.get(i)));
        }
    }

    @Test
    public void testBinarySearchNotFoundGivesInsertionPoint()
    {
        addAll("apple", "banana", "kiwi", "mango");
        assertEquals(-1, list.binarySearch("aardvark"));   // before everything -> position 0
        assertEquals(-3, list.binarySearch("grape"));      // between banana and kiwi -> position 2
        assertEquals(-5, list.binarySearch("zucchini"));   // after everything -> position 4
        assertEquals(0, SortedList.positionOf(list.binarySearch("aardvark")));
        assertEquals(2, SortedList.positionOf(list.binarySearch("grape")));
        assertEquals(4, SortedList.positionOf(list.binarySearch("zucchini")));
    }

    @Test
    public void testPositionOfFound()
    {
        addAll("apple", "banana");
        assertEquals(1, SortedList.positionOf(list.binarySearch("banana")));
    }

    @Test
    public void testSingleElement()
    {
        list.add("m");
        assertEquals(0, list.binarySearch("m"));
        assertEquals(-1, list.binarySearch("a"));
        assertEquals(-2, list.binarySearch("z"));
    }

    @Test
    public void testClear()
    {
        addAll("a", "b");
        list.clear();
        assertTrue(list.isEmpty());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddNullRejected()
    {
        list.add(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSearchNullRejected()
    {
        list.binarySearch(null);
    }
}
