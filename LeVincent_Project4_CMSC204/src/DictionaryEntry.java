
public class DictionaryEntry {

	// String variable word declared to store a word inputed by the user
	public String word;
	// Int variable frequency declared to store the amount of times the word occurs
	public int frequency;
	
	// DictionaryEntry constructor method which creates instance variables for the variables word and frequency
	public DictionaryEntry(String word) {
		
		// Instance variable word set with inputed string word, set to all lower cased
		this.word = word.toLowerCase();
		// Instance variable frequency is initialized with one
		this.frequency = 1;
		
	}
	
	// Get method getWord which returns the current value of word
	public String getWord() {
		
		return word;
		
	}
	
	// Get method getFrequency which returns the current value of frequency
	public int getFrequency() {
		
		return frequency;
		
	}
	
	// incrementFrequency method which increases the value of frequency by one when called for execution
	public void incrementFrequency() {
		
		frequency++;
		
	}
	
	// Int method hashCode which returns the total ASCII value of a word in numeric value
	public int hashCode() {
		
		return word.hashCode();
		
	}
	
	// Boolean method equals which checks if an object equals to a specific word inputed by the user into the dictionary
	public boolean equals(Object object) {
		
		// If statement checking if the current object parameter is equal to its instance
		if(object == this) {
			// If true, the method returns true
			return true;
		}
		
		// If statement which checks if the object parameter isn't an instance of the DictionaryEntry object
		if((object instanceof DictionaryEntry) == false) {
			// If statement is true, the boolean method returns false
			return false;
		}
		
		// DictionaryEntry object otherEntry initialized with the object parameter as its individual DictionaryEntry object
		DictionaryEntry otherEntry = (DictionaryEntry) object;
		
		// The boolean method then returns the value if the instance variable word equals to the word store in otherEntry (returns true or false)
		return this.word.equals(otherEntry.word);
		
	}
	
	// String method toString which returns all elements together as one string value
	public String toString() {
		
		// The method returns a combination of a word and its frequency in parentheses, returned as one whole string value
		return word + " (" + frequency + ")";
		
	}
	
	
}
