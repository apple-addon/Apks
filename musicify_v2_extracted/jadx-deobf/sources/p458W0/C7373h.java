package p458W0;

import p108F.C1175B;
import p108F.C1217l;

/* JADX INFO: renamed from: W0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7373h {

    /* JADX INFO: renamed from: a */
    public static final C1175B<C7372g> f25016a;

    static {
        C7380o c7380o = C7370e.f24988e;
        int i10 = c7380o.f24983c;
        C7371f c7371f = new C7371f(c7380o, c7380o, 1);
        C7377l c7377l = C7370e.f25007x;
        int i11 = c7377l.f24983c << 6;
        int i12 = c7380o.f24983c;
        int i13 = i11 | i12;
        C7372g c7372g = new C7372g(c7380o, c7377l, 0);
        int i14 = (i12 << 6) | c7377l.f24983c;
        C7372g c7372g2 = new C7372g(c7377l, c7380o, 0);
        C1175B c1175b = C1217l.f3654a;
        C1175B<C7372g> c1175b2 = new C1175B<>();
        c1175b2.m2002i(i10 | (i10 << 6), c7371f);
        c1175b2.m2002i(i13, c7372g);
        c1175b2.m2002i(i14, c7372g2);
        f25016a = c1175b2;
    }
}
