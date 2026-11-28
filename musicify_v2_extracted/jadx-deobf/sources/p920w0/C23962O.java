package p920w0;

import p112F3.C1255m;
import p438V0.C7017y;
import p963y0.C25263s;
import p963y0.EnumC25257m;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23962O {
    /* JADX INFO: renamed from: a */
    public static C23955N m30311a(long j10, long j11, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        long j12 = j10;
        long jM30423b = (i11 & 2) != 0 ? C24173q0.m30423b(j12, interfaceC25604n) : j11;
        long j13 = C7017y.f23612i;
        long jM9469b = C7017y.m9469b(jM30423b, 0.38f);
        C23955N c23955nM30313c = m30313c((C24158o0) interfaceC25604n.mo31835y(C24173q0.f81449a));
        if (j12 == 16) {
            j12 = c23955nM30313c.f80198a;
        }
        long j14 = j12;
        if (jM30423b == 16) {
            jM30423b = c23955nM30313c.f80199b;
        }
        long j15 = jM30423b;
        if (j13 == 16) {
            j13 = c23955nM30313c.f80200c;
        }
        long j16 = j13;
        if (jM9469b == 16) {
            jM9469b = c23955nM30313c.f80201d;
        }
        return new C23955N(j14, j15, j16, jM9469b);
    }

    /* JADX INFO: renamed from: b */
    public static C23969P m30312b(float f10, int i10) {
        if ((i10 & 1) != 0) {
            f10 = C25263s.f86575b;
        }
        return new C23969P(f10, C25263s.f86583j, C25263s.f86581h, C25263s.f86582i, C25263s.f86580g, C25263s.f86578e);
    }

    /* JADX INFO: renamed from: c */
    public static C23955N m30313c(C24158o0 c24158o0) {
        C23955N c23955n = c24158o0.f81319a0;
        if (c23955n != null) {
            return c23955n;
        }
        EnumC25257m enumC25257m = C25263s.f86574a;
        C23955N c23955n2 = new C23955N(C24173q0.m30425d(c24158o0, enumC25257m), C24173q0.m30422a(c24158o0, C24173q0.m30425d(c24158o0, enumC25257m)), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25263s.f86577d), C25263s.f86579f), C24173q0.m30425d(c24158o0, enumC25257m)), C7017y.m9469b(C24173q0.m30422a(c24158o0, C24173q0.m30425d(c24158o0, enumC25257m)), 0.38f));
        c24158o0.f81319a0 = c23955n2;
        return c23955n2;
    }
}
