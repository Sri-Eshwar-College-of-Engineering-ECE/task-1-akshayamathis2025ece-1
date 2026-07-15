abstract class FoodItem {
    String foodName;
    double basePrice;

    FoodItem(String foodName, double basePrice) {
        this.foodName = foodName;
        this.basePrice = basePrice;
    }

    abstract double calculatePrice();
}

class Pizza extends FoodItem {
    Pizza(String foodName, double basePrice) {
        super(foodName, basePrice);
    }

    double calculatePrice() {
        return basePrice + (basePrice * 0.10);
    }
}

class Burger extends FoodItem {
    Burger(String foodName, double basePrice) {
        super(foodName, basePrice);
    }

    double calculatePrice() {
        return basePrice + 30;
    }
}

class Biryani extends FoodItem {
    Biryani(String foodName, double basePrice) {
        super(foodName, basePrice);
    }

    double calculatePrice() {
        return basePrice + 50;
    }
}

public class FoodDelivery {
    public static void main(String[] args) {

        FoodItem[] food = {
            new Pizza("Veg Pizza", 300),
            new Burger("Cheese Burger", 180),
            new Biryani("Chicken Biryani", 250)
        };

        for (FoodItem f : food) {
            System.out.println("Food Name : " + f.foodName);
            System.out.println("Final Price : ₹" + f.calculatePrice());
        }
    }
}