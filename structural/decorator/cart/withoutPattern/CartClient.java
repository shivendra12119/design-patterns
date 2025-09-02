package structural.decorator.cart.withoutPattern;


/*
      Without decorator design pattern
 */

class Cart {
    double total;

    double getFinalPrice() {
        return total;
    }
}

class DiscountedCart extends Cart {

    @Override
    double getFinalPrice() {
        return total * 0.90;
    }
}

class TaxedCart extends Cart {

    @Override
    double getFinalPrice() {
        return total * 1.07;
    }
}

class DiscountedTaxedCart extends Cart {

    @Override
    double getFinalPrice() {
        return total * 0.90 * 1.07;
    }
}

// Example usage
public class CartClient {
    public static void main(String[] args) {
        Cart cart = new Cart();
        cart.total = 100.0;
        System.out.println("Cart Final Price: " + cart.getFinalPrice());

        cart = new TaxedCart();
        cart.total = 100.0;
        System.out.println("TaxedCart Final Price: " + cart.getFinalPrice());

        cart = new DiscountedCart();
        cart.total = 100.0;
        System.out.println("DiscountedCart Final Price: " + cart.getFinalPrice());

        cart = new DiscountedTaxedCart();
        cart.total = 100.0;
        System.out.println("DiscountedTaxedCart Final Price: " + cart.getFinalPrice());
    }
}
