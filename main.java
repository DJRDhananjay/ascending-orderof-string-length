public class Main
{
	public static void main(String[] args) {
		//input= car, banana, apple,bat, grapes,humanbeing
		//ouput= car,bat,apple,banana,grapes,humanbeing
		// 11.15
		String arr[]={"car","banana","apple","bat","grapes","humanbeing"};
		for(int i=0;i<arr.length;i++){
		   for(int j=i+1;j<arr.length;j++){
		       if(arr[i].length()>arr[j].length()){
		           String temp=arr[i];
		           arr[i]=arr[j];
		           arr[j]=temp;
		       }
		   }
		    }
		    for(int i=0;i<arr.length;i++){
		        System.out.print(arr[i]+" ");
		    }
	}
}
