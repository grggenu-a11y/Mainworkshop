class Teacher extends Personweek9 {
    private String subject;
    private double bonus;
    
    public Teacher(int id, String name, double basicSalary, String collegeName, String subject, double bonus) {
        super(id,name,basicSalary, collegeName);
        this.subject = subject;
        this.bonus = bonus;
        
        
    }
    
    
    
    public double calculateTotalAnnualSalary() {
        return super.calculateAnnualSalary() + bonus;
}



 @Override
 public void displayPeople() {
    super.displayPeople();
    System.out.println("Subject : " + subject);
    System.out.println("Bonus : " + bonus);
    System.out.println("Total AnnualSalary : " + calculateTotalAnnualSalary());
    
    
}
    
    
}

