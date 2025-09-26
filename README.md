# Java Date Converter

A comprehensive command-line utility for converting dates between different formats, time zones, and performing various date calculations using modern Java 8+ Time API.

## Features

- ✅ **Date Format Conversion** - Convert between ISO, US, European, and full text formats
- ✅ **Time Zone Conversion** - Convert dates/times across different time zones worldwide
- ✅ **Flexible Date Parsing** - Automatically detect and parse various date string formats
- ✅ **Current Date Display** - Show current date/time in multiple formats and time zones
- ✅ **Date Difference Calculator** - Calculate precise differences between two dates
- ✅ **Date Arithmetic** - Add or subtract days from any date
- ✅ **Leap Year Detection** - Built-in leap year checking functionality
- ✅ **Error Handling** - Graceful handling of invalid inputs and edge cases

## Requirements

- Java 8 or higher (uses `java.time` API)
- No external dependencies required

## Installation

1. Clone or download the project
2. Compile the Java file:
   ```bash
   javac DateConverter.java
   ```
3. Run the application:
   ```bash
   java DateConverter
   ```

### How to Contribute
1. Fork this repo.
2. Create your feature branch: `git checkout -b feature/AmazingFeature`.
3. Commit your changes: `git commit -m 'Add some AmazingFeature'`.
4. Push to the branch: `git push origin feature/AmazingFeature`.
5. Open a pull request.

## Usage

### Interactive Menu

When you run the application, you'll see an interactive menu:

```
=== Java Date Converter ===
Choose an operation:
1. Convert date formats
2. Convert between time zones
3. Parse string to date
4. Get current date in different formats
5. Calculate date differences
6. Add/subtract days from date
```

### Supported Date Formats

The application automatically detects and parses the following date formats:

| Format | Example | Description |
|--------|---------|-------------|
| `yyyy-MM-dd` | 2023-12-25 | ISO 8601 format |
| `MM/dd/yyyy` | 12/25/2023 | US format |
| `dd/MM/yyyy` | 25/12/2023 | European format |
| `yyyy/MM/dd` | 2023/12/25 | Alternative ISO format |
| `dd-MM-yyyy` | 25-12-2023 | European with dashes |
| `MM-dd-yyyy` | 12-25-2023 | US with dashes |
| `dd.MM.yyyy` | 25.12.2023 | European with dots |
| `yyyy.MM.dd` | 2023.12.25 | ISO with dots |

### Example Operations

#### 1. Date Format Conversion
```
Input: 2023-12-25
Output:
- ISO Format: 2023-12-25
- US Format: 12/25/2023
- EU Format: 25/12/2023
- Full Format: December 25, 2023
- Day of week: MONDAY
```

#### 2. Time Zone Conversion
```
Input: 2023-12-25 15:30:00
From: America/New_York
To: Asia/Tokyo
Output: 2023-12-26 05:30:00
```

#### 3. Date Difference Calculation
```
From: 2023-01-01
To: 2023-12-25
Output:
- Years: 0
- Months: 11
- Days: 24
- Total days: 358
```

## Code Examples

### Basic Usage in Your Code

```java
// Parse a date string
LocalDate date = parseDate("2023-12-25");

// Convert to different formats
String usFormat = date.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
String euFormat = date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

// Time zone conversion
LocalDateTime dateTime = LocalDateTime.parse("2023-12-25 15:30:00", 
    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
ZonedDateTime nyTime = dateTime.atZone(ZoneId.of("America/New_York"));
ZonedDateTime tokyoTime = nyTime.withZoneSameInstant(ZoneId.of("Asia/Tokyo"));

// Date arithmetic
LocalDate futureDate = date.plusDays(30);
LocalDate pastDate = date.minusDays(15);

// Calculate difference
Period period = Period.between(date1, date2);
long daysBetween = date1.until(date2, ChronoUnit.DAYS);
```

### Utility Methods

The `DateConverter` class provides several utility methods:

- `parseDate(String dateStr)` - Flexible date parsing with multiple format support
- `getCurrentTimestamp()` - Get current timestamp in milliseconds
- `timestampToDate(long timestamp)` - Convert timestamp to LocalDateTime
- `isLeapYear(int year)` - Check if a year is a leap year

## Time Zones

The application supports all standard time zone identifiers. Common examples:

| Region | Time Zone ID |
|--------|--------------|
| UTC | `UTC` |
| New York | `America/New_York` |
| Los Angeles | `America/Los_Angeles` |
| London | `Europe/London` |
| Paris | `Europe/Paris` |
| Tokyo | `Asia/Tokyo` |
| Sydney | `Australia/Sydney` |
| Mumbai | `Asia/Kolkata` |

## Error Handling

The application includes comprehensive error handling for:

- Invalid date formats
- Non-existent dates (e.g., February 30)
- Invalid time zone identifiers
- Malformed input strings
- Out-of-range values

## Technical Details

### Architecture

- **Modern Java Time API**: Uses `java.time` package (Java 8+) instead of legacy `Date` class
- **Thread-Safe**: All date/time operations are thread-safe
- **Immutable Objects**: Date/time objects are immutable, preventing accidental modifications
- **Flexible Parsing**: Multiple `DateTimeFormatter` instances for format detection

### Key Classes Used

- `LocalDate` - Date without time zone
- `LocalDateTime` - Date and time without time zone
- `ZonedDateTime` - Date and time with time zone
- `DateTimeFormatter` - For parsing and formatting
- `Period` - For date-based calculations
- `ChronoUnit` - For precise duration calculations

## Contributing

Contributions are welcome! Please feel free to submit pull requests or open issues for:

- Additional date formats
- New conversion features
- Performance improvements
- Bug fixes
- Documentation improvements

## License

This project is open source and available under the MIT License.

## Changelog

### Version 1.0.0
- Initial release with core date conversion functionality
- Support for multiple date formats
- Time zone conversion capabilities
- Date arithmetic operations
- Interactive command-line interface

### Troubleshooting
- If you see `Could not parse date`, check the Supported Date Formats table.
- If you get `ZoneRulesException`, the time zone identifier may be invalid (check [IANA TZ Database](https://en.wikipedia.org/wiki/List_of_tz_database_time_zones)).

## Support

If you encounter any issues or have questions:

1. Check the supported date formats table above
2. Ensure you're using Java 8 or higher
3. Verify time zone identifiers are correct
4. Review the error messages for specific guidance

## Future Enhancements

Planned features for future versions:

- [ ] GUI interface using JavaFX or Swing
- [ ] Configuration file for custom date formats
- [ ] Batch processing from CSV files
- [ ] REST API endpoints
- [ ] Holiday and business day calculations
- [ ] Date range validation
- [ ] Export results to various formats (JSON, XML, CSV)

[MIT License](LICENSE)