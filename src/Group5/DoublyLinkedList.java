package Group5;
class Link {
	public Object data;
	public Link next;
	public Link previous;

	public Link(Object o) {
		data = o;
	}

	public String toString() {
		return data.toString();
	}
}

class DoublyLinkedList {
	private Link first; // reference to first Link on list
	private Link last; // reference to first Link on list

	public DoublyLinkedList() {
		first = null;
		last = null;
	}

	public boolean isEmpty() {
		return (first == null);
	}

	public void insertFirst(Object d) {
		Link newLink = new Link(d);
		if (isEmpty()) {
			last = newLink;
		} else {
			first.previous = newLink;
		}
		newLink.next = first;
		first = newLink;
	}

	public void insertLast(Object d) {
		Link newLink = new Link(d);
		if (isEmpty())
			first = newLink;
		else {
			last.next = newLink;
			newLink.previous = last;
		}
		last = newLink;
	}

	public Object removeFirst() {
		Object temp = first.data;
		if (first.next == null)
			last = null;
		else
			first.next.previous = null;
		first = first.next;
		return temp;
	}

	public Object removeLast() {
		Object temp = last.data;
		if (first.next == null)
			first = null;
		else
			last.previous.next = null;
		last = last.previous;
		return temp;
	}

	public Object getFirst() {
		return first.data;
	}

	public Object getLast() {
		return last.data;
	}

	public void displayForward() {
		System.out.print("[ ");
		Link current = first;
		while (current != null) {
			System.out.print(current + " ");
			current = current.next;
		}
		System.out.println("]");
	}

	public void displayBackward() {
		System.out.print("[ ");
		Link current = last;
		while (current != null) {
			System.out.print(current + " ");
			current = current.previous;
		}
		System.out.println("]");
	}
	
	public void pairSum(int x){
		Link left = first ; 
		Link right = last ; 
		
		while (left != right && right.next != left){
			int sum = (int) right.data + (int) left.data ; 
			if (sum == x) {
				System.out.println(right.data + " " + left.data);
				left =  left.next ; 
				right = right.previous ; 
			}
			if (sum > x) right = right.previous ; 
			if (sum < x) left = left.next ; 
		}
	}
	public DoublyLinkedList nodeToList (Link node){
		int num = (int) node.data ; 
		// 149 
		DoublyLinkedList result = new DoublyLinkedList();
		
		while (num > 0){
			int x = num % 10 ; 
			num = num / 10 ; 
			result.insertFirst(x);
		}
		
		return result ; 
	
		
	}
	
	public Link reverseKGroup(Link head, int k){
		
		Link head2 = head ; 
		for (int i = 0 ; i < k && head2 != null ; i++){
			head2 = head2.next ; 
		}
		
		Link newHead = reverseGroup(head, k);
		
		head.next = reverseKGroup(head2, k);
		if (head.next != null) head.next.previous = head ;
		
		return newHead ; 
		
	}
	
	public Link reverseGroup(Link head, int k){
		return null ; 
	}
	
	public void updateList(){
		if (first == null || first.next == null) return ; 
		
		Link curr = first ; 
		int sum = 0 ; 
		while (curr != null){
			sum += (int) curr.data ; 
			curr = curr.next ; 
		}
		curr = first ; 
		while (curr != null){
			curr.data = sum - (int) curr.data ; 
			curr = curr.next ; 
		}
	}
	
	public static void main (String [] args){
		DoublyLinkedList a = new DoublyLinkedList();
		DoublyLinkedList b = new DoublyLinkedList();
		
		a.insertLast(1);
		a.insertLast(2);
		a.insertLast(3);
		b.insertLast(10);
		b.insertLast(20);
		b.insertLast(30);
		
		a.alternate(b);
		a.displayForward();

	}
	
	public void alternate (DoublyLinkedList b){
		Link curr1 = first ; 
		Link curr2 = b.last ; 
		
		while (curr1 != null){
			Link insertedNode = curr2 ;
			curr2 = curr2.previous ; 
			insert2odamy(curr1, insertedNode);
			curr1 = curr1.next.next ; 
		}
	}
	// curr.next.previous or curr.previous.next 
	// causes issues at the end with the null
	public void insert2odamy(Link curr, Link newLink){
		newLink.previous = curr ; 
		newLink.next = curr.next ; 
		if (curr.next != null) curr.next.previous = newLink ; 
		curr.next = newLink ; 
	}
	
	
	
	
	
	
	

}