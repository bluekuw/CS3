package Group3 ; 
class Node{

	public Comparable data;
	public Node left,right;

	public Node (Comparable data){
		this(data, null, null);
	}

	public Node(Comparable data, Node left, Node right){

		this.data = data;
		this.left = left;
		this.right = right;
	}		
}
class BTree {
	private Node root;

	public BTree() {
		root = null;
	}
	
	public void mystry (Node curr){
		if (curr == null) return ; 
		
//		System.out.println(curr.data); pre order traversal 
		mystry(curr.left);
//		System.out.println(curr.data); in order traversal 
		mystry(curr.right);
//		System.out.println(curr.data); post order traversal 
		
	}
	
	public int findMax(Node curr){
		if (curr == null) return -1 ;
		
		int leftMax = findMax(curr.left);
		int rightMax = findMax(curr.right);
		
		// curr.data, leftMax, rightMax 
		
		return Math.max((int)curr.data, Math.max(leftMax,rightMax));
	}
	
	public int size(Node curr){
		if (curr == null) return 0 ; 
		
		int leftSize = size(curr.left);
		int rightSize = size(curr.right);

		return 1 + leftSize + rightSize;
	}
	
	
	
	public int sum(Node curr){
		if (curr == null) return 0 ; 
		
		int leftSide = sum(curr.left);
		int rightSide = sum(curr.right);
		
		return (int) curr.data + leftSide + rightSide ; 
	}
	
	public int countLeaves(Node curr){
		if (curr == null) return 0 ; 
		if (curr.left == null && curr.right == null) return 1 ; 
		
		int leftSide = countLeaves(curr.left);
		int rightSide = countLeaves(curr.right);
		
		return leftSide + rightSide ; 
	}
	
	


	public void add(Comparable key) {
		Node current = root, parent = null;
		while (current != null) {
			if (key.compareTo(current.data) < 0) {
				parent = current;
				current = current.left;
			}

			else{
				parent = current;
				current = current.right;
			}
		}

		if (parent == null)
			root = new Node(key);

		else {
			if (key.compareTo(parent.data) < 0)
				parent.left = new Node(key);

			else
				parent.right = new Node(key);
		}
	}

	public boolean delete(Comparable key) {
        if (root == null)
               return false;
        Node current = root;
        Node parent = root;
        boolean right = true;
        // searching for the node to be deleted
        while (key.compareTo(current.data) != 0) {  
               if (key.compareTo(current.data) < 0) {         right = false;
                     parent = current;
                     current = current.left;
               } else {
                     right = true;
                     parent = current;
                     current = current.right;
               }
               if (current == null)
                     return false;
        }

        Node substitute = null;
        //  case 1: Node to be deleted has no children
        if (current.left == null && current.right == null)
               substitute = null;

        //  case 2: Node to be deleted has one child
        else if (current.left == null)
               substitute = current.right;
        else if (current.right == null)
               substitute = current.left;
        else // case 3: Node to be deleted has two children
        {
               Node successor = current.right;
               Node successorParent = current;
               //  searching for the inorder successor of the node to be deleted
               while (successor.left != null) {
                     successorParent = successor;
                     successor = successor.left;
               }
               substitute = successor;
               if (successorParent == current) {
                     if (successor.right == null)
                            successorParent.right = null;
                     else
                            successorParent.right = successor.right;
               } else {
                     if (successor.right == null)
                            successorParent.left = null;
                     else
                            successorParent.left = successor.right;
               }
               successor.right = current.right;
               successor.left = current.left;
               substitute = successor;
        } // case 3 done
        if (current == root) // Replacing the deleted node
               root = substitute;
        else if (right)
               parent.right = substitute;
        else
               parent.left = substitute;
        return true;

 }

	public void displayTree()
	{
		java.util.Stack<Node> globalStack = new java.util.Stack<Node>();
		globalStack.push(root);
		int nBlanks = 32;
		boolean isRowEmpty = false;
		System.out.println(
		"......................................................");
		while(isRowEmpty==false)
		{
			java.util.Stack<Node> localStack = new java.util.Stack<Node>();
			isRowEmpty = true;

			for(int j=0; j<nBlanks; j++)
				System.out.print(' ');

			while(globalStack.isEmpty()==false)
			{
				Node temp = globalStack.pop();
				if(temp != null)
				{
					System.out.print(temp.data);
					localStack.push(temp.left);
					localStack.push(temp.right);

					if(temp.left != null ||
							temp.right != null)
						isRowEmpty = false;
				}
				else
				{
					System.out.print("--");
					localStack.push(null);
					localStack.push(null);
				}
				for(int j=0; j<nBlanks*2-2; j++)
					System.out.print(' ');
			}  // end while globalStack not empty
			System.out.println();
			nBlanks /= 2;
			while(localStack.isEmpty()==false)
				globalStack.push( localStack.pop() );
		}  // end while isRowEmpty is false
		System.out.println(
		"......................................................");
	}
	
