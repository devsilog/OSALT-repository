import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

public class UnliBytes {
    static JFrame frame;
    static JLabel message;

    static String algo = "";
    static String algoName = "";
    static int numProcesses = 0;

    static JTextField[] atFields;
    static JTextField[] btFields;
    static JTextField[] prFields;
    static JTextField quantumField;
    static JTextField continueField;
    static JTextField headField, sizeField, requestsField, directionField;

    static Font font = new Font("Arial", Font.PLAIN, 14);

    public static void main(String[] args) {
        frame = new JFrame("UnliBytes");
        frame.setSize(900, 660);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);

        showScreen(menuScreen());
        frame.setVisible(true);
    }

    static void showScreen(JPanel p) {
        frame.setContentPane(p);
        frame.revalidate();
        frame.repaint();

        for (Component c : p.getComponents()) {
            if (c instanceof JTextField) {
                c.requestFocusInWindow();
                break;
            }
        }
    }

    static JPanel newScreen() {
        JPanel p = new JPanel();
        p.setLayout(null);
        return p;
    }

    static JLabel addLabel(JPanel p, String text, int x, int y, int w) {
        JLabel l = new JLabel(text);
        l.setFont(font);
        l.setBounds(x, y, w, 25);
        p.add(l);
        return l;
    }

    static JTextField addField(JPanel p, int x, int y, int w) {
        JTextField f = new JTextField();
        f.setFont(font);
        f.setBounds(x, y, w, 25);
        p.add(f);
        return f;
    }

    static void addMessage(JPanel p, int y) {
        message = addLabel(p, "", 40, y, 800);
        message.setForeground(Color.RED);
    }

    static String fmt(double value) {
        return String.format("%.2f", value);
    }

    static JPanel menuScreen() {
        JPanel p = newScreen();

        addLabel(p, "Choose your preferred algorithm to solve:", 40, 30, 500);

        addLabel(p, "CPU Scheduling Algorithms:", 40, 90, 400);
        addLabel(p, "[A] Round Robin", 60, 120, 400);
        addLabel(p, "[B] Shortest Job First (SJF)", 60, 145, 400);
        addLabel(p, "[C] Priority (Non-preempt)", 60, 170, 400);

        addLabel(p, "Disk Scheduling Algorithms:", 40, 220, 400);
        addLabel(p, "[D] Look", 60, 250, 400);
        addLabel(p, "[E] Shortest Seek Time First (SSTF)", 60, 275, 400);

        addLabel(p, "Input of choice:", 40, 330, 130);
        JTextField choiceField = addField(p, 170, 330, 100);
        addLabel(p, "Press enter to submit and input x to exit", 40, 365, 500);
        addMessage(p, 400);

        choiceField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String c = choiceField.getText().trim().toUpperCase();

                if (c.equals("X")) {
                    System.exit(0);
                } else if (c.equals("A")) {
                    algo = "A";
                    algoName = "Round Robin";
                    showScreen(cpuCountScreen());
                } else if (c.equals("B")) {
                    algo = "B";
                    algoName = "Shortest Job First (SJF)";
                    showScreen(cpuCountScreen());
                } else if (c.equals("C")) {
                    algo = "C";
                    algoName = "Priority (Non-preempt)";
                    showScreen(cpuCountScreen());
                } else if (c.equals("D")) {
                    algo = "D";
                    algoName = "Look";
                    showScreen(diskInputScreen());
                } else if (c.equals("E")) {
                    algo = "E";
                    algoName = "Shortest Seek Time First (SSTF)";
                    showScreen(diskInputScreen());
                } else {
                    message.setText("Invalid choice. Please type A, B, C, D, E or X.");
                }
            }
        });

        return p;
    }

    static JPanel cpuCountScreen() {
        JPanel p = newScreen();

        addLabel(p, "CPU Scheduling Algorithm: " + algoName, 40, 30, 600);

        addLabel(p, "How many Processes?", 40, 80, 170);
        JTextField countField = addField(p, 215, 80, 100);

        addLabel(p, "Y to continue / X to go back to menu", 40, 130, 400);
        addLabel(p, "Continue?", 40, 160, 80);
        continueField = addField(p, 125, 160, 100);
        addMessage(p, 200);

        continueField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String c = continueField.getText().trim().toUpperCase();

                if (c.equals("X")) {
                    showScreen(menuScreen());
                } else if (c.equals("Y")) {
                    int min = 1;
                    if (algo.equals("B")) {
                        min = 2;
                    }
                    try {
                        int n = Integer.parseInt(countField.getText().trim());
                        if (n < min || n > 10) {
                            message.setText("Number of processes must be between " + min + " and 10.");
                        } else {
                            numProcesses = n;
                            showScreen(cpuInputScreen());
                        }
                    } catch (NumberFormatException ex) {
                        message.setText("Please enter a whole number of processes.");
                    }
                } else {
                    message.setText("Please type Y or X.");
                }
            }
        });

        return p;
    }

    static JPanel cpuInputScreen() {
        JPanel p = newScreen();

        addLabel(p, "CPU Scheduling Algorithm: " + algoName, 40, 20, 600);
        addLabel(p, "Number of processes = " + numProcesses, 40, 55, 400);

        addLabel(p, "Arrival Time", 125, 95, 100);
        addLabel(p, "Burst Time", 245, 95, 100);
        if (algo.equals("C")) {
            addLabel(p, "Priority (Lower = Higher)", 365, 95, 200);
        }

        atFields = new JTextField[numProcesses];
        btFields = new JTextField[numProcesses];
        prFields = new JTextField[numProcesses];

        for (int i = 0; i < numProcesses; i++) {
            int y = 125 + i * 30;
            addLabel(p, "Process " + (i + 1) + ":", 40, y, 80);
            atFields[i] = addField(p, 125, y, 100);
            btFields[i] = addField(p, 245, y, 100);
            if (algo.equals("C")) {
                prFields[i] = addField(p, 365, y, 100);
            }
        }

        int y = 125 + numProcesses * 30 + 10;

        if (algo.equals("A")) {
            addLabel(p, "Time Quantum:", 40, y, 110);
            quantumField = addField(p, 155, y, 100);
            y = y + 40;
        }

        addLabel(p, "Y to continue / X to go back to menu", 40, y, 400);
        addLabel(p, "Continue?", 40, y + 30, 80);
        continueField = addField(p, 125, y + 30, 100);
        addMessage(p, y + 70);

        continueField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                checkCpuInput();
            }
        });

        return p;
    }

    static void checkCpuInput() {
        String c = continueField.getText().trim().toUpperCase();

        if (c.equals("X")) {
            showScreen(menuScreen());
            return;
        }
        if (!c.equals("Y")) {
            message.setText("Please type Y or X.");
            return;
        }

        int[] at = new int[numProcesses];
        int[] bt = new int[numProcesses];
        int[] pr = new int[numProcesses];
        int quantum = 1;

        try {
            for (int i = 0; i < numProcesses; i++) {
                at[i] = Integer.parseInt(atFields[i].getText().trim());
                bt[i] = Integer.parseInt(btFields[i].getText().trim());
                if (algo.equals("C")) {
                    pr[i] = Integer.parseInt(prFields[i].getText().trim());
                }

                if (at[i] < 0) {
                    message.setText("Arrival time cannot be negative.");
                    return;
                }
                if (bt[i] <= 0) {
                    message.setText("Burst time must be greater than 0.");
                    return;
                }
                if (pr[i] < 0) {
                    message.setText("Priority cannot be negative.");
                    return;
                }
            }

            if (algo.equals("A")) {
                quantum = Integer.parseInt(quantumField.getText().trim());
                if (quantum <= 0) {
                    message.setText("Time Quantum must be greater than 0.");
                    return;
                }
            }
        } catch (NumberFormatException ex) {
            message.setText("Please fill in every box with whole numbers.");
            return;
        }

        CpuResult result;
        if (algo.equals("A")) {
            result = RoundRobin.run(numProcesses, at, bt, quantum);
        } else if (algo.equals("B")) {
            result = SJF.run(numProcesses, at, bt);
        } else {
            result = PriorityNonPreemptive.run(numProcesses, at, bt, pr);
        }

        showScreen(cpuResultScreen(result));
    }

    static JPanel cpuResultScreen(CpuResult r) {
        JPanel p = newScreen();

        addLabel(p, "CPU Scheduling Algorithm: " + algoName, 20, 15, 600);
        addLabel(p, "Table:", 20, 50, 100);

        String[] columns = {"Process ID", "Arrival Time", "Burst Time", "Completion Time (CT)",
                "Turn Around Time (TAT)", "Waiting Time (WT)", "Avg CT", "Avg TAT", "Avg WT"};

        String[][] data = new String[r.rows.length][9];
        for (int i = 0; i < r.rows.length; i++) {
            for (int j = 0; j < 6; j++) {
                data[i][j] = r.rows[i][j];
            }
            if (i == 0) {
                data[i][6] = fmt(r.avgCT);
                data[i][7] = fmt(r.avgTAT);
                data[i][8] = fmt(r.avgWT);
            } else {
                data[i][6] = "";
                data[i][7] = "";
                data[i][8] = "";
            }
        }

        JTable table = new JTable(data, columns);
        table.setDefaultEditor(Object.class, null);
        table.setRowHeight(22);
        int[] widths = {80, 90, 80, 140, 155, 130, 60, 70, 65};
        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 75, 850, 250);
        p.add(scroll);

        addLabel(p, "Gantt Chart:", 20, 335, 150);
        GanttPanel gantt = new GanttPanel(r);
        gantt.setBounds(20, 360, 850, 85);
        p.add(gantt);

        addLabel(p, r.extra, 20, 450, 850);

        addLabel(p, "Y to try again / X to go back to menu", 20, 490, 400);
        addLabel(p, "Would you like to try again?", 20, 520, 210);
        continueField = addField(p, 235, 520, 100);
        addMessage(p, 555);

        continueField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String c = continueField.getText().trim().toUpperCase();
                if (c.equals("Y")) {
                    showScreen(cpuCountScreen());
                } else if (c.equals("X")) {
                    showScreen(menuScreen());
                } else {
                    message.setText("Please type Y or X.");
                }
            }
        });

        return p;
    }

    static JPanel diskInputScreen() {
        JPanel p = newScreen();

        addLabel(p, "Disk Scheduling Algorithm: " + algoName, 40, 30, 600);

        addLabel(p, "Input Head Position:", 40, 90, 170);
        headField = addField(p, 215, 90, 150);

        addLabel(p, "Input Cylinder Size:", 40, 125, 170);
        sizeField = addField(p, 215, 125, 150);

        addLabel(p, "Input Requests:", 40, 160, 170);
        requestsField = addField(p, 40, 190, 325);
        addLabel(p, "To be separated using comma ( , )", 40, 220, 400);

        if (algo.equals("D")) {
            addLabel(p, "Input Direction (left or right):", 40, 250, 230);
            directionField = addField(p, 275, 250, 90);
        }

        addLabel(p, "Y to continue / X to go back to menu", 40, 305, 400);
        addLabel(p, "Continue?", 40, 335, 80);
        continueField = addField(p, 125, 335, 100);
        addMessage(p, 375);

        continueField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                checkDiskInput();
            }
        });

        return p;
    }

    static void checkDiskInput() {
        String c = continueField.getText().trim().toUpperCase();

        if (c.equals("X")) {
            showScreen(menuScreen());
            return;
        }
        if (!c.equals("Y")) {
            message.setText("Please type Y or X.");
            return;
        }

        int head = 0;
        int size = 0;
        int[] req = null;

        try {
            head = Integer.parseInt(headField.getText().trim());
            size = Integer.parseInt(sizeField.getText().trim());

            String[] parts = requestsField.getText().split(",");
            req = new int[parts.length];
            for (int i = 0; i < parts.length; i++) {
                req[i] = Integer.parseInt(parts[i].trim());
            }
        } catch (NumberFormatException ex) {
            message.setText("Please fill in every box with numbers (requests separated by commas).");
            return;
        }

        if (size < 1) {
            message.setText("Cylinder size must be at least 1.");
            return;
        }
        if (head < 0 || head >= size) {
            message.setText("Head position must be from 0 to " + (size - 1) + ".");
            return;
        }
        for (int i = 0; i < req.length; i++) {
            if (req[i] < 0 || req[i] >= size) {
                message.setText("Every request must be from 0 to " + (size - 1) + ".");
                return;
            }
        }

        String direction = "right";
        if (algo.equals("D")) {
            String d = directionField.getText().trim().toLowerCase();
            if (d.equals("left")) {
                direction = "left";
            } else if (!d.equals("right")) {
                message.setText("Direction must be left or right.");
                return;
            }
        }

        DiskResult result;
        if (algo.equals("D")) {
            result = Look.run(head, size, req, direction);
        } else {
            result = SSTF.run(head, size, req);
        }

        if (result == null || result.seek.length == 0) {
            message.setText("There is no head movement to show for these requests.");
            return;
        }

        showScreen(diskResultScreen(result));
    }

    static JPanel diskResultScreen(DiskResult r) {
        JPanel p = newScreen();
        int n = r.seek.length;

        addLabel(p, "Disk Scheduling Algorithm: " + algoName, 40, 15, 600);

        String[] columns = {"Step", "From", "To"};
        String[][] data = new String[n][3];
        for (int i = 0; i < n; i++) {
            data[i][0] = "" + (i + 1);
            data[i][1] = "" + r.pos[i];
            data[i][2] = "" + r.pos[i + 1];
        }

        JTable table = new JTable(data, columns);
        table.setDefaultEditor(Object.class, null);
        table.setRowHeight(22);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(40, 55, 390, 230);
        p.add(scroll);

        String sequence = "" + r.pos[0];
        for (int i = 1; i < r.pos.length; i++) {
            sequence = sequence + ", " + r.pos[i];
        }

        int totalSeek = r.total;
        double avgSeek = (double) totalSeek / n;

        addLabel(p, "Results:", 40, 300, 100);

        JTextArea sequenceArea = new JTextArea("Seek Sequence: " + sequence);
        sequenceArea.setFont(font);
        sequenceArea.setLineWrap(true);
        sequenceArea.setWrapStyleWord(true);
        sequenceArea.setEditable(false);
        sequenceArea.setOpaque(false);
        sequenceArea.setBounds(40, 328, 390, 55);
        p.add(sequenceArea);

        addLabel(p, "Total Seek Time: " + totalSeek + " ms", 40, 390, 390);
        addLabel(p, "Avg Seek Time: " + fmt(avgSeek) + " ms", 40, 415, 390);

        addLabel(p, "Y to continue / X to go back to menu", 40, 455, 400);
        addLabel(p, "Continue?", 40, 485, 80);
        continueField = addField(p, 125, 485, 100);
        addMessage(p, 520);

        DiskGraphPanel graph = new DiskGraphPanel(r);
        graph.setBounds(450, 55, 400, 430);
        p.add(graph);

        continueField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String c = continueField.getText().trim().toUpperCase();
                if (c.equals("Y")) {
                    showScreen(diskInputScreen());
                } else if (c.equals("X")) {
                    showScreen(menuScreen());
                } else {
                    message.setText("Please type Y or X.");
                }
            }
        });

        return p;
    }
}

