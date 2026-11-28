package S;

/* JADX INFO: renamed from: S.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2085p0 extends S.AbstractC2092t0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public S.EnumC2088r0 f18832L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f18833M;

    @Override // S.AbstractC2092t0, p291o1.B
    public final int k(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            S.r0 r0 = r0.f18832L
            S.r0 r1 = S.EnumC2088r0.Min
            if (r0 != r1) goto Lb
            int r0 = r2.o(r3)
            return r0
        Lb:
            int r0 = r2.f(r3)
            return r0
    }

    @Override // S.AbstractC2092t0, p291o1.B
    public final int n(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            S.r0 r0 = r0.f18832L
            S.r0 r1 = S.EnumC2088r0.Min
            if (r0 != r1) goto Lb
            int r0 = r2.o(r3)
            return r0
        Lb:
            int r0 = r2.f(r3)
            return r0
    }

    @Override // S.AbstractC2092t0
    public final long r2(p252m1.Z r2, long r3) {
            r1 = this;
            S.r0 r1 = r1.f18832L
            S.r0 r0 = S.EnumC2088r0.Min
            if (r1 != r0) goto Lf
            int r1 = O1.a.h(r3)
            int r1 = r2.o(r1)
            goto L17
        Lf:
            int r1 = O1.a.h(r3)
            int r1 = r2.f(r1)
        L17:
            r2 = 0
            if (r1 >= 0) goto L1b
            r1 = r2
        L1b:
            if (r1 < 0) goto L1e
            goto L23
        L1e:
            java.lang.String r3 = "height must be >= 0"
            O1.i.a(r3)
        L23:
            r3 = 2147483647(0x7fffffff, float:NaN)
            long r1 = O1.b.h(r2, r3, r1, r1)
            return r1
    }

    @Override // S.AbstractC2092t0
    public final boolean s2() {
            r0 = this;
            boolean r0 = r0.f18833M
            return r0
    }
}
