class C3
{
int a= 12;
public void show()
{
System.out.println("in C3");
}
}
class class2
{
public static void main(String args[])
{
C3 c = new C3();
System.out.println(c.a);
c.show();
}
}