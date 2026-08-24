package day5;
	import java.util.ArrayList;
	import java.util.Iterator;
	public class code10 {
	    public static void main(String[] args) {
	        ArrayList<Integer> numbers = new ArrayList<>();

	        numbers.add(10);
	        numbers.add(11);
	        numbers.add(11);
	        numbers.add(11);
	        numbers.add(12);
	        numbers.add(13);
	        numbers.add(14);
	        numbers.add(15);
	        numbers.add(15);
	        numbers.add(16);
	        numbers.add(17);
	        numbers.add(18);
	        numbers.add(18);
	        numbers.add(19);
	        numbers.add(20);

	        System.out.println("Using enhanced for loop:");

	        for (int number : numbers) {
	            System.out.println(number);
	        }

	        System.out.println("Using Iterator:");

	        Iterator<Integer> iterator = numbers.iterator();

	        while (iterator.hasNext()) {
	            System.out.println(iterator.next());
	        }
	    }
	}

