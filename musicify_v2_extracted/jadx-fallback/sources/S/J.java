package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J extends O0.i.c implements p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public S.G f18598L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f18599M;

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r6, p252m1.Z r7, long r8) {
            r5 = this;
            boolean r0 = O1.a.d(r8)
            if (r0 == 0) goto L29
            S.G r0 = r5.f18598L
            S.G r1 = S.G.Vertical
            if (r0 == r1) goto L29
            int r0 = O1.a.h(r8)
            float r0 = (float) r0
            float r1 = r5.f18599M
            float r0 = r0 * r1
            int r0 = java.lang.Math.round(r0)
            int r1 = O1.a.j(r8)
            int r2 = O1.a.h(r8)
            if (r0 >= r1) goto L23
            r0 = r1
        L23:
            if (r0 <= r2) goto L26
            goto L27
        L26:
            r2 = r0
        L27:
            r0 = r2
            goto L31
        L29:
            int r2 = O1.a.j(r8)
            int r0 = O1.a.h(r8)
        L31:
            boolean r1 = O1.a.c(r8)
            if (r1 == 0) goto L5a
            S.G r1 = r5.f18598L
            S.G r3 = S.G.Horizontal
            if (r1 == r3) goto L5a
            int r1 = O1.a.g(r8)
            float r1 = (float) r1
            float r5 = r5.f18599M
            float r1 = r1 * r5
            int r5 = java.lang.Math.round(r1)
            int r1 = O1.a.i(r8)
            int r8 = O1.a.g(r8)
            if (r5 >= r1) goto L54
            r5 = r1
        L54:
            if (r5 <= r8) goto L57
            goto L58
        L57:
            r8 = r5
        L58:
            r5 = r8
            goto L65
        L5a:
            int r5 = O1.a.i(r8)
            int r8 = O1.a.g(r8)
            r4 = r8
            r8 = r5
            r5 = r4
        L65:
            long r8 = O1.b.a(r2, r0, r8, r5)
            m1.y0 r5 = r7.z(r8)
            int r7 = r5.f65019a
            int r8 = r5.f65020b
            I.t0 r9 = new I.t0
            r0 = 1
            r9.<init>(r5, r0)
            bi.y r5 = p042bi.y.f36259a
            m1.b0 r5 = r6.G0(r7, r8, r5, r9)
            return r5
    }
}
