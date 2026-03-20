class Print{
    private int number=1;
    private int n;
    public Print(int n){
        this.n=n;
    }
    public synchronized void printOdd(){
        while(number<=n){
            if(number%2==0){
                try{
                    wait();
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }else{
                System.out.println("T1 Odd  : "+number);
                number++;
                notify();
            }
        }
    }
    public synchronized void printEven(){
        while(number<=n){
            if(number%2!=0){
                try{
                    wait();
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }else{
                System.out.println("T2 Even : "+number);
                number++;
                notify();
            }
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Print p = new Print(10);
        Thread t1= new Thread(()->p.printOdd());
        Thread t2= new Thread(()->p.printEven());
        t1.start();
        t2.start();
    }




}