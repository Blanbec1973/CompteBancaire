package org.heynerr.logging;

public final class LogSanitizer {

    private LogSanitizer() {
        // Empêche l’instanciation
    }

    public static String sanitize(String value) {
        if (value == null) {
            return null;
        }
        return value.codePoints()
                .map(cp -> Character.isISOControl(cp)
                        || Character.getType(cp) == Character.LINE_SEPARATOR
                        || Character.getType(cp) == Character.PARAGRAPH_SEPARATOR
                        ? '_'
                        : cp)
                .collect(StringBuilder::new,
                        StringBuilder::appendCodePoint,
                        StringBuilder::append)
                .toString();
    }
}
