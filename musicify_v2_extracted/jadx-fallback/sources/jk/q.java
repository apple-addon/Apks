package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends jk.C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final jk.w f61437c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<java.lang.String> f61438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<java.lang.String> f61439b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f61440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f61441b;

        public a() {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f61440a = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f61441b = r0
                return
        }
    }

    static {
            java.util.regex.Pattern r0 = jk.w.f61470e
            java.lang.String r0 = "application/x-www-form-urlencoded"
            jk.w r0 = jk.w.a.a(r0)
            jk.q.f61437c = r0
            return
    }

    public q(java.util.ArrayList r2, java.util.ArrayList r3) {
            r1 = this;
            java.lang.String r0 = "encodedNames"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "encodedValues"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            java.util.List r2 = kk.b.x(r2)
            r1.f61438a = r2
            java.util.List r2 = kk.b.x(r3)
            r1.f61439b = r2
            return
    }

    @Override // jk.C
    public final long a() {
            r2 = this;
            r0 = 0
            r1 = 1
            long r0 = r2.d(r0, r1)
            return r0
    }

    @Override // jk.C
    public final jk.w b() {
            r0 = this;
            jk.w r0 = jk.q.f61437c
            return r0
    }

    @Override // jk.C
    public final void c(wk.InterfaceC6717g r2) throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.d(r2, r0)
            return
    }

    public final long d(wk.InterfaceC6717g r5, boolean r6) {
            r4 = this;
            if (r6 == 0) goto L8
            wk.f r5 = new wk.f
            r5.<init>()
            goto Lf
        L8:
            kotlin.jvm.internal.l.d(r5)
            wk.f r5 = r5.g()
        Lf:
            java.util.List<java.lang.String> r0 = r4.f61438a
            int r1 = r0.size()
            r2 = 0
        L16:
            if (r2 >= r1) goto L3b
            if (r2 <= 0) goto L1f
            r3 = 38
            r5.o0(r3)
        L1f:
            java.lang.Object r3 = r0.get(r2)
            java.lang.String r3 = (java.lang.String) r3
            r5.M0(r3)
            r3 = 61
            r5.o0(r3)
            java.util.List<java.lang.String> r3 = r4.f61439b
            java.lang.Object r3 = r3.get(r2)
            java.lang.String r3 = (java.lang.String) r3
            r5.M0(r3)
            int r2 = r2 + 1
            goto L16
        L3b:
            if (r6 == 0) goto L43
            long r0 = r5.f82414b
            r5.a()
            return r0
        L43:
            r4 = 0
            return r4
    }
}
