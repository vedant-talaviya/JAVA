class outerclass
{
    static class StaticNestedClass
    {
        void display()
        {
            System.out.println("Inside static nested class");
        }
    }
}
public class staticnested
{
    public static void main(String[] args)
    {
        outerclass.StaticNestedClass nested = new outerclass.StaticNestedClass();
        nested.display();
    }
}