import java.io.*;
import java.util.Scanner;

public class AstrologySystem {

    // Function to calculate Zodiac sign based on day and month
    public static String getZodiac(int day, int month) {
        if ((month == 3 && day >= 21) || (month == 4 && day <= 19)) return "Aries";
        if ((month == 4 && day >= 20) || (month == 5 && day <= 20)) return "Taurus";
        if ((month == 5 && day >= 21) || (month == 6 && day <= 20)) return "Gemini";
        if ((month == 6 && day >= 21) || (month == 7 && day <= 22)) return "Cancer";
        if ((month == 7 && day >= 23) || (month == 8 && day <= 22)) return "Leo";
        if ((month == 8 && day >= 23) || (month == 9 && day <= 22)) return "Virgo";
        if ((month == 9 && day >= 23) || (month == 10 && day <= 22)) return "Libra";
        if ((month == 10 && day >= 23) || (month == 11 && day <= 21)) return "Scorpio";
        if ((month == 11 && day >= 22) || (month == 12 && day <= 21)) return "Sagittarius";
        if ((month == 12 && day >= 22) || (month == 1 && day <= 19)) return "Capricorn";
        if ((month == 1 && day >= 20) || (month == 2 && day <= 18)) return "Aquarius";
        if ((month == 2 && day >= 19) || (month == 3 && day <= 20)) return "Pisces";
        return "Invalid Date"; // In case of invalid day/month
    }

    // Function to calculate Mulank (Numerology) by reducing day to a single digit
    public static int calculateMulank(int day) {
        int sum = day;
        while (sum > 9) {
            sum = sum / 10 + sum % 10;
        }
        return sum;
    }