class RoundRobin {
    static class Process {
        String name;
        int arrivalTime;
        int burstTime;
        int remainingTime;
        int completionTime;
        int turnaroundTime;
        int waitingTime;

        Process(String name, int arrivalTime, int burstTime) {
            this.name = name;
            this.arrivalTime = arrivalTime;
            this.burstTime = burstTime;
            this.remainingTime = burstTime;
        }
    }

    static class Segment {
        String processName;
        int startTime;
        int endTime;

        Segment(String processName, int startTime, int endTime) {
            this.processName = processName;
            this.startTime = startTime;
            this.endTime = endTime;
        }
    }

    static CpuResult run(int n, int[] at, int[] bt, int quantum) {
        Process[] processes = new Process[n];

        for (int i = 0; i < n; i++) {
            processes[i] = new Process(
                "P" + (i + 1), at[i], bt[i]
            );
        }

        Process[] originalOrder = processes.clone();

        Arrays.sort(processes,
            Comparator.comparingInt(p -> p.arrivalTime));

        Queue<Process> readyQueue = new LinkedList<>();
        List<Segment> ganttChart = new ArrayList<>();

        int currentTime = 0;
        int completed = 0;
        int nextProcess = 0;

        while (completed < n) {
            while (nextProcess < n &&
                   processes[nextProcess].arrivalTime <= currentTime) {
                readyQueue.add(processes[nextProcess]);
                nextProcess++;
            }

            if (readyQueue.isEmpty()) {
                int idleStart = currentTime;

                currentTime = processes[nextProcess].arrivalTime;

                ganttChart.add(new Segment(
                    "IDLE", idleStart, currentTime
                ));

                continue;
            }

            Process currentProcess = readyQueue.poll();

            int startTime = currentTime;

            int executionTime = Math.min(
                quantum, currentProcess.remainingTime
            );

            currentTime += executionTime;
            currentProcess.remainingTime -= executionTime;

            ganttChart.add(new Segment(
                currentProcess.name, startTime, currentTime
            ));

            while (nextProcess < n &&
                   processes[nextProcess].arrivalTime <= currentTime) {
                readyQueue.add(processes[nextProcess]);
                nextProcess++;
            }

            if (currentProcess.remainingTime == 0) {
                currentProcess.completionTime = currentTime;

                currentProcess.turnaroundTime =
                    currentProcess.completionTime -
                    currentProcess.arrivalTime;

                currentProcess.waitingTime =
                    currentProcess.turnaroundTime -
                    currentProcess.burstTime;

                completed++;

            } else {
                readyQueue.add(currentProcess);
            }
        }

        CpuResult result = new CpuResult();

        saveGanttChart(ganttChart, result);

        saveResults(originalOrder, result);

        saveAverageResults(originalOrder, result);

        return result;
    }

