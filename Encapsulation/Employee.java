class Main{
    public static void main(String[] args){
        Employee emp = new Employee();
        emp.setSalary(110000);
        emp.setSalary(110000*2);
        double finalSal=emp.getSalary();
        System.out.println(finalSal);
    }
}



class Employee{
    private double salary=75000;
    public void setSalary(double newSalary){
        salary=newSalary;
    } 
    public double getSalary(){
        return salary;
    }
}
