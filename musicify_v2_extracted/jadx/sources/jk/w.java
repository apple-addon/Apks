package jk;

import H.C1151a;
import J3.J;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f61470e = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f61471f = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f61473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f61475d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static w a(String str) {
            kotlin.jvm.internal.l.g(str, "<this>");
            Matcher matcher = w.f61470e.matcher(str);
            if (!matcher.lookingAt()) {
                throw new IllegalArgumentException(J.c('\"', "No subtype found for: \"", str).toString());
            }
            String strGroup = matcher.group(1);
            kotlin.jvm.internal.l.f(strGroup, "typeSubtype.group(1)");
            Locale US = Locale.US;
            kotlin.jvm.internal.l.f(US, "US");
            String lowerCase = strGroup.toLowerCase(US);
            kotlin.jvm.internal.l.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            String strGroup2 = matcher.group(2);
            kotlin.jvm.internal.l.f(strGroup2, "typeSubtype.group(2)");
            String lowerCase2 = strGroup2.toLowerCase(US);
            kotlin.jvm.internal.l.f(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = w.f61471f.matcher(str);
            int iEnd = matcher.end();
            while (iEnd < str.length()) {
                matcher2.region(iEnd, str.length());
                if (!matcher2.lookingAt()) {
                    StringBuilder sb2 = new StringBuilder("Parameter is not formatted correctly: \"");
                    String strSubstring = str.substring(iEnd);
                    kotlin.jvm.internal.l.f(strSubstring, "this as java.lang.String).substring(startIndex)");
                    sb2.append(strSubstring);
                    sb2.append("\" for: \"");
                    throw new IllegalArgumentException(C1151a.f(sb2, str, '\"').toString());
                }
                String strGroup3 = matcher2.group(1);
                if (strGroup3 == null) {
                    iEnd = matcher2.end();
                } else {
                    String strGroup4 = matcher2.group(2);
                    if (strGroup4 == null) {
                        strGroup4 = matcher2.group(3);
                    } else if (Gj.w.E(strGroup4, "'", false) && Gj.w.x(strGroup4, "'", false) && strGroup4.length() > 2) {
                        strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                        kotlin.jvm.internal.l.f(strGroup4, "this as java.lang.String…ing(startIndex, endIndex)");
                    }
                    arrayList.add(strGroup3);
                    arrayList.add(strGroup4);
                    iEnd = matcher2.end();
                }
            }
            return new w(str, lowerCase, (String[]) arrayList.toArray(new String[0]), lowerCase2);
        }

        public static w b(String str) {
            kotlin.jvm.internal.l.g(str, "<this>");
            try {
                return a(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    public w(String str, String str2, String[] strArr, String str3) {
        this.f61472a = str;
        this.f61473b = str2;
        this.f61474c = str3;
        this.f61475d = strArr;
    }

    public final Charset a(Charset charset) {
        String str;
        String[] strArr = this.f61475d;
        int i10 = 0;
        int iK = P0.o.k(0, strArr.length - 1, 2);
        if (iK < 0) {
            str = null;
            break;
        }
        while (true) {
            if (!Gj.w.y(strArr[i10], "charset", true)) {
                if (i10 == iK) {
                    str = null;
                    break;
                }
                i10 += 2;
            } else {
                str = strArr[i10 + 1];
                break;
            }
        }
        if (str != null) {
            try {
                return Charset.forName(str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return charset;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof w) && kotlin.jvm.internal.l.c(((w) obj).f61472a, this.f61472a);
    }

    public final int hashCode() {
        return this.f61472a.hashCode();
    }

    public final String toString() {
        return this.f61472a;
    }
}
