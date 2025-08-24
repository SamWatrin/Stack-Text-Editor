package assign06;

import java.util.NoSuchElementException;

/**
 * Class contains instance methods and variables for a Stack backed by a
 * SinglyLinkedList. Implements the Stack interface.
 * 
 * @param <T> - Type of the LinkedListStack
 * @author- Samantha Watrin
 * @version -
 */
public class LinkedListStack<T> implements Stack<T> {

	private SinglyLinkedList<T> linkedList;

	/**
	 * Constructs an empty LinkedListStack
	 */
	public LinkedListStack() {
		linkedList = new SinglyLinkedList<T>();
	}

	/**
	 * Removes all of the elements from the stack.
	 */
	@Override
	public void clear() {
		linkedList.clear();

	}

	/**
	 * Answers whether the stack is empty or contains elements.
	 * 
	 * @return true if the stack contains no elements; false, otherwise.
	 */
	@Override
	public boolean isEmpty() {
		return linkedList.isEmpty();
	}

	/**
	 * Returns, but does not remove, the element at the top of the stack.
	 * 
	 * @return the element at the top of the stack
	 * @throws NoSuchElementException if the stack is empty
	 */
	@Override
	public T peek() throws NoSuchElementException {
		return linkedList.getFirst();
	}

	/**
	 * Returns and removes the item at the top of the stack.
	 * 
	 * @return the element at the top of the stack
	 * @throws NoSuchElementException if the stack is empty
	 */
	@Override
	public T pop() throws NoSuchElementException {
		return linkedList.deleteFirst();
	}

	/**
	 * 
	 * Adds a given element to the stack, putting it at the top of the stack.
	 * 
	 * @param element - the element to be added
	 */
	@Override
	public void push(T element) {
		linkedList.insertFirst(element);

	}

	/**
	 * Gets the number of elements in the stack.
	 * 
	 * @return the number of elements in the stack
	 */
	@Override
	public int size() {
		return linkedList.size();
	}

}