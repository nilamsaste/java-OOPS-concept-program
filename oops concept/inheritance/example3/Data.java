public class Data
{
	public void display()
	{
		wipro w=new wipro();
		w.owner="nilam";
		w.product="java";
		w.turnover=20000l;
		w.name="Itcompany";
		w.type="testing";
	
		System.out.println(w.owner);
		System.out.println(w.product);
		System.out.println(w.turnover);
		System.out.println(w.name);
		System.out.println(w.type);
		
	}
	public static void main(String[] args)
	{
		Data d=new Data();
		d.display();
	}
}