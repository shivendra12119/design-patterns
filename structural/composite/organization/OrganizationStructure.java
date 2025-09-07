package structural.composite.organization;

import java.util.LinkedList;
import java.util.List;

interface Employee {
    void displayDetails();
}

class IndividualEmployee implements Employee {
    private String name;

    public IndividualEmployee(String name) {
        this.name = name;
    }

    @Override
    public void displayDetails() {
        System.out.println("Employee: " + name);
    }
}

class Manager implements Employee {
    private String name;
    private List<Employee> teamMembers;

    public Manager(String name) {
        this.name = name;
        this.teamMembers = new LinkedList<>();
    }

    public void addTeamMember(Employee member) {
        teamMembers.add(member);
    }

    @Override
    public void displayDetails() {
        System.out.println("Manager: " + name);
        for (Employee member : teamMembers) {
            member.displayDetails();
        }
    }
}


public class OrganizationStructure {
    public static void main(String[] args) {
        Manager ceo = new Manager("Alice");

        Manager headSales = new Manager("Bob");
        Employee salesExecutive1 = new IndividualEmployee("Charlie");
        Employee salesExecutive2 = new IndividualEmployee("David");

        Manager headMarketing = new Manager("Eve");
        Employee marketingExecutive1 = new IndividualEmployee("Frank");
        Employee marketingExecutive2 = new IndividualEmployee("Grace");

        headSales.addTeamMember(salesExecutive1);
        headSales.addTeamMember(salesExecutive2);

        headMarketing.addTeamMember(marketingExecutive1);
        headMarketing.addTeamMember(marketingExecutive2);

        ceo.addTeamMember(headSales);
        ceo.addTeamMember(headMarketing);

        // Display the organization structure
        ceo.displayDetails();
    }
}
