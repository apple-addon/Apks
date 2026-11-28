package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o0 implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f82656a;

    public /* synthetic */ o0(p308oi.a r1) {
            r0 = this;
            r0.<init>()
            r0.f82656a = r1
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) {
            r9 = this;
            m1.d0 r10 = (p252m1.InterfaceC5440d0) r10
            m1.Z r11 = (p252m1.Z) r11
            O1.a r12 = (O1.a) r12
            oi.a r9 = r9.f82656a
            java.lang.Object r9 = r9.invoke()
            O1.f r9 = (O1.f) r9
            float r9 = r9.f14397a
            long r0 = r12.f14391a
            r2 = 2143289344(0x7fc00000, float:NaN)
            boolean r2 = O1.f.e(r9, r2)
            if (r2 != 0) goto L1f
            int r9 = r10.x0(r9)
            goto L20
        L1f:
            r9 = 0
        L20:
            int r6 = O1.b.f(r9, r0)
            r5 = 0
            r7 = 0
            long r2 = r12.f14391a
            r4 = 0
            r8 = 11
            long r0 = O1.a.a(r2, r4, r5, r6, r7, r8)
            m1.y0 r9 = r11.z(r0)
            int r11 = r9.f65019a
            int r12 = r9.f65020b
            D0.g r0 = new D0.g
            r1 = 10
            r0.<init>(r9, r1)
            bi.y r9 = p042bi.y.f36259a
            m1.b0 r9 = r10.G0(r11, r12, r9, r0)
            return r9
    }
}
