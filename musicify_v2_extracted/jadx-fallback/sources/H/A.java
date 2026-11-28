package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H.V f5576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5577b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f5578a;

        public a(java.util.ArrayList r1) {
                r0 = this;
                r0.f5578a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(m1.y0.a r5) {
                r4 = this;
                m1.y0$a r5 = (m1.y0.a) r5
                java.util.ArrayList r4 = r4.f5578a
                int r0 = r4.size()
                r1 = 0
                r2 = r1
            La:
                if (r2 >= r0) goto L18
                java.lang.Object r3 = r4.get(r2)
                m1.y0 r3 = (p252m1.y0) r3
                m1.y0.a.i(r5, r3, r1, r1)
                int r2 = r2 + 1
                goto La
            L18:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public A(H.V r1) {
            r0 = this;
            r0.<init>()
            r0.f5576a = r1
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final int g(p252m1.InterfaceC5474v r3, java.util.List<? extends p252m1.InterfaceC5472u> r4, int r5) {
            r2 = this;
            boolean r2 = r4.isEmpty()
            r3 = 0
            if (r2 == 0) goto L8
            return r3
        L8:
            java.lang.Object r2 = r4.get(r3)
            m1.u r2 = (p252m1.InterfaceC5472u) r2
            int r2 = r2.v(r5)
            int r3 = p042bi.o.s(r4)
            r0 = 1
            if (r0 > r3) goto L2b
        L19:
            java.lang.Object r1 = r4.get(r0)
            m1.u r1 = (p252m1.InterfaceC5472u) r1
            int r1 = r1.v(r5)
            if (r1 <= r2) goto L26
            r2 = r1
        L26:
            if (r0 == r3) goto L2b
            int r0 = r0 + 1
            goto L19
        L2b:
            return r2
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r8, java.util.List<? extends p252m1.Z> r9, long r10) {
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r9.size()
            r0.<init>(r1)
            r1 = r9
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
            r3 = r2
            r4 = r3
        L13:
            if (r2 >= r1) goto L31
            java.lang.Object r5 = r9.get(r2)
            m1.Z r5 = (p252m1.Z) r5
            m1.y0 r5 = r5.z(r10)
            int r6 = r5.f65019a
            int r3 = java.lang.Math.max(r3, r6)
            int r6 = r5.f65020b
            int r4 = java.lang.Math.max(r4, r6)
            r0.add(r5)
            int r2 = r2 + 1
            goto L13
        L31:
            boolean r9 = r8.k0()
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r1 = 32
            H.V r2 = r7.f5576a
            if (r9 == 0) goto L55
            r9 = 1
            r7.f5577b = r9
            z0.C0 r7 = r2.f5702b
            long r5 = (long) r3
            long r1 = r5 << r1
            long r5 = (long) r4
            long r9 = r5 & r10
            long r9 = r9 | r1
            O1.l r11 = new O1.l
            r11.<init>(r9)
            r7.setValue(r11)
            goto L6a
        L55:
            boolean r7 = r7.f5577b
            if (r7 != 0) goto L6a
            z0.C0 r7 = r2.f5702b
            long r5 = (long) r3
            long r1 = r5 << r1
            long r5 = (long) r4
            long r9 = r5 & r10
            long r9 = r9 | r1
            O1.l r11 = new O1.l
            r11.<init>(r9)
            r7.setValue(r11)
        L6a:
            H.A$a r7 = new H.A$a
            r7.<init>(r0)
            bi.y r9 = p042bi.y.f36259a
            m1.b0 r7 = r8.G0(r3, r4, r9, r7)
            return r7
    }

    @Override // p252m1.InterfaceC5434a0
    public final int j(p252m1.InterfaceC5474v r3, java.util.List<? extends p252m1.InterfaceC5472u> r4, int r5) {
            r2 = this;
            boolean r2 = r4.isEmpty()
            r3 = 0
            if (r2 == 0) goto L8
            return r3
        L8:
            java.lang.Object r2 = r4.get(r3)
            m1.u r2 = (p252m1.InterfaceC5472u) r2
            int r2 = r2.o(r5)
            int r3 = p042bi.o.s(r4)
            r0 = 1
            if (r0 > r3) goto L2b
        L19:
            java.lang.Object r1 = r4.get(r0)
            m1.u r1 = (p252m1.InterfaceC5472u) r1
            int r1 = r1.o(r5)
            if (r1 <= r2) goto L26
            r2 = r1
        L26:
            if (r0 == r3) goto L2b
            int r0 = r0 + 1
            goto L19
        L2b:
            return r2
    }

    @Override // p252m1.InterfaceC5434a0
    public final int k(p252m1.InterfaceC5474v r3, java.util.List<? extends p252m1.InterfaceC5472u> r4, int r5) {
            r2 = this;
            boolean r2 = r4.isEmpty()
            r3 = 0
            if (r2 == 0) goto L8
            return r3
        L8:
            java.lang.Object r2 = r4.get(r3)
            m1.u r2 = (p252m1.InterfaceC5472u) r2
            int r2 = r2.f(r5)
            int r3 = p042bi.o.s(r4)
            r0 = 1
            if (r0 > r3) goto L2b
        L19:
            java.lang.Object r1 = r4.get(r0)
            m1.u r1 = (p252m1.InterfaceC5472u) r1
            int r1 = r1.f(r5)
            if (r1 <= r2) goto L26
            r2 = r1
        L26:
            if (r0 == r3) goto L2b
            int r0 = r0 + 1
            goto L19
        L2b:
            return r2
    }

    @Override // p252m1.InterfaceC5434a0
    public final int l(p252m1.InterfaceC5474v r3, java.util.List<? extends p252m1.InterfaceC5472u> r4, int r5) {
            r2 = this;
            boolean r2 = r4.isEmpty()
            r3 = 0
            if (r2 == 0) goto L8
            return r3
        L8:
            java.lang.Object r2 = r4.get(r3)
            m1.u r2 = (p252m1.InterfaceC5472u) r2
            int r2 = r2.x(r5)
            int r3 = p042bi.o.s(r4)
            r0 = 1
            if (r0 > r3) goto L2b
        L19:
            java.lang.Object r1 = r4.get(r0)
            m1.u r1 = (p252m1.InterfaceC5472u) r1
            int r1 = r1.x(r5)
            if (r1 <= r2) goto L26
            r2 = r1
        L26:
            if (r0 == r3) goto L2b
            int r0 = r0 + 1
            goto L19
        L2b:
            return r2
    }
}
