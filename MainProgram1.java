package program1;

import mathematics.Addition;
import mathematics.Division;
import mathematics.geometry.Triangle;
import mathematics.geometry.Square;
import bank.DebitCard;
import bank.CreditCard;
import ecommerce.Product;
import ecommerce.Order;

public class MainProgram1{
	
	public static void main(String[] args){
		
		Addition addition = new Addition();
		addition.additionOperation1();
		addition.additionOperation2();
		
		Division division = new Division();
		division.divisionOperation1();
		division.divisionOperation2();
		
		Triangle triangle = new Triangle();
		triangle.triangleOperation1();
		triangle.triangleOperation2();
		
		Square square = new Square();
		square.squareOperation1();
		square.squareOperation2();		
		
		DebitCard debitcard = new DebitCard();
		debitcard.debitCardOperation1();
		debitcard.debitCardOperation2();
		
		CreditCard creditcard = new CreditCard();
		creditcard.creditCardOperation1();
		creditcard.creditCardOperation2();
		
		Product product = new Product();
		product.productOperation1();
		product.productOperation2();
		
		Order order = new Order();
		order.orderOperation1();
		order.orderOperation2();

	}
}
