
class Human{
private int age;
private String name;
}

public int getAge(){
    return age;
}
public int getName(){
    return name;
}

public void setName(String name){
    this.name=name;
}
public void setAge(int age){
    this.age=age;
}
public Human()
{
    age=12;
    name="Naveen";
}
public Human(int a,String n)//paramaetrizee
{
    age=a;
    name=n;
}


public class construct {
    public static void main(String[] args) {
        Human obj=new Human();//default 
        Human obj1=new Human(18,"Naveen");
        System.out.println(obj.getName()+": "+obj.getAge());
    }
}
//class,interface=Calc,Runale    first leter shou;d vcapital
//variable anad method =marhs,show
//constantt=PIE,BRAND
//camle casing==  ShowMyCase
//snakecase== nikun_vhauh_jhs
