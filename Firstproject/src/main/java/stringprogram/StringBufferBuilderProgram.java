package stringprogram;

public class StringBufferBuilderProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StringBuffer sBuffer= new StringBuffer("This is String Buffer");
		StringBuilder sBuilder= new StringBuilder("This is String Builder");
		  
		System.out.println(sBuffer);
		System.out.println(sBuilder);
		
		// insert()-To insert a value within the string
		
		System.out.println(sBuffer.insert(0, "pre"));
		System.out.println(sBuffer);

		// append()-Add the new string at the last
		System.out.println(sBuffer.append("Append to string"));
		
		// replace()
		System.out.println(sBuilder.replace(0, 5, "replacing string "));
		
		// delete()
		System.out.println(sBuilder.delete(0, 5));
		
		// reverse()
		System.out.println(sBuilder.reverse());
		
	}

}
