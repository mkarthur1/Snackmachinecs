
/**
 * Write a description of class PackOfCrisps here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PackOfCrisps
{
    //Over here I am declaring the instance variables/fields 
    private boolean open;    
    private int numOfCrisps;
    private String flavour; 
    

    /**
     * Constructor for objects of class PackOfCrisps
     */
    // this is my PackOfCrisps constructor
    public PackOfCrisps(String taste)
    {
        // Over here I am initialising the instance variables/fields
        open = false;
        numOfCrisps = 10;
        flavour = taste;
    }

    // this method checks if the pack of crisp is empty by using boolean. if the number of crisps is 0 return true else if return false   
    public boolean isEmpty()
    {
        if (numOfCrisps == 0)
            {
                return true;
            }
        else 
        {
            return false;
        }
    }
    
    //this method checks if the pack of crisp is closed 
    public boolean isClosed()
    {
        if (open == true)
            {
                return true;
            }
        else 
        {
            return false;
        }
    }
    
    //opens the pack of crisp without returning anything 
    public void open()
    {
        open = true;
    }
    
    // This methods gets and returns the flavour of the crisp
    public String getFlavour()
    {
        return flavour;
    }
    
    //This method imitates eating a crisp. This is represented by the number of crisps (numOfCrisps) being deducted by 1 everytime this method is invoked.
    public void eatCrisps()
    {
        // It first checks if the pack is closed. if closed a message to open the pack is displayed to the user 
        if (open == false)
            {
               System.out.println("Need to open the packet first");
            }
         
        else if (isEmpty())
            {
                System.out.println("the packet is empty");
            }
        else
            {
              numOfCrisps = numOfCrisps - 1;  
            }    
    }
    
}
