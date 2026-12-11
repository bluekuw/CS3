package Group5 ; 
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
	
	public void traverse(Node curr){
		if (curr == null) return ; 
		System.out.println(curr.data);
		traverse(curr.left);
		traverse(curr.right);
	}
	
	public int size (Node curr){
		
		if (curr == null) return 0 ; 
		
		return 1 + size(curr.left) + size(curr.right) ; 
	}
	
	
	public int sum(Node curr){
		if (curr == null) return 0 ; 
		
		return (int) curr.data + sum(curr.left) + sum(curr.right); 
	}
	
	public int numLeaves(Node curr){
		if (curr == null) return 0 ;
		if (curr.left == null && curr.right == null){
			return 1 ; 
		}
		
		return numLeaves(curr.left) + numLeaves(curr.right); 
	}
	
	public boolean isBST(Node curr){  // Comparable
		if (curr == null) return true ;
		if (curr.right != null && curr.data.compareTo(minValue(curr.right)) > 0){
			return false ; 
		}
		if (curr.left != null && curr.data.compareTo(maxValue(curr.left)) <= 0){
			return false ; 
		}
		
		return isBST(curr.left) && isBST(curr.right);
	}
	
	public Comparable minValue (Node curr){
		
		while (curr.left != null){
			curr = curr.left ; 
		}
		return curr.data ; 
	}
	public Comparable maxValue (Node curr){
		
		while (curr.right != null){
			curr = curr.right ; 
		}
		return curr.data ; 
	}
	
	public int countOccur(Node curr, Comparable key){
		if (curr == null) return 0 ; 
		if (curr.data.compareTo(key) == 0){
			return 1 + countOccur(curr.left, key) + countOccur(curr.right, key) ; 
		}
		return countOccur(curr.left, key) + countOccur(curr.right, key) ;
	}
	
	public void mirror (Node curr){
		if (curr == null) return ; 
		
		Node temp = curr.right ; 
		curr.right = curr.left ; 
		curr.left = temp ; 
		mirror(curr.left);
		mirror(curr.right);
	}
	public int hight(){
		return hightHelper(root, 1);
	}
	public int hightHelper(Node curr, int level){
		if (curr == null) return level - 1 ; 
		
		return Math.max(hightHelper(curr.left, level+1), 
				        hightHelper(curr.right, level+1));
	}
	
	
	public String descendingOrder(Node curr){
		
		if (curr == null) return " " ;
		
		return descendingOrder(curr.right) + curr.data + 
			   descendingOrder(curr.left);
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	}