	public int getHight(Node curr){
		return helper(curr, 1);
	}
	public int helper (Node curr, int currHight){
		if (curr == null){
			return currHight - 1 ; 
		}
		int maxLeft = helper(curr.left, currHight + 1);
		int maxRight = helper(curr.right, currHight + 1);
		
		return Math.max(maxLeft, maxRight);
		
	}
	//
	public Node delete (Node curr, Comparable key){
		if (curr == null) return null ; 
		int cmp = key.compareTo(curr.data);// cmp < 0, key is smaller 
		if (cmp < 0) curr.left = delete(curr.left, key);
		else if (cmp > 0) curr.right = delete(curr.right, key);
		else {
			// case 1 
			if (curr.left == null && curr.right == null)return null ; 
			// case 2 
			if (curr.left == null) return curr.right ; 
			if (curr.right == null) return curr.left ; 
			// case 3 
			Node succ = curr.right ; 
			while (succ.left != null) succ = succ.left ; 
			curr.data = succ.data ; 
			curr.right = delete(curr.right, succ.data);
		}
		return curr ;
	}
	
	
	
	public void traverse(Node curr){
		if (curr == null) return ;
		// System.out.println(curr.data);
		// pre order, print before left and right 
		traverse(curr.left); 
		// System.out.println(curr.data);
		// in order, print after you finish the left 
		traverse(curr.right);
		// System.out.println(curr.data);
		// post order, print after you finish both left & right 
	}
	
	public int sumRec(Node curr){
		if (curr == null) return 0 ; 
		return (int) curr.data + sumRec(curr.left) + sumRec(curr.right);
	}
	
	public void printLevel(int level){
		printLevel(root, level, 0);
	}
	public void printLevel(Node curr, int level, int currLevel){
		if (level == currLevel){
			System.out.print(curr.data + " ");
			return ; 
		}
		if (curr == null){
			return ; 
		}
		printLevel(curr.left, level, currLevel + 1);
		printLevel(curr.right, level, currLevel + 1);
	}
	
	public String descendingOrder(Node curr){
		if (curr == null) return " ";
		 
		
		return descendingOrder(curr.right) + 
		curr.data + descendingOrder(curr.left);
	}
	
	public void deleteSmallerThan(Node curr, Comparable key){
		if (curr == null){
			return; 
		}
	}
	
	public void LevelByLevel(){
		LinkedList q = new LinkedList();
		q.insertLast(root);
		
		while (!q.isEmpty()){
			Node curr = (Node) q.removeFirst();
			System.out.println(curr.data);
			if (curr.left != null) q.insertLast(curr.left);
			if (curr.right != null) q.insertLast(curr.right);
		}
	}
	
	public void preOrderIter(){
		LinkedList st = new LinkedList();
		st.insertFirst(root);
		
		while (!st.isEmpty()){
			Node curr = (Node) st.removeFirst();
			System.out.println(curr.data);
			if (curr.right != null) st.insertFirst(curr.right);
			if (curr.left != null) st.insertFirst(curr.left);
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	public static int findMax(Node curr){
//		if (curr == null){
//			return -1 ; 
//		}
//		int leftMax = findMax(curr.left);
//		int rightMax = findMax(curr.right);
//		
//		return Math.max((int)curr.data, Math.max(leftMax, rightMax));
//		
//	}
//	
//	public static int size(Node curr){
//		if (curr == null){
//			return 0 ; 
//		}
//		
//		int left = size(curr.left);
//		int right = size(curr.right);
//		
//		return left + right + 1 ; 
//	}
//	
//	public static int sum(Node curr){
//		
//		if (curr == null) return 0 ; 
//		
//		int left = sum(curr.left);  // 11 
//		int right = sum(curr.right); // 0
//		
//		return left + right + (int) curr.data ; 
//		
//	}
//
	}
//