    static void saveGanttChart(List<Segment> ganttChart, CpuResult result) {
        result.ganttLabel = new String[ganttChart.size()];
        result.ganttStart = new int[ganttChart.size()];
        result.ganttEnd = new int[ganttChart.size()];

        for (int i = 0; i < ganttChart.size(); i++) {
            Segment segment = ganttChart.get(i);
            result.ganttLabel[i] = segment.processName;
            result.ganttStart[i] = segment.startTime;
            result.ganttEnd[i] = segment.endTime;
        }
    }

    static void saveResults(Process[] processes, CpuResult result) {
        result.rows = new String[processes.length][6];

        for (int i = 0; i < processes.length; i++) {
            Process p = processes[i];
            result.rows[i] = new String[] {
                p.name,
                "" + p.arrivalTime,
                "" + p.burstTime,
                "" + p.completionTime,
                "" + p.turnaroundTime,
                "" + p.waitingTime
            };
        }
    }

    static void saveAverageResults(Process[] processes, CpuResult result) {
        double totalCT = 0;
        double totalWT = 0;
        double totalTAT = 0;

        for (Process p : processes) {
            totalCT += p.completionTime;
            totalWT += p.waitingTime;
            totalTAT += p.turnaroundTime;
        }

        result.avgCT = totalCT / processes.length;
        result.avgWT = totalWT / processes.length;
        result.avgTAT = totalTAT / processes.length;
    }
}

