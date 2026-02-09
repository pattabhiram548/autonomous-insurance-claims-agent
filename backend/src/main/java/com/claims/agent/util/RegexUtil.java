package com.claims.agent.util;
import java.util.regex.*;

public class RegexUtil {
    public static String find(String text, String key) {
        Pattern p = Pattern.compile(key + "\\s*:?\\s*(.*)");
        Matcher m = p.matcher(text);
        return m.find() ? m.group(1).trim() : null;
    }

    public static Double findAmount(String text) {
        Pattern p = Pattern.compile("ESTIMATE AMOUNT\\s*:?\\s*([0-9,]+)");
        Matcher m = p.matcher(text);
        if (m.find()) return Double.parseDouble(m.group(1).replace(",", ""));
        return null;
    }
}
