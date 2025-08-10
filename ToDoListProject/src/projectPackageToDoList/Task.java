package projectPackageToDoList;

public class Task {
	private String name;
	private Boolean completion = false;
	
	//constructor
	Task(String name){
		this.name = name;
	}
	
	public void markCompleted() {
		completion = true;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public Boolean getCompletion() {
		return completion;
	}

}
