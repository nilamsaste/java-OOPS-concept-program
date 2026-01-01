public class Test
{
	public A m1()
	{
		A a=new A();
		B b=new B();
		C c=new C();

		return a;
		// return b;
		// return c;
	}
	public B m2()
	{
		B b=new B();
		C c=new C();

		return b;
		//return c;
		//return a ----compile error
	}
	public C m3()
	{
		C c=new C();
		return c;
	}

	public static void main(String[] args)
	{
		Test t=new Test();
		A a=t.m1();
	
		System.out.println(a);

		B b=t.m2();
		System.out.println(b);

		C c=t.m3();
		System.out.println(c);
	}
}