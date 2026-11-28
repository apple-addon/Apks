package p446w0;

import F3.m;
import V0.C2558y;
import p486y0.C6898s;
import p486y0.EnumC6893m;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {
    public static N a(long j10, long j11, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        long j12 = j10;
        long jB = (i11 & 2) != 0 ? C6478q0.b(j12, interfaceC6988n) : j11;
        long j13 = C2558y.f23311i;
        long jB2 = C2558y.b(jB, 0.38f);
        N nC = c((C6464o0) interfaceC6988n.y(C6478q0.f79637a));
        if (j12 == 16) {
            j12 = nC.f78419a;
        }
        long j14 = j12;
        if (jB == 16) {
            jB = nC.f78420b;
        }
        long j15 = jB;
        if (j13 == 16) {
            j13 = nC.f78421c;
        }
        long j16 = j13;
        if (jB2 == 16) {
            jB2 = nC.f78422d;
        }
        return new N(j14, j15, j16, jB2);
    }

    public static P b(float f10, int i10) {
        if ((i10 & 1) != 0) {
            f10 = C6898s.f84695b;
        }
        return new P(f10, C6898s.f84703j, C6898s.f84701h, C6898s.f84702i, C6898s.f84700g, C6898s.f84698e);
    }

    public static N c(C6464o0 c6464o0) {
        N n10 = c6464o0.f79512a0;
        if (n10 != null) {
            return n10;
        }
        EnumC6893m enumC6893m = C6898s.f84694a;
        N n11 = new N(C6478q0.d(c6464o0, enumC6893m), C6478q0.a(c6464o0, C6478q0.d(c6464o0, enumC6893m)), m.A(C2558y.b(C6478q0.d(c6464o0, C6898s.f84697d), C6898s.f84699f), C6478q0.d(c6464o0, enumC6893m)), C2558y.b(C6478q0.a(c6464o0, C6478q0.d(c6464o0, enumC6893m)), 0.38f));
        c6464o0.f79512a0 = n11;
        return n11;
    }
}
