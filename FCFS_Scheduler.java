import java.util.*;

class Process {
    String id;
    int arrivalTime;
    int burstTime;
    int startTime;
    int finishTime;
    int turnaroundTime;
    int waitingTime;

    Process(String id, int arrival, int burst) {
        this.id = id;
        this.arrivalTime = arrival;
        this.burstTime = burst;
    }
}

public class FCFS_Scheduler {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
System.out.println("");
        // ===== إدخال البيانات =====
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        List<Process> processes = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for process P" + (i + 1));
            System.out.print("Arrival Time: ");
            int at = sc.nextInt();
            System.out.print("Burst Time: ");
            int bt = sc.nextInt();
            processes.add(new Process("P" + (i + 1), at, bt));
        }
        System.out.println("--------------------------------------------------------");

        // ===== الترتيب حسب وقت الوصول =====
        processes.sort(Comparator.comparingInt(p -> p.arrivalTime));

        // ===== عرض المدخلات بنفس تنسيق المثال =====
        System.out.println("\nNumber of processes = " + n + " ("
                + String.join(", ", processes.stream().map(p -> p.id).toArray(String[]::new)) + ")");
        System.out.println("Arrival times, burst times are as follows:");
        for (Process p : processes) {
            System.out.println(p.id + ": Arrival time = " + p.arrivalTime + ", Burst time = " + p.burstTime);
        }

        int currentTime = 0;
        double totalTurnaround = 0, totalWaiting = 0;
        int totalBurst = 0;
        List<Process> executed = new ArrayList<>();

        // ===== تنفيذ FCFS =====
        for (Process p : processes) {
            // لو وصلت العملية بعد الوقت الحالي (Idle Time)
            if (currentTime < p.arrivalTime)
                currentTime = p.arrivalTime;

            p.startTime = currentTime;
            p.finishTime = p.startTime + p.burstTime;
            p.turnaroundTime = p.finishTime - p.arrivalTime;
            p.waitingTime = p.turnaroundTime - p.burstTime;

            totalTurnaround += p.turnaroundTime;
            totalWaiting += p.waitingTime;
            totalBurst += p.burstTime;

            executed.add(p);
            currentTime = p.finishTime;
        }

        // ===== حساب المتوسطات =====
        double avgTAT = totalTurnaround / n;
        double avgWT = totalWaiting / n;

        // ===== حساب CPU Utilization =====
        int firstArrival = processes.get(0).arrivalTime;
        int lastFinish = processes.get(processes.size() - 1).finishTime;
        double cpuUtil = ((double) totalBurst / (lastFinish - firstArrival)) * 100;

        // ===== الإخراج النهائي =====
        System.out.println("\n===== First-Come First-Served (FCFS) =====");
        System.out.println("Time\tProcess");

        for (Process p : executed) {
            System.out.printf("%-7s%s\n", p.startTime + "-" + p.finishTime, p.id);
        }

        System.out.println("\nPerformance Metrics");
        System.out.printf("Average Turnaround Time: %.2f\n", avgTAT);
        System.out.printf("Average Waiting Time: %.2f\n", avgWT);
        System.out.printf("CPU Utilization: %.0f%%\n", cpuUtil);

        sc.close();
    }
}
