abstract class shape
{
	abstract void draw();
}
class rectangle extends shape
{
	void draw()
	{
		System.out.println("Drawing rectangle");
	}
}
class circle extends shape
{
	void draw()
	{
		System.out.println("Drawing circle");

	}
}
class test_abstract
{
	public static void main(String[] args)
	{
		shape s;
		s=new circle();
		s=new rectangle();
		s.draw();
	}
}