class Encapsulation{
	private String name;
	private String id;
	private int age;
	public int getAge(){
		return age;
	}
	public String getName(){
		return name;
	}
	public String getId(){
		return id;
	}
	public void setName(String newName){
		name=newName;
	}
	public void setAge(int newAge){
		age=newAge;
	}
    public void setID(String newId){
    	id=newId;
    }
}
public class RunEncapsulation{
	public static void main(String[] args){
	   Encapsulation encap=new Encapsulation();
	   encap.setName("Dikshit");
	   encap.setId("BCA001");hy
	   encap.setAge(20);
	   System.out.println("Name:"+encap.getName());
	   System.out.println("ID:"+encap.getId());
	   System.out.println("Age:"+encap.getAge());
	}
}