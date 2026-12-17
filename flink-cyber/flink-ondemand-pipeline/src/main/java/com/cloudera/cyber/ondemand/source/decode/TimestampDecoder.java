package com.cloudera.cyber.ondemand.source.decode;

/**
 * Decodes a field returned in a query Row to an epoch millisecond timestamp compatible with cybersec schemas.
 */
public class TimestampDecoder {
    public static Long decode(Object fieldValue) {
        if (fieldValue != null) {
            if (fieldValue instanceof java.time.LocalDateTime localDateTimeValue) {
                return localDateTimeValue.toInstant(java.time.ZoneOffset.UTC).toEpochMilli();
            }
            if (fieldValue instanceof Number numberValue) {
                return numberValue.longValue();
            }
            return Long.valueOf(fieldValue.toString());
        } else {
            return null;
        }
    }
}
