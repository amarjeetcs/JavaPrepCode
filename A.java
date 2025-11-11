interface A {
void msg();
} 
interface B {
void msg(); 
} 
class C implements A, B 
{ 
 void msg()
{
System.out.println("overrided method");
}
 // Suppose if it is.
public static void main(String args[]) 
{ 
  C obj = new C(); 
  obj.msg();//Now which msg() method would be called? 
 } 
}
INSERT INTO emp (name, city, salary, salary1, id, email) 
VALUES ('sanjeet', 'bihar', 0.00, 0, 11, NULL),('sanjeet', 'bihar', 0.00, 0, 12, NULL),('sanjeet', 'bihar', 0.00, 0, 13, NULL);
CREATE TABLE Employees1 (
    emp_id INT PRIMARY KEY,
    emp_name VARCHAR(50) NOT NULL,
    emp_age int,
    CHECK (emp_age<=60 and emp_age>=18)
);

INSERT INTO employees1 (emp_id, emp_name, emp_age, emp_salary)
VALUES (108, 'Jane Smith', 28, 60000.00);
