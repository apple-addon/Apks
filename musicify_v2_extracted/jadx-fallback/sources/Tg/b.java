package Tg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Tg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f21521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f21522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Tg.f.b f21523c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Tg.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f21524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Long f21525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Tg.f.b f21526c;

        public final Tg.b a() {
                r4 = this;
                java.lang.String r0 = ""
                boolean r1 = r0.isEmpty()
                if (r1 == 0) goto L18
                Tg.b r0 = new Tg.b
                java.lang.String r1 = r4.f21524a
                java.lang.Long r2 = r4.f21525b
                long r2 = r2.longValue()
                Tg.f$b r4 = r4.f21526c
                r0.<init>(r1, r2, r4)
                return r0
            L18:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r1 = "Missing required properties:"
                java.lang.String r0 = r1.concat(r0)
                r4.<init>(r0)
                throw r4
        }
    }

    public b(java.lang.String r1, long r2, Tg.f.b r4) {
            r0 = this;
            r0.<init>()
            r0.f21521a = r1
            r0.f21522b = r2
            r0.f21523c = r4
            return
    }

    @Override // Tg.f
    public final Tg.f.b b() {
            r0 = this;
            Tg.f$b r0 = r0.f21523c
            return r0
    }

    @Override // Tg.f
    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = r0.f21521a
            return r0
    }

    @Override // Tg.f
    public final long d() {
            r2 = this;
            long r0 = r2.f21522b
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L3
            goto L3d
        L3:
            boolean r0 = r5 instanceof Tg.f
            if (r0 == 0) goto L3f
            Tg.f r5 = (Tg.f) r5
            java.lang.String r0 = r4.f21521a
            if (r0 != 0) goto L14
            java.lang.String r0 = r5.c()
            if (r0 != 0) goto L3f
            goto L1e
        L14:
            java.lang.String r1 = r5.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L3f
        L1e:
            long r0 = r5.d()
            long r2 = r4.f21522b
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L3f
            Tg.f$b r4 = r4.f21523c
            if (r4 != 0) goto L33
            Tg.f$b r4 = r5.b()
            if (r4 != 0) goto L3f
            goto L3d
        L33:
            Tg.f$b r5 = r5.b()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L3f
        L3d:
            r4 = 1
            return r4
        L3f:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r8 = this;
            r0 = 0
            java.lang.String r1 = r8.f21521a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 1000003(0xf4243, float:1.401303E-39)
            r1 = r1 ^ r2
            int r1 = r1 * r2
            r3 = 32
            long r4 = r8.f21522b
            long r6 = r4 >>> r3
            long r3 = r6 ^ r4
            int r3 = (int) r3
            r1 = r1 ^ r3
            int r1 = r1 * r2
            Tg.f$b r8 = r8.f21523c
            if (r8 != 0) goto L20
            goto L24
        L20:
            int r0 = r8.hashCode()
        L24:
            r8 = r1 ^ r0
            return r8
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TokenResult{token="
            r0.<init>(r1)
            java.lang.String r1 = r3.f21521a
            r0.append(r1)
            java.lang.String r1 = ", tokenExpirationTimestamp="
            r0.append(r1)
            long r1 = r3.f21522b
            r0.append(r1)
            java.lang.String r1 = ", responseCode="
            r0.append(r1)
            Tg.f$b r3 = r3.f21523c
            r0.append(r3)
            java.lang.String r3 = "}"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
