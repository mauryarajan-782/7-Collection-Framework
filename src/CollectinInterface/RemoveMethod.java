package CollectinInterface;

import java.util.ArrayList;

public class RemoveMethod {

	public static void main(String[] args) {
		
		ArrayList al=new ArrayList();			
//		al.add(100);
//		al.add(200);
//		al.add(300);
//		System.out.println(al);
	
//		al.remove(1);
//		System.out.println(al);			//[100, 300]
		
		al.add("aaa");
		al.add("bbb");
		al.add("ccc");
		System.out.println(al);
		
		al.remove("bbb");
		System.out.println(al);			//[aaa, ccc]

	}

}