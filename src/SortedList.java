import java.util.ArrayList;

/**
 * The equivalent of an ArrayList of Strings that is always kept in ascending lexicographic
 * order (String.compareTo). A binary search that is implemented here, not taken from the Java
 * library, finds both the spot where a new element is inserted and the spot where a searched
 * element is, or would be.
 */
public class SortedList
{
    private final ArrayList<String> items = new ArrayList<>();

    /**
     * Binary search for a key in the sorted list.
     * <p>
     * Each step compares the key with the middle element and throws away the half of the
     * remaining range that cannot contain it. The result follows the same convention as
     * java.util.Collections.binarySearch:
     * <ul>
     *   <li>if the key is found, the index of the element (0 or more)</li>
     *   <li>if the key is not found, -(insertionPoint) - 1, where insertionPoint is the
     *       index the key would have if it were inserted (a negative number, so the two cases
     *       cannot be confused)</li>
     * </ul>
     *
     * @param key the String to look for
     * @return the index of key if present, otherwise -(insertionPoint) - 1
     * @throws IllegalArgumentException if key is null
     */
    public int binarySearch(String key)
    {
        if (key == null)
        {
            throw new IllegalArgumentException("key must not be null");
        }

        int low = 0;
        int high = items.size() - 1;

        while (low <= high)
        {
            int mid = (low + high) >>> 1;
            int cmp = items.get(mid).compareTo(key);

            if (cmp < 0)
            {
                low = mid + 1;      // key is in the upper half
            }
            else if (cmp > 0)
            {
                high = mid - 1;     // key is in the lower half
            }
            else
            {
                return mid;         // found it
            }
        }
        return -(low + 1);          // not found: low is where it belongs
    }

    /**
     * Converts a result of {@link #binarySearch(String)} into the position where the key is,
     * or where it would be inserted.
     *
     * @param searchResult a value returned by binarySearch
     * @return the index of the element if it was found, otherwise the insertion point
     */
    public static int positionOf(int searchResult)
    {
        return searchResult >= 0 ? searchResult : -(searchResult + 1);
    }

    /**
     * Adds a String at the position that keeps the list in ascending order.
     * Duplicates are allowed and are placed next to each other.
     *
     * @param s the String to add
     * @return the index at which the String was inserted
     * @throws IllegalArgumentException if s is null
     */
    public int add(String s)
    {
        int position = positionOf(binarySearch(s));
        items.add(position, s);
        return position;
    }

    /**
     * @param index the position of the element (0 is the smallest)
     * @return the element at that position
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    public String get(int index)
    {
        return items.get(index);
    }

    /** @return the number of elements in the list */
    public int size()
    {
        return items.size();
    }

    /** @return true if the list has no elements */
    public boolean isEmpty()
    {
        return items.isEmpty();
    }

    /** Removes every element. */
    public void clear()
    {
        items.clear();
    }

    /** @return the list as text, for example [apple, banana, cherry] */
    @Override
    public String toString()
    {
        return items.toString();
    }
}
