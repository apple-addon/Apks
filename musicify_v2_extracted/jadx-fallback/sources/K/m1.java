package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m1 extends O0.i.c implements p291o1.B, p291o1.G0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public K.p1 f9745L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f9746M;

    @Override // p291o1.G0
    public final void I0(p447w1.L r5) {
            r4 = this;
            p447w1.H.r(r5)
            w1.n r0 = new w1.n
            K.k1 r1 = new K.k1
            r2 = 0
            r1.<init>(r4, r2)
            K.l1 r2 = new K.l1
            r3 = 0
            r2.<init>(r4, r3)
            r0.<init>(r1, r2)
            boolean r4 = r4.f9746M
            if (r4 == 0) goto L24
            w1.K<w1.n> r4 = p447w1.D.f80086v
            vi.l<java.lang.Object>[] r1 = p447w1.H.f80111a
            r2 = 13
            r1 = r1[r2]
            r5.d(r4, r0)
            return
        L24:
            w1.K<w1.n> r4 = p447w1.D.f80085u
            vi.l<java.lang.Object>[] r1 = p447w1.H.f80111a
            r2 = 12
            r1 = r1[r2]
            r5.d(r4, r0)
            return
    }

    @Override // p291o1.B
    public final int h(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            boolean r0 = r0.f9746M
            if (r0 == 0) goto L7
            r3 = 2147483647(0x7fffffff, float:NaN)
        L7:
            int r0 = r2.v(r3)
            return r0
    }

    @Override // p291o1.B
    public final int k(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            boolean r0 = r0.f9746M
            if (r0 == 0) goto L5
            goto L8
        L5:
            r3 = 2147483647(0x7fffffff, float:NaN)
        L8:
            int r0 = r2.o(r3)
            return r0
    }

    @Override // p291o1.B
    public final int n(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            boolean r0 = r0.f9746M
            if (r0 == 0) goto L5
            goto L8
        L5:
            r3 = 2147483647(0x7fffffff, float:NaN)
        L8:
            int r0 = r2.f(r3)
            return r0
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r10, p252m1.Z r11, long r12) {
            r9 = this;
            boolean r0 = r9.f9746M
            if (r0 == 0) goto L7
            O.D0 r0 = O.D0.Vertical
            goto L9
        L7:
            O.D0 r0 = O.D0.Horizontal
        L9:
            p378s7.x.c(r12, r0)
            boolean r0 = r9.f9746M
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == 0) goto L15
            r7 = r1
            goto L1a
        L15:
            int r0 = O1.a.g(r12)
            r7 = r0
        L1a:
            boolean r0 = r9.f9746M
            if (r0 == 0) goto L22
            int r1 = O1.a.h(r12)
        L22:
            r5 = r1
            r4 = 0
            r6 = 0
            r8 = 5
            r2 = r12
            long r12 = O1.a.a(r2, r4, r5, r6, r7, r8)
            m1.y0 r11 = r11.z(r12)
            int r12 = r11.f65019a
            int r13 = O1.a.h(r2)
            if (r12 <= r13) goto L38
            r12 = r13
        L38:
            int r13 = r11.f65020b
            int r0 = O1.a.g(r2)
            if (r13 <= r0) goto L41
            r13 = r0
        L41:
            int r0 = r11.f65020b
            int r0 = r0 - r13
            int r1 = r11.f65019a
            int r1 = r1 - r12
            boolean r2 = r9.f9746M
            if (r2 == 0) goto L4c
            goto L4d
        L4c:
            r0 = r1
        L4d:
            K.p1 r1 = r9.f9745L
            r1.f(r0)
            K.p1 r1 = r9.f9745L
            boolean r2 = r9.f9746M
            if (r2 == 0) goto L5a
            r2 = r13
            goto L5b
        L5a:
            r2 = r12
        L5b:
            z0.A0 r1 = r1.f9760b
            r1.f(r2)
            K.p1 r1 = r9.f9745L
            boolean r2 = r9.f9746M
            if (r2 == 0) goto L69
            int r2 = r11.f65020b
            goto L6b
        L69:
            int r2 = r11.f65019a
        L6b:
            z0.A0 r1 = r1.f9761c
            r1.f(r2)
            K.j1 r1 = new K.j1
            r1.<init>(r9, r0, r11)
            bi.y r9 = p042bi.y.f36259a
            m1.b0 r9 = r10.G0(r12, r13, r9, r1)
            return r9
    }

    @Override // p291o1.B
    public final int s(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            boolean r0 = r0.f9746M
            if (r0 == 0) goto L7
            r3 = 2147483647(0x7fffffff, float:NaN)
        L7:
            int r0 = r2.x(r3)
            return r0
    }
}
