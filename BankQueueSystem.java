import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
public  class BankQueue {
    
    public static int qCount=1;
    public static void main(String[] args) {
        Queue<String> queue=new LinkedList<>();
        Scanner scan=new Scanner(System.in);
        
        
        while(true)
        {
            System.out.println("\n");
            System.out.println("1. Add customer to queue");
            System.out.println("2. Serve next customer");
            System.out.println("3. View queue");
            System.out.println("4. Exit");
            
            System.out.print("Choose Action: ");
            int action=scan.nextInt();
            scan.nextLine();
            if(action==1)
            {
                
                
                System.out.print("Input Name: ");
                String name=scan.nextLine();
                
                queue.add(name);
                 qCount++;
            
            }else if(action==2)
            {
                
                if(queue.isEmpty()){
                
                    System.out.println("No queue");
                
                }else{
                
                
                System.out.println(queue.peek()+" is SERVED!");
                queue.poll();
                qCount--;
                }
            
            }else if(action==3)
            {
                Iterator itr=queue.iterator();
                
                while(itr.hasNext()){
                    for(int i=1;i<qCount;i++){
                        System.out.print(i+". ");
                        System.out.println(itr.next());
                    }
                    
                }
                
                if(queue.isEmpty()){
                
                    System.out.println("No queue");
                
                }
            
            }else if(action==4)
            {
                break;
            
            }
            
        }
    }
    
    
   
    
    
    
}