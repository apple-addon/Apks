package p721jk;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p150H.C1787a;
import p195J3.C2462J;
import p315P0.C4569o;

/* JADX INFO: renamed from: jk.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19602w {

    /* JADX INFO: renamed from: e */
    public static final Pattern f63065e = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: f */
    public static final Pattern f63066f = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: renamed from: a */
    public final String f63067a;

    /* JADX INFO: renamed from: b */
    public final String f63068b;

    /* JADX INFO: renamed from: c */
    public final String f63069c;

    /* JADX INFO: renamed from: d */
    public final String[] f63070d;

    /* JADX INFO: renamed from: jk.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C19602w m26062a(String str) {
            C19981l.m26525g(str, "<this>");
            Matcher matcher = C19602w.f63065e.matcher(str);
            if (!matcher.lookingAt()) {
                throw new IllegalArgumentException(C2462J.m3878c('\"', "No subtype found for: \"", str).toString());
            }
            String strGroup = matcher.group(1);
            C19981l.m26524f(strGroup, "typeSubtype.group(1)");
            Locale US = Locale.US;
            C19981l.m26524f(US, "US");
            String lowerCase = strGroup.toLowerCase(US);
            C19981l.m26524f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            String strGroup2 = matcher.group(2);
            C19981l.m26524f(strGroup2, "typeSubtype.group(2)");
            String lowerCase2 = strGroup2.toLowerCase(US);
            C19981l.m26524f(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = C19602w.f63066f.matcher(str);
            int iEnd = matcher.end();
            while (iEnd < str.length()) {
                matcher2.region(iEnd, str.length());
                if (!matcher2.lookingAt()) {
                    StringBuilder sb2 = new StringBuilder("Parameter is not formatted correctly: \"");
                    String strSubstring = str.substring(iEnd);
                    C19981l.m26524f(strSubstring, "this as java.lang.String).substring(startIndex)");
                    sb2.append(strSubstring);
                    sb2.append("\" for: \"");
                    throw new IllegalArgumentException(C1787a.m3020f(sb2, str, '\"').toString());
                }
                String strGroup3 = matcher2.group(1);
                if (strGroup3 == null) {
                    iEnd = matcher2.end();
                } else {
                    String strGroup4 = matcher2.group(2);
                    if (strGroup4 == null) {
                        strGroup4 = matcher2.group(3);
                    } else if (C1732w.m2973E(strGroup4, "'", false) && C1732w.m2979x(strGroup4, "'", false) && strGroup4.length() > 2) {
                        strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                        C19981l.m26524f(strGroup4, "this as java.lang.String…ing(startIndex, endIndex)");
                    }
                    arrayList.add(strGroup3);
                    arrayList.add(strGroup4);
                    iEnd = matcher2.end();
                }
            }
            return new C19602w(str, lowerCase, (String[]) arrayList.toArray(new String[0]), lowerCase2);
        }

        /* JADX INFO: renamed from: b */
        public static C19602w m26063b(String str) {
            C19981l.m26525g(str, "<this>");
            try {
                return m26062a(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    public C19602w(String str, String str2, String[] strArr, String str3) {
        this.f63067a = str;
        this.f63068b = str2;
        this.f63069c = str3;
        this.f63070d = strArr;
    }

    /* JADX INFO: renamed from: a */
    public final Charset m26061a(Charset charset) {
        String str;
        String[] strArr = this.f63070d;
        int i10 = 0;
        int iM6870k = C4569o.m6870k(0, strArr.length - 1, 2);
        if (iM6870k < 0) {
            str = null;
            break;
        }
        while (true) {
            if (!C1732w.m2980y(strArr[i10], "charset", true)) {
                if (i10 == iM6870k) {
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
        return (obj instanceof C19602w) && C19981l.m26521c(((C19602w) obj).f63067a, this.f63067a);
    }

    public final int hashCode() {
        return this.f63067a.hashCode();
    }

    public final String toString() {
        return this.f63067a;
    }
}
