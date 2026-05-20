package entity;

public class User extends AbstractPerson {

    private String phone;

    public User(String name, String username, String password, String phone) {
        super(name, username, password);
        this.phone = phone;
    }

   
    public String getRole()
	{
		return role;
	}

    public String getPhone() 
	{ 
	return phone; 
	}
    public void setPhone(String phone) 
	{ 
	this.phone = phone; 
	}

  
    public String details() {
        return getName() + "," + getUsername() + "," + getPassword() + "," + getRole() + "," + phone;
    }
}