class SJF {

    static CpuResult run(int n, int[] at, int[] bt) {
        int[][] A = new int[n][8];

        for (int i = 0; i < n; i++) {
            A[i][0] = i + 1;
            A[i][1] = at[i];
            A[i][2] = bt[i];
        }

        return runSJF(A, n);
    }

    private static CpuResult runSJF(int[][] A, int n) {
        String[] ganttLabel = new String[2 * n];
        int[] ganttStart = new int[2 * n];
        int[] ganttEnd = new int[2 * n];
        int ganttCount = 0;

        int currentTime = 0;

        for (int i = 0; i < n; i++) {
            int index = -1;

            for (int j = i; j < n; j++) {
                if (A[j][1] <= currentTime) {
                    if (index == -1) {
                        index = j;
                    } else if (A[j][2] < A[index][2]) {
                        index = j;
                    } else if (A[j][2] == A[index][2]) {
                        if (A[j][1] < A[index][1] ||
                           (A[j][1] == A[index][1] && A[j][0] < A[index][0])) {
                            index = j;
                        }
                    }
                }
            }

            if (index == -1) {
                int nextArrival = Integer.MAX_VALUE;
                for (int j = i; j < n; j++) {
                    if (A[j][1] < nextArrival) {
                        nextArrival = A[j][1];
                    }
                }
                ganttLabel[ganttCount] = "IDLE";
                ganttStart[ganttCount] = currentTime;
                ganttEnd[ganttCount] = nextArrival;
                ganttCount++;

                currentTime = nextArrival;
                i--;
                continue;
            }

            int[] temp = A[i];
            A[i] = A[index];
            A[index] = temp;

            A[i][3] = currentTime;
            currentTime += A[i][2];
            A[i][4] = currentTime;

            ganttLabel[ganttCount] = "P" + A[i][0];
            ganttStart[ganttCount] = A[i][3];
            ganttEnd[ganttCount] = A[i][4];
            ganttCount++;
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (A[j][0] < A[i][0]) {
                    int[] temp = A[i];
                    A[i] = A[j];
                    A[j] = temp;
                }
            }
        }

