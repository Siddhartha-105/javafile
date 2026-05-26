/*  create java application where we 1 concrete class which contains 1 parameterized constructor and 1defined method inherit this class into an abstract that contain s 1 parameterized constructor and 1 define method and 2 abstract method and inherit this class another concrete class to provide functionality invoke all properties under the main method by using dynamic inputs  */


import java.util.Scanner;
class A{
A(int a){
System.out.println("a con");
System.out.println(a);
}
void m1(){
System.out.println("nor method m1 from class a"):
}
abstract ab extends A{
ab(int a){
super(a);
System.out.println(a);
}
abstract void m2(boolean d);
void m3(String s){
System.out.println(s);
}
class Ab2 extends ab{
Ab2(int a){
super(a);
}
void m2(boolean a){
System.out.println(a);
return;
}
public static void main(String []args){
ab ob=new Ab2(20);
ob.m1();
ob.m3("hii");
ob.m2(true);
}
}

