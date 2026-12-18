abstract class bike
{
	Bike()
	{
		System.out.println("Bike is created");
	}
abstract void run();
void Gearchange()
  { 
   System.out.println("Gear changed");
   }
}
class Honda extends Bike
{
	void run()
	{
		System.out.println("running safely");
	}
}
class abstraction
{
	public static void main(String[] args)
	{
		Bike obj=new Honda();
		obj.run();
		obj.Gearchange();
	}
}