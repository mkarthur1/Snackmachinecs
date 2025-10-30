
/**
 * Write a description of class SnackMachine here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.ArrayList;
import java.util.List;

public class SnackMachine
{
    // instance variables - replace the example below with your own
    private ArrayList<PackOfCrisps> packets;
    private int capacity;
    private int cost;
    private int payment;
    private ArrayList<Penny> pennies;
    
    /**
     * Constructor for objects of class SnackMachine
     */
    public SnackMachine(int size, int price)
    {
        // initialise instance variables
        packets = new ArrayList<>();
        capacity = size;
        cost = price;
        payment = 0;
        pennies = new ArrayList<>();
    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public int getCost()
    {
        // put your code here
        return cost;
    }
    
    public void addPack(PackOfCrisps pack)
    {
        if (packets.size()<capacity)
        {
            packets.add(pack);
        }
        else
        {
            System.out.println("cannot add packs, machine is full");
        }
    }
    
    public int countPacks(String flavour)
    {
        int count = 0;
        for (PackOfCrisps pack : packets)
        {
            if (pack.getFlavour() == flavour);
            count = count + 1;
        }
        return count;
    }
    
    public void insertMoney(Penny penny)
    {
        pennies.add(penny);
        payment = payment + 1;
    }
    
    public PackOfCrisps buyPack(String flavour)
    {
        if (payment == cost)
        {
            if (countPacks(flavour) > 0)
            {
                for (PackOfCrisps pack : packets)
                {
                    if(pack.getFlavour() == flavour)
                    {
                    packets.remove(pack);
                    return pack;
                    }
                }
            
            }
            else
            {
                System.out.println("that specifc pack of crisp is not available");
                return null;
            }
        }
        else
        {
            System.out.println("add more pennies");
            return null;
        }
        return null;
    }
    
    public void describe()
    {
        System.out.println("The snack machine has" + packets.size() + "packets of crisps left and has taken" + cost + "pennies");
    }
}
