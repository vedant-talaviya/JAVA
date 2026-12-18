enum Level
{
    LOW,
    MEDIUM,
    HIGH
}
public class enum_switch
{
    public static void main(String[] args)
    {
        Level myvar=Level.MEDIUM;
        switch(myvar)
        {
            case LOW:
              System.out.println("low level");
              break;
            case MEDIUM:
              System.out.println("medium level");
              break;
            case HIGH:
               System.out.println("high level");
               break;
        }
    }
}
