package jk;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f61412j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Pattern f61413k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    public static final Pattern l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f61414m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f61416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f61417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f61418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f61419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f61420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f61421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f61422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f61423i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f61424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f61425b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f61427d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f61429f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f61430g;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f61426c = 253402300799999L;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f61428e = "/";

        public final l a() {
            String str = this.f61424a;
            if (str == null) {
                throw new NullPointerException("builder.name == null");
            }
            String str2 = this.f61425b;
            if (str2 == null) {
                throw new NullPointerException("builder.value == null");
            }
            long j10 = this.f61426c;
            String str3 = this.f61427d;
            if (str3 != null) {
                return new l(str, str2, j10, str3, this.f61428e, this.f61429f, false, this.f61430g, false);
            }
            throw new NullPointerException("builder.domain == null");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static int a(String str, int i10, int i11, boolean z10) {
            while (i10 < i11) {
                char cCharAt = str.charAt(i10);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z10)) {
                    return i10;
                }
                i10++;
            }
            return i11;
        }

        public static l b(u url, String setCookie) {
            long j10;
            kotlin.jvm.internal.l.g(url, "url");
            kotlin.jvm.internal.l.g(setCookie, "setCookie");
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] bArr = kk.b.f62957a;
            char c10 = ';';
            int iG = kk.b.g(setCookie, ';', 0, setCookie.length());
            char c11 = '=';
            int iG2 = kk.b.g(setCookie, '=', 0, iG);
            String str = null;
            if (iG2 != iG) {
                String strZ = kk.b.z(0, iG2, setCookie);
                if (strZ.length() != 0 && kk.b.m(strZ) == -1) {
                    String strZ2 = kk.b.z(iG2 + 1, iG, setCookie);
                    if (kk.b.m(strZ2) == -1) {
                        int i10 = iG + 1;
                        int length = setCookie.length();
                        boolean z10 = true;
                        boolean z11 = false;
                        boolean z12 = false;
                        boolean z13 = false;
                        String str2 = null;
                        long jD = 253402300799999L;
                        long j11 = -1;
                        while (true) {
                            if (i10 >= length) {
                                if (j11 == Long.MIN_VALUE) {
                                    j10 = Long.MIN_VALUE;
                                } else if (j11 != -1) {
                                    long j12 = jCurrentTimeMillis + (j11 <= 9223372036854775L ? j11 * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) : Long.MAX_VALUE);
                                    j10 = (j12 < jCurrentTimeMillis || j12 > 253402300799999L) ? 253402300799999L : j12;
                                } else {
                                    j10 = jD;
                                }
                                String str3 = url.f61455d;
                                if (str2 != null) {
                                    if (kotlin.jvm.internal.l.c(str3, str2) || (Gj.w.x(str3, str2, false) && str3.charAt((str3.length() - str2.length()) - 1) == '.' && !kk.b.f62962f.e(str3))) {
                                    }
                                    return null;
                                }
                                str2 = str3;
                                if (str3.length() == str2.length() || PublicSuffixDatabase.f67452g.a(str2) != null) {
                                    String strSubstring = "/";
                                    if (str == null || !Gj.w.E(str, "/", false)) {
                                        String strB = url.b();
                                        int iR = Gj.A.R(strB, '/', 0, 6);
                                        if (iR != 0) {
                                            strSubstring = strB.substring(0, iR);
                                            kotlin.jvm.internal.l.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                                        }
                                        str = strSubstring;
                                    }
                                    return new l(strZ, strZ2, j10, str2, str, z13, z11, z12, z10);
                                }
                                return null;
                            }
                            int iG3 = kk.b.g(setCookie, c10, i10, length);
                            int iG4 = kk.b.g(setCookie, c11, i10, iG3);
                            String strZ3 = kk.b.z(i10, iG4, setCookie);
                            String strZ4 = iG4 < iG3 ? kk.b.z(iG4 + 1, iG3, setCookie) : "";
                            if (strZ3.equalsIgnoreCase("expires")) {
                                try {
                                    jD = d(strZ4.length(), strZ4);
                                    z12 = true;
                                } catch (NumberFormatException | IllegalArgumentException unused) {
                                }
                            } else if (strZ3.equalsIgnoreCase("max-age")) {
                                try {
                                    j11 = Long.parseLong(strZ4);
                                    if (j11 <= 0) {
                                        j11 = Long.MIN_VALUE;
                                    }
                                } catch (NumberFormatException e10) {
                                    Pattern patternCompile = Pattern.compile("-?\\d+");
                                    kotlin.jvm.internal.l.f(patternCompile, "compile(...)");
                                    if (!patternCompile.matcher(strZ4).matches()) {
                                        throw e10;
                                    }
                                    j11 = Gj.w.E(strZ4, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                                }
                                z12 = true;
                            } else if (strZ3.equalsIgnoreCase("domain")) {
                                if (Gj.w.x(strZ4, ".", false)) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                String strK = Bh.b.k(Gj.A.V(strZ4, "."));
                                if (strK == null) {
                                    throw new IllegalArgumentException();
                                }
                                str2 = strK;
                                z10 = false;
                            } else if (strZ3.equalsIgnoreCase("path")) {
                                str = strZ4;
                            } else if (strZ3.equalsIgnoreCase("secure")) {
                                z13 = true;
                            } else if (strZ3.equalsIgnoreCase("httponly")) {
                                z11 = true;
                            }
                            i10 = iG3 + 1;
                            c10 = ';';
                            c11 = '=';
                        }
                    }
                }
            }
            return null;
        }

        public static List c(u url, t headers) {
            kotlin.jvm.internal.l.g(url, "url");
            kotlin.jvm.internal.l.g(headers, "headers");
            List<String> listS = headers.s("Set-Cookie");
            int size = listS.size();
            ArrayList arrayList = null;
            for (int i10 = 0; i10 < size; i10++) {
                l lVarB = b(url, listS.get(i10));
                if (lVarB != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(lVarB);
                }
            }
            if (arrayList == null) {
                return p042bi.x.f36258a;
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            kotlin.jvm.internal.l.f(listUnmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
            return listUnmodifiableList;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x00a6  */
        public static long d(int i10, String str) {
            int iA = a(str, 0, i10, false);
            Matcher matcher = l.f61414m.matcher(str);
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int iO = -1;
            int i14 = -1;
            int i15 = -1;
            while (iA < i10) {
                int iA2 = a(str, iA + 1, i10, true);
                matcher.region(iA, iA2);
                if (i12 == -1 && matcher.usePattern(l.f61414m).matches()) {
                    String strGroup = matcher.group(1);
                    kotlin.jvm.internal.l.f(strGroup, "matcher.group(1)");
                    i12 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    kotlin.jvm.internal.l.f(strGroup2, "matcher.group(2)");
                    i14 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    kotlin.jvm.internal.l.f(strGroup3, "matcher.group(3)");
                    i15 = Integer.parseInt(strGroup3);
                } else if (i13 == -1 && matcher.usePattern(l.l).matches()) {
                    String strGroup4 = matcher.group(1);
                    kotlin.jvm.internal.l.f(strGroup4, "matcher.group(1)");
                    i13 = Integer.parseInt(strGroup4);
                } else if (iO == -1) {
                    Pattern pattern = l.f61413k;
                    if (matcher.usePattern(pattern).matches()) {
                        String strGroup5 = matcher.group(1);
                        kotlin.jvm.internal.l.f(strGroup5, "matcher.group(1)");
                        Locale US = Locale.US;
                        kotlin.jvm.internal.l.f(US, "US");
                        String lowerCase = strGroup5.toLowerCase(US);
                        kotlin.jvm.internal.l.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                        String strPattern = pattern.pattern();
                        kotlin.jvm.internal.l.f(strPattern, "MONTH_PATTERN.pattern()");
                        iO = Gj.A.O(strPattern, lowerCase, 0, false, 6) / 4;
                    } else if (i11 != -1 && matcher.usePattern(l.f61412j).matches()) {
                        String strGroup6 = matcher.group(1);
                        kotlin.jvm.internal.l.f(strGroup6, "matcher.group(1)");
                        i11 = Integer.parseInt(strGroup6);
                    }
                } else if (i11 != -1) {
                }
                iA = a(str, iA2 + 1, i10, false);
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
            if (iO == -1) {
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
            GregorianCalendar gregorianCalendar = new GregorianCalendar(kk.b.f62961e);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i11);
            gregorianCalendar.set(2, iO - 1);
            gregorianCalendar.set(5, i13);
            gregorianCalendar.set(11, i12);
            gregorianCalendar.set(12, i14);
            gregorianCalendar.set(13, i15);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }
    }

    public l(String str, String str2, long j10, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f61415a = str;
        this.f61416b = str2;
        this.f61417c = j10;
        this.f61418d = str3;
        this.f61419e = str4;
        this.f61420f = z10;
        this.f61421g = z11;
        this.f61422h = z12;
        this.f61423i = z13;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.l.c(lVar.f61415a, this.f61415a) && kotlin.jvm.internal.l.c(lVar.f61416b, this.f61416b) && lVar.f61417c == this.f61417c && kotlin.jvm.internal.l.c(lVar.f61418d, this.f61418d) && kotlin.jvm.internal.l.c(lVar.f61419e, this.f61419e) && lVar.f61420f == this.f61420f && lVar.f61421g == this.f61421g && lVar.f61422h == this.f61422h && lVar.f61423i == this.f61423i;
    }

    @IgnoreJRERequirement
    public final int hashCode() {
        return Boolean.hashCode(this.f61423i) + F9.j.b(F9.j.b(F9.j.b(J3.C.a(J3.C.a(F9.h.b(J3.C.a(J3.C.a(527, 31, this.f61415a), 31, this.f61416b), 31, this.f61417c), 31, this.f61418d), 31, this.f61419e), 31, this.f61420f), 31, this.f61421g), 31, this.f61422h);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f61415a);
        sb2.append('=');
        sb2.append(this.f61416b);
        if (this.f61422h) {
            long j10 = this.f61417c;
            if (j10 == Long.MIN_VALUE) {
                sb2.append("; max-age=0");
            } else {
                sb2.append("; expires=");
                String str = ok.c.f67431a.get().format(new Date(j10));
                kotlin.jvm.internal.l.f(str, "STANDARD_DATE_FORMAT.get().format(this)");
                sb2.append(str);
            }
        }
        if (!this.f61423i) {
            sb2.append("; domain=");
            sb2.append(this.f61418d);
        }
        sb2.append("; path=");
        sb2.append(this.f61419e);
        if (this.f61420f) {
            sb2.append("; secure");
        }
        if (this.f61421g) {
            sb2.append("; httponly");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString()");
        return string;
    }
}
