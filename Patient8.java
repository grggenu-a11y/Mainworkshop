class Patient8 {
    String patientName;
    int age;
    int daysAdmitted;
    double dailyCharge;


    public Patient8(String name, int age, int days, double charge) {
        this.patientName = name;
        this.age = age;
        this.daysAdmitted = days;
        this.dailyCharge = charge;
    }

    
    public double calculateTotalBill() {
        double total = daysAdmitted * dailyCharge;

        
        if (daysAdmitted > 7) {
            total = total * 0.90; 
        }
        
        return total;
    }

    
    public void displayDetails() {
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Days Admitted: " + daysAdmitted);
        System.out.println("Daily Charge: ₹" + dailyCharge);
        System.out.println("Final Bill Amount: ₹" + calculateTotalBill());
        System.out.println("------------------------------------");
    }
}