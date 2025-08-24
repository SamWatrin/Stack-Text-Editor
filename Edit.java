package assign06;

/**
 * Represents an insertion of one character at a specified position in a text string.
 * The insertion can be reverted after applying.
 * 
 * @author CS 2420 course staff
 * @version February 20, 2025
 */
public class Edit {
	private char character;
	private int position;
	private boolean applied;

	/**
	 * Constructs an edit representing an insertion of one character.
	 * 
	 * @param character - character to be inserted
	 * @param position - to insert the character in a string
	 */
	public Edit(char character, int position) {
		this.character = character;
		this.position = position;
		applied = false;
	}
	
	/**
	 * Applies the edit to a given StringBuilder to insert one character.
	 * 
	 * @param textString - a StringBuilder to modify
	 */
	public void apply(StringBuilder textString) {
		textString.insert(position, character);
		applied = true;
	}
	
	/**
	 * Reverses an edit on a given StringBuilder. This is intended for working with the
	 * same StringBuilder that was passed to apply, but is not required.
	 * If the edit was not previously applied, or was previously reverted without re-applying,
	 * this method has no effect.
	 * 
	 * @param textString - a StringBuilder to modify
	 */
	public void revert(StringBuilder textString) {
		if(applied)
			textString.deleteCharAt(position);
		applied = false;
	}
	
	/**
	 * Gets a textual representation of the edit, which is helpful for testing.
	 * 
	 * @return a String representation of the edit
	 */
	public String toString() {
		return "insert " + character + " at " + position;
	}
}