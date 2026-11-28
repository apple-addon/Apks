package p113F4;

import java.util.regex.Pattern;
import p047C3.C0497K;

/* JADX INFO: renamed from: F4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1270b {

    /* JADX INFO: renamed from: c */
    public static final Pattern f3835c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d */
    public static final Pattern f3836d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a */
    public final C0497K f3837a = new C0497K();

    /* JADX INFO: renamed from: b */
    public final StringBuilder f3838b = new StringBuilder();

    /* JADX INFO: renamed from: a */
    public static String m2223a(C0497K c0497k, StringBuilder sb2) {
        boolean z10 = false;
        sb2.setLength(0);
        int i10 = c0497k.f1632b;
        int i11 = c0497k.f1633c;
        while (i10 < i11 && !z10) {
            char c10 = (char) c0497k.f1631a[i10];
            if ((c10 < 'A' || c10 > 'Z') && ((c10 < 'a' || c10 > 'z') && !((c10 >= '0' && c10 <= '9') || c10 == '#' || c10 == '-' || c10 == '.' || c10 == '_'))) {
                z10 = true;
            } else {
                i10++;
                sb2.append(c10);
            }
        }
        c0497k.m884O(i10 - c0497k.f1632b);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m2224b(C0497K c0497k, StringBuilder sb2) {
        m2225c(c0497k);
        if (c0497k.m885a() == 0) {
            return null;
        }
        String strM2223a = m2223a(c0497k, sb2);
        if (!strM2223a.isEmpty()) {
            return strM2223a;
        }
        return "" + ((char) c0497k.m870A());
    }

    /* JADX INFO: renamed from: c */
    public static void m2225c(C0497K c0497k) {
        while (true) {
            for (boolean z10 = true; c0497k.m885a() > 0 && z10; z10 = false) {
                int i10 = c0497k.f1632b;
                byte[] bArr = c0497k.f1631a;
                byte b10 = bArr[i10];
                char c10 = (char) b10;
                if (c10 == '\t' || c10 == '\n' || c10 == '\f' || c10 == '\r' || c10 == ' ') {
                    c0497k.m884O(1);
                } else {
                    int i11 = c0497k.f1633c;
                    int i12 = i10 + 2;
                    if (i12 <= i11) {
                        int i13 = i10 + 1;
                        if (b10 == 47 && bArr[i13] == 42) {
                            while (true) {
                                int i14 = i12 + 1;
                                if (i14 >= i11) {
                                    break;
                                }
                                if (((char) bArr[i12]) == '*' && ((char) bArr[i14]) == '/') {
                                    i12 += 2;
                                    i11 = i12;
                                } else {
                                    i12 = i14;
                                }
                            }
                            c0497k.m884O(i11 - c0497k.f1632b);
                        }
                    }
                }
            }
            return;
        }
    }
}
