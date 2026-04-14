package util;

import java.text.NumberFormat;
import java.util.Locale;

public class FormatUtil {
    public static String formatRupiah(double nominal) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        return formatter.format(nominal);
    }
}
