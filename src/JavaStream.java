import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;
import org.testng.annotations.Test;

@Test
public class JavaStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Convert ArrayList into Streams
		ArrayList<String> names = new ArrayList<String>();
		names.add("Arun");
		names.add("Aliya");
		names.add("Jai");
		names.add("Arjun");
		Long c =names.stream().filter(s->s.startsWith("A")).count();
		System.out.println(c);
		
		//We Create Streams
		Long d= Stream.of("Arun","Aliya","Jai","Arjun").filter(s->
		{
			s.startsWith("A");
			return true;
		}).count();
		System.out.println(d);
		
		//Print names from Arraylist if length is greater than 4
		//names.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));
		//Limit the o/p
		names.stream().filter(s->s.length()>4).limit(1).forEach(s->System.out.println(s));
		
		
		//Map
		//Print Names which has last letter as "n" with Upper case
		names.stream().filter(s->s.endsWith("n")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		
		//Print names which has first letter as "A" with upper case Sorted
		//converting array to arrayList
		
		List<String> name1= Arrays.asList("Arun","Aliya","Jai","Arjun");
		name1.stream().filter(s->s.startsWith("A")).map(s->s.toUpperCase()).sorted().forEach(s->System.out.println(s));
		
		//Merge
		ArrayList<String> names2 = new ArrayList<String>();
		names2.add("Man");
		names2.add("Women");
		names2.add("Don");
		
		Stream<String> newStream = Stream.concat(name1.stream(), names2.stream());
		//newStream.sorted().forEach(s->System.out.println(s));
		
		//Match - Return Boolean
		Boolean flag = newStream.anyMatch(s->s.equalsIgnoreCase("Man"));
		System.out.println(flag);
		Assert.assertTrue(flag);
		
		//Collect - collect results and convert into List(Limit can be used instead)
		
		List<String> ls= Stream.of("Arun","Aliya","Jai","Arjun").filter(s->s.startsWith("J")).map(s->s.toUpperCase())
				.collect(Collectors.toList());
		System.out.println(ls.get(0));
		
		//Print Unique number from this array
		//sort the array -3,5,7,10
		List<Integer> value = Arrays.asList(7,3, 3, 7, 5, 10);
		
		value.stream().distinct().sorted().limit(2).forEach(s->System.out.println(s));
		
		//List<Integer> li = value.stream().sorted().distinct().collect(Collectors.toList());
		//System.out.println(li.get(3));
		
		
		
		
	}
	
	
	

}
