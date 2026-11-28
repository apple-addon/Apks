package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p1 extends O0.i.c implements p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f18834L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f18835M;

    @Override // p291o1.B
    public final int h(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            int r2 = r2.v(r3)
            float r3 = r0.f18834L
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L13
            float r0 = r0.f18834L
            int r0 = r1.x0(r0)
            goto L14
        L13:
            r0 = 0
        L14:
            if (r2 >= r0) goto L17
            return r0
        L17:
            return r2
    }

    @Override // p291o1.B
    public final int k(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            int r2 = r2.o(r3)
            float r3 = r0.f18835M
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L13
            float r0 = r0.f18835M
            int r0 = r1.x0(r0)
            goto L14
        L13:
            r0 = 0
        L14:
            if (r2 >= r0) goto L17
            return r0
        L17:
            return r2
    }

    @Override // p291o1.B
    public final int n(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            int r2 = r2.f(r3)
            float r3 = r0.f18835M
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L13
            float r0 = r0.f18835M
            int r0 = r1.x0(r0)
            goto L14
        L13:
            r0 = 0
        L14:
            if (r2 >= r0) goto L17
            return r0
        L17:
            return r2
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r5, p252m1.Z r6, long r7) {
            r4 = this;
            float r0 = r4.f18834L
            boolean r0 = java.lang.Float.isNaN(r0)
            r1 = 0
            if (r0 != 0) goto L21
            int r0 = O1.a.j(r7)
            if (r0 != 0) goto L21
            float r0 = r4.f18834L
            int r0 = r5.x0(r0)
            int r2 = O1.a.h(r7)
            if (r0 >= 0) goto L1c
            r0 = r1
        L1c:
            if (r0 <= r2) goto L1f
            goto L25
        L1f:
            r2 = r0
            goto L25
        L21:
            int r2 = O1.a.j(r7)
        L25:
            int r0 = O1.a.h(r7)
            float r3 = r4.f18835M
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L4a
            int r3 = O1.a.i(r7)
            if (r3 != 0) goto L4a
            float r4 = r4.f18835M
            int r4 = r5.x0(r4)
            int r3 = O1.a.g(r7)
            if (r4 >= 0) goto L44
            goto L45
        L44:
            r1 = r4
        L45:
            if (r1 <= r3) goto L48
            goto L4e
        L48:
            r3 = r1
            goto L4e
        L4a:
            int r3 = O1.a.i(r7)
        L4e:
            int r4 = O1.a.g(r7)
            long r7 = O1.b.a(r2, r0, r3, r4)
            m1.y0 r4 = r6.z(r7)
            int r6 = r4.f65019a
            int r7 = r4.f65020b
            S.o1 r8 = new S.o1
            r0 = 0
            r8.<init>(r4, r0)
            bi.y r4 = p042bi.y.f36259a
            m1.b0 r4 = r5.G0(r6, r7, r4, r8)
            return r4
    }

    @Override // p291o1.B
    public final int s(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            int r2 = r2.x(r3)
            float r3 = r0.f18834L
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L13
            float r0 = r0.f18834L
            int r0 = r1.x0(r0)
            goto L14
        L13:
            r0 = 0
        L14:
            if (r2 >= r0) goto L17
            return r0
        L17:
            return r2
    }
}
