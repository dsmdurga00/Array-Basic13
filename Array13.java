package arrays;

public class Array13 {
	
	public static int container(int[] arr)
	{
		int water = 0;
		for(int i=0; i<arr.length-1;i++)
		{
			for(int j=i+1; j<arr.length;j++)
			{
				
				int width = j-i;
				int height = Math.min(arr[i], arr[j]);
				
				int calwater = width * height;
				 
				 if(calwater>water)
				 {
					 water = calwater;
				 } 
			}
		}
		return water;
	}
	
	public static int container2(int[] arr)
	{
		int water = 0;
		int i=0,j=arr.length-1;
		while(i<j)
		{
			int width = j-i;
			int height = Math.min(arr[i], arr[j]);
			
			int calwater = width*height;
			
			if(calwater>water)
			{
				water = calwater;
				
			}
			if(arr[i]<arr[j])
			{
				i++;
			}
			else
			{
			   j--;	
			}
		}
		return water;
	}

	public static void main(String[] args) {
		
		System.out.println("Program for Solving the Container Problem in Array:\n");
		
		int[] arr = {1,5,4,3};
		//int[] arr = {3,1,2,4,5};
		
		System.out.println(Array13.container2(arr));
	}

}
