package p150H;

import p170I.InterfaceC2053G;
import p295O1.InterfaceC4289c;

/* JADX INFO: renamed from: H.d1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1798d1 implements InterfaceC2053G {

    /* JADX INFO: renamed from: a */
    public final C1770R0 f5830a;

    public C1798d1(InterfaceC4289c interfaceC4289c) {
        this.f5830a = new C1770R0(C1801e1.f5834a, interfaceC4289c);
    }

    @Override // p170I.InterfaceC2053G
    /* JADX INFO: renamed from: a */
    public final float mo3030a(float f10, float f11, long j10) {
        long j11 = j10 / 1000000;
        C1770R0.a aVarM2994a = this.f5830a.m2994a(f11);
        long j12 = aVarM2994a.f5742c;
        return (Math.signum(aVarM2994a.f5740a) * aVarM2994a.f5741b * C1790b.m3026a(j12 > 0 ? j11 / j12 : 1.0f).f5782a) + f10;
    }

    @Override // p170I.InterfaceC2053G
    /* JADX INFO: renamed from: b */
    public final float mo3031b() {
        return 0.0f;
    }

    @Override // p170I.InterfaceC2053G
    /* JADX INFO: renamed from: c */
    public final long mo3032c(float f10) {
        return ((long) (Math.exp(this.f5830a.m2995b(f10) / (((double) C1772S0.f5743a) - 1.0d)) * 1000.0d)) * 1000000;
    }

    @Override // p170I.InterfaceC2053G
    /* JADX INFO: renamed from: d */
    public final float mo3033d(float f10, float f11) {
        C1770R0 c1770r0 = this.f5830a;
        double dM2995b = c1770r0.m2995b(f11);
        double d10 = C1772S0.f5743a;
        return (Math.signum(f11) * ((float) (Math.exp((d10 / (d10 - 1.0d)) * dM2995b) * ((double) (c1770r0.f5737a * c1770r0.f5739c))))) + f10;
    }

    @Override // p170I.InterfaceC2053G
    /* JADX INFO: renamed from: e */
    public final float mo3034e(long j10, float f10) {
        long j11 = j10 / 1000000;
        C1770R0.a aVarM2994a = this.f5830a.m2994a(f10);
        long j12 = aVarM2994a.f5742c;
        return (((Math.signum(aVarM2994a.f5740a) * C1790b.m3026a(j12 > 0 ? j11 / j12 : 1.0f).f5783b) * aVarM2994a.f5741b) / j12) * 1000.0f;
    }
}
