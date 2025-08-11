// This program demonstrates synchronization in Java

package synchronization;
public class example1 {

    public synchronized static void display(int a,int b)
    {
        System.out.println("Before Printing");
        for(int i=a;i<=b;i++)
        {
            System.out.println(i);
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                // Handle the exception
                e.printStackTrace();
            }
        }
        System.out.println("After Printing");
    }
    public static void main(String[] args) throws InterruptedException {

        Runnable r1 = new Runnable() {
            public void run()
            {
                display(1, 5);
            }
        };
        Thread t1 = new Thread(r1);

        Runnable r2 = new Runnable() {
            public void run()
            {
                display(101, 105);
            }
        };
        Thread t2 = new Thread(r2);

        Runnable r3 = new Runnable() {
            public void run()
            {
                display(1001, 1005);
            }
        };
        Thread t3 = new Thread(r3);
        t1.start();
        t1.join();
        t2.start();
        t2.join();
        t3.start();
    }
}
