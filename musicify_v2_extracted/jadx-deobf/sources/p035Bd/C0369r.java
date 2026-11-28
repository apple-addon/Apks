package p035Bd;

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
import p006A6.C0087m;
import p118F9.C1364j;
import p195J3.C2505j;
import p196J4.C2802w1;
import p715jd.C19499c;

/* JADX INFO: renamed from: Bd.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0369r extends DateFormat {

    /* JADX INFO: renamed from: f */
    public static final Pattern f1253f = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d");

    /* JADX INFO: renamed from: g */
    public static final Pattern f1254g;

    /* JADX INFO: renamed from: h */
    public static final String[] f1255h;

    /* JADX INFO: renamed from: j */
    public static final TimeZone f1256j;

    /* JADX INFO: renamed from: k */
    public static final Locale f1257k;

    /* JADX INFO: renamed from: l */
    public static final SimpleDateFormat f1258l;

    /* JADX INFO: renamed from: x */
    public static final C0369r f1259x;

    /* JADX INFO: renamed from: y */
    public static final GregorianCalendar f1260y;

    /* JADX INFO: renamed from: a */
    public transient TimeZone f1261a;

    /* JADX INFO: renamed from: b */
    public final Locale f1262b;

    /* JADX INFO: renamed from: c */
    public Boolean f1263c;

    /* JADX INFO: renamed from: d */
    public transient Calendar f1264d;

    /* JADX INFO: renamed from: e */
    public transient DateFormat f1265e;

    static {
        try {
            f1254g = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d[T]\\d\\d[:]\\d\\d(?:[:]\\d\\d)?(\\.\\d+)?(Z|[+-]\\d\\d(?:[:]?\\d\\d)?)?");
            f1255h = new String[]{"yyyy-MM-dd'T'HH:mm:ss.SSSZ", "yyyy-MM-dd'T'HH:mm:ss.SSS", "EEE, dd MMM yyyy HH:mm:ss zzz", "yyyy-MM-dd"};
            TimeZone timeZone = TimeZone.getTimeZone("UTC");
            f1256j = timeZone;
            Locale locale = Locale.US;
            f1257k = locale;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", locale);
            f1258l = simpleDateFormat;
            simpleDateFormat.setTimeZone(timeZone);
            new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", locale).setTimeZone(timeZone);
            f1259x = new C0369r();
            f1260y = new GregorianCalendar(timeZone, locale);
        } catch (Throwable th2) {
            throw new RuntimeException(th2);
        }
    }

    public C0369r() {
        this.f1262b = f1257k;
    }

    /* JADX INFO: renamed from: b */
    public static int m613b(int i10, String str) {
        return (str.charAt(i10 + 1) - '0') + ((str.charAt(i10) - '0') * 10);
    }

    /* JADX INFO: renamed from: c */
    public static int m614c(String str) {
        return (str.charAt(3) - '0') + ((str.charAt(2) - '0') * 10) + ((str.charAt(1) - '0') * 100) + ((str.charAt(0) - '0') * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
    }

    /* JADX INFO: renamed from: g */
    public static void m615g(StringBuffer stringBuffer, int i10) {
        int i11 = i10 / 10;
        if (i11 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char) (i11 + 48));
            i10 -= i11 * 10;
        }
        stringBuffer.append((char) (i10 + 48));
    }

    /* JADX INFO: renamed from: h */
    public static void m616h(StringBuffer stringBuffer, int i10) {
        int i11 = i10 / 100;
        if (i11 == 0) {
            stringBuffer.append('0');
            stringBuffer.append('0');
        } else {
            if (i11 > 99) {
                stringBuffer.append(i11);
            } else {
                m615g(stringBuffer, i11);
            }
            i10 -= i11 * 100;
        }
        m615g(stringBuffer, i10);
    }

    /* JADX INFO: renamed from: a */
    public final Calendar m617a(TimeZone timeZone) {
        Calendar calendar = this.f1264d;
        if (calendar == null) {
            calendar = (Calendar) f1260y.clone();
            this.f1264d = calendar;
        }
        if (!calendar.getTimeZone().equals(timeZone)) {
            calendar.setTimeZone(timeZone);
        }
        calendar.setLenient(isLenient());
        return calendar;
    }

    @Override // java.text.DateFormat, java.text.Format
    public final Object clone() {
        return new C0369r(this.f1261a, this.f1262b, this.f1263c);
    }

    /* JADX INFO: renamed from: e */
    public final Date m618e(String str) throws ParseException, IllegalArgumentException {
        String str2;
        int i10;
        int iM613b;
        int length = str.length();
        Calendar calendarM617a = m617a((this.f1261a == null || 'Z' == str.charAt(length + (-1))) ? f1256j : this.f1261a);
        calendarM617a.clear();
        int iCharAt = 0;
        if (length > 10) {
            Matcher matcher = f1254g.matcher(str);
            if (matcher.matches()) {
                int iStart = matcher.start(2);
                int iEnd = matcher.end(2);
                int i11 = iEnd - iStart;
                if (i11 > 1) {
                    int iM613b2 = m613b(iStart + 1, str) * 3600;
                    if (i11 >= 5) {
                        iM613b2 += m613b(iEnd - 2, str) * 60;
                    }
                    calendarM617a.set(15, str.charAt(iStart) == '-' ? iM613b2 * (-1000) : iM613b2 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                    calendarM617a.set(16, 0);
                }
                int iM614c = m614c(str);
                int iM613b3 = m613b(5, str) - 1;
                int iM613b4 = m613b(8, str);
                int iM613b5 = m613b(11, str);
                int iM613b6 = m613b(14, str);
                if (length <= 16 || str.charAt(16) != ':') {
                    i10 = iM614c;
                    iM613b = 0;
                } else {
                    i10 = iM614c;
                    iM613b = m613b(17, str);
                }
                calendarM617a.set(i10, iM613b3, iM613b4, iM613b5, iM613b6, iM613b);
                int iStart2 = matcher.start(1);
                int i12 = iStart2 + 1;
                int iEnd2 = matcher.end(1);
                if (i12 >= iEnd2) {
                    calendarM617a.set(14, 0);
                } else {
                    int i13 = iEnd2 - i12;
                    if (i13 != 0) {
                        if (i13 != 1) {
                            if (i13 != 2) {
                                if (i13 != 3 && i13 > 9) {
                                    throw new ParseException(C2505j.m3999e("Cannot parse date \"", str, "\": invalid fractional seconds '", matcher.group(1).substring(1), "'; can use at most 9 digits"), i12);
                                }
                                iCharAt = str.charAt(iStart2 + 3) - '0';
                            }
                            iCharAt += (str.charAt(iStart2 + 2) - '0') * 10;
                        }
                        iCharAt += (str.charAt(i12) - '0') * 100;
                    }
                    calendarM617a.set(14, iCharAt);
                }
                return calendarM617a.getTime();
            }
            str2 = "yyyy-MM-dd'T'HH:mm:ss.SSSZ";
        } else {
            if (f1253f.matcher(str).matches()) {
                calendarM617a.set(m614c(str), m613b(5, str) - 1, m613b(8, str), 0, 0, 0);
                calendarM617a.set(14, 0);
                return calendarM617a.getTime();
            }
            str2 = "yyyy-MM-dd";
        }
        Boolean bool = this.f1263c;
        StringBuilder sbM226b = C0087m.m226b("Cannot parse date \"", str, "\": while it seems to fit format '", str2, "', parsing fails (leniency? ");
        sbM226b.append(bool);
        sbM226b.append(")");
        throw new ParseException(sbM226b.toString(), 0);
    }

    @Override // java.text.DateFormat
    public final boolean equals(Object obj) {
        return obj == this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x008a, code lost:
    
        if (r2 < 0) goto L63;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Date m619f(String str, ParsePosition parsePosition) throws ParseException {
        DateFormat simpleDateFormat;
        String str2;
        int length;
        int length2;
        int i10 = 0;
        if (str.length() >= 7 && Character.isDigit(str.charAt(0)) && Character.isDigit(str.charAt(3)) && str.charAt(4) == '-' && Character.isDigit(str.charAt(5))) {
            try {
                return m618e(str);
            } catch (IllegalArgumentException e10) {
                throw new ParseException(C2802w1.m4655d("Cannot parse date \"", str, "\", problem: ", e10.getMessage()), parsePosition.getErrorIndex());
            }
        }
        int length3 = str.length();
        while (true) {
            length3--;
            if (length3 < 0) {
                break;
            }
            char cCharAt = str.charAt(length3);
            if (cCharAt < '0' || cCharAt > '9') {
                if (length3 > 0 || cCharAt != '-') {
                    break;
                }
            }
        }
        if (length3 < 0) {
            if (str.charAt(0) != '-' && (length2 = str.length()) >= (length = (str2 = C19499c.f62691a).length())) {
                if (length2 <= length) {
                    while (true) {
                        if (i10 < length) {
                            int iCharAt = str.charAt(i10) - str2.charAt(i10);
                            if (iCharAt == 0) {
                                i10++;
                            }
                        }
                    }
                }
            }
            try {
                return new Date(C19499c.m25858a(str));
            } catch (NumberFormatException unused) {
                throw new ParseException(C1364j.m2297c("Timestamp value ", str, " out of 64-bit value range"), parsePosition.getErrorIndex());
            }
        }
        if (this.f1265e == null) {
            SimpleDateFormat simpleDateFormat2 = f1258l;
            TimeZone timeZone = this.f1261a;
            Boolean bool = this.f1263c;
            Locale locale = f1257k;
            Locale locale2 = this.f1262b;
            if (locale2.equals(locale)) {
                simpleDateFormat = (DateFormat) simpleDateFormat2.clone();
                if (timeZone != null) {
                    simpleDateFormat.setTimeZone(timeZone);
                }
            } else {
                simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", locale2);
                if (timeZone == null) {
                    timeZone = f1256j;
                }
                simpleDateFormat.setTimeZone(timeZone);
            }
            if (bool != null) {
                simpleDateFormat.setLenient(bool.booleanValue());
            }
            this.f1265e = simpleDateFormat;
        }
        return this.f1265e.parse(str, parsePosition);
    }

    @Override // java.text.DateFormat
    public final StringBuffer format(Date date, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        TimeZone timeZone = this.f1261a;
        if (timeZone == null) {
            timeZone = f1256j;
        }
        Calendar calendarM617a = m617a(timeZone);
        calendarM617a.setTime(date);
        int i10 = calendarM617a.get(1);
        if (calendarM617a.get(0) != 0) {
            if (i10 > 9999) {
                stringBuffer.append('+');
            }
            m616h(stringBuffer, i10);
        } else if (i10 == 1) {
            stringBuffer.append("+0000");
        } else {
            stringBuffer.append('-');
            m616h(stringBuffer, i10 - 1);
        }
        stringBuffer.append('-');
        m615g(stringBuffer, calendarM617a.get(2) + 1);
        stringBuffer.append('-');
        m615g(stringBuffer, calendarM617a.get(5));
        stringBuffer.append('T');
        m615g(stringBuffer, calendarM617a.get(11));
        stringBuffer.append(':');
        m615g(stringBuffer, calendarM617a.get(12));
        stringBuffer.append(':');
        m615g(stringBuffer, calendarM617a.get(13));
        stringBuffer.append('.');
        int i11 = calendarM617a.get(14);
        int i12 = i11 / 100;
        if (i12 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char) (i12 + 48));
            i11 -= i12 * 100;
        }
        m615g(stringBuffer, i11);
        int offset = timeZone.getOffset(calendarM617a.getTimeInMillis());
        if (offset == 0) {
            stringBuffer.append("+0000");
            return stringBuffer;
        }
        int i13 = offset / 60000;
        int iAbs = Math.abs(i13 / 60);
        int iAbs2 = Math.abs(i13 % 60);
        stringBuffer.append(offset < 0 ? '-' : '+');
        m615g(stringBuffer, iAbs);
        m615g(stringBuffer, iAbs2);
        return stringBuffer;
    }

    @Override // java.text.DateFormat
    public final TimeZone getTimeZone() {
        return this.f1261a;
    }

    @Override // java.text.DateFormat
    public final int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // java.text.DateFormat
    public final boolean isLenient() {
        Boolean bool = this.f1263c;
        return bool == null || bool.booleanValue();
    }

    @Override // java.text.DateFormat
    public final Date parse(String str) throws ParseException {
        String strTrim = str.trim();
        ParsePosition parsePosition = new ParsePosition(0);
        Date dateM619f = m619f(strTrim, parsePosition);
        if (dateM619f != null) {
            return dateM619f;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : f1255h) {
            if (sb2.length() > 0) {
                sb2.append("\", \"");
            } else {
                sb2.append('\"');
            }
            sb2.append(str2);
        }
        sb2.append('\"');
        throw new ParseException(C2505j.m3999e("Cannot parse date \"", strTrim, "\": not compatible with any of standard forms (", sb2.toString(), ")"), parsePosition.getErrorIndex());
    }

    @Override // java.text.DateFormat
    public final void setLenient(boolean z10) {
        Boolean boolValueOf = Boolean.valueOf(z10);
        Boolean bool = this.f1263c;
        if (boolValueOf == bool || boolValueOf.equals(bool)) {
            return;
        }
        this.f1263c = boolValueOf;
        this.f1265e = null;
    }

    @Override // java.text.DateFormat
    public final void setTimeZone(TimeZone timeZone) {
        if (timeZone.equals(this.f1261a)) {
            return;
        }
        this.f1265e = null;
        this.f1261a = timeZone;
    }

    public final String toString() {
        return String.format("DateFormat %s: (timezone: %s, locale: %s, lenient: %s)", C0369r.class.getName(), this.f1261a, this.f1262b, this.f1263c);
    }

    public C0369r(TimeZone timeZone, Locale locale, Boolean bool) {
        this.f1261a = timeZone;
        this.f1262b = locale;
        this.f1263c = bool;
    }

    @Override // java.text.DateFormat
    public final Date parse(String str, ParsePosition parsePosition) {
        try {
            return m619f(str, parsePosition);
        } catch (ParseException unused) {
            return null;
        }
    }
}
