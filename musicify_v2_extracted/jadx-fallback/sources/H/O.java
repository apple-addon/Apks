package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O extends kotlin.jvm.internal.n implements p308oi.q<p252m1.InterfaceC5440d0, p252m1.Z, O1.a, p252m1.InterfaceC5436b0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Object, java.lang.Boolean> f5677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C0<java.lang.Object> f5678b;

    public O(p308oi.l<java.lang.Object, java.lang.Boolean> r1, I.C0<java.lang.Object> r2) {
            r0 = this;
            r0.f5677a = r1
            r0.f5678b = r2
            r1 = 3
            r0.<init>(r1)
            return
    }

    @Override // p308oi.q
    public final p252m1.InterfaceC5436b0 invoke(p252m1.InterfaceC5440d0 r8, p252m1.Z r9, O1.a r10) {
            r7 = this;
            m1.d0 r8 = (p252m1.InterfaceC5440d0) r8
            m1.Z r9 = (p252m1.Z) r9
            O1.a r10 = (O1.a) r10
            long r0 = r10.f14391a
            m1.y0 r9 = r9.z(r0)
            boolean r10 = r8.k0()
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r2 = 32
            if (r10 == 0) goto L32
            I.C0<java.lang.Object> r10 = r7.f5678b
            z0.C0 r10 = r10.f6561d
            java.lang.Object r10 = r10.getValue()
            oi.l<java.lang.Object, java.lang.Boolean> r7 = r7.f5677a
            java.lang.Object r7 = r7.invoke(r10)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L32
            r3 = 0
            goto L3b
        L32:
            int r7 = r9.f65019a
            int r10 = r9.f65020b
            long r3 = (long) r7
            long r3 = r3 << r2
            long r5 = (long) r10
            long r5 = r5 & r0
            long r3 = r3 | r5
        L3b:
            long r5 = r3 >> r2
            int r7 = (int) r5
            long r0 = r0 & r3
            int r10 = (int) r0
            H.N r0 = new H.N
            r0.<init>(r9)
            bi.y r9 = p042bi.y.f36259a
            m1.b0 r7 = r8.G0(r7, r10, r9, r0)
            return r7
    }
}
