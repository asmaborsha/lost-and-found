package entity;

public abstract class Item {

private String itemName;
    private String description;
    private String location;
    private String date;

    public Item(String itemName, String description, String location, String date) {
    this.itemName= itemName;
     this.description = description;
    this.location= location;
     this.date= date;
}
    public abstract String getType();
    public String getItemName()    
{
	return itemName;
}
    public String getDescription() {
		return description; 
}
    public String getLocation()    {
		return location; 
}
    public String getDate() {
		return date;
}

    public void setItemName(String itemName)       
{ 
	this.itemName = itemName; 
}
    public void setDescription(String description) {
	this.description = description; 
}
    public void setLocation(String location)
{
	this.location = location; 	
}
    
	public void setDate(String date)               
{ 
	this.date = date;
}

    public String details() {
return getType() + "," + itemName + "," + description + "," + location + "," + date;
    }

    
public String todetails()
{
return  + getType() + "/n"+ itemName +"/n"+ location +"/n"  + date;
    }
}
