
/**
 * Write a description of class SnackBar here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.ArrayList;
import java.util.Random;


public class SnackBar
{
    // Over here I am declaring my instamce variables/fields 
    private Random random;
    private String[] crispFlav;// crispFlav represents differents flavours of crisps 
    private SnackMachine snackMachine;
    private ArrayList<Student> student;

    /**
     * Constructor for objects of class SnackBar
     */
    // this is the constructor for the snack bar. the constructor is initialising the fields/instance variables that were already declared 
    public SnackBar(int noStudents, int noCrispsPack,int cost)
    {
        // initialise instance variables
        random = new Random();
        crispFlav = new String[]{"sweet","sour","spicy","barbeque","salty"};
        snackMachine = new SnackMachine(noCrispsPack, cost);
        student = new ArrayList<Student>();
        
        //Over here I am creating student objects and adding them to the student list 
        for (int i = 0; i < noStudents; i = i + 1)
        {
            student.add(new Student(randFlav(), snackMachine)); // Add a new Student with a random flavour and the snack machine 
        }
        
        //Over here I am generating random flavours 
        for (int i = 0; i < noStudents; i = i + 1)
        {
            String randFlav = randFlav();
        }
    }
    
    //main method
    public static void main(String[] args)
    {
        
    }
    
    //This mehod is used to get random flavour from the crispFlav array     
    private String randFlav()
    {
        return crispFlav[ random.nextInt(crispFlav.length)]; //return a random flavour 
    }
    
    //This method describes the state of the snackbar 
    public void describe()
    {
        System.out.println("The SnackBar has" + student.size() + "hungry student");
        System.out.println("The SnackMachine has");
        for (String flavour : crispFlav)
        {
            System.out.println(snackMachine.countPacks(flavour) + "packets of" + flavour + "crisps");
        }
    }
    
    //This method is used to run the snackbar for a specified number of time steps
    public void runSnackBar(int nSteps)
    {
        //this is used to loop through each time step, incrementiing the steps after each iteration
        for (int step = 1; step <= nSteps; step = step + 1)
        {
            System.out.println("Time Step" + step);
            describe(); // the describe method is called in order to display the state
            int randomStudentIndex = random.nextInt(student.size());
            student.get(randomStudentIndex).snackTime();
        }
    }
    
}
