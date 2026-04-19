public class ScholarshipcheckerWeek4
{
    public static void main(String[] args) {
        double GPA =3.2 ;
        if(GPA>=0.0 && GPA<=4.0){
        
        if(GPA>=3.6){
            System.out.println("Grade A+");
    
        }
        else if (GPA>=3.2){
            System.out.println("Grade A");
        }
        else if (GPA>=2.8){
            System.out.println("Grade B+");
        }
        else if (GPA>=2.4){
            System.out.println("Grade B");
        }
        else if (GPA>=2.0){
            System.out.println("Grade C+");
        }
        else if (GPA>=1.6){
            System.out.println("Grade C");
        }
        else {
            
            System.out.println("Grade F");
        }
    }
        else {
            
            System.out.println("Invalid GPA");
        }
    }

    
}