package p149Gj;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19981l;
import p195J3.C2519q;

/* JADX INFO: renamed from: Gj.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1709B extends C1708A {
    /* JADX INFO: renamed from: m0 */
    public static String m2882m0(int i10, String str) {
        C19981l.m26525g(str, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C2519q.m4021d(i10, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i10 > length) {
            i10 = length;
        }
        String strSubstring = str.substring(i10);
        C19981l.m26524f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: n0 */
    public static char m2883n0(CharSequence charSequence) {
        C19981l.m26525g(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(0);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* JADX INFO: renamed from: o0 */
    public static Character m2884o0(String str) {
        C19981l.m26525g(str, "<this>");
        if (str.length() == 0) {
            return null;
        }
        return Character.valueOf(str.charAt(0));
    }

    /* JADX INFO: renamed from: p0 */
    public static char m2885p0(CharSequence charSequence) {
        C19981l.m26525g(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(C1708A.m2854K(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* JADX INFO: renamed from: q0 */
    public static String m2886q0(int i10, String str) {
        C19981l.m26525g(str, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C2519q.m4021d(i10, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i10 > length) {
            i10 = length;
        }
        String strSubstring = str.substring(0, i10);
        C19981l.m26524f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: r0 */
    public static String m2887r0(int i10, String str) {
        C19981l.m26525g(str, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C2519q.m4021d(i10, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i10 > length) {
            i10 = length;
        }
        String strSubstring = str.substring(length - i10);
        C19981l.m26524f(strSubstring, "substring(...)");
        return strSubstring;
    }
}
