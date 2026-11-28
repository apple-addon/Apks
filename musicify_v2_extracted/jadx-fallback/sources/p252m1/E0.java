package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E0 extends o1.E.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p252m1.E0 f64827b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m1.E0.a f64828a = null;

        static {
                m1.E0$a r0 = new m1.E0$a
                r1 = 1
                r0.<init>(r1)
                m1.E0.a.f64828a = r0
                return
        }

        @Override // p308oi.l
        public final /* bridge */ /* synthetic */ kotlin.Unit invoke(m1.y0.a r1) {
                r0 = this;
                m1.y0$a r1 = (m1.y0.a) r1
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.y0 f64829a;

        public b(p252m1.y0 r1) {
                r0 = this;
                r0.f64829a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(m1.y0.a r2) {
                r1 = this;
                m1.y0$a r2 = (m1.y0.a) r2
                m1.y0 r1 = r1.f64829a
                r0 = 0
                m1.y0.a.l(r2, r1, r0, r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f64830a;

        public c(java.util.ArrayList r1) {
                r0 = this;
                r0.f64830a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(m1.y0.a r5) {
                r4 = this;
                m1.y0$a r5 = (m1.y0.a) r5
                java.util.ArrayList r4 = r4.f64830a
                int r0 = r4.size()
                r1 = 0
                r2 = r1
            La:
                if (r2 >= r0) goto L18
                java.lang.Object r3 = r4.get(r2)
                m1.y0 r3 = (p252m1.y0) r3
                m1.y0.a.l(r5, r3, r1, r1)
                int r2 = r2 + 1
                goto La
            L18:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    static {
            m1.E0 r0 = new m1.E0
            java.lang.String r1 = "Undefined intrinsics block and it is required"
            r0.<init>(r1)
            p252m1.E0.f64827b = r0
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r8, java.util.List<? extends p252m1.Z> r9, long r10) {
            r7 = this;
            int r7 = r9.size()
            bi.y r0 = p042bi.y.f36259a
            if (r7 == 0) goto L6e
            r1 = 1
            r2 = 0
            if (r7 == r1) goto L4e
            java.util.ArrayList r7 = new java.util.ArrayList
            int r1 = r9.size()
            r7.<init>(r1)
            r1 = r9
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r3 = r2
            r4 = r3
        L1e:
            if (r2 >= r1) goto L3c
            java.lang.Object r5 = r9.get(r2)
            m1.Z r5 = (p252m1.Z) r5
            m1.y0 r5 = r5.z(r10)
            int r6 = r5.f65019a
            int r3 = java.lang.Math.max(r6, r3)
            int r6 = r5.f65020b
            int r4 = java.lang.Math.max(r6, r4)
            r7.add(r5)
            int r2 = r2 + 1
            goto L1e
        L3c:
            int r9 = O1.b.g(r3, r10)
            int r10 = O1.b.f(r4, r10)
            m1.E0$c r11 = new m1.E0$c
            r11.<init>(r7)
            m1.b0 r7 = r8.G0(r9, r10, r0, r11)
            return r7
        L4e:
            java.lang.Object r7 = r9.get(r2)
            m1.Z r7 = (p252m1.Z) r7
            m1.y0 r7 = r7.z(r10)
            int r9 = r7.f65019a
            int r9 = O1.b.g(r9, r10)
            int r1 = r7.f65020b
            int r10 = O1.b.f(r1, r10)
            m1.E0$b r11 = new m1.E0$b
            r11.<init>(r7)
            m1.b0 r7 = r8.G0(r9, r10, r0, r11)
            return r7
        L6e:
            int r7 = O1.a.j(r10)
            int r9 = O1.a.i(r10)
            m1.E0$a r10 = m1.E0.a.f64828a
            m1.b0 r7 = r8.G0(r7, r9, r0, r10)
            return r7
    }
}
