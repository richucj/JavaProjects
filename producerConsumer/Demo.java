import java.util.*;
import java.lang.*;
import java.io.*;

class Q
{
    int num;
    private boolean valueSet = false;

    
    public synchronized void put(int num)
    {

        while(valueSet){
            try {
                wait();
            } catch (Exception e) {} 
        }
        System.out.println("put :"+ num);
        this.num = num;
        valueSet = true;
        notify();
    }
    
    public synchronized void get()
    {
        while (!valueSet) {
            try {
                wait();
            } catch (Exception e) {}  
        }
       System.out.println("get :"+ num);
       valueSet = false;
       notify();
    }
}

class Producer implements Runnable
{
    Q q;
    
    public Producer(Q q)
    {
        this.q = q;
        Thread t = new Thread(this, "Producer");
        t.start();
    }
    
    public void run(){
        int i = 1;
        while(true){
            q.put(i++);
            try {
                Thread.sleep(1000);
            } catch(Exception e) {
            }
        }
    }
    
}

class Consumer implements Runnable
{
    Q q;
    public Consumer(Q q){
        this.q = q;
        Thread t = new Thread(this, "Consumer");
        t.start();
    }
    
    public void run(){
        while(true){
            q.get();
            try {
                Thread.sleep(1000);
            } catch(Exception e) {
            }
        }
    }
}

class Demo
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Q q = new Q();
        Object lock = new Object();
         
	    Producer p = new Producer(q);
	    Consumer c = new Consumer(q);

	}
}
