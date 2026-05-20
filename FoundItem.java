package entity;

public class FoundItem extends Item {
public FoundItem(String itemName, String description, String location, String date) 
{
super(itemName, description, location, date);
}
public String getType() 
{return type; 
}
}
