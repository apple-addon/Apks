package S;

/* JADX INFO: renamed from: S.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2065g1 extends O0.i.c implements p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f18770L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f18771M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f18772Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f18773T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f18774U;

    @Override // p291o1.B
    public final int h(p291o1.L r3, p252m1.InterfaceC5472u r4, int r5) {
            r2 = this;
            long r0 = r2.r2(r3)
            boolean r3 = O1.a.f(r0)
            if (r3 == 0) goto Lf
            int r2 = O1.a.h(r0)
            return r2
        Lf:
            boolean r2 = r2.f18774U
            if (r2 == 0) goto L14
            goto L18
        L14:
            int r5 = O1.b.f(r5, r0)
        L18:
            int r2 = r4.v(r5)
            int r2 = O1.b.g(r2, r0)
            return r2
    }

    @Override // p291o1.B
    public final int k(p291o1.L r3, p252m1.InterfaceC5472u r4, int r5) {
            r2 = this;
            long r0 = r2.r2(r3)
            boolean r3 = O1.a.e(r0)
            if (r3 == 0) goto Lf
            int r2 = O1.a.g(r0)
            return r2
        Lf:
            boolean r2 = r2.f18774U
            if (r2 == 0) goto L14
            goto L18
        L14:
            int r5 = O1.b.g(r5, r0)
        L18:
            int r2 = r4.o(r5)
            int r2 = O1.b.f(r2, r0)
            return r2
    }

    @Override // p291o1.B
    public final int n(p291o1.L r3, p252m1.InterfaceC5472u r4, int r5) {
            r2 = this;
            long r0 = r2.r2(r3)
            boolean r3 = O1.a.e(r0)
            if (r3 == 0) goto Lf
            int r2 = O1.a.g(r0)
            return r2
        Lf:
            boolean r2 = r2.f18774U
            if (r2 == 0) goto L14
            goto L18
        L14:
            int r5 = O1.b.g(r5, r0)
        L18:
            int r2 = r4.f(r5)
            int r2 = O1.b.f(r2, r0)
            return r2
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r7, p252m1.Z r8, long r9) {
            r6 = this;
            long r0 = r6.r2(r7)
            boolean r2 = r6.f18774U
            if (r2 == 0) goto Ld
            long r9 = O1.b.e(r9, r0)
            goto L71
        Ld:
            float r2 = r6.f18770L
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L1a
            int r2 = O1.a.j(r0)
            goto L25
        L1a:
            int r2 = O1.a.j(r9)
            int r3 = O1.a.h(r0)
            if (r2 <= r3) goto L25
            r2 = r3
        L25:
            float r3 = r6.f18772Q
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L32
            int r3 = O1.a.h(r0)
            goto L3d
        L32:
            int r3 = O1.a.h(r9)
            int r4 = O1.a.j(r0)
            if (r3 >= r4) goto L3d
            r3 = r4
        L3d:
            float r4 = r6.f18771M
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 != 0) goto L4a
            int r4 = O1.a.i(r0)
            goto L55
        L4a:
            int r4 = O1.a.i(r9)
            int r5 = O1.a.g(r0)
            if (r4 <= r5) goto L55
            r4 = r5
        L55:
            float r6 = r6.f18773T
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 != 0) goto L62
            int r6 = O1.a.g(r0)
            goto L6d
        L62:
            int r6 = O1.a.g(r9)
            int r9 = O1.a.i(r0)
            if (r6 >= r9) goto L6d
            r6 = r9
        L6d:
            long r9 = O1.b.a(r2, r3, r4, r6)
        L71:
            m1.y0 r6 = r8.z(r9)
            int r8 = r6.f65019a
            int r9 = r6.f65020b
            R4.j r10 = new R4.j
            r0 = 1
            r10.<init>(r6, r0)
            bi.y r6 = p042bi.y.f36259a
            m1.b0 r6 = r7.G0(r8, r9, r6, r10)
            return r6
    }

    public final long r2(p252m1.InterfaceC5474v r7) {
            r6 = this;
            float r0 = r6.f18772Q
            boolean r0 = java.lang.Float.isNaN(r0)
            r1 = 2147483647(0x7fffffff, float:NaN)
            r2 = 0
            if (r0 != 0) goto L16
            float r0 = r6.f18772Q
            int r0 = r7.x0(r0)
            if (r0 >= 0) goto L17
            r0 = r2
            goto L17
        L16:
            r0 = r1
        L17:
            float r3 = r6.f18773T
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L29
            float r3 = r6.f18773T
            int r3 = r7.x0(r3)
            if (r3 >= 0) goto L2a
            r3 = r2
            goto L2a
        L29:
            r3 = r1
        L2a:
            float r4 = r6.f18770L
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 != 0) goto L41
            float r4 = r6.f18770L
            int r4 = r7.x0(r4)
            if (r4 >= 0) goto L3b
            r4 = r2
        L3b:
            if (r4 <= r0) goto L3e
            r4 = r0
        L3e:
            if (r4 == r1) goto L41
            goto L42
        L41:
            r4 = r2
        L42:
            float r5 = r6.f18771M
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L59
            float r6 = r6.f18771M
            int r6 = r7.x0(r6)
            if (r6 >= 0) goto L53
            r6 = r2
        L53:
            if (r6 <= r3) goto L56
            r6 = r3
        L56:
            if (r6 == r1) goto L59
            r2 = r6
        L59:
            long r6 = O1.b.a(r4, r0, r2, r3)
            return r6
    }

    @Override // p291o1.B
    public final int s(p291o1.L r3, p252m1.InterfaceC5472u r4, int r5) {
            r2 = this;
            long r0 = r2.r2(r3)
            boolean r3 = O1.a.f(r0)
            if (r3 == 0) goto Lf
            int r2 = O1.a.h(r0)
            return r2
        Lf:
            boolean r2 = r2.f18774U
            if (r2 == 0) goto L14
            goto L18
        L14:
            int r5 = O1.b.f(r5, r0)
        L18:
            int r2 = r4.x(r5)
            int r2 = O1.b.g(r2, r0)
            return r2
    }
}
