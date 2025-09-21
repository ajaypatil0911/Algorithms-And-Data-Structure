class Node
{
	int data;
	Node next;
	
	Node(int d)
	{
		this.data=d;
		this.next=null;
	}
	
}
class LL
{
	Node head;
	
	void insert(int new_data)
	{
		Node new_node=new Node(new_data);
		new_node.next=head;
		head=new_node;
	}
	
	void append(int new_data)
	{
		Node new_node=new Node(new_data);
		if(head==null)
		{
			head=new_node;
		}
		Node n=head;
		
		while(n.next!=null)
		{
			n=n.next;
		}
		n.next=new_node;
	}
	void display()
	{
	    Node n=head;
		while(n!=null)
		{
			System.out.print(n.data+"->");
			n=n.next;
		}
	}
	
	void insertAfter(Node prev_node,int node_data)
	{
		if(prev_node.next==null)
		{
			System.out.println("next node is null so insertion is not possible");
			return;
		}
		Node new_node=new Node(node_data);
		new_node.next=prev_node.next;
		prev_node.next=new_node;
	}
	
	void deletion(int key)
	{
		Node temp=head,prev=null;
		
		if(temp!=null&&temp.data==key)
		{
			head=temp.next;
			return;
		}
		while(temp!=null&&temp.data!=key)
		{
			prev=temp;
			temp=temp.next;
		}
		if(temp==null)
			return;
		prev.next=temp.next;
	}
	
	public static void main(String args[])
	{
		LL l1=new LL();
		
		l1.insert(10);
		l1.insert(20);
		l1.insert(30);
		//l1.append();
		l1.display();
		
		l1.append(21);
		l1.append(22);
		l1.display();
		System.out.println();
		l1.insertAfter(l1.head.next,55);
		l1.display();
		
		System.out.println();
		
		l1.deletion(55);
		l1.display();
	}
}