public class test
{
	public static void main(String[] args)
	{
		test t=new test();
	
		A a1=new A();
		a1.m2();
		a1.m3();
		System.out.println(a1.s);
		System.out.println(a1.a);

		B b1=new B();
		b1.m1();
		b1.m2();
		b1.m3();
		System.out.println(b1.a);
		System.out.println(b1.b);
		System.out.println(b1.s);
	
		C c1=new C();
		c1.m1();
		c1.m2();
		c1.m3();
		System.out.println(c1.s);
		System.out.println(c1.a);
		System.out.println(c1.ch);

		D d1=new D();
		d1.m1();
		d1.m2();
		d1.m3();
		System.out.println(d1.a);
		System.out.println(d1.b);
		System.out.println(d1.s);
	
		A a2=new B();
		a2.m2();
		a2.m3();
		System.out.println(a2.s);
		System.out.println(a2.a);

		A a3=new C();
		a3.m2();
		a3.m3();
		System.out.println(a3.s);
		System.out.println(a3.a);

		B b2=new D();
		b2.m1();
		b2.m2();
		b2.m3();
		System.out.println(b2.a);
		System.out.println(b2.b);
		System.out.println(b2.s);
		

		
	

	}
}