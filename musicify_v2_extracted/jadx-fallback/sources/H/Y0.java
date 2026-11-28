package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y0 extends H.U0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public I.InterfaceC1249l<O1.l> f5713L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public O0.e f5714M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f5715Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public long f5716T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f5717U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final p506z0.C0 f5718V;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final I.C1231c<O1.l, I.C1257p> f5719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f5720b;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public a(I.C1231c r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.f5719a = r1
                r0.f5720b = r2
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L21
            L3:
                boolean r0 = r3 instanceof H.Y0.a
                if (r0 != 0) goto L8
                goto L1f
            L8:
                H.Y0$a r3 = (H.Y0.a) r3
                I.c<O1.l, I.p> r0 = r3.f5719a
                I.c<O1.l, I.p> r1 = r2.f5719a
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 != 0) goto L15
                goto L1f
            L15:
                long r0 = r2.f5720b
                long r2 = r3.f5720b
                boolean r2 = O1.l.b(r0, r2)
                if (r2 != 0) goto L21
            L1f:
                r2 = 0
                return r2
            L21:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                I.c<O1.l, I.p> r0 = r3.f5719a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                long r1 = r3.f5720b
                int r3 = java.lang.Long.hashCode(r1)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AnimData(anim="
                r0.<init>(r1)
                I.c<O1.l, I.p> r1 = r3.f5719a
                r0.append(r1)
                java.lang.String r1 = ", startSize="
                r0.append(r1)
                long r1 = r3.f5720b
                java.lang.String r3 = O1.l.c(r1)
                r0.append(r3)
                r3 = 41
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ H.Y0 f5721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f5722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f5723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f5724d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p252m1.InterfaceC5440d0 f5725e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p252m1.y0 f5726f;

        public b(H.Y0 r1, long r2, int r4, int r5, p252m1.InterfaceC5440d0 r6, p252m1.y0 r7) {
                r0 = this;
                r0.f5721a = r1
                r0.f5722b = r2
                r0.f5723c = r4
                r0.f5724d = r5
                r0.f5725e = r6
                r0.f5726f = r7
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(m1.y0.a r9) {
                r8 = this;
                m1.y0$a r9 = (m1.y0.a) r9
                H.Y0 r0 = r8.f5721a
                O0.e r1 = r0.f5714M
                int r0 = r8.f5723c
                long r2 = (long) r0
                r0 = 32
                long r2 = r2 << r0
                int r0 = r8.f5724d
                long r4 = (long) r0
                r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r4 = r4 & r6
                long r4 = r4 | r2
                m1.d0 r0 = r8.f5725e
                O1.n r6 = r0.getLayoutDirection()
                long r2 = r8.f5722b
                long r0 = r1.a(r2, r4, r6)
                m1.y0 r8 = r8.f5726f
                m1.y0.a.j(r9, r8, r0)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    public Y0(I.InterfaceC1249l r1, O0.e r2) {
            r0 = this;
            r0.<init>()
            r0.f5713L = r1
            r0.f5714M = r2
            long r1 = H.W.f5706a
            r0.f5715Q = r1
            r1 = 15
            r2 = 0
            long r1 = O1.b.b(r2, r2, r1)
            r0.f5716T = r1
            r1 = 0
            z0.C0 r1 = C4.f.h(r1)
            r0.f5718V = r1
            return
    }

    @Override // O0.i.c
    public final void j2() {
            r2 = this;
            long r0 = H.W.f5706a
            r2.f5715Q = r0
            r0 = 0
            r2.f5717U = r0
            return
    }

    @Override // O0.i.c
    public final void l2() {
            r1 = this;
            z0.C0 r1 = r1.f5718V
            r0 = 0
            r1.setValue(r0)
            return
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r21, p252m1.Z r22, long r23) {
            r20 = this;
            r1 = r20
            r6 = r23
            boolean r0 = r21.k0()
            r2 = 1
            if (r0 == 0) goto L15
            r1.f5716T = r6
            r1.f5717U = r2
            m1.y0 r0 = r22.z(r23)
        L13:
            r8 = r0
            goto L25
        L15:
            boolean r0 = r1.f5717U
            if (r0 == 0) goto L1e
            long r3 = r1.f5716T
        L1b:
            r0 = r22
            goto L20
        L1e:
            r3 = r6
            goto L1b
        L20:
            m1.y0 r0 = r0.z(r3)
            goto L13
        L25:
            int r0 = r8.f65019a
            int r3 = r8.f65020b
            long r4 = (long) r0
            r9 = 32
            long r4 = r4 << r9
            long r10 = (long) r3
            r12 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r10 = r10 & r12
            long r10 = r10 | r4
            boolean r0 = r21.k0()
            if (r0 == 0) goto L44
            r1.f5715Q = r10
            r22 = r9
            r0 = r10
            r16 = r0
            goto Le7
        L44:
            long r3 = r1.f5715Q
            long r14 = H.W.f5706a
            boolean r0 = O1.l.b(r3, r14)
            if (r0 != 0) goto L51
            long r3 = r1.f5715Q
            goto L52
        L51:
            r3 = r10
        L52:
            z0.C0 r14 = r1.f5718V
            java.lang.Object r0 = r14.getValue()
            H.Y0$a r0 = (H.Y0.a) r0
            if (r0 == 0) goto Lb4
            I.c<O1.l, I.p> r5 = r0.f5719a
            java.lang.Object r15 = r5.d()
            O1.l r15 = (O1.l) r15
            r22 = r9
            r16 = r10
            long r9 = r15.f14406a
            boolean r9 = O1.l.b(r3, r9)
            if (r9 != 0) goto L7f
            z0.C0 r9 = r5.f6718d
            java.lang.Object r9 = r9.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L7f
            goto L80
        L7f:
            r2 = 0
        L80:
            z0.C0 r9 = r5.f6719e
            java.lang.Object r9 = r9.getValue()
            O1.l r9 = (O1.l) r9
            long r9 = r9.f14406a
            boolean r9 = O1.l.b(r3, r9)
            if (r9 == 0) goto L95
            if (r2 == 0) goto L93
            goto L95
        L93:
            r1 = r0
            goto Lb2
        L95:
            java.lang.Object r2 = r5.d()
            O1.l r2 = (O1.l) r2
            long r9 = r2.f14406a
            r0.f5720b = r9
            Nj.G r9 = r1.f2()
            r1 = r0
            H.Z0 r0 = new H.Z0
            r5 = 0
            r2 = r3
            r4 = r20
            r0.<init>(r1, r2, r4, r5)
            r2 = 3
            r3 = 0
            Nj.C1699g.c(r9, r3, r3, r0, r2)
        Lb2:
            r0 = r1
            goto Ld6
        Lb4:
            r22 = r9
            r16 = r10
            H.Y0$a r0 = new H.Y0$a
            I.c r1 = new I.c
            O1.l r5 = new O1.l
            r5.<init>(r3)
            I.T0 r9 = I.i1.f6775h
            long r10 = (long) r2
            long r18 = r10 << r22
            long r10 = r10 & r12
            long r10 = r18 | r10
            O1.l r2 = new O1.l
            r2.<init>(r10)
            r10 = 8
            r1.<init>(r5, r9, r2, r10)
            r0.<init>(r1, r3)
        Ld6:
            r14.setValue(r0)
            I.c<O1.l, I.p> r0 = r0.f5719a
            java.lang.Object r0 = r0.d()
            O1.l r0 = (O1.l) r0
            long r0 = r0.f14406a
            long r0 = O1.b.d(r6, r0)
        Le7:
            long r2 = r0 >> r22
            int r4 = (int) r2
            long r0 = r0 & r12
            int r5 = (int) r0
            H.Y0$b r0 = new H.Y0$b
            r1 = r20
            r6 = r21
            r7 = r8
            r2 = r16
            r0.<init>(r1, r2, r4, r5, r6, r7)
            bi.y r1 = p042bi.y.f36259a
            r6 = r21
            m1.b0 r0 = r6.G0(r4, r5, r1, r0)
            return r0
    }
}
