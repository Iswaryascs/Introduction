
public class CoreJavaBrushUp3 {

	public static void main(String[] args) {
		
		//String Literal
		
		//String s= " PineApple Watermelon Orange";
		
		//new
		
		//String s1 = new String("hello"); //Explicitly created
		
		//String Methods
		String s= "PineApple Watermelon Orange";
		
		String[] splitstring = s.split("Watermelon ");
		System.out.println(splitstring[0]);
		System.out.println(splitstring[1]);
		System.out.println(splitstring[1].trim());
		
		//Print string in Reverse
		
		for(int i=s.length()-1;i>=0;i--)
		{
			System.out.println(s.charAt(i));
		}
	}

}
