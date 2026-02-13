package stringprogram;

public class Stringprogram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//String literal
		String s="hello";
		
		//New keyword
		String s1=new String("hai");
		
		System.out.println(s);
		System.out.println(s1);
		
		//chatAt -to return the character of the string based on index position
		System.out.println(s.charAt(0));
		
		//Length of the string
		System.out.println(s.length());
		
		//Concat method
		System.out.println(s.concat(s1).concat("This is concat test"));
		System.out.println(s);
		
		//contains method-to check whether a particular character / word is present in the string
		System.out.println(s.contains("ll"));
		System.out.println(s1.contains("ha"));
		
		//isEmpty method-to check whether a method is empty or not
		System.out.println(s.isEmpty());
		String a="";
		System.out.println(a.isEmpty());
		
		//valueOf method- Used for String conversion.Convert any datatype into String.
		int b=3;
		System.out.println(String.valueOf(b));
		
		
		String c="JAVA program";
		String d="java program";
		String e="JAVA program";
		//equals method-To check whether 
		System.out.println(c.equals(d));
		System.out.println(c.equals(e));
		
		//equalsIgnoreCase
		System.out.println(c.equalsIgnoreCase(d));
		
		String y=new String("JAVA program");
		String z=new String("JAVA program");
		
		System.out.println(c.equals(y));
		
		System.out.println(d.equals(y));
		System.out.println(c==e);
		System.out.println(c==y); //as the == checks the object reference. ie it checks if two variables
		
		System.out.println(y==z); //output is false as it compares the obj reference
		
		// toUppercase
		System.out.println(d.toUpperCase());
		
		//toLowercase
		System.out.println(y.toLowerCase());
		
		// trim()
		//remove starting & ending spaces in the string
		
		String test="  This is a    trim test   ";
		System.out.println(test.trim());
		
		// Substring() To extract the part of a string
		System.out.println(y.substring(3));
		System.out.println(y.substring(2, 6));
	}

}
