package com.tka.hackathon.tka.com;

public class OnlineOrder extends Order 
{
	int orderId ;
	String orderDate ;
	String shippingAddr ;
	double totalAmount ;
	
public OnlineOrder(int orderId, String orderDate, double totalAmount, int orderId2, String orderDate2,
			String shippingAddr, double totalAmount2) {
		super(orderId, orderDate, totalAmount);
		orderId = orderId2;
		orderDate = orderDate2;
		this.shippingAddr = shippingAddr;
		totalAmount = totalAmount2;
	}


public OnlineOrder() {
	// TODO Auto-generated constructor stub
}


{
	
	}
public void displayOrderData (int orderId , String orderDate , String shippingAddr , double totalAmount)
	{
		System.out.println("******************");
		System.out.println("Order Id :"+orderId);
		System.out.println("Order Date :"+orderDate);
		System.out.println("Order Shipping Address is  : "+shippingAddr);
		System.out.println("Order Total Amount :"+totalAmount);
		System.out.println("Thank you !! ");
	}
	
	
	public static void main(String[] args) 
	{
		
		OnlineOrder od = new OnlineOrder();
		od.displayOrderData( 101, "May13", 400);
		od.displayOrderData(102 , "May12" , "Pune" ,500);
	}

}
