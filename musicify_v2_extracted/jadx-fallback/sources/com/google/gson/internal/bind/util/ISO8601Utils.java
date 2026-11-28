package com.google.gson.internal.bind.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ISO8601Utils {
    private static final java.util.TimeZone TIMEZONE_UTC = null;
    private static final java.lang.String UTC_ID = "UTC";

    static {
            java.lang.String r0 = "UTC"
            java.util.TimeZone r0 = java.util.TimeZone.getTimeZone(r0)
            com.google.gson.internal.bind.util.ISO8601Utils.TIMEZONE_UTC = r0
            return
    }

    public ISO8601Utils() {
            r0 = this;
            r0.<init>()
            return
    }

    private static boolean checkOffset(java.lang.String r1, int r2, char r3) {
            int r0 = r1.length()
            if (r2 >= r0) goto Le
            char r1 = r1.charAt(r2)
            if (r1 != r3) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    public static java.lang.String format(java.util.Date r2) {
            r0 = 0
            java.util.TimeZone r1 = com.google.gson.internal.bind.util.ISO8601Utils.TIMEZONE_UTC
            java.lang.String r2 = format(r2, r0, r1)
            return r2
    }

    public static java.lang.String format(java.util.Date r1, boolean r2) {
            java.util.TimeZone r0 = com.google.gson.internal.bind.util.ISO8601Utils.TIMEZONE_UTC
            java.lang.String r1 = format(r1, r2, r0)
            return r1
    }

    public static java.lang.String format(java.util.Date r6, boolean r7, java.util.TimeZone r8) {
            java.util.GregorianCalendar r0 = new java.util.GregorianCalendar
            java.util.Locale r1 = java.util.Locale.US
            r0.<init>(r8, r1)
            r0.setTime(r6)
            r6 = 4
            if (r7 == 0) goto Lf
            r1 = r6
            goto L10
        Lf:
            r1 = 0
        L10:
            r2 = 19
            int r2 = r2 + r1
            int r1 = r8.getRawOffset()
            r3 = 1
            if (r1 != 0) goto L1c
            r1 = r3
            goto L1d
        L1c:
            r1 = 6
        L1d:
            int r2 = r2 + r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            int r2 = r0.get(r3)
            padInt(r1, r2, r6)
            r6 = 45
            r1.append(r6)
            r2 = 2
            int r4 = r0.get(r2)
            int r4 = r4 + r3
            padInt(r1, r4, r2)
            r1.append(r6)
            r3 = 5
            int r3 = r0.get(r3)
            padInt(r1, r3, r2)
            r3 = 84
            r1.append(r3)
            r3 = 11
            int r3 = r0.get(r3)
            padInt(r1, r3, r2)
            r3 = 58
            r1.append(r3)
            r4 = 12
            int r4 = r0.get(r4)
            padInt(r1, r4, r2)
            r1.append(r3)
            r4 = 13
            int r4 = r0.get(r4)
            padInt(r1, r4, r2)
            if (r7 == 0) goto L7c
            r7 = 46
            r1.append(r7)
            r7 = 14
            int r7 = r0.get(r7)
            r4 = 3
            padInt(r1, r7, r4)
        L7c:
            long r4 = r0.getTimeInMillis()
            int r7 = r8.getOffset(r4)
            if (r7 == 0) goto La9
            r8 = 60000(0xea60, float:8.4078E-41)
            int r8 = r7 / r8
            int r0 = r8 / 60
            int r0 = java.lang.Math.abs(r0)
            int r8 = r8 % 60
            int r8 = java.lang.Math.abs(r8)
            if (r7 >= 0) goto L9a
            goto L9c
        L9a:
            r6 = 43
        L9c:
            r1.append(r6)
            padInt(r1, r0, r2)
            r1.append(r3)
            padInt(r1, r8, r2)
            goto Lae
        La9:
            r6 = 90
            r1.append(r6)
        Lae:
            java.lang.String r6 = r1.toString()
            return r6
    }

    private static int indexOfNonDigit(java.lang.String r2, int r3) {
        L0:
            int r0 = r2.length()
            if (r3 >= r0) goto L17
            char r0 = r2.charAt(r3)
            r1 = 48
            if (r0 < r1) goto L16
            r1 = 57
            if (r0 <= r1) goto L13
            goto L16
        L13:
            int r3 = r3 + 1
            goto L0
        L16:
            return r3
        L17:
            int r2 = r2.length()
            return r2
    }

    private static void padInt(java.lang.StringBuilder r1, int r2, int r3) {
            java.lang.String r2 = java.lang.Integer.toString(r2)
            int r0 = r2.length()
            int r3 = r3 - r0
        L9:
            if (r3 <= 0) goto L13
            r0 = 48
            r1.append(r0)
            int r3 = r3 + (-1)
            goto L9
        L13:
            r1.append(r2)
            return
    }

    public static java.util.Date parse(java.lang.String r19, java.text.ParsePosition r20) throws java.text.ParseException {
            r1 = r19
            r2 = r20
            java.lang.String r0 = "Mismatching time zone indicator: "
            java.lang.String r3 = "GMT"
            java.lang.String r4 = "00"
            java.lang.String r5 = "Invalid time zone indicator '"
            int r6 = r2.getIndex()     // Catch: java.lang.Throwable -> L56
            int r7 = r6 + 4
            int r8 = parseInt(r1, r6, r7)     // Catch: java.lang.Throwable -> L56
            r9 = 45
            boolean r10 = checkOffset(r1, r7, r9)     // Catch: java.lang.Throwable -> L56
            r11 = 5
            if (r10 == 0) goto L21
            int r7 = r6 + 5
        L21:
            int r6 = r7 + 2
            int r10 = parseInt(r1, r7, r6)     // Catch: java.lang.Throwable -> L56
            boolean r12 = checkOffset(r1, r6, r9)     // Catch: java.lang.Throwable -> L56
            if (r12 == 0) goto L2f
            int r6 = r7 + 3
        L2f:
            int r7 = r6 + 2
            int r12 = parseInt(r1, r6, r7)     // Catch: java.lang.Throwable -> L56
            r13 = 84
            boolean r13 = checkOffset(r1, r7, r13)     // Catch: java.lang.Throwable -> L56
            r14 = 1
            r15 = 0
            if (r13 != 0) goto L59
            int r11 = r1.length()     // Catch: java.lang.Throwable -> L56
            if (r11 > r7) goto L59
            java.util.GregorianCalendar r0 = new java.util.GregorianCalendar     // Catch: java.lang.Throwable -> L56
            int r10 = r10 - r14
            r0.<init>(r8, r10, r12)     // Catch: java.lang.Throwable -> L56
            r0.setLenient(r15)     // Catch: java.lang.Throwable -> L56
            r2.setIndex(r7)     // Catch: java.lang.Throwable -> L56
            java.util.Date r0 = r0.getTime()     // Catch: java.lang.Throwable -> L56
            return r0
        L56:
            r0 = move-exception
            goto L1b6
        L59:
            r11 = 43
            r15 = 90
            if (r13 == 0) goto Ldc
            int r7 = r6 + 3
            int r13 = r6 + 5
            int r7 = parseInt(r1, r7, r13)     // Catch: java.lang.Throwable -> L56
            r14 = 58
            boolean r17 = checkOffset(r1, r13, r14)     // Catch: java.lang.Throwable -> L56
            if (r17 == 0) goto L71
            int r13 = r6 + 6
        L71:
            int r6 = r13 + 2
            int r17 = parseInt(r1, r13, r6)     // Catch: java.lang.Throwable -> L56
            boolean r14 = checkOffset(r1, r6, r14)     // Catch: java.lang.Throwable -> L56
            if (r14 == 0) goto L80
            int r13 = r13 + 3
            r6 = r13
        L80:
            int r13 = r1.length()     // Catch: java.lang.Throwable -> L56
            if (r13 <= r6) goto Ld4
            char r13 = r1.charAt(r6)     // Catch: java.lang.Throwable -> L56
            if (r13 == r15) goto Ld4
            if (r13 == r11) goto Ld4
            if (r13 == r9) goto Ld4
            int r13 = r6 + 2
            int r14 = parseInt(r1, r6, r13)     // Catch: java.lang.Throwable -> L56
            r9 = 59
            if (r14 <= r9) goto La0
            r9 = 63
            if (r14 >= r9) goto La0
            r14 = 59
        La0:
            r9 = 46
            boolean r9 = checkOffset(r1, r13, r9)     // Catch: java.lang.Throwable -> L56
            if (r9 == 0) goto Lce
            int r9 = r6 + 3
            int r13 = r6 + 4
            int r13 = indexOfNonDigit(r1, r13)     // Catch: java.lang.Throwable -> L56
            int r6 = r6 + 6
            int r6 = java.lang.Math.min(r13, r6)     // Catch: java.lang.Throwable -> L56
            int r18 = parseInt(r1, r9, r6)     // Catch: java.lang.Throwable -> L56
            int r6 = r6 - r9
            r9 = 1
            if (r6 == r9) goto Lc5
            r9 = 2
            if (r6 == r9) goto Lc2
            goto Lc7
        Lc2:
            int r18 = r18 * 10
            goto Lc7
        Lc5:
            int r18 = r18 * 100
        Lc7:
            r6 = r7
            r7 = r13
            r9 = r17
            r13 = r18
            goto Ldf
        Lce:
            r6 = r7
            r7 = r13
            r9 = r17
            r13 = 0
            goto Ldf
        Ld4:
            r9 = r7
            r7 = r6
            r6 = r9
            r9 = r17
        Ld9:
            r13 = 0
            r14 = 0
            goto Ldf
        Ldc:
            r6 = 0
            r9 = 0
            goto Ld9
        Ldf:
            int r11 = r1.length()     // Catch: java.lang.Throwable -> L56
            if (r11 <= r7) goto L1ae
            char r11 = r1.charAt(r7)     // Catch: java.lang.Throwable -> L56
            if (r11 != r15) goto Lf3
            java.util.TimeZone r0 = com.google.gson.internal.bind.util.ISO8601Utils.TIMEZONE_UTC     // Catch: java.lang.Throwable -> L56
            r16 = 1
            int r7 = r7 + 1
            goto L17c
        Lf3:
            r15 = 43
            if (r11 == r15) goto L113
            r15 = 45
            if (r11 != r15) goto Lfc
            goto L113
        Lfc:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException     // Catch: java.lang.Throwable -> L56
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L56
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L56
            r3.append(r11)     // Catch: java.lang.Throwable -> L56
            java.lang.String r4 = "'"
            r3.append(r4)     // Catch: java.lang.Throwable -> L56
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L56
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L56
            throw r0     // Catch: java.lang.Throwable -> L56
        L113:
            java.lang.String r5 = r1.substring(r7)     // Catch: java.lang.Throwable -> L56
            int r11 = r5.length()     // Catch: java.lang.Throwable -> L56
            r15 = 5
            if (r11 < r15) goto L11f
            goto L123
        L11f:
            java.lang.String r5 = r5.concat(r4)     // Catch: java.lang.Throwable -> L56
        L123:
            int r4 = r5.length()     // Catch: java.lang.Throwable -> L56
            int r7 = r7 + r4
            java.lang.String r4 = "+0000"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L56
            if (r4 != 0) goto L17a
            java.lang.String r4 = "+00:00"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L56
            if (r4 == 0) goto L139
            goto L17a
        L139:
            java.lang.String r3 = r3.concat(r5)     // Catch: java.lang.Throwable -> L56
            java.util.TimeZone r4 = java.util.TimeZone.getTimeZone(r3)     // Catch: java.lang.Throwable -> L56
            java.lang.String r5 = r4.getID()     // Catch: java.lang.Throwable -> L56
            boolean r11 = r5.equals(r3)     // Catch: java.lang.Throwable -> L56
            if (r11 != 0) goto L178
            java.lang.String r11 = ":"
            java.lang.String r15 = ""
            java.lang.String r5 = r5.replace(r11, r15)     // Catch: java.lang.Throwable -> L56
            boolean r5 = r5.equals(r3)     // Catch: java.lang.Throwable -> L56
            if (r5 == 0) goto L15a
            goto L178
        L15a:
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException     // Catch: java.lang.Throwable -> L56
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L56
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L56
            r6.append(r3)     // Catch: java.lang.Throwable -> L56
            java.lang.String r0 = " given, resolves to "
            r6.append(r0)     // Catch: java.lang.Throwable -> L56
            java.lang.String r0 = r4.getID()     // Catch: java.lang.Throwable -> L56
            r6.append(r0)     // Catch: java.lang.Throwable -> L56
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Throwable -> L56
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L56
            throw r5     // Catch: java.lang.Throwable -> L56
        L178:
            r0 = r4
            goto L17c
        L17a:
            java.util.TimeZone r0 = com.google.gson.internal.bind.util.ISO8601Utils.TIMEZONE_UTC     // Catch: java.lang.Throwable -> L56
        L17c:
            java.util.GregorianCalendar r3 = new java.util.GregorianCalendar     // Catch: java.lang.Throwable -> L56
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L56
            r0 = 0
            r3.setLenient(r0)     // Catch: java.lang.Throwable -> L56
            r0 = 1
            r3.set(r0, r8)     // Catch: java.lang.Throwable -> L56
            int r10 = r10 - r0
            r0 = 2
            r3.set(r0, r10)     // Catch: java.lang.Throwable -> L56
            r15 = 5
            r3.set(r15, r12)     // Catch: java.lang.Throwable -> L56
            r0 = 11
            r3.set(r0, r6)     // Catch: java.lang.Throwable -> L56
            r0 = 12
            r3.set(r0, r9)     // Catch: java.lang.Throwable -> L56
            r0 = 13
            r3.set(r0, r14)     // Catch: java.lang.Throwable -> L56
            r0 = 14
            r3.set(r0, r13)     // Catch: java.lang.Throwable -> L56
            r2.setIndex(r7)     // Catch: java.lang.Throwable -> L56
            java.util.Date r0 = r3.getTime()     // Catch: java.lang.Throwable -> L56
            return r0
        L1ae:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L56
            java.lang.String r3 = "No time zone indicator"
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L56
            throw r0     // Catch: java.lang.Throwable -> L56
        L1b6:
            if (r1 != 0) goto L1ba
            r1 = 0
            goto L1c2
        L1ba:
            java.lang.String r3 = "\""
            r4 = 34
            java.lang.String r1 = J3.J.c(r4, r3, r1)
        L1c2:
            java.lang.String r3 = r0.getMessage()
            if (r3 == 0) goto L1ce
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L1e9
        L1ce:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "("
            r3.<init>(r4)
            java.lang.Class r4 = r0.getClass()
            java.lang.String r4 = r4.getName()
            r3.append(r4)
            java.lang.String r4 = ")"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
        L1e9:
            java.text.ParseException r4 = new java.text.ParseException
            java.lang.String r5 = "Failed to parse date ["
            java.lang.String r6 = "]: "
            java.lang.String r1 = J4.C1480w1.d(r5, r1, r6, r3)
            int r2 = r2.getIndex()
            r4.<init>(r1, r2)
            r4.initCause(r0)
            throw r4
    }

    private static int parseInt(java.lang.String r5, int r6, int r7) throws java.lang.NumberFormatException {
            if (r6 < 0) goto L61
            int r0 = r5.length()
            if (r7 > r0) goto L61
            if (r6 > r7) goto L61
            java.lang.String r0 = "Invalid number: "
            r1 = 10
            if (r6 >= r7) goto L34
            int r2 = r6 + 1
            char r3 = r5.charAt(r6)
            int r3 = java.lang.Character.digit(r3, r1)
            if (r3 < 0) goto L1e
            int r3 = -r3
            goto L36
        L1e:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            java.lang.String r5 = r5.substring(r6, r7)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            r1.<init>(r5)
            throw r1
        L34:
            r3 = 0
            r2 = r6
        L36:
            if (r2 >= r7) goto L5f
            int r4 = r2 + 1
            char r2 = r5.charAt(r2)
            int r2 = java.lang.Character.digit(r2, r1)
            if (r2 < 0) goto L49
            int r3 = r3 * 10
            int r3 = r3 - r2
            r2 = r4
            goto L36
        L49:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            java.lang.String r5 = r5.substring(r6, r7)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            r1.<init>(r5)
            throw r1
        L5f:
            int r5 = -r3
            return r5
        L61:
            java.lang.NumberFormatException r6 = new java.lang.NumberFormatException
            r6.<init>(r5)
            throw r6
    }
}
