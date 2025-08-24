package assign06;


/**
 * Simulates the edit, undo, and redo functionality of a text editor. Edit
 * updates the current string and the stack of undo actions. Undo reverses the
 * most recent edit and updates the redo stack. Redo re-applies the last undone
 * edit and updates the undo stack.
 * 
 * @author CS 2420 course staff and ***FILL IN STUDENT NAME***
 * @version ***FILL IN DATE***
 */
public class TextEditor {
	private StringBuilder text;
	private Stack<Edit> undoStack;
	private Stack<Edit> redoStack;
	private SinglyLinkedList<Edit> reversedHistory;

	/**
	 * Constructs a text editor with empty text and undo/redo stacks.
	 */
	public TextEditor() {
		text = new StringBuilder();
		undoStack = new LinkedListStack<Edit>();
		redoStack = new LinkedListStack<Edit>();
		reversedHistory = new SinglyLinkedList<Edit>();
	}

	/**
	 * Inserts one character at a specified position in the text. Note that this
	 * will result in an exception if the index is not valid, but you do not need to
	 * handle or check for this situation in the method.
	 * 
	 * @param character to insert
	 * @param position  in string at which to insert
	 */
	public void insert(char character, int position) {
		Edit edit = new Edit(character, position);
		undoStack.push(edit);
		reversedHistory.insertFirst(edit);
		edit.apply(text);
	}

	/**
	 * Undoes the one edit that has been applied to the text. This is done in the
	 * reverse of the order in which they were applied.
	 */
	public void undo() {
		Edit edit = undoStack.pop();
		edit.revert(text);
		redoStack.push(edit);
	}

	/**
	 * Re-applies one edit that was previously undone. This is done in the reverse
	 * of the order in which they were undone.
	 */
	public void redo() {
		Edit edit = redoStack.pop();
		undoStack.push(edit);
		edit.apply(text);

	}

	/**
	 * Gets a list of edits representing the history of the text edits. The state of
	 * the object after calling this method must be exactly the same as before.
	 * Edits are ordered from oldest to newest.
	 * 
	 * @return list of Edits in the order in which they were applied
	 */
	public SinglyLinkedList<Edit> history() {
		SinglyLinkedList<Edit> history = new SinglyLinkedList<Edit>();
		for(int i = 0; i< reversedHistory.size(); i++) {
			history.insertFirst(reversedHistory.get(i));
		}
		return history;
		

	}

	

	/**
	 * Gets the text being held in the editor.
	 * 
	 * @return a string representing the text in the editor
	 */
	public String toString() {
		return text.toString();
	}
}