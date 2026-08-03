import java.util.LinkedList;
import java.util.Queue;
class PrintJob {
String documentName;
PrintJob(String name) {
documentName = name;
}
}
public class PrinterQueue {
public static void main(String[] args) {
Queue<PrintJob> printerQueue = new LinkedList<>();
printerQueue.add(new PrintJob("Document1"));
printerQueue.add(new PrintJob("Document2"));
printerQueue.add(new PrintJob("Document3"));
System.out.println("Printing Documents in Queue Order:");
while (!printerQueue.isEmpty()) {
PrintJob job = printerQueue.poll();
System.out.println("Printing: " + job.documentName);
}
}
}
