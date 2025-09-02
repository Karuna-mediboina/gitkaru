class Animal{
public void makesound(){
System.out.println("Animal makes a sound");
}
}
class Dog extends Animal{
public void makesound(){
System.out.println("Dog barks");
}
}
class cat extends Animal{
public void makesound(){
System.out.println("cat meows");
}
}
public class Myclass{
public static void main(String[] args){
Animal ob1=new Animal();
ob1.makesound();
Dog ob2=new Dog();
ob2.makesound();
cat ob3=new cat();
ob3.makesound();
}
}
