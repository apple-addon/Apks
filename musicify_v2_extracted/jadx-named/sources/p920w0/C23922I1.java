package p920w0;

import p106Ei.C1151k0;
import p438V0.C7017y;
import p963y0.C25235N;
import p963y0.C25237P;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.I1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23922I1 {
    /* JADX INFO: renamed from: a */
    public static C23915H1 m30287a(InterfaceC25604n interfaceC25604n) {
        C23915H1 c23915h1;
        long j10 = ((C7017y) interfaceC25604n.mo31835y(C24215w0.f81714a)).f23614a;
        C24158o0 c24158o0 = (C24158o0) interfaceC25604n.mo31835y(C24173q0.f81449a);
        C23915H1 c23915h2 = c24158o0.f81329f0;
        if (c23915h2 == null) {
            long j11 = C7017y.f23611h;
            c23915h1 = new C23915H1(j11, j10, j11, C7017y.m9469b(j10, C25237P.f86188a));
            c24158o0.f81329f0 = c23915h1;
        } else {
            c23915h1 = c23915h2;
        }
        return C7017y.m9470c(c23915h1.f80011b, j10) ? c23915h1 : C23915H1.m30286a(c23915h1, 0L, j10, C7017y.m9469b(j10, C25237P.f86188a), 5);
    }

    /* JADX INFO: renamed from: b */
    public static long m30288b() {
        float f10 = C25235N.f86176c;
        return C1151k0.m1879b(C25235N.f86177d + f10 + f10, C25235N.f86174a);
    }
}
