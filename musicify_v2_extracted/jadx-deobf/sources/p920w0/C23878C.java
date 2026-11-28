package p920w0;

import p377S.C5559T0;
import p438V0.C7017y;
import p963y0.C25239S;
import p963y0.C25251g;
import p963y0.C25252h;
import p963y0.C25262r;
import p963y0.EnumC25257m;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23878C {

    /* JADX INFO: renamed from: a */
    public static final C5559T0 f79777a;

    /* JADX INFO: renamed from: b */
    public static final C5559T0 f79778b;

    /* JADX INFO: renamed from: c */
    public static final float f79779c;

    /* JADX INFO: renamed from: d */
    public static final float f79780d;

    static {
        float f10 = C25251g.f86417a;
        float f11 = C25251g.f86418b;
        float f12 = 16;
        float f13 = C25252h.f86419a;
        float f14 = 8;
        f79777a = new C5559T0(f10, f14, f11, f14);
        new C5559T0(f12, f14, f11, f14);
        float f15 = 12;
        f79778b = new C5559T0(f15, f14, f15, f14);
        new C5559T0(f15, f14, f12, f14);
        f79779c = 58;
        f79780d = C25252h.f86419a;
    }

    /* JADX INFO: renamed from: a */
    public static C23871B m30270a(long j10, long j11, long j12, long j13, InterfaceC25604n interfaceC25604n, int i10) {
        if ((i10 & 2) != 0) {
            j11 = C7017y.f23612i;
        }
        return m30272c((C24158o0) interfaceC25604n.mo31835y(C24173q0.f81449a)).m30262a(j10, j11, (i10 & 4) != 0 ? C7017y.f23612i : j12, (i10 & 8) != 0 ? C7017y.f23612i : j13);
    }

    /* JADX INFO: renamed from: b */
    public static C23899F m30271b(float f10, int i10) {
        if ((i10 & 1) != 0) {
            f10 = C25262r.f86564b;
        }
        return new C23899F(f10, C25262r.f86573k, C25262r.f86570h, C25262r.f86571i, C25262r.f86566d);
    }

    /* JADX INFO: renamed from: c */
    public static C23871B m30272c(C24158o0 c24158o0) {
        C23871B c23871b = c24158o0.f81314W;
        if (c23871b != null) {
            return c23871b;
        }
        C23871B c23871b2 = new C23871B(C24173q0.m30425d(c24158o0, C25262r.f86563a), C24173q0.m30425d(c24158o0, C25262r.f86572j), C7017y.m9469b(C24173q0.m30425d(c24158o0, C25262r.f86565c), C25262r.f86567e), C7017y.m9469b(C24173q0.m30425d(c24158o0, C25262r.f86568f), C25262r.f86569g));
        c24158o0.f81314W = c23871b2;
        return c23871b2;
    }

    /* JADX INFO: renamed from: d */
    public static C23871B m30273d(C24158o0 c24158o0) {
        C23871B c23871b = c24158o0.f81317Z;
        if (c23871b != null) {
            return c23871b;
        }
        long j10 = C7017y.f23611h;
        C23871B c23871b2 = new C23871B(j10, C24173q0.m30425d(c24158o0, EnumC25257m.Primary), j10, C7017y.m9469b(C24173q0.m30425d(c24158o0, C25239S.f86217a), C25239S.f86218b));
        c24158o0.f81317Z = c23871b2;
        return c23871b2;
    }
}
