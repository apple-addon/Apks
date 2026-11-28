package S1;

/* JADX INFO: renamed from: S1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2113h implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S1.C2113h f19049a = null;

    /* JADX INFO: renamed from: S1.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f19050a;

        public a(java.util.ArrayList r1) {
                r0 = this;
                r0.f19050a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(m1.y0.a r5) {
                r4 = this;
                m1.y0$a r5 = (m1.y0.a) r5
                java.util.ArrayList r4 = r4.f19050a
                int r0 = r4.size()
                r1 = 0
                r2 = r1
            La:
                if (r2 >= r0) goto L18
                java.lang.Object r3 = r4.get(r2)
                m1.y0 r3 = (p252m1.y0) r3
                m1.y0.a.k(r5, r3, r1, r1)
                int r2 = r2 + 1
                goto La
            L18:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    static {
            S1.h r0 = new S1.h
            r0.<init>()
            S1.C2113h.f19049a = r0
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r7, java.util.List<? extends p252m1.Z> r8, long r9) {
            r6 = this;
            java.util.ArrayList r6 = new java.util.ArrayList
            int r0 = r8.size()
            r6.<init>(r0)
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = 0
            r2 = r1
            r3 = r2
        L13:
            if (r1 >= r0) goto L31
            java.lang.Object r4 = r8.get(r1)
            m1.Z r4 = (p252m1.Z) r4
            m1.y0 r4 = r4.z(r9)
            int r5 = r4.f65019a
            int r2 = java.lang.Math.max(r2, r5)
            int r5 = r4.f65020b
            int r3 = java.lang.Math.max(r3, r5)
            r6.add(r4)
            int r1 = r1 + 1
            goto L13
        L31:
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L3f
            int r2 = O1.a.j(r9)
            int r3 = O1.a.i(r9)
        L3f:
            S1.h$a r8 = new S1.h$a
            r8.<init>(r6)
            bi.y r6 = p042bi.y.f36259a
            m1.b0 r6 = r7.G0(r2, r3, r6, r8)
            return r6
    }
}
