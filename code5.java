package day5;

public class code5 {
	    public static void main(String[] args) {
	        String word = "madam";
	        boolean palindrome = true;

	        for (int i = 0; i < word.length() / 2; i++) {
	            String first = word.substring(i, i + 1);
	            String last = word.substring(word.length() - 1 - i,
	                                         word.length() - i);

	            if (!first.equals(last)) {
	                palindrome = false;
	                break;
	            }
	        }

	        if (palindrome) {
	            System.out.println(word + " is a palindrome");
	        } else {
	            System.out.println(word + " is not a palindrome");
	        }
	    }
	}

