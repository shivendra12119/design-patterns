package structural.decorator.coffee.withoutpattern;


/*
      Without decorator design pattern
 */


class Coffee {
    public String getDescription() {
        return "Coffee";
    }

    public double cost() {
        return 5.0;
    }
}

class MilkCoffee extends Coffee {
    @Override
    public String getDescription() {
        return super.getDescription() + ", Milk";
    }

    @Override
    public double cost() {
        return super.cost() + 1.0;
    }
}

class SugarCoffee extends Coffee {
    @Override
    public String getDescription() {
        return super.getDescription() + ", Sugar";
    }

    @Override
    public double cost() {
        return super.cost() + 0.5;
    }
}

class WhipCoffee extends Coffee {
    @Override
    public String getDescription() {
        return super.getDescription() + ", Whip";
    }

    @Override
    public double cost() {
        return super.cost() + 1.5;
    }
}

class MilkSugarCoffee extends Coffee {
    @Override
    public String getDescription() {
        return super.getDescription() + ", Milk, Sugar";
    }

    @Override
    public double cost() {
        return super.cost() + 1.0 + 0.5;
    }
}

// Example usage
public class CoffeeShop {
    public static void main(String[] args) {
        Coffee coffee = new Coffee();
        System.out.println(coffee.getDescription() + " $" + coffee.cost());

        Coffee milkCoffee = new MilkCoffee();
        System.out.println(milkCoffee.getDescription() + " $" + milkCoffee.cost());

        Coffee sugarCoffee = new SugarCoffee();
        System.out.println(sugarCoffee.getDescription() + " $" + sugarCoffee.cost());

        Coffee whipCoffee = new WhipCoffee();
        System.out.println(whipCoffee.getDescription() + " $" + whipCoffee.cost());

        Coffee milkSugarCoffee = new MilkSugarCoffee();
        System.out.println(milkSugarCoffee.getDescription() + " $" + milkSugarCoffee.cost());
    }
}
