
// output: 1 → 2 → 3 → 6 → 9 → 8 → 7 → 4 → 5
// output: 1 → 2 → 3 → 6 → 5 → 4 → 7 → 8 → 9


class Test1{
public static void main(String[] args)
{
int[] arr={1, 2, 3, 4, 5, 6, 7, 8, 9};
for(int i=0;i<arr.length;i++)
{
	for(int j=i+1;j<arr.length;j++)
		{
		int temp;
		if(arr[i]<arr[j])
		arr[i]=arr[j];
		arr[j]=arr[i];
		temp =arr[j];
}
for(int i=0;i<arr.length;i++)
{
System.out.println(arr[j]);
}
}
}
}
			
			
