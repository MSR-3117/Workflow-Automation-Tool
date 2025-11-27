import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        WorkflowManager manager = new WorkflowManager();

        while (true) {
            System.out.println("\n===== Workflow Automation Tool =====");
            System.out.println("1. Create Task");
            System.out.println("2. Update Status");
            System.out.println("3. Reassign Task");
            System.out.println("4. View Tasks");
            System.out.println("5. View Activity Logs");
            System.out.println("6. Exit");

            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Task ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();

                    System.out.print("Enter Assignee: ");
                    String assignee = sc.nextLine();

                    System.out.print("Enter Priority (High/Medium/Low): ");
                    String priority = sc.nextLine();

                    manager.createTask(new Task(id, title, desc, assignee, priority));
                    break;

                case 2:
                    System.out.print("Enter Task ID: ");
                    int sId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new Status (Open, In Progress, Resolved, Closed): ");
                    String newStatus = sc.nextLine();

                    manager.updateStatus(sId, newStatus);
                    break;

                case 3:
                    System.out.print("Enter Task ID: ");
                    int rId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new Assignee: ");
                    String newAssign = sc.nextLine();

                    manager.reassignTask(rId, newAssign);
                    break;

                case 4:
                    manager.viewTasks();
                    break;

                case 5:
                    System.out.print("Enter Task ID: ");
                    int logId = sc.nextInt();
                    manager.viewLogs(logId);
                    break;

                case 6:
                    System.out.println("Exiting system...");
                    System.exit(0);
            }
        }
    }
}