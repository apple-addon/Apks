package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S1.z f19094a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final S1.z.a f19095a = null;

        static {
                S1.z$a r0 = new S1.z$a
                r1 = 1
                r0.<init>(r1)
                S1.z.a.f19095a = r0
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
        public final /* synthetic */ p252m1.y0 f19096a;

        public b(p252m1.y0 r1) {
                r0 = this;
                r0.f19096a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(m1.y0.a r2) {
                r1 = this;
                m1.y0$a r2 = (m1.y0.a) r2
                m1.y0 r1 = r1.f19096a
                r0 = 0
                m1.y0.a.k(r2, r1, r0, r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f19097a;

        public c(java.util.ArrayList r1) {
                r0 = this;
                r0.f19097a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(m1.y0.a r5) {
                r4 = this;
                m1.y0$a r5 = (m1.y0.a) r5
                java.util.ArrayList r4 = r4.f19097a
                int r0 = p042bi.o.s(r4)
                if (r0 < 0) goto L1a
                r1 = 0
                r2 = r1
            Lc:
                java.lang.Object r3 = r4.get(r2)
                m1.y0 r3 = (p252m1.y0) r3
                m1.y0.a.k(r5, r3, r1, r1)
                if (r2 == r0) goto L1a
                int r2 = r2 + 1
                goto Lc
            L1a:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    static {
            S1.z r0 = new S1.z
            r0.<init>()
            S1.z.f19094a = r0
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r8, java.util.List<? extends p252m1.Z> r9, long r10) {
            r7 = this;
            int r7 = r9.size()
            bi.y r0 = p042bi.y.f36259a
            r1 = 0
            if (r7 == 0) goto L5e
            r2 = 1
            if (r7 == r2) goto L46
            java.util.ArrayList r7 = new java.util.ArrayList
            int r2 = r9.size()
            r7.<init>(r2)
            r2 = r9
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = r1
            r4 = r3
        L1e:
            if (r1 >= r2) goto L3c
            java.lang.Object r5 = r9.get(r1)
            m1.Z r5 = (p252m1.Z) r5
            m1.y0 r5 = r5.z(r10)
            int r6 = r5.f65019a
            int r3 = java.lang.Math.max(r3, r6)
            int r6 = r5.f65020b
            int r4 = java.lang.Math.max(r4, r6)
            r7.add(r5)
            int r1 = r1 + 1
            goto L1e
        L3c:
            S1.z$c r9 = new S1.z$c
            r9.<init>(r7)
            m1.b0 r7 = r8.G0(r3, r4, r0, r9)
            return r7
        L46:
            java.lang.Object r7 = r9.get(r1)
            m1.Z r7 = (p252m1.Z) r7
            m1.y0 r7 = r7.z(r10)
            int r9 = r7.f65019a
            int r10 = r7.f65020b
            S1.z$b r11 = new S1.z$b
            r11.<init>(r7)
            m1.b0 r7 = r8.G0(r9, r10, r0, r11)
            return r7
        L5e:
            S1.z$a r7 = S1.z.a.f19095a
            m1.b0 r7 = r8.G0(r1, r1, r0, r7)
            return r7
    }
}
