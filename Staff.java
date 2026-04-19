class Staff extends Personweek9 {
    private double workingHours;
    private double ratePerHour;
    
    public Staff(int id, String name, double basicSalary, String collegeName, double workingHours, double ratePerHour) {
        super(id,name,basicSalary, collegeName);
        this.workingHours = workingHours;
        this.ratePerHour = ratePerHour;
        
        
    }
    
    
    
    public double calculateTotalSalary() {
        return workingHours * ratePerHour;
        
}



 
 public void displayPeople() {
    super.displayPeople();
    System.out.println("workingHours : " + workingHours);
    System.out.println("ratePerHour : " + ratePerHour);
    System.out.println("Total Salary : " + calculateTotalSalary());
    
}
}