package simplejava;

public class ThisKeyWord 
{
int a,b;// class variable

//ThisKeyWord(int a,int b)
//{
//	this.a=a;//this. shows it represent the class variable
	//this.b=b;
//}  we want to use the same name for class variable and local variable
// in the case3 of user defined method
void setdata(int x,int y) {
	a=x;
	b=y;
}

	void display()
	{
		
	System.out.println(a);
		System.out.println(b);
		
	}


public static void main(String[]args) {

	ThisKeyWord th=new ThisKeyWord();//invoke the constructor
	th.setdata(100,200);//here we have to pass the value bcz it si not a constructor
	th.display();
}
}