        double totalCT = 0, totalTAT = 0, totalWT = 0, totalRT = 0;
        int totalBusy = 0;
        int totalTime = ganttEnd[ganttCount - 1];

        for (int i = 0; i < n; i++) {
            A[i][5] = A[i][4] - A[i][1];
            A[i][6] = A[i][5] - A[i][2];
            A[i][7] = A[i][3] - A[i][1];

            totalCT += A[i][4];
            totalTAT += A[i][5];
            totalWT += A[i][6];
            totalRT += A[i][7];
            totalBusy += A[i][2];
        }

        CpuResult result = new CpuResult();

        result.ganttLabel = new String[ganttCount];
        result.ganttStart = new int[ganttCount];
        result.ganttEnd = new int[ganttCount];
        for (int i = 0; i < ganttCount; i++) {
            result.ganttLabel[i] = ganttLabel[i];
            result.ganttStart[i] = ganttStart[i];
            result.ganttEnd[i] = ganttEnd[i];
        }

        result.rows = new String[n][6];
        for (int i = 0; i < n; i++) {
            result.rows[i] = new String[] {
                "P" + A[i][0],
                "" + A[i][1],
                "" + A[i][2],
                "" + A[i][4],
                "" + A[i][5],
                "" + A[i][6]
            };
        }

