package Z5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Z5.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z5.p f28154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p178i6.k f28155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Zj.i f28156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Z5.l f28157d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends wk.n {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Exception f28158b;

        @Override // wk.n, wk.I
        public final long m0(wk.C6716f r1, long r2) {
                r0 = this;
                long r0 = super.m0(r1, r2)     // Catch: java.lang.Exception -> L5
                return r0
            L5:
                r1 = move-exception
                r0.f28158b = r1
                throw r1
        }
    }

    /* JADX INFO: renamed from: Z5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0315b implements Z5.i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z5.l f28159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Zj.i f28160b;

        public C0315b(int r2, Z5.l r3) {
                r1 = this;
                r1.<init>()
                r1.f28159a = r3
                int r3 = Zj.j.f28621a
                Zj.i r3 = new Zj.i
                r0 = 0
                r3.<init>(r2, r0)
                r1.f28160b = r3
                return
        }

        @Override // Z5.i.a
        public final Z5.b a(p052c6.m r3, p178i6.k r4) {
                r2 = this;
                Z5.b r0 = new Z5.b
                Z5.p r3 = r3.f36599a
                Zj.i r1 = r2.f28160b
                Z5.l r2 = r2.f28159a
                r0.<init>(r3, r4, r1, r2)
                return r0
        }

        public final boolean equals(java.lang.Object r1) {
                r0 = this;
                boolean r0 = r1 instanceof Z5.b.C0315b
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.lang.Class<Z5.b$b> r0 = Z5.b.C0315b.class
                int r0 = r0.hashCode()
                return r0
        }
    }

    public b(Z5.p r1, p178i6.k r2, Zj.i r3, Z5.l r4) {
            r0 = this;
            r0.<init>()
            r0.f28154a = r1
            r0.f28155b = r2
            r0.f28156c = r3
            r0.f28157d = r4
            return
    }

    @Override // Z5.i
    public final java.lang.Object a(p150gi.c r7) {
            r6 = this;
            boolean r0 = r7 instanceof Z5.c
            if (r0 == 0) goto L13
            r0 = r7
            Z5.c r0 = (Z5.c) r0
            int r1 = r0.f28165e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f28165e = r1
            goto L18
        L13:
            Z5.c r0 = new Z5.c
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f28163c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f28165e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.f28161a
            Zj.e r6 = (Zj.e) r6
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L2e
            goto L73
        L2e:
            r7 = move-exception
            goto L7f
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            Zj.i r6 = r0.f28162b
            java.lang.Object r2 = r0.f28161a
            Z5.b r2 = (Z5.b) r2
            p020ai.r.b(r7)
            r7 = r6
            r6 = r2
            goto L56
        L44:
            p020ai.r.b(r7)
            r0.f28161a = r6
            Zj.i r7 = r6.f28156c
            r0.f28162b = r7
            r0.f28165e = r4
            java.lang.Object r2 = r7.c(r0)
            if (r2 != r1) goto L56
            goto L6f
        L56:
            Z5.d r2 = new Z5.d     // Catch: java.lang.Throwable -> L7d
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L7d
            r0.f28161a = r7     // Catch: java.lang.Throwable -> L7d
            r6 = 0
            r0.f28162b = r6     // Catch: java.lang.Throwable -> L7d
            r0.f28165e = r3     // Catch: java.lang.Throwable -> L7d
            ei.f r3 = p108ei.f.f57341a     // Catch: java.lang.Throwable -> L7d
            Nj.o0 r4 = new Nj.o0     // Catch: java.lang.Throwable -> L7d
            r4.<init>(r2, r6)     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r6 = Nj.C1699g.f(r3, r4, r0)     // Catch: java.lang.Throwable -> L7d
            if (r6 != r1) goto L70
        L6f:
            return r1
        L70:
            r5 = r7
            r7 = r6
            r6 = r5
        L73:
            Z5.g r7 = (Z5.g) r7     // Catch: java.lang.Throwable -> L2e
            r6.release()
            return r7
        L79:
            r5 = r7
            r7 = r6
            r6 = r5
            goto L7f
        L7d:
            r6 = move-exception
            goto L79
        L7f:
            r6.release()
            throw r7
    }
}
