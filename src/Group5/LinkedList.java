//package Group5;
//class Link{
//	public Object data;
//	public Link next;
//
//	public Link(Object o) {
//		this.data = o;
//		this.next = null;
//	}
//
//	public String toString() {
//		return data.toString();
//	}
//}
//
//class LinkedList {
//	private Link head;
//
//	public LinkedList() {
//		head = null;
//	}
//
//	public void insertFirst(Object o) {
//		Link newLink = new Link(o);
//		newLink.next = head;
//		head = newLink;
//	}
//
//	public Object removeFirst() {
//		Object res = head.data;
//		head = head.next;
//		return res;
//	}
//
//	public Object getFirst() {
//		return head.data;
//	}
//
//	public void insertLast(Object o) {
//		Link newLink = new Link (o);
//		if (head == null) {
//			head = newLink;
//			return;
//		}
//		Link current = head;
//		while (current.next != null)
//			current = current.next;
//		current.next = newLink;
//	}
//
//	public Object removeLast() {
//		if (head.next == null) {
//			Object res = head.data;
//			head = null;
//			return res;
//		}
//		Link current = head;
//		while (current.next.next != null)
//			current = current.next;
//		Object res = current.next.data;
//		current.next = null;
//		return res;
//	}
//
//	public Object getLast() {
//		Link current = head;
//		while (current.next != null)
//			current = current.next;
//		return current.data;
//	}
//
//	public boolean isEmpty() {
//		return head == null;
//	}
//
//	public String toString() {
//		if (head == null)
//			return "[ ]";
//		String res = "[ " + head.data;
//		Link current = head.next;
//		while (current != null) {
//			res += ", " + current.data;
//			current = current.next;
//		}
//		res += " ]";
//		return res;
//	}
//	
//	public void addOnes(){
//		Link curr = head ; 
//		while (curr != null){
//			curr.data = (int) curr.data + 1 ; 
//			curr = curr.next ; 
//		}
//	}
//	
//	public static void addOnes (LinkedList ls){
//		LinkedList temp = new LinkedList();
//		while (!ls.isEmpty()){
//			int x = (int) ls.removeFirst() ;
//			x++ ; 
//			temp.insertLast(x);
//		}
//		while (!temp.isEmpty()){
//			ls.insertLast(temp.removeFirst());
//		}
//	}
//	
//	public void addOnesRec(Link curr){
//		if (curr == null){
//			return ; 
//		}
//		curr.data = (int) curr.data + 1 ; 
//		addOnesRec(curr.next);
//	}
//	
//	public void reverse (){
//		Link curr = head ; 
//		Link newHead = null ; 
//		while (curr != null){
//			Link newLink = new Link(curr.data);
//			newLink.next = newHead ; 
//			newHead = newLink ;
//			curr = curr.next ; 
//		}
//		head = newHead ; 
//	}
//	
//	public void reverseInPlace(){
//		Link prev = null ; 
//		Link curr = head ; 
//		Link next = head.next ; 
//		while (curr.next != null){
//			curr.next = prev ; 
//			prev = curr ; 
//			curr = next ; 
//			next = next.next ; 
//		}
//		curr.next = prev ; 
//		head = curr ; 
//	}
//	
//	public boolean detectLoop (){
//		Link slow = head ; 
//		Link fast = head ; 
//		
//		while (fast != null && fast.next != null){
//			slow = slow.next ; 
//			fast = fast.next.next ; 
//			if (slow == fast){
//				return true ; 
//			}
//		}
//		
//		return false ; 
//	}
//	
//	public void insertInPlace(int elem){
//		
//		Link curr = head ; 
//		Link newNode = new Link(elem);
//		if (elem < (int) curr.data){
//			newNode.next = curr ; 
//			head = newNode ; 
//		}
//		while (curr != null){
//			if (curr.next == null){
//				curr.next = newNode ;
//				return ;
//			}
//			
//			if (curr.next != null && 
//			(int) curr.data <= elem && 
//			(int) curr.next.data >= elem){
//				newNode.next = curr.next ; 
//				curr.next = newNode ; 
//			}
//			
//			curr = curr.next ; 
//		}
//	}
//	
//
//	
//}