        result.avgCT = totalCT / n;
        result.avgTAT = totalTAT / n;
        result.avgWT = totalWT / n;
        result.extra = String.format("Avg. Response Time: %.2f ms     CPU Utilization: %.2f%%     Throughput: %.4f processes/ms",
                totalRT / n, ((double) totalBusy / totalTime) * 100.0, (double) n / totalTime);

        return result;
    }
}

class PriorityNonPreemptive {
    static class ProcessInfo {
        String pid;
        int arrivalTime;
        int burstTime;
        int priority;

        int startTime = -1;
        int completionTime;
        int turnaroundTime;
        int waitingTime;
        int responseTime;

        public ProcessInfo(String pid, int arrivalTime, int burstTime, int priority) {
            this.pid = pid;
            this.arrivalTime = arrivalTime;
            this.burstTime = burstTime;
            this.priority = priority;
        }

        public int getPidNumeric() {
            try {
                return Integer.parseInt(pid.replaceAll("[^0-9]", ""));
            } catch (NumberFormatException e) {
                return pid.hashCode();
            }
        }
    }

    static class GanttBlock {
        String label;
        int startTime;
        int endTime;

        public GanttBlock(String label, int startTime, int endTime) {
            this.label = label;
            this.startTime = startTime;
            this.endTime = endTime;
        }
    }

    static CpuResult run(int n, int[] at, int[] bt, int[] pr) {
        List<ProcessInfo> processes = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            processes.add(new ProcessInfo("P" + (i + 1), at[i], bt[i], pr[i]));
        }

        return runPriorityScheduling(processes);
    }

    private static int compareTie(ProcessInfo a, ProcessInfo b) {
        if (a.arrivalTime != b.arrivalTime) {
            return Integer.compare(a.arrivalTime, b.arrivalTime);
        }
        return Integer.compare(a.getPidNumeric(), b.getPidNumeric());
    }

    public static CpuResult runPriorityScheduling(List<ProcessInfo> procs) {
        List<GanttBlock> gantt = new ArrayList<>();
        int currentTime = 0;
        int completed = 0;
        int n = procs.size();
        boolean[] isDone = new boolean[n];

        while (completed < n) {
            int chosenIdx = -1;

            for (int i = 0; i < n; i++) {
                if (!isDone[i] && procs.get(i).arrivalTime <= currentTime) {
                    if (chosenIdx == -1) {
                        chosenIdx = i;
                    } else {
                        ProcessInfo candidate = procs.get(i);
                        ProcessInfo currentBest = procs.get(chosenIdx);

                        if (candidate.priority < currentBest.priority ||
                           (candidate.priority == currentBest.priority && compareTie(candidate, currentBest) < 0)) {
                            chosenIdx = i;
                        }
                    }
                }
            }

            if (chosenIdx == -1) {
                int nextArrival = Integer.MAX_VALUE;
                for (int i = 0; i < n; i++) {
                    if (!isDone[i]) {
                        nextArrival = Math.min(nextArrival, procs.get(i).arrivalTime);
                    }
                }
                gantt.add(new GanttBlock("IDLE", currentTime, nextArrival));
                currentTime = nextArrival;
            } else {
                ProcessInfo selected = procs.get(chosenIdx);
                selected.startTime = currentTime;
                currentTime += selected.burstTime;
                selected.completionTime = currentTime;

                gantt.add(new GanttBlock(selected.pid, selected.startTime, selected.completionTime));
                isDone[chosenIdx] = true;
                completed++;
            }
        }

        return buildResults(procs, gantt);
    }

    private static CpuResult buildResults(List<ProcessInfo> procs, List<GanttBlock> gantt) {
        procs.sort(Comparator.comparingInt(ProcessInfo::getPidNumeric));

        CpuResult result = new CpuResult();

        result.ganttLabel = new String[gantt.size()];
        result.ganttStart = new int[gantt.size()];
        result.ganttEnd = new int[gantt.size()];
        for (int i = 0; i < gantt.size(); i++) {
            GanttBlock b = gantt.get(i);
            result.ganttLabel[i] = b.label;
            result.ganttStart[i] = b.startTime;
            result.ganttEnd[i] = b.endTime;
        }

        double totalCT = 0, totalTAT = 0, totalWT = 0, totalRT = 0;
        int totalBusy = 0;
        int totalTime = gantt.get(gantt.size() - 1).endTime;

        result.rows = new String[procs.size()][6];
        int row = 0;

        for (ProcessInfo p : procs) {
            p.turnaroundTime = p.completionTime - p.arrivalTime;
            p.waitingTime = p.turnaroundTime - p.burstTime;
            p.responseTime = p.startTime - p.arrivalTime;

            totalCT += p.completionTime;
            totalTAT += p.turnaroundTime;
            totalWT += p.waitingTime;
            totalRT += p.responseTime;
            totalBusy += p.burstTime;

            result.rows[row] = new String[] {
                p.pid,
                "" + p.arrivalTime,
                "" + p.burstTime,
                "" + p.completionTime,
                "" + p.turnaroundTime,
                "" + p.waitingTime
            };
            row++;
        }

        int n = procs.size();
        double avgTAT = totalTAT / n;
        double avgWT = totalWT / n;
        double avgRT = totalRT / n;
        double cpuUtil = totalTime > 0 ? ((double) totalBusy / totalTime) * 100.0 : 0.0;
        double throughput = totalTime > 0 ? (double) n / totalTime : 0.0;

        result.avgCT = totalCT / n;
        result.avgTAT = avgTAT;
        result.avgWT = avgWT;
        result.extra = String.format("Avg. Response Time: %.2f     CPU Utilization: %.2f%%     Throughput: %.4f processes/unit time",
                avgRT, cpuUtil, throughput);

        return result;
    }
}

