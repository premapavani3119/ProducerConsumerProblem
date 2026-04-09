package com.PCProblem;

class Resourse {
	int i = 0;
	boolean status = false;

	synchronized public void put(int i) throws InterruptedException{
		while(status) {
			wait();
		}
		this.i = i;
		System.out.println("Put: " + i);
		status = true;
		notify();
	}

	synchronized public void get() throws InterruptedException {
		while(!status) {
			wait();
		}
		System.out.println("Get: " + i);
		status = false ;
		notify();
	}
}

class Producer implements Runnable {
	Resourse r;

	Producer(Resourse r) { // create constractor for Producer classs with resourse r
		this.r = r;
		Thread t = new Thread(this, "Producer");// here "this" hold the value of producer
		t.start();
	}

	@Override
	public void run() {
		int i = 0;
		while (true) {
			 // producer produces the value ..0,1,2,3...etc
			try {
				r.put(i++);
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}

}

class Consumer implements Runnable {
	Resourse r;

	Consumer(Resourse r) {
		this.r = r;
		Thread t = new Thread(this, "Consumer");// here "this" hold the value of producer
		t.start();
	}

	@Override
	public void run() {
		while (true) {
			 // consumer consumes the producer produced value
			try {
				r.get();
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

}

public class ProducerConsumer {

	public static void main(String[] args) {
		System.out.println("main method started");
		Resourse r = new Resourse();
		Producer p = new Producer(r);
		Consumer c = new Consumer(r);

	}

}
