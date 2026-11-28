package p069D3;

import p047C3.C0497K;
import p047C3.C0517c0;
import p133G3.C1491f;

/* JADX INFO: renamed from: D3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0773a {

    /* JADX INFO: renamed from: a */
    public final String f2540a;

    public C0773a(String str) {
        this.f2540a = str;
    }

    /* JADX INFO: renamed from: a */
    public static C0773a m1405a(C0497K c0497k) {
        String str;
        c0497k.m884O(2);
        int iM870A = c0497k.m870A();
        int i10 = iM870A >> 1;
        int iM870A2 = ((c0497k.m870A() >> 3) & 31) | ((iM870A & 1) << 5);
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
        StringBuilder sbM2562c = C1491f.m2562c(str);
        sbM2562c.append(i10 < 10 ? ".0" : ".");
        sbM2562c.append(i10);
        return new C0773a(C0517c0.m955a(iM870A2, iM870A2 < 10 ? ".0" : ".", sbM2562c));
    }
}
