import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;

public class DictionaryBuilder {

	// entryTable variable created as a LinkedList
	public LinkedList<DictionaryEntry>[] entryTable;
	// int variable totalWordCount which keeps count of the total amount of words
	public int totalWordCount;
	// int variable uniqueWordCount which keeps track of the amount of unique words
	public int uniqueWordCount;
	// double variable loadFactor, initialized with 0.6 to be the default loadFactor value
	public double loadFactor = 0.6;
	
	// Get method which gathers the estimated load factor.
	public double getEstimatedLoadFactor() {
		
		// Method returns a double value of uniqueWordCount divided by the length of the linked list entryTable
		return (double) uniqueWordCount / entryTable.length;
		
	}
	
	// Get method which returns the total amount of words present in the dictionary
	public int getTotalWordCount() {
		// returns the current value of the int variable totalWordCount
		return totalWordCount;
	}
	
	// Get method returning the total amount of unique words in the dictionary
	public int getUniqueWordCount() {
		// Returns the current value of the int variable uniqueWordCount
		return uniqueWordCount;
	}
	
	// Int method findNextPrime which finds the next prime integer value after calculating it based on the 4k + 3 prime factor
	public int findNextPrime(int n) {
		
		// While loop which checks if the program is currently running
		while(true) {
			
			// If statement which checks if the inputed number vale from the isPrime method and if the current number (n) when dividing by the modulus of 4 will return three
			if(isPrime(n) && n % 4 == 3) {
				// If true, the current value of the parameter n is returned
				return n;
			}
			
			// Then the value of n is incremented
			n++;
			
		}
		
	}
	
	// Boolean method isPrime which checks if the number inputed into the parameter n is a prime number
	public boolean isPrime(int n) {
		
		// If statement which checks if the inputed number is less than or equal to one
		if(n <= 1) {
			// If true, the method returns false
			return false;
		}
		
		// If statement which checks if the inputed number is less than or equal to three
		if(n <= 3) {
			// If true, the method returns true
			return true;
		}
		
		// If statement which checks if the inputed number divided by the modulus of 2 or 3 is equal to zero
		if(n % 2 == 0 || n % 3 == 0) {
			// If either are true, the method will return false
			return false;
		}
		
		// For loop which increments through each number incremented by 6 and starting from 5 due to the previous if statements which check if the number is less than or equal to 3 (and less than 3, indicating that no number can be less than three)
		for(int i = 5; i * i <= n; i += 6) {
			// If statement which checks if the current inputed number value divided by the modulus of the current index or index + 2 is equal to zero
			if(n % i == 0 || n % (i + 2) == 0) {
				// If either is true, the method will return false
				return false;
			}
		}
		
		// Otherwise, the method will return true
		return true;
		
	}
	
	// String method cleanWord which takes a string parameter wordInput to convert all letters to lower case
	public String cleanWord(String wordInput) {
		// Method returns the inputed word stored in wordInput as a lower case string and no spaces
		return wordInput.toLowerCase().replaceAll("[^a-z]", "");
		
	}
	
	// Int method has which returns the hash code of each word inputed into the dictionary
	public int hash(String wordInput) {
		
		// Method returns the mathematical ASCII value of the word divided by the modulus of the length of the entryTable linked list
		return Math.abs(wordInput.hashCode()) % entryTable.length;
		
	}
	
	// addWord method which allows the user to add a word into the dictionary
	public void addWord(String wordInput) {
		
		// String variable "cleanedWord" which contains the inputed word after running through the cleanWord method (lowercased the inputed word and replaced all spaces)
		String cleanedWord = cleanWord(wordInput);
		
		// If statement which checks if the current value of cleanedWord is empty
		if(cleanedWord.isEmpty() == true) {
			// If true, a void return type is returned which terminates the method.
			return;
			// return null;
		}
		
		// Int variable "index" which gathers the current hashed value of the value contained in cleanedWord
		int index = hash(cleanedWord);
		// DictionaryEntry object selectedEntry which creates an object containing the value of cleanedWord
		DictionaryEntry selectedEntry = new DictionaryEntry(cleanedWord);
		// DictionaryEntry object foundEntry which gathers current value the selectedEntry object based on the index of the entryTable after executing the find method
		DictionaryEntry foundEntry = entryTable[index].find(selectedEntry);
		
		// The total word count is incremented by one
		totalWordCount++;
		
		// If statement which checks if the value of foundEntry isn't null
		if(foundEntry != null) {
			// If true, the object foundEntry is executed with the incrementFrequency method, incremented the count of words
			foundEntry.incrementFrequency();
		}
		else {
			
			// Otherwise, the value of selectedEntry object is added into an index of entryTable through the add method
			entryTable[index].add(selectedEntry);
			// And the unique word count is incremented
			uniqueWordCount++;
			
		}
		
	}
	
	// Int method getFrequency which returns the frequency of a word occurring in a dictionary
	// Note: I initially struggled with this method as I thought it required throwing a DictionaryEntryNotFoundException, but the JUnit tests and GUI driver class did not require it
	public int getFrequency(String wordInput) {
		
		// Int variable index which gathers the hash value of an inputed word
		int index = hash(wordInput);
		// DictionaryEntry object foundEntry which gathers a value from a specific index of entryTableand creates a new DictionaryEntry object with the inputed word
		DictionaryEntry foundEntry = entryTable[index].find(new DictionaryEntry(wordInput));
		
		// If statement which checks if foundEntry is null
		if(foundEntry == null) {
			// If true, the int method returns zero
			return 0;
			
			
			// Removed the exception handling because the JUnit test does not require an exception to be thrown or handled. 
			/**
			try {
				throw new DictionaryEntryNotFoundException(wordInput + " not found");
			}
			catch(DictionaryEntryNotFoundException denfe) {
				System.out.println("Empty entry, entry cannot be found.");
				denfe.printStackTrace();
			}
			*/
			
			// throw new DictionaryEntryNotFoundException(wordInput + " not found");
		}
		
		// Otherwise, the int method returns the frequency rate of a word stored in foundEntry
		return foundEntry.getFrequency();
		
	}
	
