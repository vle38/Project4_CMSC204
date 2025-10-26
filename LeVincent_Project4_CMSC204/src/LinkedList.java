import java.util.NoSuchElementException;
import java.util.Iterator;

// LinkedList class which allows for a link list with a generic data type to be operational
public class LinkedList<T> implements Iterable<T> {

	// Private class Node which creates the functioning of each node in a linked list
	private class Node {

		// T variable data which contains the information of a node
		T data;
		// Node object next which contains the next proceeding node
		Node next;
		
		// Node constructor method which initializes instance variable and objects
		public Node(T data) {
			
			// Following instance variables and objects as the node constructor method is executed
			this.data = data;
			this.next = null;
			
		}
		
		
	}
	
	// Node variable head declared but not yet initialized
	public Node head;
	// Int variable size declared to contain the length of the linked list
	public int size;
	
	// Linked list constructor method initializing elements of head and size of a linked list
	public LinkedList() {
		
		// head is set to null
		head = null;
		// Size set to 0, both of these initialized with starter values for the linked list
		size = 0;
		
	}
	
	// Get method getHead which returns the head node of a linked list
	public Node getHead() {
		
		return head;
		
	}
	
	// Get method getSize which returns the size value of a linked list 
	public int getSize() {
		
		return size;
		
	}
	
	// add method which allows for new nodes to be added into the linked list
	public void add(T data) {
		
		// Node object newNode initializes with inputed data
		Node newNode = new Node(data);
		
		newNode.next = head;
		head = newNode;
		
		// Length of the linked list is incremented
		size++;
		
	}
	
	// Boolean method remove which allows for a node to be removed from a linked list
	public boolean remove(T data) {
		
		// Local variable currentNode which is initialized with the head node
		Node currentNode = head;
		// Local variable previousNode initialized with null
		Node previousNode = null;
		
		// While loop check every time the currentNode doesn't equal null
		while(currentNode != null) {
			
			// If statement which check if the data in currentNode is equal to the inputed data
			if(currentNode.data.equals(data)) {
				// If statement which checks if the previousNode is null
				if(previousNode == null) {
					// If true, head variable is set to the next node
					head = currentNode.next;
				}
				else {
					// Otherwise the next previousNode is set to the next currentNode
					previousNode.next = currentNode.next;
				}
				
				// Length of the linked list is decremented
				size--;
				// Boolean method then returns true
				return true;
				
			}
			
			// Previous node set to current node
			previousNode = currentNode;
			// While current node is set to the next node
			currentNode = currentNode.next;
			
		}
		
		
		// Had to remove this section because a do-while loop will run once even if the currentNode is empty.
		// Doing it this way would not satisfy the JUnit test commands in DictionaryBuilderPublicTests.
		/**
		do {
			if(currentNode.data.equals(data)) {
				if(previousNode == null) {
					head = currentNode.next;
				}
				else {
					previousNode.next = currentNode.next;
				}
				
				size--;
				return true;
				
			}
			
			previousNode = currentNode;
			currentNode = currentNode.next;
		} 
		while(currentNode != null);
		
		*/
		
		// Boolean method returns false
		return false;
		
		
	}
	
	// Find method which gathers a node containing specific data in a linked list
	public T find(T data) {
		
		// Local node variable currentNode initialized with the head node
		Node currentNode = head;
		
		// While loop checking every time currentNode is not null
		while(currentNode != null) {
			
			// If statement checking if the currentNode's data is equal to the inputed data
			if(currentNode.data.equals(data)) {
				// If true, the value of currentNode is returned
				return currentNode.data;
			}
			
			// currentNode is then set to the next node
			currentNode = currentNode.next;
			
		}
		
		// Method will then return null afterwards
		return null;
		
	}
	
	
	
	// Iterator method required for incrementing through each node in a linked list. 
	public Iterator<T> iterator() {
		
		// Creates an iterator object from the LLIterator class.
		return new LLIterator();
		
	}
	
	
	// LLIteratorclass apart of the Iterator method, I looked at the previous project to help me create the iterator method for the linked list.
	private class LLIterator implements Iterator<T> {
		
		// Node variable current which is initialized with the head node
		public Node current = head;
		
		// Boolean method hasNext which returns the boolean value of current not being null
		public boolean hasNext() {
			// Returns a true or false value depending on the status of current
			return current != null;
		}
		
		// Next method which accesses the next node in a linked list
		public T next() {
			
			// If statement which checks if the program has not reached the next node
			if(hasNext() == false) {
				// If the statement has been proven true, a NoSuchElementException is thrown
				throw new NoSuchElementException();
			}
			
			// Generic data type data is initialized with the data of the current node
			T data = current.data;
			// While current node is initialized with the next node
			current = current.next;
			
			// Method returns data when operations have been successfully accomplished.
			return data;
			
		}
		
	}
	
}
