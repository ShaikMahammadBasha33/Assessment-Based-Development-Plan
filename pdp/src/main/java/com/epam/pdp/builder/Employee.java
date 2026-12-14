package com.epam.pdp.builder;

public final class Employee {
    private final int id;
    private final String name;
    private final String department;
    private final String email;
    private final double salary;

    private Employee(Builder builder)
    {
        this.id = builder.id;
        this.name= builder.name;
        this.department= builder.department;
        this.email= builder.email;
        this.salary = builder.salary;
    }

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public String getDepartment()
    {
        return department;
    }

    public String getEmail()
    {
        return email;
    }

    public double getSalary()
    {
        return salary;
    }

    public static Builder builder(int id, String name)
    {
        return new Builder(id, name);
    }


    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", email='" + email + '\'' +
                ", salary=" + salary +
                '}';
    }

    public static class Builder{
        private final int id;
        private final String name;

        private  String department;
        private  String email;

        private  double salary;

        private Builder(int id, String name)
        {
            if(id<=0)
            {
                throw new IllegalArgumentException("Employee Id must be Positive");
            }
            if(name == null || name.trim().isEmpty())
            {
                throw new IllegalArgumentException("Employee name is required");
            }
            this.id= id;
            this.name = name;
        }
        public Builder department(String department)
        {
            this.department=department;
            return this;
        }
        public Builder email(String email)
        {
            this.email = email;
            return this;
        }
        public Builder salary(double salary)
        {
            if(salary<0)
            {
                throw new IllegalArgumentException("salary can't be negative");
            }
            this.salary = salary;
            return this;
        }
        public Employee build()
        {
            return new Employee(this);
        }
    }

}
