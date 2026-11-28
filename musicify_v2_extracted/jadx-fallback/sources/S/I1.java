package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I1 extends O0.i.c implements p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public S.G f18595L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f18596M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p308oi.p<? super O1.l, ? super O1.n, O1.j> f18597Q;

    public I1() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r9, p252m1.Z r10, long r11) {
            r8 = this;
            S.G r0 = r8.f18595L
            S.G r1 = S.G.Vertical
            r2 = 0
            if (r0 == r1) goto L9
            r0 = r2
            goto Ld
        L9:
            int r0 = O1.a.j(r11)
        Ld:
            S.G r3 = r8.f18595L
            S.G r4 = S.G.Horizontal
            if (r3 == r4) goto L14
            goto L18
        L14:
            int r2 = O1.a.i(r11)
        L18:
            S.G r3 = r8.f18595L
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == r1) goto L25
            boolean r1 = r8.f18596M
            if (r1 == 0) goto L25
            r1 = r5
            goto L29
        L25:
            int r1 = O1.a.h(r11)
        L29:
            S.G r3 = r8.f18595L
            if (r3 == r4) goto L32
            boolean r3 = r8.f18596M
            if (r3 == 0) goto L32
            goto L36
        L32:
            int r5 = O1.a.g(r11)
        L36:
            long r0 = O1.b.a(r0, r1, r2, r5)
            m1.y0 r5 = r10.z(r0)
            int r10 = r5.f65019a
            int r0 = O1.a.j(r11)
            int r1 = O1.a.h(r11)
            int r4 = p425ui.j.h(r10, r0, r1)
            int r10 = r5.f65020b
            int r0 = O1.a.i(r11)
            int r11 = O1.a.g(r11)
            int r6 = p425ui.j.h(r10, r0, r11)
            S.H1 r2 = new S.H1
            r3 = r8
            r7 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            bi.y r8 = p042bi.y.f36259a
            m1.b0 r8 = r7.G0(r4, r6, r8, r2)
            return r8
    }
}
