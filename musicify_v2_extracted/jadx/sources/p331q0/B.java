package p331q0;

import F3.m;
import O1.f;
import V0.C2558y;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B implements P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f68929a = new B();

    @Override // p331q0.P
    public final long a(long j10, float f10, InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-1687113661);
        C5775o c5775o = (C5775o) interfaceC6988n.y(C5777p.f69253a);
        if (f.a(f10, 0) <= 0 || c5775o.d()) {
            interfaceC6988n.P(-1095489470);
            interfaceC6988n.J();
        } else {
            interfaceC6988n.P(-1095627978);
            E1 e10 = Q.f68998a;
            j10 = m.A(C2558y.b(C5777p.a(j10, interfaceC6988n), ((((float) Math.log(f10 + 1)) * 4.5f) + 2.0f) / 100.0f), j10);
            interfaceC6988n.J();
        }
        interfaceC6988n.J();
        return j10;
    }
}
