import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoreJavaBrushUp2 {

	public static void main(String[] args) {
		//IfElse
		
		int[] arr = {1, 2, 3, 10, 50};
		
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i] % 2 == 0)
			{
				System.out.println(arr[i]);
				//To check if the array has atleast one multiple of 2
				//break;
			}
			else
			{
				System.out.println(arr[i]+ " is not a multiple of 2");
			}
		}
		
		//Array List
		ArrayList<String> a = new ArrayList<String>();
		a.add("Ish");
		a.add("ya");
		a.add("Selenium");
		System.out.println(a.get(1));
		System.out.println("Array List with for loop");
		for(int i =0; i<a.size(); i++)
			
{           System.out.println(a.get(i));
	
}
		//Enhanced For loop
		System.out.println("Enhanced for Loop");
		for(String s :a)
		{
			System.out.println(s);
		}
			
		
         //contains method
		System.out.println(a.contains("sel"));
		//Conver Array to ArrayList
		String[] name1 = {"ish","ya","arya"};
		List<String> arraylistname = Arrays.asList(name1);
		System.out.println(arraylistname.contains("ya"));

		
			
		
	}

}
