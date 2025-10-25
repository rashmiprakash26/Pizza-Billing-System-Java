import java.util.*;

public class MainPro {
    public static void main(String[] args) {
       /*Pizza basePizza=new Pizza(true);
         basePizza.addExtraCheese();
        basePizza.addExtraToppings();
        basePizza.takeAway();
        basePizza.getBill();*/

        DeluxPizza dp =new DeluxPizza(false);
        dp.takeAway();
        dp.getBill();
       
       
    }
    
}

class Pizza{
    private int price;
    private Boolean veg;
    private int extraCheesePrice=100;
    private int extraToppingsPrice=150;
    private int backPackPrice=20;
    private int basePizzaPrice;

    private boolean isExtraCheeseAdded = false;
    private boolean isExtraToppingsAdded = false;
    private boolean isOptedForTakeAway = false;
    

    public Pizza(Boolean veg){
        this.veg=veg;
        if(this.veg){
            this.price=300;
        } else{
            this.price=400;
        }
        basePizzaPrice=this.price;
    }

    public void addExtraCheese(){
        isExtraCheeseAdded=true;
        //System.out.println("Extra Cheese Added");
        this.price +=extraCheesePrice;

    }

    public void addExtraToppings(){
        isExtraToppingsAdded=true;
        //System.out.println("Extra Toppings Added");
        this.price +=extraToppingsPrice;

    }
    public void takeAway(){
        isOptedForTakeAway=true;
        //System.out.println("Take Away Opted");
        this.price +=backPackPrice;


    }
     public void getBill(){
        String bill=" ";

        System.out.println("Pizza: " + basePizzaPrice);
        if(isExtraCheeseAdded){
            bill += "Extra Cheese added: " + extraCheesePrice+ "\n";
        }
         if(isExtraToppingsAdded){
            bill += "Extra Toppings added: " + extraToppingsPrice+ "\n";
        }
         if(isOptedForTakeAway){
            bill += "Take Away: " + backPackPrice+ "\n";
        }

        bill += "bill: " +this.price +"\n";
        System.out.println(bill);




     }
    
}

class DeluxPizza extends Pizza{
    public DeluxPizza(Boolean veg) {
        super(veg);
        super.addExtraCheese();
        super.addExtraToppings();
         }

        public void addExtraCheese(){

        }
        public void addExtraToppings(){

        }


   
}
