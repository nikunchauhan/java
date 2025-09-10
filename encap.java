
class Human{
   private int age;//=11;//accesible in same claSS
    String name;//= //"navin";//by 
    public int getAge(){
        return age;
    }
    //get values getter
    //set the values setterr
public void setAge(int a){
    age=a;
}    

public Human(int age, String name) {
    this.age = age;//with instance we use thiss
    this.name = name;//this keyword represnt current objjectt
}
public String getName(){
    return name;
}
public void setName(String b){
    name=b;
}

}



public class encap {
    public static void main(String[] args) {
        
    
Human obj=new Human();//objectt
    // obj.age=11;
    // obj.name="Navin";
    obj.setAge(39);
    obj.setName("palak");
    System.out.println(obj.getName());
}
}