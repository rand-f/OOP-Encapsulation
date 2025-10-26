public class Employee {
    // data
    private String id;
    private String name;
    private int salary = 0;

    // constructors
    public Employee (){

    }

    public Employee(String id, String name, int salary) throws Exception{
        if (salary < 0) {
            throw new Exception("Salary cannot be negative");
        }
        this.id = id;
        this.name = name;
        this.salary =salary;
    }
    // requierd methods
    public int AnnualSalary() throws Exception{
        if (salary < 0) {
            throw new Exception("Invalid salary cannot calculate annual salary");
        }
        return this.salary*12;
    }
    public int raisedSalary(int percent) throws Exception{
        //here I am assuming for example if percent=20 that means 20% raise to the original salary
        // so the operation is salary + 20%, 20% of the salary is (20 * salary)/100
        if (percent <= 0) {
            throw new Exception("raise percentage must be positive");
        }
        this.salary += ((percent * this.salary) / 100);
        return this.salary;
    }
    @Override
    public String toString() {
        return "Employee's information " +
                "\n [id=" + this.id + ", name=" + this.name + ", salary=" + this.salary + "]";
    }

    // setters and getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(int salary) throws Exception {
        if (salary < 0) {
            throw new Exception("Salary cannot be negative");
        }
        this.salary = salary;
    }
}
