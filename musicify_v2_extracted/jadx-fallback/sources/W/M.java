package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M implements p252m1.O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W.H f24425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.G<java.lang.Object> f24426b;

    public M(W.H r1) {
            r0 = this;
            r0.<init>()
            r0.f24425a = r1
            F.G r1 = F.O.a()
            r0.f24426b = r1
            return
    }

    @Override // p252m1.O0
    public final void a(m1.O0.a r9) {
            r8 = this;
            F.G<java.lang.Object> r0 = r8.f24426b
            r0.c()
            F.I<java.lang.Object> r1 = r9.f64862a
            java.lang.Object[] r2 = r1.f3532b
            long[] r3 = r1.f3533c
            int r1 = r1.f3535e
        Ld:
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r4) goto L3e
            r4 = r3[r1]
            r6 = 31
            long r4 = r4 >> r6
            r6 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r4 = r4 & r6
            int r4 = (int) r4
            r1 = r2[r1]
            W.H r5 = r8.f24425a
            java.lang.Object r5 = r5.b(r1)
            int r6 = r0.a(r5)
            if (r6 < 0) goto L2f
            int[] r7 = r0.f3522c
            r6 = r7[r6]
            goto L30
        L2f:
            r6 = 0
        L30:
            r7 = 7
            if (r6 != r7) goto L37
            r9.remove(r1)
            goto L3c
        L37:
            int r6 = r6 + 1
            r0.h(r6, r5)
        L3c:
            r1 = r4
            goto Ld
        L3e:
            return
    }

    @Override // p252m1.O0
    public final boolean b(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            W.H r0 = r0.f24425a
            java.lang.Object r1 = r0.b(r1)
            java.lang.Object r0 = r0.b(r2)
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            return r0
    }
}