class node {
    int distance = 0;

    boolean accessed = false;
}

class SSTF {
    static DiskResult run(int head, int cylinderSize, int[] req) {
        DiskResult result = shortestSeekTimeFirst(req, head);
        if (result != null) {
            result.cylinderSize = cylinderSize;
        }
        return result;
    }

    public static void calculateDifference(int queue[],
                                        int head, node diff[])

    {
        for (int i = 0; i < diff.length; i++)
            diff[i].distance = Math.abs(queue[i] - head);
    }

    public static int findMin(node diff[])
    {
        int index = -1, minimum = Integer.MAX_VALUE;

        for (int i = 0; i < diff.length; i++) {
            if (!diff[i].accessed && minimum > diff[i].distance) {
                minimum = diff[i].distance;
                index = i;
            }
        }
        return index;
    }

    public static DiskResult shortestSeekTimeFirst(int request[],
                                                     int head)

    {
        if (request.length == 0)
            return null;

        node diff[] = new node[request.length];

        for (int i = 0; i < diff.length; i++)

            diff[i] = new node();

        int seek_count = 0;

        int[] seek_sequence = new int[request.length + 1];

        for (int i = 0; i < request.length; i++) {
            seek_sequence[i] = head;
            calculateDifference(request, head, diff);

            int index = findMin(diff);

            diff[index].accessed = true;

            seek_count += diff[index].distance;

            head = request[index];
        }

        seek_sequence[seek_sequence.length - 1] = head;

        DiskResult result = new DiskResult();
        result.pos = seek_sequence;
        result.total = seek_count;

        result.seek = new int[request.length];
        for (int i = 0; i < request.length; i++) {
            result.seek[i] = Math.abs(seek_sequence[i + 1] - seek_sequence[i]);
        }

        return result;
    }
}

// Look disk scheduling: the head serves requests in one direction, then reverses at the last request

class Look {
    static int size;
    static int disk_size;

    static DiskResult run(int head, int cylinderSize, int[] req, String direction) {
        size = req.length;
        disk_size = cylinderSize;

        DiskResult result = LOOK(req, head, direction);
        result.cylinderSize = cylinderSize;
        return result;
    }

    public static DiskResult LOOK(int arr[], int head,
                            String direction)
    {
        int startHead = head;
        int seek_count = 0;
        int distance, cur_track;

        Vector<Integer> left = new Vector<Integer>();
        Vector<Integer> right = new Vector<Integer>();
        Vector<Integer> seek_sequence = new Vector<Integer>();

        for(int i = 0; i < size; i++)
        {
            if (arr[i] < head)
                left.add(arr[i]);
            if (arr[i] > head)
                right.add(arr[i]);
        }

        Collections.sort(left);
        Collections.sort(right);

        int run = 2;
        while (run-- > 0)
        {
            if (direction == "left")
            {
                for(int i = left.size() - 1;
                        i >= 0; i--)
                {
                    cur_track = left.get(i);

                    seek_sequence.add(cur_track);

                    distance = Math.abs(cur_track - head);

                    seek_count += distance;

                    head = cur_track;
                }

                direction = "right";
            }
            else if (direction == "right")
            {
                for(int i = 0; i < right.size(); i++)
                {
                    cur_track = right.get(i);

                    seek_sequence.add(cur_track);

                    distance = Math.abs(cur_track - head);

                    seek_count += distance;

                    head = cur_track;
                }

                direction = "left";
            }
        }

        DiskResult result = new DiskResult();
        result.total = seek_count;

        result.pos = new int[seek_sequence.size() + 1];
        result.pos[0] = startHead;
        for(int i = 0; i < seek_sequence.size(); i++)
        {
            result.pos[i + 1] = seek_sequence.get(i);
        }

        result.seek = new int[seek_sequence.size()];
        for(int i = 0; i < seek_sequence.size(); i++)
        {
            result.seek[i] = Math.abs(result.pos[i + 1] - result.pos[i]);
        }

        return result;
    }
}

