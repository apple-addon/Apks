package p757m1;

import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p149Gj.C1727r;
import p295O1.C4296j;
import p419U0.C6543c;
import p419U0.C6544d;
import p741l1.C20115a;
import p786o1.AbstractC20974N;
import p786o1.AbstractC20995d0;

/* JADX INFO: renamed from: m1.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20505Y implements InterfaceC20458A {

    /* JADX INFO: renamed from: a */
    public final AbstractC20974N f66600a;

    public C20505Y(AbstractC20974N abstractC20974N) {
        this.f66600a = abstractC20974N;
    }

    @Override // p757m1.InterfaceC20458A
    /* JADX INFO: renamed from: E */
    public final InterfaceC20458A mo26992E() {
        AbstractC20974N abstractC20974NMo27547l1;
        if (!mo26998b()) {
            C20115a.m26657b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        AbstractC20995d0 abstractC20995d0 = this.f66600a.f68243M.f68382M.f68163i0.f68352d.f68386V;
        if (abstractC20995d0 == null || (abstractC20974NMo27547l1 = abstractC20995d0.mo27547l1()) == null) {
            return null;
        }
        return abstractC20974NMo27547l1.f68246U;
    }

    @Override // p757m1.InterfaceC20458A
    /* JADX INFO: renamed from: G */
    public final void mo26993G(InterfaceC20458A interfaceC20458A, float[] fArr) {
        this.f66600a.f68243M.mo26993G(interfaceC20458A, fArr);
    }

    @Override // p757m1.InterfaceC20458A
    /* JADX INFO: renamed from: H */
    public final long mo26994H(InterfaceC20458A interfaceC20458A, long j10) {
        boolean z10 = interfaceC20458A instanceof C20505Y;
        AbstractC20974N abstractC20974N = this.f66600a;
        if (!z10) {
            AbstractC20974N abstractC20974NM2957g = C1727r.m2957g(abstractC20974N);
            long jMo26994H = mo26994H(abstractC20974NM2957g.f68246U, j10);
            long j11 = abstractC20974NM2957g.f68244Q;
            long jM8815e = C6543c.m8815e(jMo26994H, (((long) Float.floatToRawIntBits((int) (j11 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j11 >> 32)) << 32));
            AbstractC20995d0 abstractC20995d0 = abstractC20974NM2957g.f68243M;
            if (!abstractC20995d0.mo27548n1().f14548H) {
                C20115a.m26657b("LayoutCoordinate operations are only valid when isAttached is true");
            }
            abstractC20995d0.m27719F1();
            AbstractC20995d0 abstractC20995d1 = abstractC20995d0.f68386V;
            if (abstractC20995d1 != null) {
                abstractC20995d0 = abstractC20995d1;
            }
            return C6543c.m8816f(jM8815e, abstractC20995d0.mo26994H(interfaceC20458A, 0L));
        }
        AbstractC20974N abstractC20974N2 = ((C20505Y) interfaceC20458A).f66600a;
        abstractC20974N2.f68243M.m27719F1();
        AbstractC20974N abstractC20974NMo27547l1 = abstractC20974N.f68243M.m27740i1(abstractC20974N2.f68243M).mo27547l1();
        if (abstractC20974NMo27547l1 != null) {
            long jM6483c = C4296j.m6483c(C4296j.m6484d(abstractC20974N2.m27653Y0(abstractC20974NMo27547l1, false), C0953M.m1678s(j10)), abstractC20974N.m27653Y0(abstractC20974NMo27547l1, false));
            return (((long) Float.floatToRawIntBits((int) (jM6483c >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jM6483c & 4294967295L))) & 4294967295L);
        }
        AbstractC20974N abstractC20974NM2957g2 = C1727r.m2957g(abstractC20974N2);
        long jM6484d = C4296j.m6484d(C4296j.m6484d(abstractC20974N2.m27653Y0(abstractC20974NM2957g2, false), abstractC20974NM2957g2.f68244Q), C0953M.m1678s(j10));
        AbstractC20974N abstractC20974NM2957g3 = C1727r.m2957g(abstractC20974N);
        long jM6483c2 = C4296j.m6483c(jM6484d, C4296j.m6484d(abstractC20974N.m27653Y0(abstractC20974NM2957g3, false), abstractC20974NM2957g3.f68244Q));
        long jFloatToRawIntBits = Float.floatToRawIntBits((int) (jM6483c2 >> 32));
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits((int) (jM6483c2 & 4294967295L))) & 4294967295L;
        AbstractC20995d0 abstractC20995d2 = abstractC20974NM2957g3.f68243M.f68386V;
        C19981l.m26522d(abstractC20995d2);
        AbstractC20995d0 abstractC20995d3 = abstractC20974NM2957g2.f68243M.f68386V;
        C19981l.m26522d(abstractC20995d3);
        return abstractC20995d2.mo26994H(abstractC20995d3, jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
    }

    @Override // p757m1.InterfaceC20458A
    /* JADX INFO: renamed from: I */
    public final long mo26995I(long j10) {
        return this.f66600a.f68243M.mo26995I(C6543c.m8816f(j10, m27056c()));
    }

    @Override // p757m1.InterfaceC20458A
    /* JADX INFO: renamed from: N */
    public final C6544d mo26996N(InterfaceC20458A interfaceC20458A, boolean z10) {
        return this.f66600a.f68243M.mo26996N(interfaceC20458A, z10);
    }

    @Override // p757m1.InterfaceC20458A
    /* JADX INFO: renamed from: a */
    public final long mo26997a() {
        AbstractC20974N abstractC20974N = this.f66600a;
        return (((long) abstractC20974N.f66670a) << 32) | (((long) abstractC20974N.f66671b) & 4294967295L);
    }

    @Override // p757m1.InterfaceC20458A
    /* JADX INFO: renamed from: b */
    public final boolean mo26998b() {
        return this.f66600a.f68243M.mo27548n1().f14548H;
    }

    /* JADX INFO: renamed from: c */
    public final long m27056c() {
        AbstractC20974N abstractC20974N = this.f66600a;
        AbstractC20974N abstractC20974NM2957g = C1727r.m2957g(abstractC20974N);
        return C6543c.m8815e(mo26994H(abstractC20974NM2957g.f68246U, 0L), abstractC20974N.f68243M.mo26994H(abstractC20974NM2957g.f68243M, 0L));
    }

    @Override // p757m1.InterfaceC20458A
    /* JADX INFO: renamed from: i */
    public final long mo26999i(long j10) {
        return C6543c.m8816f(this.f66600a.f68243M.mo26999i(j10), m27056c());
    }

    @Override // p757m1.InterfaceC20458A
    /* JADX INFO: renamed from: m */
    public final long mo27000m(long j10) {
        return C6543c.m8816f(this.f66600a.f68243M.mo27000m(j10), m27056c());
    }

    @Override // p757m1.InterfaceC20458A
    /* JADX INFO: renamed from: p */
    public final long mo27001p(long j10) {
        return this.f66600a.f68243M.mo27001p(C6543c.m8816f(j10, m27056c()));
    }

    @Override // p757m1.InterfaceC20458A
    /* JADX INFO: renamed from: q */
    public final long mo27002q(InterfaceC20458A interfaceC20458A, long j10) {
        return mo26994H(interfaceC20458A, j10);
    }

    @Override // p757m1.InterfaceC20458A
    /* JADX INFO: renamed from: u */
    public final void mo27003u(float[] fArr) {
        this.f66600a.f68243M.mo27003u(fArr);
    }

    @Override // p757m1.InterfaceC20458A
    /* JADX INFO: renamed from: y */
    public final long mo27004y(long j10) {
        return this.f66600a.f68243M.mo27004y(C6543c.m8816f(0L, m27056c()));
    }
}
