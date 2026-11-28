package p331q0;

import G5.h;
import V0.C2558y;
import p506z0.C0;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: q0.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5777p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E1 f69253a = new E1(new h(8));

    /* JADX WARN: Multi-variable type inference failed */
    public static final long a(long j10, InterfaceC6988n interfaceC6988n) {
        long jA;
        interfaceC6988n.P(-583917585);
        C5775o c5775o = (C5775o) interfaceC6988n.y(f69253a);
        boolean zC = C2558y.c(j10, c5775o.b());
        C0 c10 = c5775o.f69246h;
        if (zC || C2558y.c(j10, ((C2558y) c5775o.f69240b.getValue()).f23313a)) {
            jA = ((C2558y) c10.getValue()).f23313a;
        } else {
            boolean zC2 = C2558y.c(j10, ((C2558y) c5775o.f69241c.getValue()).f23313a);
            C0 c11 = c5775o.f69247i;
            if (zC2 || C2558y.c(j10, ((C2558y) c5775o.f69242d.getValue()).f23313a)) {
                jA = ((C2558y) c11.getValue()).f23313a;
            } else if (C2558y.c(j10, ((C2558y) c5775o.f69243e.getValue()).f23313a)) {
                jA = ((C2558y) c5775o.f69248j.getValue()).f23313a;
            } else if (C2558y.c(j10, c5775o.c())) {
                jA = c5775o.a();
            } else {
                jA = C2558y.c(j10, ((C2558y) c5775o.f69245g.getValue()).f23313a) ? ((C2558y) c5775o.l.getValue()).f23313a : C2558y.f23311i;
            }
        }
        if (jA == 16) {
            jA = ((C2558y) interfaceC6988n.y(C5792x.f69329a)).f23313a;
        }
        interfaceC6988n.J();
        return jA;
    }
}
