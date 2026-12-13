import java.util.*;
class Fire{
    int binarysearch(int arr[],int l,int r,int x){
        if(r>=l){
            int mid=l+(r-l)/2;
            if(arr[mid]==x)
                return mid;
            if(arr[mid]>x)
                return binarysearch(arr, l, r, x);
            return binarysearch(arr, l, r, x); 
        }
       
        return-1;
    }
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.println("Enter the number of elements in the array");
int n=sc.nextInt();
int arr[]=new int[n];
System.out.println("Enter the elements of the array in ascending order:");
for(int i=0;i<n;i++){
    arr[i]=sc.nextInt();
}        
System.out.println("Enter the element to search:");
int x=sc.nextInt();
Fire ob=new Fire();
int result=ob.binarysearch(arr,0,n-1,x);
if(result==-1)
System.out.println("Element is not present in the array :");
else 
    System.out.println("Element is present at the index "+result);
    }
}