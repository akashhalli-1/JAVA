enum Status{    // now Status is a class and 
    Pending, Executing, Failed, Success // These 4 are named objects of the class Status
  //   0        1           2       3
}

enum Laptop{
    //enum can have constructor, methods as well...
    macbook(2000), omnibook, pavilion(1600), thinkpad(1800);

    private int price;
    Laptop(){
        price = 1000;
    }
    Laptop(int price){
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}
public class Enums {
    public static void main(String str[]){
        // Status s = Status.Pending; //-> this should be one from the named objects 
        // System.out.println(s);

        // Status s = Status.Failed;
        // System.out.println(s.ordinal()); // prints the index of the object in the class as named above

        //To get all the values:
        // Status[] ss = Status.values();
        // for(Status s: ss){
        //     System.out.println(s.ordinal() + " -> " + s);
        // }

        // Status s = Status.Success;
        // switch(s){
        //     case Pending: 
        //         System.out.println("Please wait...");
        //         break;
        //     case Executing:
        //         System.out.println("Loading...");
        //         break;
        //     case Failed:
        //         System.out.println("Try again...");
        //         break;
        //     case Success:
        //         System.out.println("Successful...");
        //         break;
        // }

        Laptop[] laps = Laptop.values();
        for(Laptop lap: laps){
            System.out.println(lap + " : " + lap.getPrice());
        }
    }
}
