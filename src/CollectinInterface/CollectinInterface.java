package CollectinInterface;

import java.util.ArrayList;

public class CollectinInterface {

	public static void main(String[] args) {
		
		ArrayList al=new ArrayList();			
		al.add(100);
		al.add(200);
		al.add(300);
		System.out.println(al);
		
		ArrayList al2=new ArrayList();			
		al2.add("aaa");
		al2.add("bbb");
		al2.add("ccc");
		System.out.println(al2);
												//[100, 200, 300]
		al.addAll(al2);							//[aaa, bbb, ccc]
		System.out.println(al);					//[100, 200, 300, aaa, bbb, ccc]

	}

}