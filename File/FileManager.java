package File;

import Entity.Employee;
import java.io.*;
public class FileManager {

    private static final String FILE_NAME = "employees.txt";
    private static final String TEMP_FILE = "temp.txt";


    public static void save(Employee[] employees, int count) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (int i = 0; i < count; i++) {
                Employee e = employees[i];
                bw.write(
                        e.getId() + "," +
                        e.getName() + "," +
                        e.getDepartment() + "," +
                        e.getSalary() + "," +
                        e.getType()
                );
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving TXT file");
        }
    }

    public static boolean search(Employee[] employees, int count, String id) {
        for (int i = 0; i < count; i++) {
            if (employees[i].getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    public static Employee[] load(Employee[] existingEmployees, int[] countHolder) {

        countHolder[0] = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;
            while ((line = br.readLine()) != null) {
                if (countHolder[0] >= 100) {
                    break;
                }

                String[] data = line.split(",");

                double salary = Double.parseDouble(data[3]);
                if (data.length == 5) {
                    if (data[4].equals("Part Time")) {
                        existingEmployees[countHolder[0]] = new Entity.PartTimeEmployee(
                                data[0],
                                data[1],
                                data[2],
                                salary,
                                data[4]
                        );
                        countHolder[0]++;
                    } else if (data[4].equals("Full Time")) {
                        existingEmployees[countHolder[0]] = new Entity.FullTimeEmployee(
                                data[0],
                                data[1],
                                data[2],
                                salary,
                                data[4]
                        );
                        countHolder[0]++;
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading TXT file");
        }

        return existingEmployees;
    }

    public static void delete(String id) {

        File originalFile = new File(FILE_NAME);
        File tempFile = new File(TEMP_FILE);

        try (BufferedReader br = new BufferedReader(new FileReader(originalFile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (!data[0].equals(id)) {
                    bw.write(line);
                    bw.newLine();
                }
            }

        } catch (IOException e) {
            System.out.println("Error deleting employee");
        }

        originalFile.delete();
        tempFile.renameTo(originalFile);
    }
}
