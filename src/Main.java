import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

public class Main {

    public static OffsetDateTime creaData() {
        return OffsetDateTime.parse("2002-03-01T13:00:00Z");
    }

    public static String formatFull(OffsetDateTime data) {
        return data.format(
                DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL)
                        .withLocale(Locale.ITALY)
        );
    }

    public static String formatMedium(OffsetDateTime data) {
        return data.format(
                DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM)
                        .withLocale(Locale.ITALY)
        );
    }

    public static String formatShort(OffsetDateTime data) {
        return data.format(
                DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT)
                        .withLocale(Locale.ITALY)
        );
    }

    public static void main(String[] args) {
        OffsetDateTime data = creaData();

        System.out.println("FULL: " + formatFull(data));
        System.out.println("MEDIUM: " + formatMedium(data));
        System.out.println("SHORT: " + formatShort(data));
    }
}