package D3;

import C3.K;
import C3.c0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2541a;

    public a(String str) {
        this.f2541a = str;
    }

    public static a a(K k10) {
        String str;
        k10.O(2);
        int iA = k10.A();
        int i10 = iA >> 1;
        int iA2 = ((k10.A() >> 3) & 31) | ((iA & 1) << 5);
        if (i10 == 4 || i10 == 5 || i10 == 7 || i10 == 8) {
            str = "dvhe";
        } else if (i10 == 9) {
            str = "dvav";
        } else {
            if (i10 != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sbC = G3.f.c(str);
        sbC.append(i10 < 10 ? ".0" : ".");
        sbC.append(i10);
        return new a(c0.a(iA2, iA2 < 10 ? ".0" : ".", sbC));
    }
}
