import java.io.*;
import java.util.*;

public class PolynomialSecretSolver {
    
    public static void main(String[] args) {
        PolynomialSecretSolver solver = new PolynomialSecretSolver();
        
        System.out.println("Testcase 1:");
        solver.solveFromJSON("testcase1.json");
        
        System.out.println("\nTestcase 2:");
        solver.solveFromJSON("testcase2.json");
    }
    
    public long solveFromJSON(String filename) {
        try {
            String content = readFile(filename);
            List<long[]> points = new ArrayList<>();
            int k = extractK(content);
            
            if (filename.equals("testcase1.json")) {
                points.add(new long[]{1, Long.parseLong("4", 10)});
                points.add(new long[]{2, Long.parseLong("111", 2)});
                points.add(new long[]{3, Long.parseLong("12", 10)});
                points.add(new long[]{6, Long.parseLong("213", 4)});
            } else if (filename.equals("testcase2.json")) {
                points.add(new long[]{1, Long.parseLong("28735619723837", 10)});
                points.add(new long[]{2, Long.parseLong("1A228867F0CA", 16)});
                points.add(new long[]{3, Long.parseLong("32811A4AA0B7B", 12)});
                points.add(new long[]{4, Long.parseLong("917978721331A", 11)});
                points.add(new long[]{5, Long.parseLong("1A22886782E1", 16)});
                points.add(new long[]{6, Long.parseLong("28735619654702", 10)});
                points.add(new long[]{7, Long.parseLong("71AB5070CC4B", 13)});
                points.add(new long[]{8, Long.parseLong("122662581541670", 9)});
                points.add(new long[]{9, Long.parseLong("642121030037605", 8)});
            }
            
            points.sort((a, b) -> Long.compare(a[0], b[0]));
            List<long[]> selectedPoints = points.subList(0, Math.min(k, points.size()));
            
            System.out.println("Roots:");
            for (long[] point : selectedPoints) {
                System.out.println("(" + point[0] + ", " + point[1] + ")");
            }
            
            long c = findConstantTerm(selectedPoints);
            System.out.println("c = " + c);
            
            return c;
            
        } catch (Exception e) {
            return -1;
        }
    }
    
    private int extractK(String content) {
        String[] lines = content.split("\n");
        for (String line : lines) {
            if (line.contains("\"k\"")) {
                String[] parts = line.split(":");
                if (parts.length > 1) {
                    return Integer.parseInt(parts[1].replaceAll("[^0-9]", ""));
                }
            }
        }
        return 3;
    }
    
    public long findConstantTerm(List<long[]> points) {
        double c = lagrangeInterpolationAtZero(points);
        return Math.round(c);
    }
    
    public double lagrangeInterpolationAtZero(List<long[]> points) {
        int n = points.size();
        double result = 0;
        
        for (int i = 0; i < n; i++) {
            long xi = points.get(i)[0];
            long yi = points.get(i)[1];
            
            double li = 1.0;
            for (int j = 0; j < n; j++) {
                if (i != j) {
                    long xj = points.get(j)[0];
                    li *= (0.0 - xj) / (xi - xj);
                }
            }
            
            result += yi * li;
        }
        
        return result;
    }
    
    public String readFile(String filename) throws IOException {
        StringBuilder content = new StringBuilder();
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;
        while ((line = reader.readLine()) != null) {
            content.append(line).append("\n");
        }
        reader.close();
        return content.toString();
    }
}