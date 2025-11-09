//TO make a class as thread, we extend class of Thread
// class A extends Thread{
//     public void run(){ //And compulsarily the method must be named as run();
//         for(int i=0; i<100; i++){
//             System.out.println("Hi");
//             try {
//                 Thread.sleep(10);
//             } catch (InterruptedException e) {
//                 e.printStackTrace();
//             }
//         }
//     }
// }
// class B extends Thread{ 
//     public void run(){
//         for(int j=0; j<100; j++){    
//             System.out.println("Hello");
//             try {
//                 Thread.sleep(10);
//             } catch (InterruptedException e) {
//                 e.printStackTrace();
//             }
//         }
//     }
// }
public class Threads {
    public static void main(String s[]){
        // A obj1 = new A();
        // B obj2 = new B();

        // System.out.println(obj1.getPriority()); //Priorities ranges from 1-10, normally every thread gets the priority gets the value 5
        // System.out.println(obj2.getPriority()); // 1-low priority, 10-high priority 


        //and to call a thread class we must always call the method as .start()

        // obj1.start();
        // try {
        //     Thread.sleep(4);
        // } catch (InterruptedException e) {
        //     e.printStackTrace();
        // }
        // obj2.start();

        //Instead of extending the Thread, we can also use interaface(which is used by Thread)
        //Using 'implements Runnable'
        //Then:
        //Object creation: Runnable obj1 = new A(); -> thread() class has a type of constructor that takes parameter of type Runnable
        //Thread creation: Thread t1 = new Thread(obj1); -> passing the object created using thr reference of Runnable(it is the parent/super class)
        //Runnable interface has no function called start(), so we must use created threads to call start,
        //t1.start();   // as t1 is created using the reference of obj1

    // ----------------------------------------------------------------------------------------------------------
        // Creating the thread objects using lambda expressions, (commenting the class A and B)
            
        Runnable obj1 = () -> {
                for(int i=0; i<10; i++){
                    System.out.println("Hii");
                    try { Thread.sleep((10)); } catch (InterruptedException e) { e.printStackTrace();}
                }
            };
        Runnable obj2 = () -> {
                for(int j=0; j<10; j++){
                    System.out.println("Hello");
                    try { Thread.sleep((10)); } catch (InterruptedException e) { e.printStackTrace();}
                }
            };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();
    }
}
