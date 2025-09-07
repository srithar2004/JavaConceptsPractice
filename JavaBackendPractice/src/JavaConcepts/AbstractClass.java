package JavaConcepts;

//import jdk.internal.loader.AbstractClassLoaderValue.Sub;

interface Subjects{
	public  void Marks();
}

class Maths implements Subjects{
	
	public void Marks() {
		System.out.println("Maths Marks: "+92);
	}
	
}

class English implements Subjects{
	
	public void Marks() {
		System.out.println("English Marks: "+93);
	}
}
abstract class FourWheeler{
	abstract void sound();
}

class Vehicle extends FourWheeler{
	void sound() {
		System.out.println("Vehicle Started Successfully !!");
	}
}

class Bike extends FourWheeler{
	void sound() {
		System.out.println("Bike Started Successfully!!");
	}
}
public class AbstractClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FourWheeler four = new Vehicle();
		four.sound();
		
		FourWheeler ff = new Bike();
		ff.sound();
		
		Subjects sb = new Maths();
		sb.Marks();
		
		Subjects sub = new English();
		
		sub.Marks();
	}

}
