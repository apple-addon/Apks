package p149Gj;

import ai.InterfaceC8527d;
import bi.AbstractC10064c;
import java.util.Locale;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Gj.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1732w extends C1731v {
    /* JADX INFO: renamed from: A */
    public static String m2969A(int i10, String str) {
        C19981l.m26525g(str, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i10 + '.').toString());
        }
        if (i10 == 0) {
            return "";
        }
        int i11 = 1;
        if (i10 == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = str.charAt(0);
            char[] cArr = new char[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                cArr[i12] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb2 = new StringBuilder(str.length() * i10);
        if (1 <= i10) {
            while (true) {
                sb2.append((CharSequence) str);
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        }
        String string = sb2.toString();
        C19981l.m26522d(string);
        return string;
    }

    /* JADX INFO: renamed from: B */
    public static String m2970B(String str, String oldValue, String newValue) {
        C19981l.m26525g(str, "<this>");
        C19981l.m26525g(oldValue, "oldValue");
        C19981l.m26525g(newValue, "newValue");
        int iM2855L = C1708A.m2855L(str, oldValue, 0, false);
        if (iM2855L < 0) {
            return str;
        }
        int length = oldValue.length();
        int i10 = length >= 1 ? length : 1;
        int length2 = newValue.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        int i11 = 0;
        do {
            sb2.append((CharSequence) str, i11, iM2855L);
            sb2.append(newValue);
            i11 = iM2855L + length;
            if (iM2855L >= str.length()) {
                break;
            }
            iM2855L = C1708A.m2855L(str, oldValue, iM2855L + i10, false);
        } while (iM2855L > 0);
        sb2.append((CharSequence) str, i11, str.length());
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: C */
    public static String m2971C(String str, char c10, char c11) {
        C19981l.m26525g(str, "<this>");
        String strReplace = str.replace(c10, c11);
        C19981l.m26524f(strReplace, "replace(...)");
        return strReplace;
    }

    /* JADX INFO: renamed from: D */
    public static boolean m2972D(String str, String str2, int i10, boolean z10) {
        C19981l.m26525g(str, "<this>");
        return !z10 ? str.startsWith(str2, i10) : m2981z(i10, 0, str2.length(), str, str2, z10);
    }

    /* JADX INFO: renamed from: E */
    public static boolean m2973E(String str, String prefix, boolean z10) {
        C19981l.m26525g(str, "<this>");
        C19981l.m26525g(prefix, "prefix");
        return !z10 ? str.startsWith(prefix) : m2981z(0, 0, prefix.length(), str, prefix, z10);
    }

    @InterfaceC8527d
    /* JADX INFO: renamed from: s */
    public static String m2974s(String str) {
        Locale locale = Locale.getDefault();
        C19981l.m26524f(locale, "getDefault(...)");
        if (str.length() <= 0) {
            return str;
        }
        char cCharAt = str.charAt(0);
        if (!Character.isLowerCase(cCharAt)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        char titleCase = Character.toTitleCase(cCharAt);
        if (titleCase != Character.toUpperCase(cCharAt)) {
            sb2.append(titleCase);
        } else {
            String strSubstring = str.substring(0, 1);
            C19981l.m26524f(strSubstring, "substring(...)");
            String upperCase = strSubstring.toUpperCase(locale);
            C19981l.m26524f(upperCase, "toUpperCase(...)");
            sb2.append(upperCase);
        }
        String strSubstring2 = str.substring(1);
        C19981l.m26524f(strSubstring2, "substring(...)");
        sb2.append(strSubstring2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: t */
    public static int m2975t(String str, String other) {
        C19981l.m26525g(str, "<this>");
        C19981l.m26525g(other, "other");
        return str.compareToIgnoreCase(other);
    }

    /* JADX INFO: renamed from: u */
    public static String m2976u(char[] cArr, int i10, int i11) {
        AbstractC10064c.a.m14340a(i10, i11, cArr.length);
        return new String(cArr, i10, i11 - i10);
    }

    /* JADX INFO: renamed from: v */
    public static boolean m2977v(CharSequence charSequence, CharSequence charSequence2) {
        boolean z10 = charSequence instanceof String;
        if (z10 && charSequence2 != null) {
            return ((String) charSequence).contentEquals(charSequence2);
        }
        if (z10 && (charSequence2 instanceof String)) {
            return C19981l.m26521c(charSequence, charSequence2);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence != null && charSequence2 != null && charSequence.length() == charSequence2.length()) {
            int length = charSequence.length();
            for (int i10 = 0; i10 < length; i10++) {
                if (charSequence.charAt(i10) == charSequence2.charAt(i10)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public static String m2978w(byte[] bArr) {
        C19981l.m26525g(bArr, "<this>");
        return new String(bArr, C1711b.f5563b);
    }

    /* JADX INFO: renamed from: x */
    public static boolean m2979x(String str, String suffix, boolean z10) {
        C19981l.m26525g(str, "<this>");
        C19981l.m26525g(suffix, "suffix");
        return !z10 ? str.endsWith(suffix) : m2981z(str.length() - suffix.length(), 0, suffix.length(), str, suffix, true);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m2980y(String str, String str2, boolean z10) {
        if (str == null) {
            return str2 == null;
        }
        return !z10 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: z */
    public static boolean m2981z(int i10, int i11, int i12, String str, String other, boolean z10) {
        C19981l.m26525g(str, "<this>");
        C19981l.m26525g(other, "other");
        return !z10 ? str.regionMatches(i10, other, i11, i12) : str.regionMatches(z10, i10, other, i11, i12);
    }
}