class CpuResult {
    String[][] rows;
    String[] ganttLabel;
    int[] ganttStart;
    int[] ganttEnd;
    double avgCT;
    double avgTAT;
    double avgWT;
    String extra = "";
}

class DiskResult {
    int[] pos;
    int[] seek;
    int total;
    int cylinderSize;
}

class GanttPanel extends JPanel {
    String[] label;
    int[] start;
    int[] end;

    GanttPanel(CpuResult r) {
        label = r.ganttLabel;
        start = r.ganttStart;
        end = r.ganttEnd;
        setBackground(Color.WHITE);
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int left = 10;
        int width = getWidth() - 20;
        int total = end[end.length - 1] - start[0];
        if (total <= 0) {
            total = 1;
        }

        for (int i = 0; i < label.length; i++) {
            int x1 = left + (start[i] - start[0]) * width / total;
            int x2 = left + (end[i] - start[0]) * width / total;

            g.setColor(Color.LIGHT_GRAY);
            g.fillRect(x1, 10, x2 - x1, 40);
            g.setColor(Color.BLACK);
            g.drawRect(x1, 10, x2 - x1, 40);
            g.drawString(label[i], x1 + 5, 35);
            g.drawString("" + start[i], x1, 65);
        }

        int lastX = left + (end[end.length - 1] - start[0]) * width / total;
        g.drawString("" + end[end.length - 1], lastX - 5, 65);
    }
}

class DiskGraphPanel extends JPanel {
    DiskResult r;

    DiskGraphPanel(DiskResult r) {
        this.r = r;
        setBackground(Color.WHITE);
    }

    void drawTick(Graphics g, int cylinder, int left, int width, int lastCylinder) {
        int x = left + cylinder * width / lastCylinder;
        String text = "" + cylinder;

        g.setColor(new Color(160, 160, 160));
        g.drawLine(x, 30, x, getHeight() - 10);
        g.setColor(Color.BLACK);
        g.drawLine(x, 18, x, 26);
        g.drawString(text, x - g.getFontMetrics().stringWidth(text) / 2, 14);
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int left = 20;
        int width = getWidth() - 40;
        int lastCylinder = Math.max(r.cylinderSize - 1, 1);
        int steps = r.pos.length - 1;

        g.setColor(Color.LIGHT_GRAY);
        g.fillRect(left, 30, width, getHeight() - 40);

        int maxCyl = r.cylinderSize - 1;
        int interval = 20;
        while (lastCylinder / interval > 12) {
            interval = interval * 2;
        }

        g.setColor(Color.BLACK);
        g.drawLine(left, 22, left + width, 22);

        for (int c = 0; c <= maxCyl; c += interval) {
            int gap = (maxCyl - c) * width / lastCylinder;
            if (c == maxCyl || gap >= 30) {
                drawTick(g, c, left, width, lastCylinder);
            }
        }
        if (maxCyl % interval != 0) {
            drawTick(g, maxCyl, left, width, lastCylinder);
        }

        int top = 50;
        int height = getHeight() - 90;

        g.setColor(Color.BLUE);
        for (int i = 0; i < steps; i++) {
            int x1 = left + r.pos[i] * width / lastCylinder;
            int y1 = top + i * height / steps;
            int x2 = left + r.pos[i + 1] * width / lastCylinder;
            int y2 = top + (i + 1) * height / steps;
            g.drawLine(x1, y1, x2, y2);
        }

        for (int i = 0; i <= steps; i++) {
            int x = left + r.pos[i] * width / lastCylinder;
            int y = top + i * height / steps;

            g.setColor(Color.BLUE);
            g.fillOval(x - 3, y - 3, 7, 7);

            int labelX = x + 6;
            if (labelX > left + width - 25) {
                labelX = x - 25;
            }
            g.setColor(Color.BLACK);
            g.drawString("" + r.pos[i], labelX, y - 4);
        }
    }
}