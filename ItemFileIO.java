package fileio;

import entity.Item;
import entity.LostItem;
import entity.FoundItem;
import exception.InvalidInputException;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ItemFileIO {

    private static final String FILE_PATH ;

 
    public void saveItem(Item item) throws IOException {
        
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) 
		{
            writer.write(item.toFileString());
            writer.newLine();
        }
    }

    
    public List<Item> getAllItems() throws IOException
	{
        List<Item> items = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists())
			return items;
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH)))
		{
        String line;
        while ((line = reader.readLine()) != null){
        if (line.trim().isEmpty())
	    continue;
        String[] p = line.split(",");
        if (p.length >= 5)
      {
           String type = p[0];
           String name = p[1];
           String desc = p[2];
           String loc  = p[3];
           String date = p[4];
         if (type.equals("Lost") 
		 {
    
		 items.add(new LostItem(name, desc, loc, date));
                    } 
	else 
{
      items.add(new FoundItem(name, desc, loc, date));
 }
 }
 }
 }
  return items;
 }

    
    public List<Item> getItemsByType(String type) throws IOException {
        List<Item> result = new ArrayList<>();
        for (Item item : getAllItems()) {
            if (item.getType().equalsIgnoreCase(type)) result.add(item);
        }
        return result;
    }

   
    public void validateItem(String name, String desc, String location, String date)
     hrows InvalidInputException {
if (name == null || name.trim().isEmpty())
  throw new InvalidInputException("Item name cannot be empty.");
if (desc == null || desc.trim().isEmpty())
   throw new InvalidInputException("Description cannot be empty.");
 if (location == null || location.trim().isEmpty())
  throw new InvalidInputException("Location cannot be empty.");
    if (date == null || date.trim().isEmpty())
throw new InvalidInputException("Date cannot be empty.");
 }
}
