// DictionaryEntryNotFoundException class which displays an error when an entry isn't present in the dictionary
public class DictionaryEntryNotFoundException extends Exception {
	
	// Method which allows for the exception to display a message
	public DictionaryEntryNotFoundException(String message) {
		
		// Returns a message in the console log when the error is executed
		super(message);
		
	}
	

}
