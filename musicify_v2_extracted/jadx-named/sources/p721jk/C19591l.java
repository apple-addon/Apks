package p721jk;

import bi.C10085x;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C19981l;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p039Bh.C0404b;
import p118F9.C1362h;
import p118F9.C1364j;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p195J3.C2448C;
import p739kk.C19958b;
import p805ok.C21256c;

/* JADX INFO: renamed from: jk.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19591l {

    /* JADX INFO: renamed from: j */
    public static final Pattern f63006j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: k */
    public static final Pattern f63007k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: l */
    public static final Pattern f63008l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: m */
    public static final Pattern f63009m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a */
    public final String f63010a;

    /* JADX INFO: renamed from: b */
    public final String f63011b;

    /* JADX INFO: renamed from: c */
    public final long f63012c;

    /* JADX INFO: renamed from: d */
    public final String f63013d;

    /* JADX INFO: renamed from: e */
    public final String f63014e;

    /* JADX INFO: renamed from: f */
    public final boolean f63015f;

    /* JADX INFO: renamed from: g */
    public final boolean f63016g;

    /* JADX INFO: renamed from: h */
    public final boolean f63017h;

    /* JADX INFO: renamed from: i */
    public final boolean f63018i;

    /* JADX INFO: renamed from: jk.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public String f63019a;

        /* JADX INFO: renamed from: b */
        public String f63020b;

        /* JADX INFO: renamed from: d */
        public String f63022d;

        /* JADX INFO: renamed from: f */
        public boolean f63024f;

        /* JADX INFO: renamed from: g */
        public boolean f63025g;

        /* JADX INFO: renamed from: c */
        public long f63021c = 253402300799999L;

        /* JADX INFO: renamed from: e */
        public String f63023e = "/";

        /* JADX INFO: renamed from: a */
        public final C19591l m26010a() {
            String str = this.f63019a;
            if (str == null) {
                throw new NullPointerException("builder.name == null");
            }
            String str2 = this.f63020b;
            if (str2 == null) {
                throw new NullPointerException("builder.value == null");
            }
            long j10 = this.f63021c;
            String str3 = this.f63022d;
            if (str3 != null) {
                return new C19591l(str, str2, j10, str3, this.f63023e, this.f63024f, false, this.f63025g, false);
            }
            throw new NullPointerException("builder.domain == null");
        }
    }

    /* JADX INFO: renamed from: jk.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static int m26011a(String str, int i10, int i11, boolean z10) {
            while (i10 < i11) {
                char cCharAt = str.charAt(i10);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z10)) {
                    return i10;
                }
                i10++;
            }
            return i11;
        }

        /* JADX INFO: renamed from: b */
        public static C19591l m26012b(C19600u url, String setCookie) {
            long j10;
            C19981l.m26525g(url, "url");
            C19981l.m26525g(setCookie, "setCookie");
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] bArr = C19958b.f64575a;
            char c10 = ';';
            int iM26465g = C19958b.m26465g(setCookie, ';', 0, setCookie.length());
            char c11 = '=';
            int iM26465g2 = C19958b.m26465g(setCookie, '=', 0, iM26465g);
            String str = null;
            if (iM26465g2 != iM26465g) {
                String strM26484z = C19958b.m26484z(0, iM26465g2, setCookie);
                if (strM26484z.length() != 0 && C19958b.m26471m(strM26484z) == -1) {
                    String strM26484z2 = C19958b.m26484z(iM26465g2 + 1, iM26465g, setCookie);
                    if (C19958b.m26471m(strM26484z2) == -1) {
                        int i10 = iM26465g + 1;
                        int length = setCookie.length();
                        boolean z10 = true;
                        boolean z11 = false;
                        boolean z12 = false;
                        boolean z13 = false;
                        String str2 = null;
                        long jM26014d = 253402300799999L;
                        long j11 = -1;
                        while (true) {
                            if (i10 >= length) {
                                if (j11 == Long.MIN_VALUE) {
                                    j10 = Long.MIN_VALUE;
                                } else if (j11 != -1) {
                                    long j12 = jCurrentTimeMillis + (j11 <= 9223372036854775L ? j11 * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) : Long.MAX_VALUE);
                                    j10 = (j12 < jCurrentTimeMillis || j12 > 253402300799999L) ? 253402300799999L : j12;
                                } else {
                                    j10 = jM26014d;
                                }
                                String str3 = url.f63050d;
                                if (str2 != null) {
                                    if (C19981l.m26521c(str3, str2) || (C1732w.m2979x(str3, str2, false) && str3.charAt((str3.length() - str2.length()) - 1) == '.' && !C19958b.f64580f.m2938e(str3))) {
                                    }
                                    return null;
                                }
                                str2 = str3;
                                if (str3.length() == str2.length() || PublicSuffixDatabase.f69130g.m28042a(str2) != null) {
                                    String strSubstring = "/";
                                    if (str == null || !C1732w.m2973E(str, "/", false)) {
                                        String strM26039b = url.m26039b();
                                        int iM2861R = C1708A.m2861R(strM26039b, '/', 0, 6);
                                        if (iM2861R != 0) {
                                            strSubstring = strM26039b.substring(0, iM2861R);
                                            C19981l.m26524f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                                        }
                                        str = strSubstring;
                                    }
                                    return new C19591l(strM26484z, strM26484z2, j10, str2, str, z13, z11, z12, z10);
                                }
                                return null;
                            }
                            int iM26465g3 = C19958b.m26465g(setCookie, c10, i10, length);
                            int iM26465g4 = C19958b.m26465g(setCookie, c11, i10, iM26465g3);
                            String strM26484z3 = C19958b.m26484z(i10, iM26465g4, setCookie);
                            String strM26484z4 = iM26465g4 < iM26465g3 ? C19958b.m26484z(iM26465g4 + 1, iM26465g3, setCookie) : "";
                            if (strM26484z3.equalsIgnoreCase("expires")) {
                                try {
                                    jM26014d = m26014d(strM26484z4.length(), strM26484z4);
                                    z12 = true;
                                } catch (NumberFormatException | IllegalArgumentException unused) {
                                }
                            } else if (strM26484z3.equalsIgnoreCase("max-age")) {
                                try {
                                    j11 = Long.parseLong(strM26484z4);
                                    if (j11 <= 0) {
                                        j11 = Long.MIN_VALUE;
                                    }
                                } catch (NumberFormatException e10) {
                                    Pattern patternCompile = Pattern.compile("-?\\d+");
                                    C19981l.m26524f(patternCompile, "compile(...)");
                                    if (!patternCompile.matcher(strM26484z4).matches()) {
                                        throw e10;
                                    }
                                    j11 = C1732w.m2973E(strM26484z4, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                                }
                                z12 = true;
                            } else if (strM26484z3.equalsIgnoreCase("domain")) {
                                if (C1732w.m2979x(strM26484z4, ".", false)) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                String strM730k = C0404b.m730k(C1708A.m2865V(strM26484z4, "."));
                                if (strM730k == null) {
                                    throw new IllegalArgumentException();
                                }
                                str2 = strM730k;
                                z10 = false;
                            } else if (strM26484z3.equalsIgnoreCase("path")) {
                                str = strM26484z4;
                            } else if (strM26484z3.equalsIgnoreCase("secure")) {
                                z13 = true;
                            } else if (strM26484z3.equalsIgnoreCase("httponly")) {
                                z11 = true;
                            }
                            i10 = iM26465g3 + 1;
                            c10 = ';';
                            c11 = '=';
                        }
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public static List m26013c(C19600u url, C19599t headers) {
            C19981l.m26525g(url, "url");
            C19981l.m26525g(headers, "headers");
            List<String> listM26027s = headers.m26027s("Set-Cookie");
            int size = listM26027s.size();
            ArrayList arrayList = null;
            for (int i10 = 0; i10 < size; i10++) {
                C19591l c19591lM26012b = m26012b(url, listM26027s.get(i10));
                if (c19591lM26012b != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(c19591lM26012b);
                }
            }
            if (arrayList == null) {
                return C10085x.f36819a;
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            C19981l.m26524f(listUnmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
            return listUnmodifiableList;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x00a6  */
        /* JADX INFO: renamed from: d */
        public static long m26014d(int i10, String str) {
            int iM26011a = m26011a(str, 0, i10, false);
            Matcher matcher = C19591l.f63009m.matcher(str);
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int iM2858O = -1;
            int i14 = -1;
            int i15 = -1;
            while (iM26011a < i10) {
                int iM26011a2 = m26011a(str, iM26011a + 1, i10, true);
                matcher.region(iM26011a, iM26011a2);
                if (i12 == -1 && matcher.usePattern(C19591l.f63009m).matches()) {
                    String strGroup = matcher.group(1);
                    C19981l.m26524f(strGroup, "matcher.group(1)");
                    i12 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    C19981l.m26524f(strGroup2, "matcher.group(2)");
                    i14 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    C19981l.m26524f(strGroup3, "matcher.group(3)");
                    i15 = Integer.parseInt(strGroup3);
                } else if (i13 == -1 && matcher.usePattern(C19591l.f63008l).matches()) {
                    String strGroup4 = matcher.group(1);
                    C19981l.m26524f(strGroup4, "matcher.group(1)");
                    i13 = Integer.parseInt(strGroup4);
                } else if (iM2858O == -1) {
                    Pattern pattern = C19591l.f63007k;
                    if (matcher.usePattern(pattern).matches()) {
                        String strGroup5 = matcher.group(1);
                        C19981l.m26524f(strGroup5, "matcher.group(1)");
                        Locale US = Locale.US;
                        C19981l.m26524f(US, "US");
                        String lowerCase = strGroup5.toLowerCase(US);
                        C19981l.m26524f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                        String strPattern = pattern.pattern();
                        C19981l.m26524f(strPattern, "MONTH_PATTERN.pattern()");
                        iM2858O = C1708A.m2858O(strPattern, lowerCase, 0, false, 6) / 4;
                    } else if (i11 != -1 && matcher.usePattern(C19591l.f63006j).matches()) {
                        String strGroup6 = matcher.group(1);
                        C19981l.m26524f(strGroup6, "matcher.group(1)");
                        i11 = Integer.parseInt(strGroup6);
                    }
                } else if (i11 != -1) {
                }
                iM26011a = m26011a(str, iM26011a2 + 1, i10, false);
            }
            if (70 <= i11 && i11 < 100) {
                i11 += 1900;
            }
            if (i11 >= 0 && i11 < 70) {
                i11 += 2000;
            }
            if (i11 < 1601) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (iM2858O == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (1 > i13 || i13 >= 32) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i12 < 0 || i12 >= 24) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i14 < 0 || i14 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i15 < 0 || i15 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(C19958b.f64579e);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i11);
            gregorianCalendar.set(2, iM2858O - 1);
            gregorianCalendar.set(5, i13);
            gregorianCalendar.set(11, i12);
            gregorianCalendar.set(12, i14);
            gregorianCalendar.set(13, i15);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }
    }

    public C19591l(String str, String str2, long j10, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f63010a = str;
        this.f63011b = str2;
        this.f63012c = j10;
        this.f63013d = str3;
        this.f63014e = str4;
        this.f63015f = z10;
        this.f63016g = z11;
        this.f63017h = z12;
        this.f63018i = z13;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C19591l)) {
            return false;
        }
        C19591l c19591l = (C19591l) obj;
        return C19981l.m26521c(c19591l.f63010a, this.f63010a) && C19981l.m26521c(c19591l.f63011b, this.f63011b) && c19591l.f63012c == this.f63012c && C19981l.m26521c(c19591l.f63013d, this.f63013d) && C19981l.m26521c(c19591l.f63014e, this.f63014e) && c19591l.f63015f == this.f63015f && c19591l.f63016g == this.f63016g && c19591l.f63017h == this.f63017h && c19591l.f63018i == this.f63018i;
    }

    @IgnoreJRERequirement
    public final int hashCode() {
        return Boolean.hashCode(this.f63018i) + C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(C2448C.m3853a(C2448C.m3853a(C1362h.m2292b(C2448C.m3853a(C2448C.m3853a(527, 31, this.f63010a), 31, this.f63011b), 31, this.f63012c), 31, this.f63013d), 31, this.f63014e), 31, this.f63015f), 31, this.f63016g), 31, this.f63017h);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f63010a);
        sb2.append('=');
        sb2.append(this.f63011b);
        if (this.f63017h) {
            long j10 = this.f63012c;
            if (j10 == Long.MIN_VALUE) {
                sb2.append("; max-age=0");
            } else {
                sb2.append("; expires=");
                String str = C21256c.f69109a.get().format(new Date(j10));
                C19981l.m26524f(str, "STANDARD_DATE_FORMAT.get().format(this)");
                sb2.append(str);
            }
        }
        if (!this.f63018i) {
            sb2.append("; domain=");
            sb2.append(this.f63013d);
        }
        sb2.append("; path=");
        sb2.append(this.f63014e);
        if (this.f63015f) {
            sb2.append("; secure");
        }
        if (this.f63016g) {
            sb2.append("; httponly");
        }
        String string = sb2.toString();
        C19981l.m26524f(string, "toString()");
        return string;
    }
}
