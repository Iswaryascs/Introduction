
public class CoreJavaBrushUp1 {

	public static void main(String[] args) {
	
		int myNum = 5;
		String name = "Iswarya";
		double number = 10.1;
		char letter = 'i';
		boolean value = true;
		
		System.out.println(myNum+ " Is the number here");
		System.out.println(name);
		
		//array
		int[] arr = new int[4];
		arr[0]= 1;
		arr[1]= 10;
		arr[2]= 20;
		arr[3]= 30;
		
		int [] arr1 = {5,10,15,20,25};
		System.out.println(arr1[2]);
		
		//ForLoop
		
		for(int i =0; i< arr.length; i++)
		{
			System.out.println("For Loop "+arr[i]);
		}
		//Enhanced For Loop
		String[] name1 = {"ish","ya","arya"};
		for(String s :name1)
		{
			System.out.println(s);
		}
			
		
		
		 

	}

}
