package generics;

public class Pojo {

	String name;
	String description;
	 
	public  Pojo(String name,String description) {
		this.name=name;
		this.description=description;
	}
	public Pojo() {
		
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
}
