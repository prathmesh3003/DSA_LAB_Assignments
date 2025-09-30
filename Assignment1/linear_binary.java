package Assignment1;
import java.util.*;
public class linear_binary
{
    public static void main(String args[])
    {
        int ch;
        System.out.println("enetr your choice 1 for linear or 2 for binary");
        Scanner sc = new Scanner(System.in);
        ch=sc.nextInt();
        
        switch(ch)
        {
            case 1:
            {
                 int n,key;
                System.out.println("Enter a size of array");
                n = sc.nextInt();
        
                
                int  customer_account_id[]= new int[n];
                System.out.println("Enter the array element");
                for(int i=0; i<n ; i++)
                {
                         customer_account_id[i] = sc.nextInt();  
                } 
                
                System.out.println("Enter a search_key");
                key = sc.nextInt();
                
                for(int i=0; i<=n; i++)
                {
                    if(customer_account_id[i]== key)
                    {
                        System.out.println("element found at index"+i);
                        
                    }
                    
                }
                System.out.println("element not found");

            }
            case 2:
            {
                    
                        
                        int customer_account_id[]={12,21,12,32,34};
                        System.out.println("enetr element to be search");
        
                    int target = sc.nextInt();
                    int low = 0, high = customer_account_id.length - 1;
                    
                    while (low <= high) 
                    {
                        int mid = (low + high) / 2;
                        
                        if (customer_account_id[mid] == target)
                        {
                            System.out.println("Found at index " + mid);
                
                        } 
                        else if (customer_account_id[mid] < target)
                        {
                            low = mid + 1;
                        }
                        else
                        {
                            high = mid - 1;
                        }
                    }
                    
                    System.out.println("Not found");
                
                
            }
            
        }
        
       
    }

}