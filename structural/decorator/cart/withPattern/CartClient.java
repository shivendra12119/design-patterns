package structural.decorator.cart.withPattern;

/*
    With decorator design pattern

*/

interface Cart {
    double cost();
}

class SimpleCart implements Cart {
    private double total;

    public SimpleCart(double total) {
        this.total = total;
    }

    @Override
    public double cost() {
        return total;
    }
}

abstract class CartDecorator implements Cart {
    protected Cart decoratedCart;

    public CartDecorator(Cart cart) {
        this.decoratedCart = cart;
    }
}

class DiscountDecorator extends CartDecorator {
    public DiscountDecorator(Cart cart) {
        super(cart);
    }

    @Override
    public double cost() {
        return decoratedCart.cost() * 0.9; // 10% discount
    }
}

class TaxDecorator extends CartDecorator {
    public TaxDecorator(Cart cart) {
        super(cart);
    }

    @Override
    public double cost() {
        return decoratedCart.cost() * 1.07; // 7% tax
    }
}

public class CartClient {
    public static void main(String[] args) {
        Cart cart = new SimpleCart(100.0);
        System.out.println("Simple Cart Cost: " + cart.cost());

        cart = new TaxDecorator(cart);
        System.out.println("Taxed Cart Cost: " + cart.cost());

        cart = new DiscountDecorator(cart);
        System.out.println("Discounted & Taxed Cart Cost: " + cart.cost());
    }
}
