package Bd;

import J3.C1344j;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.text.DateFormat;
import java.text.FieldPosition;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends DateFormat {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f1271f = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f1272g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f1273h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final TimeZone f1274j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Locale f1275k;
    public static final SimpleDateFormat l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final r f1276x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final GregorianCalendar f1277y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient TimeZone f1278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Locale f1279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f1280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient Calendar f1281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient DateFormat f1282e;

    static {
        try {
            f1272g = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d[T]\\d\\d[:]\\d\\d(?:[:]\\d\\d)?(\\.\\d+)?(Z|[+-]\\d\\d(?:[:]?\\d\\d)?)?");
            f1273h = new String[]{"yyyy-MM-dd'T'HH:mm:ss.SSSZ", "yyyy-MM-dd'T'HH:mm:ss.SSS", "EEE, dd MMM yyyy HH:mm:ss zzz", "yyyy-MM-dd"};
            TimeZone timeZone = TimeZone.getTimeZone("UTC");
            f1274j = timeZone;
            Locale locale = Locale.US;
            f1275k = locale;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", locale);
            l = simpleDateFormat;
            simpleDateFormat.setTimeZone(timeZone);
            new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", locale).setTimeZone(timeZone);
            f1276x = new r();
            f1277y = new GregorianCalendar(timeZone, locale);
        } catch (Throwable th2) {
            throw new RuntimeException(th2);
        }
    }

    public r() {
        this.f1279b = f1275k;
    }

    public static int b(int i10, String str) {
        return (str.charAt(i10 + 1) - '0') + ((str.charAt(i10) - '0') * 10);
    }

    public static int c(String str) {
        return (str.charAt(3) - '0') + ((str.charAt(2) - '0') * 10) + ((str.charAt(1) - '0') * 100) + ((str.charAt(0) - '0') * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
    }

    public static void g(StringBuffer stringBuffer, int i10) {
        int i11 = i10 / 10;
        if (i11 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char) (i11 + 48));
            i10 -= i11 * 10;
        }
        stringBuffer.append((char) (i10 + 48));
    }

    public static void h(StringBuffer stringBuffer, int i10) {
        int i11 = i10 / 100;
        if (i11 == 0) {
            stringBuffer.append('0');
            stringBuffer.append('0');
        } else {
            if (i11 > 99) {
                stringBuffer.append(i11);
            } else {
                g(stringBuffer, i11);
            }
            i10 -= i11 * 100;
        }
        g(stringBuffer, i10);
    }

    public final Calendar a(TimeZone timeZone) {
        Calendar calendar = this.f1281d;
        if (calendar == null) {
            calendar = (Calendar) f1277y.clone();
            this.f1281d = calendar;
        }
        if (!calendar.getTimeZone().equals(timeZone)) {
            calendar.setTimeZone(timeZone);
        }
        calendar.setLenient(isLenient());
        return calendar;
    }

    @Override // java.text.DateFormat, java.text.Format
    public final Object clone() {
        return new r(this.f1278a, this.f1279b, this.f1280c);
    }

    public final Date e(String str) throws ParseException, IllegalArgumentException {
        String str2;
        int i10;
        int iB;
        int length = str.length();
        Calendar calendarA = a((this.f1278a == null || 'Z' == str.charAt(length + (-1))) ? f1274j : this.f1278a);
        calendarA.clear();
        int iCharAt = 0;
        if (length > 10) {
            Matcher matcher = f1272g.matcher(str);
            if (matcher.matches()) {
                int iStart = matcher.start(2);
                int iEnd = matcher.end(2);
                int i11 = iEnd - iStart;
                if (i11 > 1) {
                    int iB2 = b(iStart + 1, str) * 3600;
                    if (i11 >= 5) {
                        iB2 += b(iEnd - 2, str) * 60;
                    }
                    calendarA.set(15, str.charAt(iStart) == '-' ? iB2 * (-1000) : iB2 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                    calendarA.set(16, 0);
                }
                int iC = c(str);
                int iB3 = b(5, str) - 1;
                int iB4 = b(8, str);
                int iB5 = b(11, str);
                int iB6 = b(14, str);
                if (length <= 16 || str.charAt(16) != ':') {
                    i10 = iC;
                    iB = 0;
                } else {
                    i10 = iC;
                    iB = b(17, str);
                }
                calendarA.set(i10, iB3, iB4, iB5, iB6, iB);
                int iStart2 = matcher.start(1);
                int i12 = iStart2 + 1;
                int iEnd2 = matcher.end(1);
                if (i12 >= iEnd2) {
                    calendarA.set(14, 0);
                } else {
                    int i13 = iEnd2 - i12;
                    if (i13 != 0) {
                        if (i13 != 1) {
                            if (i13 != 2) {
                                if (i13 != 3 && i13 > 9) {
                                    throw new ParseException(C1344j.e("Cannot parse date \"", str, "\": invalid fractional seconds '", matcher.group(1).substring(1), "'; can use at most 9 digits"), i12);
                                }
                                iCharAt = str.charAt(iStart2 + 3) - '0';
                            }
                            iCharAt += (str.charAt(iStart2 + 2) - '0') * 10;
                        }
                        iCharAt += (str.charAt(i12) - '0') * 100;
                    }
                    calendarA.set(14, iCharAt);
                }
                return calendarA.getTime();
            }
            str2 = "yyyy-MM-dd'T'HH:mm:ss.SSSZ";
        } else {
            if (f1271f.matcher(str).matches()) {
                calendarA.set(c(str), b(5, str) - 1, b(8, str), 0, 0, 0);
                calendarA.set(14, 0);
                return calendarA.getTime();
            }
            str2 = "yyyy-MM-dd";
        }
        Boolean bool = this.f1280c;
        StringBuilder sbB = A6.m.b("Cannot parse date \"", str, "\": while it seems to fit format '", str2, "', parsing fails (leniency? ");
        sbB.append(bool);
        sbB.append(")");
        throw new ParseException(sbB.toString(), 0);
    }

    @Override // java.text.DateFormat
    public final boolean equals(Object obj) {
        return obj == this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x008a, code lost:
    
        if (r2 < 0) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Date f(java.lang.String r6, java.text.ParsePosition r7) throws java.text.ParseException {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Bd.r.f(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    @Override // java.text.DateFormat
    public final StringBuffer format(Date date, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        TimeZone timeZone = this.f1278a;
        if (timeZone == null) {
            timeZone = f1274j;
        }
        Calendar calendarA = a(timeZone);
        calendarA.setTime(date);
        int i10 = calendarA.get(1);
        if (calendarA.get(0) != 0) {
            if (i10 > 9999) {
                stringBuffer.append('+');
            }
            h(stringBuffer, i10);
        } else if (i10 == 1) {
            stringBuffer.append("+0000");
        } else {
            stringBuffer.append('-');
            h(stringBuffer, i10 - 1);
        }
        stringBuffer.append('-');
        g(stringBuffer, calendarA.get(2) + 1);
        stringBuffer.append('-');
        g(stringBuffer, calendarA.get(5));
        stringBuffer.append('T');
        g(stringBuffer, calendarA.get(11));
        stringBuffer.append(':');
        g(stringBuffer, calendarA.get(12));
        stringBuffer.append(':');
        g(stringBuffer, calendarA.get(13));
        stringBuffer.append('.');
        int i11 = calendarA.get(14);
        int i12 = i11 / 100;
        if (i12 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char) (i12 + 48));
            i11 -= i12 * 100;
        }
        g(stringBuffer, i11);
        int offset = timeZone.getOffset(calendarA.getTimeInMillis());
        if (offset == 0) {
            stringBuffer.append("+0000");
            return stringBuffer;
        }
        int i13 = offset / 60000;
        int iAbs = Math.abs(i13 / 60);
        int iAbs2 = Math.abs(i13 % 60);
        stringBuffer.append(offset < 0 ? '-' : '+');
        g(stringBuffer, iAbs);
        g(stringBuffer, iAbs2);
        return stringBuffer;
    }

    @Override // java.text.DateFormat
    public final TimeZone getTimeZone() {
        return this.f1278a;
    }

    @Override // java.text.DateFormat
    public final int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // java.text.DateFormat
    public final boolean isLenient() {
        Boolean bool = this.f1280c;
        return bool == null || bool.booleanValue();
    }

    @Override // java.text.DateFormat
    public final Date parse(String str) throws ParseException {
        String strTrim = str.trim();
        ParsePosition parsePosition = new ParsePosition(0);
        Date dateF = f(strTrim, parsePosition);
        if (dateF != null) {
            return dateF;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : f1273h) {
            if (sb2.length() > 0) {
                sb2.append("\", \"");
            } else {
                sb2.append('\"');
            }
            sb2.append(str2);
        }
        sb2.append('\"');
        throw new ParseException(C1344j.e("Cannot parse date \"", strTrim, "\": not compatible with any of standard forms (", sb2.toString(), ")"), parsePosition.getErrorIndex());
    }

    @Override // java.text.DateFormat
    public final void setLenient(boolean z10) {
        Boolean boolValueOf = Boolean.valueOf(z10);
        Boolean bool = this.f1280c;
        if (boolValueOf == bool || boolValueOf.equals(bool)) {
            return;
        }
        this.f1280c = boolValueOf;
        this.f1282e = null;
    }

    @Override // java.text.DateFormat
    public final void setTimeZone(TimeZone timeZone) {
        if (timeZone.equals(this.f1278a)) {
            return;
        }
        this.f1282e = null;
        this.f1278a = timeZone;
    }

    public final String toString() {
        return String.format("DateFormat %s: (timezone: %s, locale: %s, lenient: %s)", r.class.getName(), this.f1278a, this.f1279b, this.f1280c);
    }

    public r(TimeZone timeZone, Locale locale, Boolean bool) {
        this.f1278a = timeZone;
        this.f1279b = locale;
        this.f1280c = bool;
    }

    @Override // java.text.DateFormat
    public final Date parse(String str, ParsePosition parsePosition) {
        try {
            return f(str, parsePosition);
        } catch (ParseException unused) {
            return null;
        }
    }
}
