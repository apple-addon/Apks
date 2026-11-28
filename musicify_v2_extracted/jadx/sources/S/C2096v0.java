package S;

import com.google.android.exoplayer2.util.Log;
import p252m1.InterfaceC5472u;

/* JADX INFO: renamed from: S.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2096v0 extends AbstractC2092t0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public EnumC2088r0 f18860L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f18861M;

    @Override // S.AbstractC2092t0, p291o1.B
    public final int h(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        return this.f18860L == EnumC2088r0.Min ? interfaceC5472u.v(i10) : interfaceC5472u.x(i10);
    }

    @Override // S.AbstractC2092t0
    public final long r2(p252m1.Z z10, long j10) {
        int iV = this.f18860L == EnumC2088r0.Min ? z10.v(O1.a.g(j10)) : z10.x(O1.a.g(j10));
        if (iV < 0) {
            iV = 0;
        }
        if (iV < 0) {
            O1.i.a("width must be >= 0");
        }
        return O1.b.h(iV, iV, 0, Log.LOG_LEVEL_OFF);
    }

    @Override // S.AbstractC2092t0, p291o1.B
    public final int s(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        return this.f18860L == EnumC2088r0.Min ? interfaceC5472u.v(i10) : interfaceC5472u.x(i10);
    }

    @Override // S.AbstractC2092t0
    public final boolean s2() {
        return this.f18861M;
    }
}
