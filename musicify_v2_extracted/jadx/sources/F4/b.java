package F4;

import C3.K;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f3823c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f3824d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f3825a = new K();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f3826b = new StringBuilder();

    public static String a(K k10, StringBuilder sb2) {
        boolean z10 = false;
        sb2.setLength(0);
        int i10 = k10.f1639b;
        int i11 = k10.f1640c;
        while (i10 < i11 && !z10) {
            char c10 = (char) k10.f1638a[i10];
            if ((c10 < 'A' || c10 > 'Z') && ((c10 < 'a' || c10 > 'z') && !((c10 >= '0' && c10 <= '9') || c10 == '#' || c10 == '-' || c10 == '.' || c10 == '_'))) {
                z10 = true;
            } else {
                i10++;
                sb2.append(c10);
            }
        }
        k10.O(i10 - k10.f1639b);
        return sb2.toString();
    }

    public static String b(K k10, StringBuilder sb2) {
        c(k10);
        if (k10.a() == 0) {
            return null;
        }
        String strA = a(k10, sb2);
        if (!strA.isEmpty()) {
            return strA;
        }
        return "" + ((char) k10.A());
    }

    public static void c(K k10) {
        while (true) {
            for (boolean z10 = true; k10.a() > 0 && z10; z10 = false) {
                int i10 = k10.f1639b;
                byte[] bArr = k10.f1638a;
                byte b10 = bArr[i10];
                char c10 = (char) b10;
                if (c10 == '\t' || c10 == '\n' || c10 == '\f' || c10 == '\r' || c10 == ' ') {
                    k10.O(1);
                } else {
                    int i11 = k10.f1640c;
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
                            k10.O(i11 - k10.f1639b);
                        }
                    }
                }
            }
            return;
        }
    }
}
