package entity;

public class LostItem extends Item {

    public LostItem(String itemName, String description, String location, String date) {
        super(itemName, description, location, date);
    }

   
    public String getType() 
	{ 
	return type; 
	}
}
