package assign06;

import static org.junit.jupiter.api.Assertions.*;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

/**
 * This class contains the testing for all methods in the LinkedListStack class.
 * @version - February 27, 2027
 * @author - Samantha Watrin
 */

class LinkedListStackTest {

	@Test
	public void testPushEmptyStack() {
		LinkedListStack<Integer> stack = new LinkedListStack<Integer>();
		stack.push(6);
		assertEquals(6, stack.pop());

	}

	@Test
	public void testPushCorrectlyOrdersStack() {
		LinkedListStack<Integer> stack = new LinkedListStack<Integer>();
		stack.push(6);
		stack.push(5);
		stack.push(3);
		stack.push(0);
		assertEquals(0, stack.pop());
		assertEquals(3, stack.pop());
		assertEquals(5, stack.pop());
		assertEquals(6, stack.pop());

	}

	@Test
	public void testClear() {
		LinkedListStack<Integer> stack = new LinkedListStack<Integer>();
		stack.push(6);
		stack.push(5);
		stack.push(3);
		stack.push(0);
		stack.clear();
		assertTrue(stack.isEmpty());

	}

	@Test
	public void testClearUpdatesSize() {
		LinkedListStack<Integer> stack = new LinkedListStack<Integer>();
		stack.push(6);
		stack.push(5);
		stack.push(3);
		stack.push(0);
		stack.clear();
		assertEquals(0, stack.size());
	}

	@Test
	public void testClearRemovesAllElements() {
		LinkedListStack<Integer> stack = new LinkedListStack<Integer>();
		stack.push(6);
		stack.push(5);
		stack.push(3);
		stack.push(0);
		stack.clear();
		assertThrows(NoSuchElementException.class, () -> stack.peek());

	}

	@Test
	public void testIsEmptyReturnsTrue() {
		LinkedListStack<Integer> stack = new LinkedListStack<Integer>();
		assertTrue(stack.isEmpty());

	}

	@Test
	public void testIsEmptyReturnsFalse() {
		LinkedListStack<Integer> stack = new LinkedListStack<Integer>();
		stack.push(5);
		assertFalse(stack.isEmpty());

	}

	@Test
	public void testPeekThrowsNoSuchElementException() {
		LinkedListStack<Integer> stack = new LinkedListStack<Integer>();
		assertThrows(NoSuchElementException.class, () -> stack.peek());

	}

	@Test
	public void testPeek() {
		LinkedListStack<Integer> stack = new LinkedListStack<Integer>();
		stack.push(6);
		stack.push(5);
		stack.push(3);
		stack.push(0);
		assertEquals(0, stack.peek());

	}

	@Test
	public void testPopThrowsNoSuchElementException() {
		LinkedListStack<Integer> stack = new LinkedListStack<Integer>();
		assertThrows(NoSuchElementException.class, () -> stack.pop());

	}

	@Test
	public void testPop() {
		LinkedListStack<Integer> stack = new LinkedListStack<Integer>();
		stack.push(6);
		stack.push(5);
		stack.push(3);
		stack.push(0);
		assertEquals(0, stack.pop());
		assertEquals(3, stack.pop());
		assertEquals(5, stack.pop());
		assertEquals(6, stack.pop());

	}

	@Test
	public void testPopUpdatesSize() {
		LinkedListStack<Integer> stack = new LinkedListStack<Integer>();
		stack.push(6);
		stack.push(5);
		stack.push(3);
		stack.push(0);
		stack.pop();
		stack.pop();
		assertEquals(2, stack.size());

	}

	@Test
	public void testSizeEmpyList() {
		LinkedListStack<Integer> stack = new LinkedListStack<Integer>();
		assertEquals(0, stack.size());

	}

	@Test
	public void testSize() {
		LinkedListStack<Integer> stack = new LinkedListStack<Integer>();
		stack.push(6);
		stack.push(5);
		stack.push(3);
		stack.push(0);
		assertEquals(4, stack.size());

	}

}
