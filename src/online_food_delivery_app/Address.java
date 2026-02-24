package online_food_delivery_app;

public class Address {

	    private String doorNo;
	    private String streetName;
	    private int pincode;

	    // Constructor
	    
	    public Address(String houseNo, String street, int pincode) {
	        this.doorNo = houseNo;
	        this.streetName = street;
	        this.pincode = pincode;
	    }

	    // Getters method
	    public String getHouseNo() {
	        return doorNo;
	    }

	    public String getStreet() {
	        return streetName;
	    }

	    public int getPincode() {
	        return pincode;
	    }

	    // toString method
	    
	    @Override
	    public String toString() {
	        return doorNo + ", " + streetName + ", " + " - " + pincode;
	    
	}
}
