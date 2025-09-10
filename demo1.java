
class Mobile{
String brand;//these are instance variable
int price;
 static String name;//sjared by all the object

//public static void main(String[] args) {
static{ //static block called only once
    name="phone";
    System.out.println("in static block");
}
public Mobile(){
brand="";
price=200;
System.out.println("in constructoe");


}


 public void show(){//not static it is instancxe methodd
    System.out.println(brand +" : "+price +" :" +name+" : ");
}
public static void show1(Mobile obj){

    System.out.println(obj.brand+" :"+obj.price+" :"+name);
}
}



public class demo1 {
    public static void main(String[] args) {
        Class.forName(className:"Mobile");
       Mobile obj1=new Mobile();
       obj1.brand="Apple";
       obj1.price=1500;
       Mobile.name="samrtphone"; 

//static variable call with class nmae not objj
       Mobile obj2=new Mobile();
       obj2.brand="samsung";
       obj2.price=1700;
       obj2.name="samrtphone"; 
       obj1.name="oppo";
       obj1.show();
       obj2.show();
       Mobile.show1(obj1);
    }

//we cannot use non static  ariable in static m,atheod
//we simply use onon static according to refernce vaarible 

}
