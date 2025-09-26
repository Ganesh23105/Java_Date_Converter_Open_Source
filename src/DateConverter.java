import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class DateConverter {
    
    // Common date formatters
    private static final DateTimeFormatter ISO_DATE = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final DateTimeFormatter US_FORMAT = DateTimeFormatter.ofPattern("MM/dd/yyyy");
    private static final DateTimeFormatter EU_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FULL_FORMAT = DateTimeFormatter.ofPattern("MMMM dd, yyyy");
    private static final DateTimeFormatter ISO_DATETIME = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    private static final DateTimeFormatter CUSTOM_DATETIME = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Java Date Converter ===");
        System.out.println("Choose an operation:");
        System.out.println("1. Convert date formats");
        System.out.println("2. Convert between time zones");
        System.out.println("3. Parse string to date");
        System.out.println("4. Get current date in different formats");
        System.out.println("5. Calculate date differences");
        System.out.println("6. Add/subtract days from date");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        switch (choice) {
            case 1:
                convertDateFormats(scanner);
                break;
            case 2:
                convertTimeZones(scanner);
                break;
            case 3:
                parseStringToDate(scanner);
                break;
            case 4:
                showCurrentDateFormats();
                break;
            case 5:
                calculateDateDifference(scanner);
                break;
            case 6:
                addSubtractDays(scanner);
                break;
            default:
                System.out.println("Invalid choice!");
        }
        
        scanner.close();
    }
    
    /**
     * Convert a date from one format to another
     */
    public static void convertDateFormats(Scanner scanner) {
        System.out.println("\n=== Date Format Conversion ===");
        System.out.println("Enter a date (try formats like: 2023-12-25, 12/25/2023, 25/12/2023):");
        String input = scanner.nextLine();
        
        LocalDate date = parseDate(input);
        if (date != null) {
            System.out.println("\nConverted formats:");
            System.out.println("ISO Format (yyyy-MM-dd): " + date.format(ISO_DATE));
            System.out.println("US Format (MM/dd/yyyy): " + date.format(US_FORMAT));
            System.out.println("EU Format (dd/MM/yyyy): " + date.format(EU_FORMAT));
            System.out.println("Full Format: " + date.format(FULL_FORMAT));
            System.out.println("Day of week: " + date.getDayOfWeek());
            System.out.println("Day of year: " + date.getDayOfYear());
        }
    }
    
    /**
     * Convert between different time zones
     */
    public static void convertTimeZones(Scanner scanner) {
        System.out.println("\n=== Time Zone Conversion ===");
        System.out.println("Enter date and time (yyyy-MM-dd HH:mm:ss):");
        String input = scanner.nextLine();
        
        try {
            LocalDateTime localDateTime = LocalDateTime.parse(input, CUSTOM_DATETIME);
            
            System.out.println("Enter source timezone (e.g., America/New_York, Europe/London, Asia/Tokyo):");
            String sourceZone = scanner.nextLine();
            
            System.out.println("Enter target timezone:");
            String targetZone = scanner.nextLine();
            
            ZonedDateTime sourceZonedDateTime = localDateTime.atZone(ZoneId.of(sourceZone));
            ZonedDateTime targetZonedDateTime = sourceZonedDateTime.withZoneSameInstant(ZoneId.of(targetZone));
            
            System.out.println("\nTime zone conversion:");
            System.out.println("Source (" + sourceZone + "): " + sourceZonedDateTime.format(CUSTOM_DATETIME));
            System.out.println("Target (" + targetZone + "): " + targetZonedDateTime.format(CUSTOM_DATETIME));
            System.out.println("UTC: " + sourceZonedDateTime.withZoneSameInstant(ZoneId.of("UTC")).format(CUSTOM_DATETIME));
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    /**
     * Parse various string formats to date
     */
    public static void parseStringToDate(Scanner scanner) {
        System.out.println("\n=== String to Date Parsing ===");
        System.out.println("Enter a date string:");
        String input = scanner.nextLine();
        
        LocalDate date = parseDate(input);
        if (date != null) {
            System.out.println("Parsed date: " + date);
            System.out.println("Epoch day: " + date.toEpochDay());
            System.out.println("Year: " + date.getYear());
            System.out.println("Month: " + date.getMonth());
            System.out.println("Day: " + date.getDayOfMonth());
        }
    }
    
    /**
     * Show current date in various formats
     */
    public static void showCurrentDateFormats() {
        System.out.println("\n=== Current Date in Different Formats ===");
        LocalDate today = LocalDate.now();
        LocalDateTime now = LocalDateTime.now();
        
        System.out.println("Current Date:");
        System.out.println("ISO Format: " + today.format(ISO_DATE));
        System.out.println("US Format: " + today.format(US_FORMAT));
        System.out.println("EU Format: " + today.format(EU_FORMAT));
        System.out.println("Full Format: " + today.format(FULL_FORMAT));
        
        System.out.println("\nCurrent Date & Time:");
        System.out.println("ISO DateTime: " + now.format(ISO_DATETIME));
        System.out.println("Custom DateTime: " + now.format(CUSTOM_DATETIME));
        
        System.out.println("\nDifferent Time Zones:");
        ZonedDateTime utc = now.atZone(ZoneId.of("UTC"));
        System.out.println("UTC: " + utc.format(CUSTOM_DATETIME));
        System.out.println("New York: " + utc.withZoneSameInstant(ZoneId.of("America/New_York")).format(CUSTOM_DATETIME));
        System.out.println("London: " + utc.withZoneSameInstant(ZoneId.of("Europe/London")).format(CUSTOM_DATETIME));
        System.out.println("Tokyo: " + utc.withZoneSameInstant(ZoneId.of("Asia/Tokyo")).format(CUSTOM_DATETIME));
    }
    
    /**
     * Calculate difference between two dates
     */
    public static void calculateDateDifference(Scanner scanner) {
        System.out.println("\n=== Date Difference Calculator ===");
        System.out.println("Enter first date:");
        String date1Str = scanner.nextLine();
        System.out.println("Enter second date:");
        String date2Str = scanner.nextLine();
        
        LocalDate date1 = parseDate(date1Str);
        LocalDate date2 = parseDate(date2Str);
        
        if (date1 != null && date2 != null) {
            Period period = Period.between(date1, date2);
            long daysBetween = date1.until(date2, java.time.temporal.ChronoUnit.DAYS);
            
            System.out.println("\nDate difference:");
            System.out.println("From: " + date1 + " to: " + date2);
            System.out.println("Years: " + period.getYears());
            System.out.println("Months: " + period.getMonths());
            System.out.println("Days: " + period.getDays());
            System.out.println("Total days: " + daysBetween);
            
            if (daysBetween < 0) {
                System.out.println("Note: Second date is before first date");
            }
        }
    }
    
    /**
     * Add or subtract days from a date
     */
    public static void addSubtractDays(Scanner scanner) {
        System.out.println("\n=== Add/Subtract Days ===");
        System.out.println("Enter a date:");
        String dateStr = scanner.nextLine();
        System.out.println("Enter number of days to add (negative to subtract):");
        int days = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        LocalDate date = parseDate(dateStr);
        if (date != null) {
            LocalDate newDate = date.plusDays(days);
            
            System.out.println("\nResult:");
            System.out.println("Original date: " + date.format(FULL_FORMAT));
            System.out.println("Modified date: " + newDate.format(FULL_FORMAT));
            System.out.println("Days " + (days >= 0 ? "added" : "subtracted") + ": " + Math.abs(days));
        }
    }
    
    /**
     * Helper method to parse date from various formats
     */
    private static LocalDate parseDate(String dateStr) {
        DateTimeFormatter[] formatters = {
            ISO_DATE,           // yyyy-MM-dd
            US_FORMAT,          // MM/dd/yyyy
            EU_FORMAT,          // dd/MM/yyyy
            DateTimeFormatter.ofPattern("yyyy/MM/dd"),
            DateTimeFormatter.ofPattern("dd-MM-yyyy"),
            DateTimeFormatter.ofPattern("MM-dd-yyyy"),
            DateTimeFormatter.ofPattern("dd.MM.yyyy"),
            DateTimeFormatter.ofPattern("yyyy.MM.dd")
        };
        
        for (DateTimeFormatter formatter : formatters) {
            try {
                return LocalDate.parse(dateStr, formatter);
            } catch (DateTimeParseException e) {
                // Try next formatter
            }
        }
        
        System.out.println("Could not parse date: " + dateStr);
        System.out.println("Supported formats: yyyy-MM-dd, MM/dd/yyyy, dd/MM/yyyy, etc.");
        return null;
    }
    
    /**
     * Utility method to get timestamp
     */
    public static long getCurrentTimestamp() {
        return Instant.now().toEpochMilli();
    }
    
    /**
     * Convert timestamp to date
     */
    public static LocalDateTime timestampToDate(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault());
    }
    
    /**
     * Check if a year is leap year
     */
    public static boolean isLeapYear(int year) {
        return Year.of(year).isLeap();
    }
}