	// Boolean method removeWord which removes a word from a dictionary and throws a DictionaryEntryNotFoundException if the word selected for removal does not exist in the dictionary
	public boolean removeWord(String wordInput) throws DictionaryEntryNotFoundException {
		
		// Int variable index which gathers the hash value of an inputed word
		int index = hash(wordInput);
		
		// Boolean method removed initialized with the selected word from an index of entryTable, then storing either a true or false value
		boolean removed = entryTable[index].remove(new DictionaryEntry(wordInput));
		
		// If statement which checks if the current value of removed is false
		if(removed == false) {
			// If true (indicating that removed is equal to false), a DictionaryEntryNotFoundException is thrown, indicating the word has not been found, message given from the DictionaryEntryNotFoundException class
			throw new DictionaryEntryNotFoundException(wordInput + " not found");
		}
		
		// The unique word counter is decremented
		uniqueWordCount--;
		
		// The boolean method will return true after all operations from the boolean method have been conducted
		return true;
		
	}
	
	// ArrayList method with a generic datatype String containing and returning an entire array list of inputed words in a dictionary
	public ArrayList<String> getAllWords() {
		
		// Array list words is created to contain all the words in a dictionary
		ArrayList<String> words = new ArrayList<>();
		
		// For loop which loops through each element of entryTable and store them in an linked list
		for(LinkedList<DictionaryEntry> bucket : entryTable) {
			
			/**
			Node<DictionaryEntry> currentNode = bucket.getHead();
			
			while(currentNode != null) {
				words.add(currentNode.data.getWord());
				currentNode = currentNode.next;
			}
			*/
			
			// For loop which gathers each entry from the bucket linked list
			for(DictionaryEntry entry : bucket) {
				// Each word incremented from each node is added into the array list words
				words.add(entry.getWord());
			}
			
		}
		
		// A collection is made which sorts the words in alphabetical order
		Collections.sort(words);
		
		// The method then returns the array list words containing all the words that are present in the dictionary.
		return words;
		
	}
	
	// Constructor method DictionaryBuilder which initializes a linked list containing different words into the entryTable linked list
	public DictionaryBuilder(int estimatedEntries) {
		
		// Int variable tableSize which gathers the amount of nodes that are present in the linked list
		int tableSize = findNextPrime((int) Math.ceil(estimatedEntries / loadFactor));
		
		// entryTable linked list is then initialized with the amount of nodes that is stored in tableSize
		entryTable = (LinkedList<DictionaryEntry>[])new LinkedList[tableSize];
		
		// For loop which increments through each index/node of the entire entryTable
		for(int i = 0; i < entryTable.length; i++) {
			
			// each index of entryTable then creates a sub linked list object inside of each node
			entryTable[i] = new LinkedList<>();
			
		}
		
	}
	
	// Method which opens and reads a file containing the information stored in the entire dictionary, throws an FileNotFoundException if a file cannot be located
	public DictionaryBuilder(String filename) throws FileNotFoundException {
		
		// File object which stores the text file in its own variable
		File file = new File(filename);
		
		// Long variable which contains the large int value of the lenth of file (long because it can store a higher memory compared to int)
		long fileSize = file.length();
		// Int variable estimatedUniqueWords which converts the file's size divided by 100 into an int
		int estimatedUniqueWords = (int) (fileSize / 100);
		// Int variable tableSize which is initialized with the prime number value by dividing the estimated unique words by the load factor
		int tableSize = findNextPrime((int) Math.ceil(estimatedUniqueWords / loadFactor));
		
		// If statement which checks if the file does not exist
		if(file.exists() == false) {
			// If the statement is prove true, a file not found exception is thrown
			throw new FileNotFoundException("File has not been found: " + filename);
		}
		
		// Linked list based on the information from DictionaryEntry is then created, storing all the entries in tempLinkedList with the prime number of values set by tableSize
		LinkedList<DictionaryEntry>[] tempLinkedList = new LinkedList[tableSize];
		// entryTable linked list is then initialized with a new value, the information in tempLinkedList
		entryTable = tempLinkedList;
		
		// For loop which increments through entryTable
		for(int i = 0; i < entryTable.length; i++) {
			// Each value in entryTable is initialized as a new sub linked list object
			entryTable[i] = new LinkedList<>();
		}
		
		// Scanner object scanner which reads the file
		Scanner scanner = new Scanner(file);
		
		// While loop which checks if scanner has read the next line
		while(scanner.hasNext()) {
			
			// In each line, a string word is created, initialized with each word executed by the cleanWord method, lower casing all words and removing spaces
			String word = cleanWord(scanner.next());
			
			// If statement which checks if the value of word isn't empty
			if(word.isEmpty() == false) {
				// If true, the word is then added
				addWord(word);
			}
			
		}
		
		// scanner object is closed
		scanner.close();
		
	}
	
	
	
}
