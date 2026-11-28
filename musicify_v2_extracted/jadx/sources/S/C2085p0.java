package S;

import com.google.android.exoplayer2.util.Log;
import p252m1.InterfaceC5472u;

/* JADX INFO: renamed from: S.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2085p0 extends AbstractC2092t0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public EnumC2088r0 f18832L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f18833M;

    @Override // S.AbstractC2092t0, p291o1.B
    public final int k(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        return this.f18832L == EnumC2088r0.Min ? interfaceC5472u.o(i10) : interfaceC5472u.f(i10);
    }

    @Override // S.AbstractC2092t0, p291o1.B
    public final int n(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        return this.f18832L == EnumC2088r0.Min ? interfaceC5472u.o(i10) : interfaceC5472u.f(i10);
    }

    @Override // S.AbstractC2092t0
    public final long r2(p252m1.Z z10, long j10) {
        int iO = this.f18832L == EnumC2088r0.Min ? z10.o(O1.a.h(j10)) : z10.f(O1.a.h(j10));
        if (iO < 0) {
            iO = 0;
        }
        if (iO < 0) {
            O1.i.a("height must be >= 0");
        }
        return O1.b.h(0, Log.LOG_LEVEL_OFF, iO, iO);
    }

    @Override // S.AbstractC2092t0
    public final boolean s2() {
        return this.f18833M;
    }
}
