package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V0 extends O0.i.c implements p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public S.R0 f18682L;

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r9, p252m1.Z r10, long r11) {
            r8 = this;
            S.R0 r0 = r8.f18682L
            O1.n r1 = r9.getLayoutDirection()
            float r0 = r0.c(r1)
            S.R0 r1 = r8.f18682L
            float r1 = r1.d()
            S.R0 r2 = r8.f18682L
            O1.n r3 = r9.getLayoutDirection()
            float r2 = r2.b(r3)
            S.R0 r8 = r8.f18682L
            float r8 = r8.a()
            r3 = 0
            float r4 = (float) r3
            int r5 = O1.f.a(r0, r4)
            r6 = 1
            if (r5 < 0) goto L2b
            r5 = r6
            goto L2c
        L2b:
            r5 = r3
        L2c:
            int r7 = O1.f.a(r1, r4)
            if (r7 < 0) goto L34
            r7 = r6
            goto L35
        L34:
            r7 = r3
        L35:
            r5 = r5 & r7
            int r7 = O1.f.a(r2, r4)
            if (r7 < 0) goto L3e
            r7 = r6
            goto L3f
        L3e:
            r7 = r3
        L3f:
            r5 = r5 & r7
            int r4 = O1.f.a(r8, r4)
            if (r4 < 0) goto L47
            r3 = r6
        L47:
            r3 = r3 & r5
            if (r3 != 0) goto L4f
            java.lang.String r3 = "Padding must be non-negative"
            T.a.a(r3)
        L4f:
            int r0 = r9.x0(r0)
            int r2 = r9.x0(r2)
            int r2 = r2 + r0
            int r1 = r9.x0(r1)
            int r8 = r9.x0(r8)
            int r8 = r8 + r1
            int r3 = -r2
            int r4 = -r8
            long r3 = O1.b.i(r3, r4, r11)
            m1.y0 r10 = r10.z(r3)
            int r3 = r10.f65019a
            int r3 = r3 + r2
            int r2 = O1.b.g(r3, r11)
            int r3 = r10.f65020b
            int r3 = r3 + r8
            int r8 = O1.b.f(r3, r11)
            S.U0 r11 = new S.U0
            r11.<init>(r0, r1, r10)
            bi.y r10 = p042bi.y.f36259a
            m1.b0 r8 = r9.G0(r2, r8, r10, r11)
            return r8
    }
}
