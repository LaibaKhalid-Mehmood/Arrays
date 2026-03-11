// LINEAR SEARCH	

import java.util.Scanner;

public class ArrayQ{
 public static void main(String args[]){

 Scanner sc=new Scanner(System.in);
 System.out.print("Enter the number you want to find:");
 int x=sc.nextInt();


//Taking input
Scanner s=new Scanner(System.in);
System.out.print("Enter the size of array:");
int size=s.nextInt();

int arr[]=new int[size];

System.out.print("Enter the elements of the array:");
for(int i=0; i<size; i++){
 arr[i]=s.nextInt();
}

for(int i=0; i<size; i++){                               
 if(arr[i]==x){
   System.out.println("The element x is found at index:" +i);
 }
 else{
  System.out.println("Not found");
}
}




}
}
