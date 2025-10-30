
/**
 * Write a description of class Student here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Student
{
    //This static variable is used to keep track of the number of students
    private static int STUDENT_ID = 0;
    // instance variables - replace the example below with your own
    private String favCrisp;
    private SnackMachine snackMachine;
    private String identityNo; // identityNo represents the students identity number
    private Pocket stdntPckt; // stdntpckt represnt the students pocket
    private PackOfCrisps packBought;

    /**
     * Constructor for objects of class Student
     */
    public Student(String flavour, SnackMachine machine)
    {
        // Over here I am initialising my instance variables/fields
        favCrisp = flavour;
        STUDENT_ID = STUDENT_ID + 1; // this is used to increment the student ID counter 
        identityNo = "student" + STUDENT_ID;
        stdntPckt = new Pocket(20); // over here i am creating a student pocket object with 20 pennies 
        packBought = null; // packBought is set to null because because to start of with the student has not bought a pack 
        snackMachine = machine;
        
    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    private void buyCrisps()
    {
        // this checks is the student has enough money to buy a pack 
        if (stdntPckt.pennyCount() < snackMachine.getCost())
        {
            System.out.println(identityNo + " doesn't have enough money to buy  pack");
            return;
        }
        //this checks if the snack machine has the students favourite crisps
        if (snackMachine.countPacks(favCrisp) == 0)
        {
            System.out.println(" the machine has ran out of " + identityNo + " favourite " + favCrisp + " crisps!");
        }
        //Over her i am using a for loop to take the same amount of pennies the student inserted into the snack machine 
        for(int i=0; i < snackMachine.getCost();i = i + 1)
        {
            Penny penny = stdntPckt.removePenny();
            if(penny==null)
            {
                snackMachine.insertMoney(penny);
            }
        }
        //buys the pack of crisps from the Snack machine
        packBought = snackMachine.buyPack(favCrisp);
    }
    
    // this method runs the students nack time activities 
    public void snackTime() 
    {
        if (packBought == null) 
        {
            System.out.println(identityNo + " is buying a pack of crisps");
            buyCrisps();
        } 
        else if (packBought.isClosed()) 
        {
            System.out.println(identityNo + " is opening the packet");
            packBought.open();
        } 
        else if (packBought.isEmpty()) 
        {
            System.out.println(identityNo + " has finished the packet!");
            packBought = null;
        } 
        else 
        {
            System.out.println(identityNo + " is eating a favourite " + packBought.getFlavour() + " crisp");
            packBought.eatCrisps();
        }
    }
}
