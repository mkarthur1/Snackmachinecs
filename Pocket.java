
import java.util.HashSet;
/**
 * Write a description of class Pocket here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Pocket
{
    // instance variables - replace the example below with your own
    private HashSet<Penny> pennies;

    /**
     * Constructor for objects of class Pocket
     */
    public Pocket(int size)
    {
        // initialise instance variables
        pennies = new HashSet<Penny>();
        for (int pntr = 0; pntr < size; pntr = pntr + 1)
        {
            pennies.add(new Penny());
        }
    }
    
    public int pennyCount()
    {
        return pennies.size();
    }
    
    public Penny removePenny()
    {
        if(pennies.isEmpty())
        {
            return null;
        }
        
        Penny Penny = pennies.iterator().next();
        pennies.remove(Penny);
        return Penny;

    }
    
    
    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    //public int sampleMethod(int y)
    //{
        // put your code here
        //return x + y;
    //}
}
