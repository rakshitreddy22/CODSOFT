import java.util.*;
class grade{
    public static int total_marks(int arr[],int n){
        int tot=0;
        for(int i=0;i<n;i++){
            tot+=arr[i];
        }
        return tot;
    }
    public static int average(int total,int n){
        return total/n;
    }
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter number of subjects: ");
        int n=s.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the marks of the subject for 100 marks: ");
        for (int idx = 0; idx < n; idx++) {
            arr[idx]=s.nextInt();
        }
        int total=total_marks(arr,n);
        int avg_percent = average(total,n);
        System.out.println("Total marks of student is "+total);
        System.out.println("Average percentage is "+avg_percent);
        if(avg_percent>=85){
            System.out.println("Student grade is A+");
        }
        else if(avg_percent>=75){
            System.out.println("Student grade is A");
        }
        else if(avg_percent>=70){
            System.out.println("Student grade is B");
        }
        else if(avg_percent>=60){
            System.out.println("Student grade is C");
        }
        else if(avg_percent>=50){
            System.out.println("Student grade is D");
        }
        else{
            System.out.println("Student grade is F");
        }
        
    }
}