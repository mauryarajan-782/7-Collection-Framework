package CollectinInterface;

import java.util.ArrayList;

public class ContainMethod {

	public static void main(String[] args) {
		
		ArrayList al=new ArrayList();			
		al.add(100);
		al.add(200);
		al.add(300);
		System.out.println(al);
		
		System.out.println(al.contains(500));
		System.out.println(al.contains(200));

	}

}