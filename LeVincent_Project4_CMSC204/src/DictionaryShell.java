import java.util.Scanner;
import java.io.FileNotFoundException;

public class DictionaryShell {

	public static void main(String args[]) {
		
		// Scanner object for user input.
		Scanner scannerInput = new Scanner(System.in);
		
		// DictionaryBuilder object dict declared but not yet initialized.
		DictionaryBuilder dict;
		
		// Try method which attempts to open the DictionaryBuilder object containing multiple entries, each entry containing an index.
		try {
			
			// Command Line Argument section
			// If statement which checks if the length of args from the void main method is greater than zero (Indicating that there have been entries added).
			if(args.length > 0) {
				
				// If true, a new DictionaryBuilder object "dict" is initialized with the current fist index value of args.
				dict = new DictionaryBuilder(args[0]);
				// Program prints out the current first index of args. 
				System.out.println(args[0]);
				
			}
			// Otherwise the program will notify the user that there are no entries added. 
			else {
				// Object constructor parameter with 1000 to multiply with the load factor 0.6, to adjust for the next prime number during hashing.
				dict = new DictionaryBuilder(1000);
				// Program prints that the current dictionary is empty. 
				System.out.println("Empty dictionary");
			}
			
		}
		// Catch method which gathers the FileNotFoundException if the file has not been located.
		catch (FileNotFoundException fnfe) {
			
			// Prints an error message in the console log while returning a void type to end the method.
			System.out.println("Error: " + fnfe.getMessage());
			return;
			
		}
		
		// Outputs provided by the example in the directions
		System.out.println("Welcome to the Dictionary Builder CLI");
		System.out.println("Available commands: add <word> , delete <word>, search <word>, list, stats, exit");
		
		// While the program is running (after checking if the dictionary exists and has entries, the following code inside the while loop executes.
		while(true) {
			
			System.out.println("> ");
			// String variable commandLineInput which gathers the user's input to add into the dictionary entry's linked list.
			String commandLineInput = scannerInput.nextLine().trim();
			
			// If statement which checks if the commandLineInput value is empty.
			if(commandLineInput.isEmpty() == true) {
				// If true, the program will break away and continue with the rest of the loop.
				continue;
			}
			
			// String array "parts" which takes the string input based on the user's input and divides each character as its own index.
			String[] parts = commandLineInput.split("\\s+");
			
			// String variable commandInput which takes the entire value of parts and converts all characters to lower case letters.
			String commandInput = parts[0].toLowerCase();
			
			// Try method which allows the program to attempt executing specific bodies of code. 
			try {
				
				// Switch case method which allows the user to input different commands contained within the "commandInput" variable to determine what action will be executed by the user in the dictionary linked list.
				switch(commandInput) {
					// Add scenario which allows the user to add words into the dictionary (When the user inputs "add" as its commandInput value). 
					case "add":
						
						// If statement which checks if the length of parts is less than two.
						if(parts.length < 2) {
							// If true, the program will notify the user that a word is going to be added. 
							System.out.println("add <word>");
						}
						else {
							// Otherwise the value of the second index from parts is added into the dictionary builder object dict.
							dict.addWord(parts[1]);
							// Program prints that the current value of the second index from parts has been added into dict.
							System.out.println("\"" + parts[1] + "\" added.");
						}
						
						// Ends from the add scenario. 
						break;
					
					// Search scenario allowing for the user to search for specific words that are present in the dictionary (When the user inputs "search" as its commandInput value).
					case "search": 
						
						// If statement which checks if the length of parts is less than two. 
						if(parts.length < 2) {
							// If true, the program will notify the user that a word is going to be searched for in the dictionary.
							System.out.println("search <word>");
						}
						else {
							// Otherwise, an frequency counter int variable "dictionaryFequency" gathers the frequency of a specific value at the second index of parts to see how often the value occurs in the dictionary.
							int dictionaryFrequency = dict.getFrequency(parts[1]);
							// Program will print out how many times the word has been located in the dictionary to the console log. 
							System.out.println(dictionaryFrequency + " instances of  \"" + parts[1] + "\" found.");
						}
						
						// Ends from the search scenario.
						break;
					
					// Delete scenario allowing the user to delete specific words that are present in the dictionary (When the user inputs "delete" as its commandInput value).
					case "delete":
						
						// If statement which checks if the length of parts is less than two.
						if(parts.length < 2) {
							// If true, the program will notify the user that a word is going to get deleted.
							System.out.println("delete <word>");
						}
						else {
							// Otherwise the removeWord function is executed with the word in the second index of parts being removed from the dictionary
							dict.removeWord(parts[1]);
							// Program notifies that the selected word has been deleted from the dictionary in the console log
							System.out.println("\"" + parts[1] + "\" deleted.");
						}
						
						// Ends from the delete scenario.
						break;
						
					// List scenario allowing the user to create a list of all words present (When the user inputs "list" as its commandInput value)
					case "list":
						
						// For loop which increments through all words present in the dictionary, gathered by the getAllWords function
						for(String word : dict.getAllWords()) {
							// All words are printed in the console log as each word is incremented
							System.out.println(word);
						}
						
						// Ends from the list scenario
						break;
						
					// Stats scenario allowing the user to print the frequency of words and the load factor (WHen the user inputs "stats" as the commandLine input)
					case "stats":
						
						// Prints out the total amount of words in the console log using the getTotalWordCount method
						System.out.println("Total words: " + dict.getTotalWordCount());
						// Prints the total amount of unique words in the console log using the getUniqueWordCount method
						System.out.println("Total unique words: " + dict.getUniqueWordCount());
						// Prints the approximate load factor using the getEstimatedLoadFactor method
						System.out.println("Estimated load factor: " + dict.getEstimatedLoadFactor());
						
						// Ends from the stats scenario.
						break;
						
					// Exist scenario which allows the user to quit a specific action (When the user inputs "exit" as the commandLine input)
					case "exit":
						// Prints that the action will be halted in the console log
						System.out.println("Quiting...");
						// scannerInput.close();
						
						// Ends from exit scenario.
						return;
						
					// Default scenario where none of the switch case scenarios have been matched
					default:
						// COnsole log prints that the command is unknown and a different command must be input
						System.out.println("Unknown command, please try again.");
				}
				
			} 
			// Catch method which gathers errors based on the removeWord function from the "delete" switch case scenario. 
			catch(DictionaryEntryNotFoundException denfe) {
				// Gathers message from the DictionaryEntryNotFoundException and prints in the console log
				System.out.println(denfe.getMessage());
			}
			
		}
		
	}
	
	
}
