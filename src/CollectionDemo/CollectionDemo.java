package CollectionDemo;

import java.util.ArrayList;
import java.util.HashSet;

public class CollectionDemo {

	public static void main(String[] args) {
		
		ArrayList al=new ArrayList();
		al.add(10);
		al.add("Deepak");
		al.add('c');
		System.out.println(al);			//[10, Deepak, c]
		
		HashSet hs=new HashSet();
		hs.add("Rahul");
		hs.add(20);
		hs.add(true);
		System.out.println(hs);			//[Rahul, 20, true]
		
//		List l=new LinkedList();
//		List l1=new ArrayList();
		
//		Set s=new HashSet();

	}

}