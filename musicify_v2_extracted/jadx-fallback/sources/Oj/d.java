package Oj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends Oj.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.Handler f15191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f15192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f15193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Oj.d f15194e;

    public d(android.os.Handler r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r1, r0)
            return
    }

    public d(android.os.Handler r2, java.lang.String r3, boolean r4) {
            r1 = this;
            r1.<init>()
            r1.f15191b = r2
            r1.f15192c = r3
            r1.f15193d = r4
            if (r4 == 0) goto Ld
            r4 = r1
            goto L13
        Ld:
            Oj.d r4 = new Oj.d
            r0 = 1
            r4.<init>(r2, r3, r0)
        L13:
            r1.f15194e = r4
            return
    }

    public final void A0(p108ei.e r4, java.lang.Runnable r5) {
            r3 = this;
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "The task was rejected, the handler underlying the dispatcher '"
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = "' was closed"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            Nj.C1727u0.e(r4, r0)
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            r3.c0(r4, r5)
            return
    }

    @Override // Nj.C
    public final void c0(p108ei.e r2, java.lang.Runnable r3) {
            r1 = this;
            android.os.Handler r0 = r1.f15191b
            boolean r0 = r0.post(r3)
            if (r0 != 0) goto Lb
            r1.A0(r2, r3)
        Lb:
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof Oj.d
            if (r0 == 0) goto L14
            Oj.d r3 = (Oj.d) r3
            android.os.Handler r0 = r3.f15191b
            android.os.Handler r1 = r2.f15191b
            if (r0 != r1) goto L14
            boolean r3 = r3.f15193d
            boolean r2 = r2.f15193d
            if (r3 != r2) goto L14
            r2 = 1
            return r2
        L14:
            r2 = 0
            return r2
    }

    @Override // Oj.e, Nj.P
    public final Nj.InterfaceC1688a0 h(long r4, java.lang.Runnable r6, p108ei.e r7) {
            r3 = this;
            r0 = 4611686018427387903(0x3fffffffffffffff, double:1.9999999999999998)
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 <= 0) goto La
            r4 = r0
        La:
            android.os.Handler r0 = r3.f15191b
            boolean r4 = r0.postDelayed(r6, r4)
            if (r4 == 0) goto L18
            Oj.c r4 = new Oj.c
            r4.<init>(r3, r6)
            return r4
        L18:
            r3.A0(r7, r6)
            Nj.D0 r3 = Nj.D0.f13562a
            return r3
    }

    public final int hashCode() {
            r1 = this;
            android.os.Handler r0 = r1.f15191b
            int r0 = java.lang.System.identityHashCode(r0)
            boolean r1 = r1.f15193d
            if (r1 == 0) goto Ld
            r1 = 1231(0x4cf, float:1.725E-42)
            goto Lf
        Ld:
            r1 = 1237(0x4d5, float:1.733E-42)
        Lf:
            r1 = r1 ^ r0
            return r1
    }

    @Override // Nj.P
    public final void n(long r5, Nj.C1709l r7) {
            r4 = this;
            J4.w r0 = new J4.w
            r1 = 4
            r0.<init>(r7, r1, r4)
            r1 = 4611686018427387903(0x3fffffffffffffff, double:1.9999999999999998)
            int r3 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r3 <= 0) goto L10
            r5 = r1
        L10:
            android.os.Handler r1 = r4.f15191b
            boolean r5 = r1.postDelayed(r0, r5)
            if (r5 == 0) goto L22
            Aa.m r5 = new Aa.m
            r6 = 1
            r5.<init>(r4, r6, r0)
            r7.u(r5)
            return
        L22:
            ei.e r5 = r7.f13641e
            r4.A0(r5, r0)
            return
    }

    @Override // Nj.C
    public final boolean o0(p108ei.e r1) {
            r0 = this;
            boolean r1 = r0.f15193d
            if (r1 == 0) goto L17
            android.os.Looper r1 = android.os.Looper.myLooper()
            android.os.Handler r0 = r0.f15191b
            android.os.Looper r0 = r0.getLooper()
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L17
        L15:
            r0 = 0
            return r0
        L17:
            r0 = 1
            return r0
    }

    @Override // Oj.e, Nj.C
    public final java.lang.String toString() {
            r2 = this;
            Xj.c r0 = Nj.Y.f13596a
            Oj.e r0 = Uj.q.f22955a
            if (r2 != r0) goto L9
            java.lang.String r0 = "Dispatchers.Main"
            goto L16
        L9:
            r1 = 0
            Oj.e r0 = r0.z0()     // Catch: java.lang.UnsupportedOperationException -> Lf
            goto L10
        Lf:
            r0 = r1
        L10:
            if (r2 != r0) goto L15
            java.lang.String r0 = "Dispatchers.Main.immediate"
            goto L16
        L15:
            r0 = r1
        L16:
            if (r0 != 0) goto L2d
            java.lang.String r0 = r2.f15192c
            if (r0 != 0) goto L22
            android.os.Handler r0 = r2.f15191b
            java.lang.String r0 = r0.toString()
        L22:
            boolean r2 = r2.f15193d
            if (r2 == 0) goto L2d
            java.lang.String r2 = ".immediate"
            java.lang.String r2 = A.c.d(r0, r2)
            return r2
        L2d:
            return r0
    }

    @Override // Oj.e
    public final Oj.e z0() {
            r0 = this;
            Oj.d r0 = r0.f15194e
            return r0
    }
}
