class Personweek9 { 
    protected int id;
    protected String name;
    protected double basicSalary;
    static String collegeName;
    
    public Personweek9(int id, String name, double basicSalary, String collegeName) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
        this.collegeName = collegeName;
        
    }
    
    public double calculateAnnualSalary(){
        return basicSalary * 12;
        
    }
    
    public void displayPeople() {
        System.out.println("Person ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Pay: " + basicSalary);
        System.out.println("CollegeName: " + collegeName);
    }
    

    
}


