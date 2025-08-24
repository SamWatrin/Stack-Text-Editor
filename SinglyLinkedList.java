
package assign06;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Contains the instance methods and variables for the SinglyLinkedList generic
 * class, this class implements the List interface, and represents a singly
 * linked list. Also contains the nested classes for Node and Iterator.
 * 
 * @param <T> -Type of the linked list
 * @version - February 27, 2025
 * @author - Samantha Watrin
 */
public class SinglyLinkedList<T> implements List<T> {
	/**
	 * Node class, makes up the items in the LinkedList
	 * 
	 * @param <T> Type of the Linked List and type of the Nodes
	 */
	private static class Node<T> {
		public T element;
		public Node<T> next;

		/**
		 * Node constructor that sets the element to data and the next reference to the
		 * next Node.
		 * 
		 * @param data - Element represented by the Node
		 * @param next - Next Node in the list
		 */
		Node(T data, Node<T> next) {
			this.element = data;
			this.next = next;
		}

	}

	Node<T> head;
	private int size;

	/**
	 * Constructs an empty SinglyLinkedList with size 0
	 */
	public SinglyLinkedList() {
		this.size = 0;
	}

	/**
	 * Removes all of the elements from the list. O(1) for a singly-linked list.
	 */
	@Override
	public void clear() {
		head = null;
		size = 0;
	}

	/**
	 * Deletes and returns the element at a specific position in the list. O(N) for
	 * a singly-linked list.
	 * 
	 * @param index - the specified position
	 * @return the element at the position
	 * @throws IndexOutOfBoundsException if index is out of range (index < 0 ||
	 *                                   index >= size())
	 */
	@Override
	public T delete(int index) throws IndexOutOfBoundsException {
		if (index < 0 || index >= size)
			throw new IndexOutOfBoundsException();
		if (index == 0) {
			T first = deleteFirst();
			return first;
		} else {
			Node<T> current = head;
			for (int i = 0; i < index - 1; i++) {
				current = current.next;
			}
			T element = current.element;
			current.next = current.next.next;
			size--;
			return element;

		}
	}

	/**
	 * Deletes and returns the first element from the list. O(1) for a singly-linked
	 * list.
	 * 
	 * @return the first element
	 * @throws NoSuchElementException if the list is empty
	 */
	@Override
	public T deleteFirst() throws NoSuchElementException {
		if (size == 0)
			throw new NoSuchElementException();
		T element = head.element;
		head = head.next;
		size--;
		return element;

	}

	/**
	 * Gets the element at a specific position in the list. O(N) for a singly-linked
	 * list.
	 * 
	 * @param index - the specified position
	 * @return the element at the position
	 * @throws IndexOutOfBoundsException if index is out of range (index < 0 ||
	 *                                   index >= size())
	 */

	@Override
	public T get(int index) throws IndexOutOfBoundsException {
		if (index < 0 || index >= size)
			throw new IndexOutOfBoundsException();
		Node<T> current;
		current = head;
		for (int i = 0; i < index; i++) {
			current = current.next;
		}
		return current.element;
	}

	@Override
	public T getFirst() throws NoSuchElementException {
		if (size == 0)
			throw new NoSuchElementException();
		return head.element;
	}

	/**
	 * Determines the index of the first occurrence of the specified element in the
	 * list, or -1 if this list does not contain the element. O(N) for a
	 * singly-linked list.
	 * 
	 * @param element - the element to search for
	 * @return the index of the first occurrence; -1 if the element is not found
	 */
	@Override
	public int indexOf(T element) {
		Node<T> current;
		current = head;
		for (int i = 0; i < size; i++) {
			if (current.element == element)
				return i;
			current = current.next;
		}
		return -1;
	}

	/**
	 * Inserts an element at a specific position in the list. O(N) for a
	 * singly-linked list.
	 * 
	 * @param index   - the specified position
	 * @param element - the element to add
	 * @throws IndexOutOfBoundsException if index is out of range (index < 0 ||
	 *                                   index > size())
	 */

	@Override
	public void insert(int index, T element) throws IndexOutOfBoundsException {
		if (index < 0 || index > size)
			throw new IndexOutOfBoundsException();
		if (index == 0) {
			insertFirst(element);
		} else {
			Node<T> current = head;
			for (int i = 0; i < index - 1; i++) {
				current = current.next;
			}
			Node<T> newNode = new Node<T>(element, current.next);
			current.next = newNode;
			size++;

		}

	}

	/**
	 * Inserts an element at the beginning of the list. O(1) for a singly-linked
	 * list.
	 * 
	 * @param element - the element to add
	 */
	@Override
	public void insertFirst(T element) {
		Node<T> newNode = new Node<T>(element, head);
		head = newNode;
		size++;
	}

	/**
	 * Gets an iterator for the list.
	 * 
	 * @return an iterator over the elements in the list in proper sequence (from
	 *         first element to last element)
	 */
	@Override
	public Iterator<T> iterator() {
		return new SinglyLinkedListIterator();
	}

	/**
	 * Indicates whether the list contains any elements. O(1) for a singly-linked
	 * list.
	 * 
	 * @return true if the list contains no elements; false, otherwise
	 */
	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	/**
	 * Determines the number of elements in the list. O(1) for a singly-linked list.
	 * 
	 * @return the number of elements in the list
	 */
	@Override
	public int size() {
		return size;
	}

	/**
	 * Generates an array containing all of the elements in the list in proper
	 * sequence (from first element to last element). O(N) for a singly-linked list.
	 * 
	 * @return an array containing all of the elements in the list, in order
	 */
	@SuppressWarnings("unchecked")
	@Override
	public T[] toArray() {
		Object[] arr = new Object[size];
		T[] typeArray = (T[]) arr;
		Node<T> current = head;
		for (int i = 0; i < size; i++) {
			typeArray[i] = current.element;
			current = current.next;
		}

		return typeArray;
	}

	/**
	 * Iterator class for the SinglyLinkedList, implements the Iterator Interface
	 */
	private class SinglyLinkedListIterator implements Iterator<T> {
		private Node<T> current;
		private boolean removable;
		private Node<T> prev;
		private Node<T> next;

		/**
		 * Constructs a new SinglyLinkedListIterator, setting next to head, current and
		 * prev to null, and removable to false.
		 */
		public SinglyLinkedListIterator() {
			next = head;
			current = null;
			removable = false;
			prev = null;

		}

		@Override
		/**
		 * Says whether the list has a next element
		 * 
		 * @return - true if there is a next element, false if not
		 */
		public boolean hasNext() {
			return next != null;
		}

		/**
		 * Advances the iterator, sets removable to True
		 * 
		 * @return T - the element of the next item
		 */
		@Override
		public T next() {
			if (!hasNext()) {
				throw new NoSuchElementException();
			}
			prev = current;
			current = next;
			next = next.next;
			removable = true;
			return current.element;
		}

		/**
		 * Removes the last item returned by next. Can only be called if next has been
		 * called immediately prior.
		 */
		public void remove() {
			if (!removable) {
				throw new IllegalStateException();
			}
			if (prev == null) {
				head = next;
			} else {
				prev.next = next;
			}
			current = prev;
			removable = false;
			size--;

		}

	}
}
