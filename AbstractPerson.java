package entity;
public abstract class AbstractPerson {
private String name;
private String username;
private String password;

public AbstractPerson(String name, String username, String 
{
this.name= name;
this.username= username;
this.password= password;
}
public abstract String getRole();
public String getName()  
{ 
return name; 
}
public String getUsername()
{ 
return username;
}
public String getPassword() 
{
return password; 
}
public void setName(String name)         
{
this.name = name;
}
 public void setUsername(String username) 
{
this.username = username; 
}
public void setPassword(String password) 
{
	this.password = password;
}
public String details() {
return name + "," + username + "," + password + "," + getRole();
}
}
