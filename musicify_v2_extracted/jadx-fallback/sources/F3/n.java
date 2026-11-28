package F3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f3758j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.net.Uri f3759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f3762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.Map<java.lang.String, java.lang.String> f3763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f3764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f3765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f3766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3767i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.net.Uri f3768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f3769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3770c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f3771d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.util.Map<java.lang.String, java.lang.String> f3772e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f3773f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f3774g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public java.lang.String f3775h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f3776i;

        public final F3.n a() {
                r15 = this;
                android.net.Uri r0 = r15.f3768a
                java.lang.String r1 = "The uri must be set."
                F3.m.u(r0, r1)
                F3.n r2 = new F3.n
                android.net.Uri r3 = r15.f3768a
                long r6 = r15.f3769b
                int r4 = r15.f3770c
                byte[] r5 = r15.f3771d
                java.util.Map<java.lang.String, java.lang.String> r14 = r15.f3772e
                long r8 = r15.f3773f
                long r10 = r15.f3774g
                java.lang.String r12 = r15.f3775h
                int r13 = r15.f3776i
                r2.<init>(r3, r4, r5, r6, r8, r10, r12, r13, r14)
                return r2
        }
    }

    static {
            java.lang.String r0 = "media3.datasource"
            p509z3.x.a(r0)
            return
    }

    public n(android.net.Uri r12, int r13, byte[] r14, long r15, long r17, long r19, java.lang.String r21, int r22, java.util.Map r23) {
            r11 = this;
            r0 = r15
            r2 = r17
            r4 = r19
            r11.<init>()
            long r6 = r0 + r2
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            r7 = 0
            r10 = 1
            if (r6 < 0) goto L14
            r6 = r10
            goto L15
        L14:
            r6 = r7
        L15:
            F3.m.n(r6)
            int r6 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r6 < 0) goto L1e
            r6 = r10
            goto L1f
        L1e:
            r6 = r7
        L1f:
            F3.m.n(r6)
            int r6 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r6 > 0) goto L2c
            r8 = -1
            int r6 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r6 != 0) goto L2d
        L2c:
            r7 = r10
        L2d:
            F3.m.n(r7)
            r12.getClass()
            r11.f3759a = r12
            r11.f3760b = r0
            r11.f3761c = r13
            if (r14 == 0) goto L3f
            int r12 = r14.length
            if (r12 == 0) goto L3f
            goto L40
        L3f:
            r14 = 0
        L40:
            r11.f3762d = r14
            java.util.HashMap r12 = new java.util.HashMap
            r13 = r23
            r12.<init>(r13)
            java.util.Map r12 = java.util.Collections.unmodifiableMap(r12)
            r11.f3763e = r12
            r11.f3764f = r2
            r11.f3765g = r4
            r12 = r21
            r11.f3766h = r12
            r12 = r22
            r11.f3767i = r12
            return
    }

    public final F3.n.a a() {
            r3 = this;
            F3.n$a r0 = new F3.n$a
            r0.<init>()
            android.net.Uri r1 = r3.f3759a
            r0.f3768a = r1
            long r1 = r3.f3760b
            r0.f3769b = r1
            int r1 = r3.f3761c
            r0.f3770c = r1
            byte[] r1 = r3.f3762d
            r0.f3771d = r1
            java.util.Map<java.lang.String, java.lang.String> r1 = r3.f3763e
            r0.f3772e = r1
            long r1 = r3.f3764f
            r0.f3773f = r1
            long r1 = r3.f3765g
            r0.f3774g = r1
            java.lang.String r1 = r3.f3766h
            r0.f3775h = r1
            int r3 = r3.f3767i
            r0.f3776i = r3
            return r0
    }

    public final F3.n b(long r15, long r17) {
            r14 = this;
            r0 = 0
            int r0 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r0 != 0) goto Ld
            long r0 = r14.f3765g
            int r0 = (r0 > r17 ? 1 : (r0 == r17 ? 0 : -1))
            if (r0 != 0) goto Ld
            return r14
        Ld:
            F3.n r1 = new F3.n
            long r2 = r14.f3764f
            long r7 = r2 + r15
            java.util.Map<java.lang.String, java.lang.String> r13 = r14.f3763e
            java.lang.String r11 = r14.f3766h
            android.net.Uri r2 = r14.f3759a
            long r5 = r14.f3760b
            int r3 = r14.f3761c
            byte[] r4 = r14.f3762d
            int r12 = r14.f3767i
            r9 = r17
            r1.<init>(r2, r3, r4, r5, r7, r9, r11, r12, r13)
            return r1
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DataSpec["
            r0.<init>(r1)
            r1 = 1
            int r2 = r4.f3761c
            if (r2 == r1) goto L1e
            r1 = 2
            if (r2 == r1) goto L1b
            r1 = 3
            if (r2 != r1) goto L15
            java.lang.String r1 = "HEAD"
            goto L20
        L15:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>()
            throw r4
        L1b:
            java.lang.String r1 = "POST"
            goto L20
        L1e:
            java.lang.String r1 = "GET"
        L20:
            r0.append(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            android.net.Uri r1 = r4.f3759a
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            long r2 = r4.f3764f
            r0.append(r2)
            r0.append(r1)
            long r2 = r4.f3765g
            r0.append(r2)
            r0.append(r1)
            java.lang.String r2 = r4.f3766h
            r0.append(r2)
            r0.append(r1)
            int r4 = r4.f3767i
            java.lang.String r1 = "]"
            java.lang.String r4 = G8.m.b(r4, r1, r0)
            return r4
    }
}
