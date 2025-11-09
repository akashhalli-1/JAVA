//use of new type of switch in java

//Scenario:
// On sunday and saturday set an alarm at 8am, monday at 7am and all other days at 6am.

// public class Switch {
//     public static void main(String s[]){
//         String day = "thursday";
//         switch(day){
//             case "saturday", "sunday" -> System.out.println("8am");     //no :, no break;

//             case "monday" -> System.out.println("7am");

//             default -> System.out.println("6am");
//         }
//     }
// }


//We can also use the expressions in the swtich statments, which can also return the values.

class Switch {
    public static void main(String s[]){
        String day = "wed";
        String alarm = switch(day){
            case "sat","sun" -> "8am";  // no need of explicit return keyword, no break required
            case "mon" -> "7am";        // if u want to use the : instead of -> then we need to mention yield keyword, ex: case "mon": yield "7am";
            default -> "6am";
        }; //need to have semicolon at end of switch scope coz it is an expression now.
        System.out.println(alarm);
    }
}