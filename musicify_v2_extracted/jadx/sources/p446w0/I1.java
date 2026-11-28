package p446w0;

import Ei.k0;
import V0.C2558y;
import p486y0.N;
import p486y0.P;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I1 {
    public static H1 a(InterfaceC6988n interfaceC6988n) {
        H1 h3;
        long j10 = ((C2558y) interfaceC6988n.y(C6519w0.f79895a)).f23313a;
        C6464o0 c6464o0 = (C6464o0) interfaceC6988n.y(C6478q0.f79637a);
        H1 h10 = c6464o0.f79522f0;
        if (h10 == null) {
            long j11 = C2558y.f23310h;
            h3 = new H1(j11, j10, j11, C2558y.b(j10, P.f84320a));
            c6464o0.f79522f0 = h3;
        } else {
            h3 = h10;
        }
        return C2558y.c(h3.f78236b, j10) ? h3 : H1.a(h3, 0L, j10, C2558y.b(j10, P.f84320a), 5);
    }

    public static long b() {
        float f10 = N.f84308c;
        return k0.b(N.f84309d + f10 + f10, N.f84306a);
    }
}
