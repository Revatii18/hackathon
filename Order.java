package com.tka.hackathon.tka.com;
/*
 * Create an Order class with attributes like orderId , orderDate , and totalAmount .
 *  Implement methods to display the order details. 
 *  Now, create a subclass called OnlineOrder that inherits from the Order class.
 *  The OnlineOrder class should have an additional attribute shippingAddress.
 * Override the display method in the OnlineOrder class to include the shipping address.
 *     Create an instance of the OnlineOrder class 
 *     and demonstrate its functionality by displaying its details, 
 *     including the shipping address.
 */
public class Order 
{

	int orderId ;
	String orderDate ;
	double totalAmount ;
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public String getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public Order(int orderId, String orderDate, double totalAmount) {
		super();
		this.orderId = orderId;
		this.orderDate = orderDate;
		this.totalAmount = totalAmount;
	}
	public Order() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public void displayOrderData (int orderId , String orderDate , double totalAmount)
	{
		System.out.println("******************");
		System.out.println("Order Id :"+orderId);
		System.out.println("Order Date :"+orderDate);
		System.out.println("Order Total Amount :"+totalAmount);
		System.out.println("Thank you !! ");
	}
	
}
