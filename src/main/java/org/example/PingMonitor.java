package org.example;

import java.io.*;
import java.util.*;

public class PingMonitor {

    public static void main(String[] args) throws Exception {

        System.out.println("========== Завдання 2 (Ping Monitor) ==========");

        List<String> hosts = Arrays.asList(
                "8.8.8.8",
                "google.com",
                "1.1.1.1"
        );

        int count = 4;
        int intervalSeconds = 5;
        int iterations = 3;

        for (int i = 0; i < iterations; i++) {

            Map<String, Double> results = new HashMap<>();

            for (String host : hosts) {
                double avg = pingHost(host, count);
                results.put(host, avg);
                System.out.println(host + " → " + avg + " ms");
            }

            saveToTXT(results);
            saveToXML(results);
            saveToHTML(results);

            System.out.println("Ітерація " + (i + 1) + " завершена");

            Thread.sleep(intervalSeconds * 1000);
        }
    }

    static double pingHost(String host, int count) throws Exception {

        ProcessBuilder pb = new ProcessBuilder("ping", "-c", String.valueOf(count), host);
        Process process = pb.start();

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream())
        );

        String line;
        double avg = -1;

        while ((line = reader.readLine()) != null) {
            if (line.contains("avg")) {
                String[] parts = line.split("=");
                String[] values = parts[1].trim().split("/");
                avg = Double.parseDouble(values[1]);
            }
        }

        return avg;
    }

    static void saveToTXT(Map<String, Double> data) throws Exception {
        FileWriter fw = new FileWriter("log.txt", true);
        fw.write("---- LOG ----\n");
        for (String host : data.keySet()) {
            fw.write(host + " : " + data.get(host) + " ms\n");
        }
        fw.close();
    }

    static void saveToXML(Map<String, Double> data) throws Exception {
        FileWriter fw = new FileWriter("log.xml");
        fw.write("<hosts>\n");
        for (String host : data.keySet()) {
            fw.write("  <host name=\"" + host + "\">" + data.get(host) + "</host>\n");
        }
        fw.write("</hosts>");
        fw.close();
    }

    static void saveToHTML(Map<String, Double> data) throws Exception {
        FileWriter fw = new FileWriter("log.html");
        fw.write("<html><body><table border='1'>");
        for (String host : data.keySet()) {
            fw.write("<tr><td>" + host + "</td><td>" + data.get(host) + " ms</td></tr>");
        }
        fw.write("</table></body></html>");
        fw.close();
    }
}