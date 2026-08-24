package day5;

import java.util.HashSet;

public class code9 {
public static void main(String[]args) {
	HashSet<String> set = new HashSet<>();
	System.out.println("Initial size of HashSet before adding elements:"+set.size());
	System.out.println("HashSet is empty before adding values:"+set.isEmpty());
	System.out.println("Contents of HashSet before adding values:"+set);
	set.add("c");
	set.add("E");
	set.add("A");
	set.add("S");
	set.add("R");
	set.add("D");
	set.add(null);
	System.out.println("Siz of Hashset after adding elements:"+set.size());
	System.out.println("Hashset is empty after adding elements:"+set.isEmpty());
	System.out.println("contest of Hashset after adding values:"+set);
	boolean b1=set.contains("E");
	System.out.println("value is present:"+b1);
	boolean b2=set.contains("R");
	System.out.println("value is present:"+b2);
	set.remove("B");
	System.out.println("Size of Hashset after deleting:"+set.size());
	System.out.println("Hashset is empty after deleting:"+set.isEmpty());
	System.out.println("contents of the Hashset After deleting:"+set);
	set.clear();
	System.out.println("Size of Hashset after clearing:"+set.size());
	System.out.println("Hashset is empty after clearing:"+set.isEmpty());
	System.out.println("content of the Hashsetr after clearing:"+set);
	
}
}