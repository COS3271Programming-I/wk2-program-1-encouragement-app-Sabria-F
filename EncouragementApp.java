import java.util.Scanner;
public class EncouragementApp {
static Scanner userinput=new Scanner(System.in);
public static void main(String[] args){


    String first;
    System.out.print("Enter your first name -->");
    first= userinput.nextLine();

    String middle;
    System.out.print("Enter your middle name -->");
    middle = userinput.nextLine();

    String last;
    System.out.print("Enter your last name -->");
    last = userinput.nextLine();

    System.out.println("\n\n\n");


    System.out.println("Sing unto the LORD, O ye saints of his,");
    System.out.println("and give thanks at the remembrance of his holiness.");
    System.out.println("For his anger endureth but a moment;");
    System.out.println("in his favor is life: weeping may endure for a night;");
    System.out.println("but joy cometh in the morning.");
    System.out.println("\t\t\tPSALM 30:4-5");
    System.out.println("Trust in the LORD "+ first + " "+middle+" "+last+"!");

    System.out.println("\n\n");

    System.out.println("En español:");
    System.out.println("Canten al SEÑOR, ustedes sus fieles; alaben su santo nombre.");
    System.out.println("Porque sólo un instante dura su enojo,");
    System.out.println("pero toda una vida su bondad.");
    System.out.println("Si por la noche hay llanto,");
    System.out.println("por la mañana habrá gritos de alegría.");
    System.out.println("¡Cree en Diós "+" "+first+" "+middle+" "+last+"!");

    








}}
