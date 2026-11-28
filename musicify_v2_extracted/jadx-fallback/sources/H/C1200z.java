package H;

/* JADX INFO: renamed from: H.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1200z extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Integer, java.lang.Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H.r<java.lang.Object> f5909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Integer, java.lang.Integer> f5910b;

    public C1200z(H.r<java.lang.Object> r1, p308oi.l<? super java.lang.Integer, java.lang.Integer> r2) {
            r0 = this;
            r0.f5909a = r1
            r0.f5910b = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Integer invoke(java.lang.Integer r12) {
            r11 = this;
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            H.r<java.lang.Object> r0 = r11.f5909a
            F.K<S, z0.D1<O1.l>> r1 = r0.f5858e
            I.C0<S> r2 = r0.f5854a
            z0.C0 r2 = r2.f6561d
            java.lang.Object r2 = r2.getValue()
            java.lang.Object r1 = r1.d(r2)
            z0.D1 r1 = (p506z0.D1) r1
            if (r1 == 0) goto L24
            java.lang.Object r1 = r1.getValue()
            O1.l r1 = (O1.l) r1
            long r1 = r1.f14406a
        L22:
            r6 = r1
            goto L27
        L24:
            r1 = 0
            goto L22
        L27:
            long r1 = (long) r12
            r12 = 32
            long r3 = r1 << r12
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r9
            long r4 = r3 | r1
            O0.c r3 = r0.f5855b
            O1.n r8 = O1.n.Ltr
            long r0 = r3.a(r4, r6, r8)
            long r0 = r0 & r9
            int r12 = (int) r0
            int r12 = -r12
            long r0 = r6 & r9
            int r0 = (int) r0
            int r12 = r12 + r0
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            oi.l<java.lang.Integer, java.lang.Integer> r11 = r11.f5910b
            java.lang.Object r11 = r11.invoke(r12)
            java.lang.Integer r11 = (java.lang.Integer) r11
            return r11
    }
}
