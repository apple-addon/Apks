package p134G4;

import p047C3.C0495I;
import p112F3.C1255m;
import p473Wf.C7479b;

/* JADX INFO: renamed from: G4.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1539u {

    /* JADX INFO: renamed from: G4.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f5021a;

        /* JADX INFO: renamed from: b */
        public long f5022b;

        /* JADX INFO: renamed from: c */
        public int f5023c;
    }

    /* JADX INFO: renamed from: a */
    public static int m2645a(C0495I c0495i, int i10, int i11, int i12) {
        C1255m.m2200n(Math.max(Math.max(i10, i11), i12) <= 31);
        int i13 = (1 << i10) - 1;
        int i14 = (1 << i11) - 1;
        C7479b.m9898a(C7479b.m9898a(i13, i14), 1 << i12);
        if (c0495i.m850b() < i10) {
            return -1;
        }
        int iM855g = c0495i.m855g(i10);
        if (iM855g == i13) {
            if (c0495i.m850b() < i11) {
                return -1;
            }
            int iM855g2 = c0495i.m855g(i11);
            iM855g += iM855g2;
            if (iM855g2 == i14) {
                if (c0495i.m850b() < i12) {
                    return -1;
                }
                return c0495i.m855g(i12) + iM855g;
            }
        }
        return iM855g;
    }

    /* JADX INFO: renamed from: b */
    public static void m2646b(C0495I c0495i) {
        c0495i.m863o(3);
        c0495i.m863o(8);
        boolean zM854f = c0495i.m854f();
        boolean zM854f2 = c0495i.m854f();
        if (zM854f) {
            c0495i.m863o(5);
        }
        if (zM854f2) {
            c0495i.m863o(6);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m2647c(C0495I c0495i) {
        int iM855g;
        int iM855g2 = c0495i.m855g(2);
        if (iM855g2 == 0) {
            c0495i.m863o(6);
            return;
        }
        int iM2645a = m2645a(c0495i, 5, 8, 16) + 1;
        if (iM855g2 == 1) {
            c0495i.m863o(iM2645a * 7);
            return;
        }
        if (iM855g2 == 2) {
            boolean zM854f = c0495i.m854f();
            int i10 = zM854f ? 1 : 5;
            int i11 = zM854f ? 7 : 5;
            int i12 = zM854f ? 8 : 6;
            int i13 = 0;
            while (i13 < iM2645a) {
                if (c0495i.m854f()) {
                    c0495i.m863o(7);
                    iM855g = 0;
                } else {
                    if (c0495i.m855g(2) == 3 && c0495i.m855g(i11) * i10 != 0) {
                        c0495i.m862n();
                    }
                    iM855g = c0495i.m855g(i12) * i10;
                    if (iM855g != 0 && iM855g != 180) {
                        c0495i.m862n();
                    }
                    c0495i.m862n();
                }
                if (iM855g != 0 && iM855g != 180 && c0495i.m854f()) {
                    i13++;
                }
                i13++;
            }
        }
    }
}
