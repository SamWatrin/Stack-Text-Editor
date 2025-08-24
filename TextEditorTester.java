package assign06;

import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


/**
 * Tests for the TextEditor class.
 * 
 * @author CS 2420 course staff and Samantha Watrin
 * @version February 27, 2025
 */
public class TextEditorTester {
	private Edit[] mediumEdits;
	private TextEditor empty, small, medium;

	@BeforeEach
	public void setUp() throws Exception {
		empty = new TextEditor();
		small = new TextEditor();
		medium = new TextEditor();

		// Insert characters into a TextEditor.
		small.insert('e', 0);
		small.insert('l', 1);
		small.insert('l', 2);
		small.insert('h', 0); // <- Characters can be inserted at any valid index.
		small.insert('o', 4);
		// Now small should contain "hello".
		// Note that inserting at an invalid index will result in an exception.

		// Edit objects can also be made for testing the history method.
		mediumEdits = new Edit[29];
		for (int i = 0; i < 26; i++) {
			mediumEdits[i] = new Edit((char) ('a' + i), i);
			medium.insert((char) ('a' + i), i);
		}
		mediumEdits[26] = new Edit('3', 3);
		mediumEdits[27] = new Edit('3', 3);
		mediumEdits[28] = new Edit('3', 3);
		medium.insert('3', 3);
		medium.insert('3', 3);
		medium.insert('3', 3);
	}

	@Test
	public void testEmptytoString() {
		assertEquals("", empty.toString());
	}

	@Test
	public void testEmptyInsert() {
		empty.insert('Y', 0);
		assertEquals("Y", empty.toString());
	}

	@Test
	public void testEmptyInsertUndo() {
		empty.insert('Z', 0);
		empty.undo();
		assertEquals("", empty.toString());
	}

	@Test
	public void testEmptyInsertUndoRedo() {
		empty.insert('Z', 0);
		empty.undo();
		empty.redo();
		assertEquals("Z", empty.toString());
	}

	@Test
	public void testSmalltoString() {
		assertEquals("hello", small.toString());
	}

	@Test
	public void testSmallUndo() {
		small.undo();
		assertEquals("hell", small.toString());
	}

	@Test
	public void testSmallMultipleUndos() {
		small.undo();
		small.undo();
		small.undo();
		assertEquals("el", small.toString());
	}

	@Test
	public void testSmallInsert() {
		small.insert('4', 2);
		assertEquals("he4llo", small.toString());
		;
	}

	@Test
	public void testSmallMultipleRedos() {
		small.undo();
		small.undo();
		small.undo();
		small.redo();
		small.redo();
		assertEquals("hell", small.toString());
	}

	@Test
	public void testSmallRedoUndo() {
		small.undo();
		small.redo();
		small.undo();
		assertEquals("hell", small.toString());
	}

	@Test
	public void testSmallHistory() {
		Edit edit1 = new Edit('e', 0);
		Edit edit2 = new Edit('l', 1);
		Edit edit3 = new Edit('l', 2);
		Edit edit4 = new Edit('h', 0);
		Edit edit5 = new Edit('o', 4);
		Edit[] editList = { edit1, edit2, edit3, edit4, edit5 };
		boolean bool = true;
		for (int i = 0; i < editList.length; i++) {
			if (!(small.history().get(i).toString().equals(editList[i].toString())))
				bool = false;
		}
		assertTrue(bool);
	}
	
	@Test
	public void testSmallHistoryStateUnchanged() {
		small.undo();		
		small.undo();
		small.history();
		small.redo();
		small.redo();
		assertEquals("hello", small.toString());
		
	}

	@Test
	public void testMediumInsertFirstIndex() {
		medium.insert('5', 0);
		assertEquals("5abc333defghijklmnopqrstuvwxyz", medium.toString());

	}

	@Test
	public void testMediumInsertLastIndex() {
		medium.insert('5', 29);
		assertEquals("abc333defghijklmnopqrstuvwxyz5", medium.toString());

	}

	@Test
	public void testMediumRedoUndo() {
		medium.insert('5', 29);
		medium.undo();
		medium.redo();
		medium.undo();
		assertEquals("abc333defghijklmnopqrstuvwxyz", medium.toString());

	}

	@Test
	public void testMediumHistory() {
		boolean bool = true;
		for (int i = 0; i < mediumEdits.length; i++) {
			if (!(medium.history().get(i).toString().equals(mediumEdits[i].toString())))
				bool = false;
		}
		assertTrue(bool);

	}
	
	@Test
	public void testMediumHistoryStateUnchanged() {
		medium.history();
		assertEquals("abc333defghijklmnopqrstuvwxyz", medium.toString());

	}

	@Test
	public void testMediumHistorySize() {
		SinglyLinkedList<Edit> hist = medium.history();
		assertEquals(mediumEdits.length, hist.size());
	}

	@Test
	public void testMediumToSTring() {
		assertEquals("abc333defghijklmnopqrstuvwxyz", medium.toString());

	}
}