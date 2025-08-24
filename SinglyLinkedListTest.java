package assign06;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;


class SinglyLinkedListTest {

	@Test
	void testConstructorCreatesEmptyList() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		assertEquals(0, intList.size());
	}

	@Test
	void testDeleteFirstThrowsNoSuchElementException() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		assertThrows(NoSuchElementException.class, () -> intList.deleteFirst());
	}

	@Test
	void testDeleteThrowsNoSuchElementExceptionTooLargeIndex() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		assertThrows(IndexOutOfBoundsException.class, () -> intList.delete(1));
	}

	@Test
	public void testDeleteThrowsNoSuchElementExceptionTooSmallIndex() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		assertThrows(IndexOutOfBoundsException.class, () -> intList.delete(-1));
	}

	@Test
	public void testDelete() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		intList.delete(1);
		Integer[] arr = { 6, 3 };
		assertTrue(Arrays.equals(arr, intList.toArray()));

	}

	@Test
	public void testDeleteFirstElement() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		intList.delete(0);
		Integer[] arr = { 5, 3 };
		assertTrue(Arrays.equals(arr, intList.toArray()));

	}

	@Test
	public void testDeleteLastElement() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		intList.delete(2);
		Integer[] arr = { 6, 5 };
		assertTrue(Arrays.equals(arr, intList.toArray()));

	}

	@Test
	public void testDeleteUpdatesSize() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		intList.delete(2);
		assertEquals(2, intList.size());

	}

	@Test
	public void testGetThrowsIndexOutOfBoundsExceptionIndexTooSmall() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		assertThrows(IndexOutOfBoundsException.class, () -> intList.get(-1));
	}

	@Test
	public void testGetThrowsIndexOutOfBoundsExceptionIndexTooLarge() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		assertThrows(IndexOutOfBoundsException.class, () -> intList.get(3));
	}

	@Test
	public void testGet() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		assertEquals(5, intList.get(1));

	}

	@Test
	public void testGetFirstElement() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		assertEquals(6, intList.get(0));

	}

	@Test
	public void testGetFirstThrowsNoSuchElementException() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		assertThrows(NoSuchElementException.class, () -> intList.getFirst());
	}

	@Test
	public void testIndexOfElementExists() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		assertEquals(1, intList.indexOf(5));

	}

	@Test
	public void testIndexOfElementDoesntExist() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		assertEquals(-1, intList.indexOf(25));

	}

	@Test
	public void testIndexOfFirsElement() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		assertEquals(0, intList.indexOf(6));

	}

	@Test
	public void testIndexOfEmptyList() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		assertEquals(-1, intList.indexOf(6));

	}

	@Test
	public void testInsertThrowsIndexOutOfBoundsExceptionTooLargeIndex() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		assertThrows(IndexOutOfBoundsException.class, () -> intList.insert(1, 5));

	}

	@Test
	public void testInsertThrowsIndexOutOfBoundsExceptionTooSmallIndex() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		assertThrows(IndexOutOfBoundsException.class, () -> intList.insert(-1, 5));

	}

	@Test
	public void testInsertCorrectOrdering() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insert(0, 0);
		intList.insert(1, 10);
		intList.insert(2, 5);
		Integer[] arr = { 0, 10, 5 };
		assertTrue(Arrays.equals(arr, intList.toArray()));

	}

	@Test
	public void testInsertFirstItem() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insert(0, 0);
		intList.insert(1, 10);
		intList.insert(2, 5);
		intList.insert(0, 10);
		Integer[] arr = { 10, 0, 10, 5 };
		assertTrue(Arrays.equals(arr, intList.toArray()));

	}

	@Test
	public void testInsertLastItem() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insert(0, 0);
		intList.insert(1, 10);
		intList.insert(2, 5);
		intList.insert(2, 10);
		Integer[] arr = { 0, 10, 10, 5 };
		assertTrue(Arrays.equals(arr, intList.toArray()));

	}

	@Test
	public void testInsertFirstEmptyList() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		assertEquals(3, intList.getFirst());

	}

	@Test
	public void testInsertFirstMaintainsOrdering() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(34);
		intList.insertFirst(54);
		assertEquals(54, intList.getFirst());

	}

	@Test
	public void testSize() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		assertEquals(3, intList.size());

	}

	@Test
	public void testSizeEmpty() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		assertEquals(0, intList.size());

	}

	@Test
	public void testIsEmptyReturnsFalse() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		assertFalse(intList.isEmpty());

	}

	@Test
	public void testIsEmptyReturnsTrue() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		assertTrue(intList.isEmpty());

	}

	@Test
	public void testClearResetsSize() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		intList.clear();
		assertEquals(0, intList.size());

	}

	@Test
	public void testClear() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		intList.clear();
		Integer[] arr = {};
		assertTrue(Arrays.equals(arr, intList.toArray()));

	}

	@Test
	public void testToArray() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		Integer[] arr = { 6, 5, 3 };
		assertTrue(Arrays.equals(arr, intList.toArray()));

	}

	@Test
	public void testToArrayEmpty() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		Integer[] arr = {};
		assertTrue(Arrays.equals(arr, intList.toArray()));

	}

	@Test
	public void testIteratorHasNextEmptyList() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		Iterator<Integer> iterator = intList.iterator();
		assertFalse(iterator.hasNext());

	}

	@Test
	public void testIteratorHasNextFullList() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		Iterator<Integer> iterator = intList.iterator();
		assertTrue(iterator.hasNext());

	}

	@Test
	public void testIteratorHasNextEndOfList() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		Iterator<Integer> iterator = intList.iterator();
		iterator.next();
		iterator.next();
		iterator.next();
		assertFalse(iterator.hasNext());

	}

	@Test
	public void testIteratorThrowsNoSuchElementException() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		Iterator<Integer> iterator = intList.iterator();
		assertThrows(NoSuchElementException.class, () -> iterator.next());

	}

	@Test
	public void testIteratorNext() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		Iterator<Integer> iterator = intList.iterator();
		assertEquals(6, iterator.next());
		assertEquals(5, iterator.next());
		assertEquals(3, iterator.next());

	}

	@Test
	public void testRemoveMiddleOfList() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		Iterator<Integer> iterator = intList.iterator();
		assertEquals(6, iterator.next());
		iterator.next();
		iterator.remove();
		assertEquals(3, iterator.next());

	}

	@Test
	public void testRemoveHead() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		Iterator<Integer> iterator = intList.iterator();
		iterator.next();
		iterator.remove();
		assertEquals(5, iterator.next());
		assertEquals(3, iterator.next());

	}

	@Test
	public void testRemoveThrowsIllegalStateException() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		Iterator<Integer> iterator = intList.iterator();
		iterator.next();
		iterator.remove();
		assertThrows(IllegalStateException.class, () -> iterator.remove());

	}

	@Test
	public void testRemoveLastElement() {
		SinglyLinkedList<Integer> intList = new SinglyLinkedList<Integer>();
		intList.insertFirst(3);
		intList.insertFirst(5);
		intList.insertFirst(6);
		Iterator<Integer> iterator = intList.iterator();
		iterator.next();
		iterator.next();
		iterator.next();
		iterator.remove();
		assertEquals(2, intList.size());

	}

}