    // Function to get Ruling Planet based on Mulank
    public static String getRulingPlanet(int mulank) {
        switch (mulank) {
            case 1: return "Sun (Surya)";
            case 2: return "Moon (Chandra)";
            case 3: return "Jupiter (Guru)";
            case 4: return "Rahu";
            case 5: return "Mercury (Budh)";
            case 6: return "Venus (Shukra)";
            case 7: return "Ketu";
            case 8: return "Saturn (Shani)";
            case 9: return "Mars (Mangal)";
            default: return "Invalid";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        File file = new File("astrology_records.txt");

        while (true) {
            System.out.println("\nAstrology System Menu:");
            System.out.println("1. INPUT (Add new record)");
            System.out.println("2. DISPLAY (Show all records)");
            System.out.println("3. SEARCH (Find a record by name)");
            System.out.println("4. MODIFICATION (Update a record)");
            System.out.println("5. DELETION (Delete a record)");
            System.out.println("6. EXIT");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1: // INPUT
                    try {
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Day (1-31): ");
                        int day = sc.nextInt();
                        System.out.print("Enter Month (1-12): ");
                        int month = sc.nextInt();
                        System.out.print("Enter Year: ");
                        int year = sc.nextInt();
                        sc.nextLine(); // Consume newline
                        System.out.print("Enter Time (e.g., HH:MM): ");
                        String time = sc.nextLine();
                        String zodiac = getZodiac(day, month);
                        if (zodiac.equals("Invalid Date")) {
                            System.out.println("Invalid DOB entered. Record not saved.");
                            break;
                        }
                        int mulank = calculateMulank(day);
                        String rulingPlanet = getRulingPlanet(mulank);
                        // Append to file
                        FileWriter fw = new FileWriter(file, true);
                        fw.write(name + "|" + day + "/" + month + "/" + year + "|" + time + "|" + zodiac + "|" + mulank + "|" + rulingPlanet + "\n");
                        fw.close();
                        System.out.println("Record added successfully.");
                    } catch (IOException e) {
                        System.out.println("Error writing to file: " + e.getMessage());
                    }
                    break;

                case 2: // DISPLAY
                    try {
                        BufferedReader br = new BufferedReader(new FileReader(file));
                        String line;
                        System.out.println("\nAll Records:");
                        System.out.println("Name | DOB | Time | Zodiac | Mulank | Ruling Planet");
                        while ((line = br.readLine()) != null) {
                            String[] parts = line.split("\\|");
                            if (parts.length == 6) {
                                System.out.println(parts[0] + " | " + parts[1] + " | " + parts[2] + " | " + parts[3] + " | " + parts[4] + " | " + parts[5]);
                            }
                        }
                        br.close();
                    } catch (IOException e) {
                        System.out.println("Error reading file: " + e.getMessage());
                    }
                    break;

                case 3: // SEARCH
                    try {
                        System.out.print("Enter Name to search: ");
                        String searchName = sc.nextLine();
                        BufferedReader br = new BufferedReader(new FileReader(file));
                        String line;
                        boolean found = false;
                        while ((line = br.readLine()) != null) {
                            String[] parts = line.split("\\|");
                            if (parts.length == 6 && parts[0].equalsIgnoreCase(searchName)) {
                                System.out.println("Record found:");
                                System.out.println("Name: " + parts[0]);
                                System.out.println("DOB: " + parts[1]);
                                System.out.println("Time: " + parts[2]);
                                System.out.println("Zodiac: " + parts[3]);
                                System.out.println("Mulank: " + parts[4]);
                                System.out.println("Ruling Planet: " + parts[5]);
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            System.out.println("Record not found.");
                        }
                        br.close();
                    } catch (IOException e) {
                        System.out.println("Error reading file: " + e.getMessage());
                    }
                    break;

                case 4: // MODIFICATION
                    try {
                        System.out.print("Enter Name to modify: ");
                        String modName = sc.nextLine();
                        File tempFile = new File("temp.txt");
                        BufferedReader br = new BufferedReader(new FileReader(file));
                        FileWriter fw = new FileWriter(tempFile);
                        String line;
                        boolean found = false;
                        while ((line = br.readLine()) != null) {
                            String[] parts = line.split("\\|");
                            if (parts.length == 6 && parts[0].equalsIgnoreCase(modName)) {
                                found = true;
                                System.out.println("Current Record: " + line.replace("|", " | "));
                                System.out.print("What to update? (1-Name, 2-DOB, 3-Time): ");
                                int updateChoice = sc.nextInt();
                                sc.nextLine(); // Consume newline
                                switch (updateChoice) {
                                    case 1:
                                        System.out.print("Enter new Name: ");
                                        parts[0] = sc.nextLine();
                                        break;
                                    case 2:
                                        System.out.print("Enter new Day: ");
                                        int newDay = sc.nextInt();
                                        System.out.print("Enter new Month: ");
                                        int newMonth = sc.nextInt();
                                        System.out.print("Enter new Year: ");
                                        int newYear = sc.nextInt();
                                        parts[1] = newDay + "/" + newMonth + "/" + newYear;
                                        parts[3] = getZodiac(newDay, newMonth); // Recalculate zodiac
                                        int newMulank = calculateMulank(newDay);
                                        parts[4] = String.valueOf(newMulank);
                                        parts[5] = getRulingPlanet(newMulank); // Recalculate ruling planet
                                        break;
                                    case 3:
                                        System.out.print("Enter new Time: ");
                                        parts[2] = sc.nextLine();
                                        break;
                                    default:
                                        System.out.println("Invalid choice. No update made.");
                                }
                                fw.write(parts[0] + "|" + parts[1] + "|" + parts[2] + "|" + parts[3] + "|" + parts[4] + "|" + parts[5] + "\n");
                            } else {
                                fw.write(line + "\n");
                            }
                        }
                        br.close();
                        fw.close();
                        if (found) {
                            file.delete();
                            tempFile.renameTo(file);
                            System.out.println("Record updated successfully.");
                        } else {
                            System.out.println("Record not found.");
                            tempFile.delete();
                        }
                    } catch (IOException e) {
                        System.out.println("Error modifying file: " + e.getMessage());
                    }
                    break;

                case 5: // DELETION
                    try {
                        System.out.print("Enter Name to delete: ");
                        String delName = sc.nextLine();
                        File tempFile = new File("temp.txt");
                        BufferedReader br = new BufferedReader(new FileReader(file));
                        FileWriter fw = new FileWriter(tempFile);
                        String line;
                        boolean found = false;
                        while ((line = br.readLine()) != null) {
                            String[] parts = line.split("\\|");
                            if (parts.length == 6 && parts[0].equalsIgnoreCase(delName)) {
                                found = true;
                                System.out.println("Deleting record: " + line.replace("|", " | "));
                            } else {
                                fw.write(line + "\n");
                            }
                        }
                        br.close();
                        fw.close();
                        if (found) {
                            file.delete();
                            tempFile.renameTo(file);
                            System.out.println("Record deleted successfully.");
                        } else {
                            System.out.println("Record not found.");
                            tempFile.delete();
                        }
                    } catch (IOException e) {
                        System.out.println("Error deleting from file: " + e.getMessage());
                    }
                    break;

                case 6: // EXIT
                    System.out.println("Exiting Astrology System.");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}