import java.util.Scanner;

// Job class
class Job {
    private int id;
    private String title;
    private String company;
    private String location;
    private double salary;
    private String type;

    public Job(int id, String title, String company, String location, double salary, String type) {
        this.id = id;
        this.title = title;
        this.company = company;
        this.location = location;
        this.salary = salary;
        this.type = type;
    }

    public String getLocation() {
        return location;
    }

    public String getType() {
        return type;
    }

    public double getSalary() {
        return salary;
    }

    public void displayJob() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Company: " + company);
        System.out.println("Location: " + location);
        System.out.println("Salary: Rs." + salary);
        System.out.println("Type: " + type);
        System.out.println("----------------------------------");
    }
}

// JobBoard class
class JobBoard {
    private Job[] jobs = new Job[50];
    private int jobCount = 0;
    private int nextId = 1;

    public void addJob(String title, String company, String location, double salary, String type) {
        if (jobCount >= jobs.length) {
            System.out.println("Job list is full.");
            return;
        }
        Job job = new Job(nextId++, title, company, location, salary, type);
        jobs[jobCount] = job;
        jobCount++;
    }

    public void viewAllJobs() {
        if (jobCount == 0) {
            System.out.println("No job vacancies available.");
            return;
        }
        for (int i = 0; i < jobCount; i++) {
            jobs[i].displayJob();
        }
    }

    public void filterByLocation(String location) {
        boolean found = false;
        for (int i = 0; i < jobCount; i++) {
            if (jobs[i].getLocation().equalsIgnoreCase(location)) {
                jobs[i].displayJob();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No jobs found in location: " + location);
        }
    }

    public void filterByType(String type) {
        boolean found = false;
        for (int i = 0; i < jobCount; i++) {
            if (jobs[i].getType().equalsIgnoreCase(type)) {
                jobs[i].displayJob();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No jobs found for type: " + type);
        }
    }

    public void filterBySalary(double minSalary) {
        boolean found = false;
        for (int i = 0; i < jobCount; i++) {
            if (jobs[i].getSalary() >= minSalary) {
                jobs[i].displayJob();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No jobs found with salary >= Rs." + minSalary);
        }
    }

    // Add default job data
    public void addSampleJobs() {
        addJob("Software Engineer", "CodeTech", "Colombo", 120000, "Full-time");
        addJob("Web Developer", "WebNest", "Kandy", 85000, "Part-time");
        addJob("System Analyst", "IT Lanka", "Colombo", 95000, "Full-time");
        addJob("UI/UX Designer", "DesignX", "Galle", 78000, "Remote");
        addJob("Network Admin", "NetSecure", "Vavuniya", 90000, "Full-time");
    }
}

// Main class
public class JobTrackerApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        JobBoard jobBoard = new JobBoard();

        // Load default jobs
        jobBoard.addSampleJobs();

        while (true) {
            System.out.println("\n=== Job Vacancy Tracker ===");
            System.out.println("1. Add Job");
            System.out.println("2. View All Jobs");
            System.out.println("3. Filter by Location");
            System.out.println("4. Filter by Type");
            System.out.println("5. Filter by Salary");
            System.out.println("6. Exit");
            System.out.print("Select option: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                sc.nextLine(); // clear input
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                System.out.print("Enter Job Title: ");
                String title = sc.nextLine();
                System.out.print("Enter Company Name: ");
                String company = sc.nextLine();
                System.out.print("Enter Location: ");
                String location = sc.nextLine();

                System.out.print("Enter Salary: ");
                if (!sc.hasNextDouble()) {
                    System.out.println("Invalid salary input. Please enter a number.");
                    sc.nextLine(); // clear input
                    continue;
                }
                double salary = sc.nextDouble();
                sc.nextLine(); // consume newline

                System.out.print("Enter Job Type (Full-time/Part-time/Remote): ");
                String type = sc.nextLine();

                jobBoard.addJob(title, company, location, salary, type);
                System.out.println("Job added successfully!\n");

            } else if (choice == 2) {
                jobBoard.viewAllJobs();

            } else if (choice == 3) {
                System.out.print("Enter Location: ");
                String location = sc.nextLine();
                jobBoard.filterByLocation(location);

            } else if (choice == 4) {
                System.out.print("Enter Job Type: ");
                String type = sc.nextLine();
                jobBoard.filterByType(type);

            } else if (choice == 5) {
                System.out.print("Enter Minimum Salary: ");
                if (!sc.hasNextDouble()) {
                    System.out.println("Invalid input. Please enter a number.");
                    sc.nextLine();
                    continue;
                }
                double minSalary = sc.nextDouble();
                sc.nextLine(); // clear newline
                jobBoard.filterBySalary(minSalary);

            } else if (choice == 6) {
                System.out.println("Exiting... Goodbye!");
                break;

            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        sc.close();
    }
}
