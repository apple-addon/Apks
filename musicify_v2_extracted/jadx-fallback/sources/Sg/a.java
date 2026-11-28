package Sg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Sg.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f20626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Sg.c.a f20627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f20628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f20629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f20630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f20631g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f20632h;

    /* JADX INFO: renamed from: Sg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0206a extends Sg.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f20633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Sg.c.a f20634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f20635c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.String f20636d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.lang.Long f20637e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.lang.Long f20638f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.lang.String f20639g;

        public final Sg.a a() {
                r12 = this;
                Sg.c$a r0 = r12.f20634b
                if (r0 != 0) goto L7
                java.lang.String r0 = " registrationStatus"
                goto L9
            L7:
                java.lang.String r0 = ""
            L9:
                java.lang.Long r1 = r12.f20637e
                if (r1 != 0) goto L13
                java.lang.String r1 = " expiresInSecs"
                java.lang.String r0 = r0.concat(r1)
            L13:
                boolean r1 = r0.isEmpty()
                if (r1 == 0) goto L35
                Sg.a r2 = new Sg.a
                java.lang.String r3 = r12.f20633a
                Sg.c$a r4 = r12.f20634b
                java.lang.String r5 = r12.f20635c
                java.lang.String r6 = r12.f20636d
                java.lang.Long r0 = r12.f20637e
                long r7 = r0.longValue()
                java.lang.Long r0 = r12.f20638f
                long r9 = r0.longValue()
                java.lang.String r11 = r12.f20639g
                r2.<init>(r3, r4, r5, r6, r7, r9, r11)
                return r2
            L35:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r1 = "Missing required properties:"
                java.lang.String r0 = r1.concat(r0)
                r12.<init>(r0)
                throw r12
        }

        public final Sg.a.C0206a b(Sg.c.a r1) {
                r0 = this;
                if (r1 == 0) goto L5
                r0.f20634b = r1
                return r0
            L5:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "Null registrationStatus"
                r0.<init>(r1)
                throw r0
        }
    }

    public a(java.lang.String r1, Sg.c.a r2, java.lang.String r3, java.lang.String r4, long r5, long r7, java.lang.String r9) {
            r0 = this;
            r0.<init>()
            r0.f20626b = r1
            r0.f20627c = r2
            r0.f20628d = r3
            r0.f20629e = r4
            r0.f20630f = r5
            r0.f20631g = r7
            r0.f20632h = r9
            return
    }

    @Override // Sg.d
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f20628d
            return r0
    }

    @Override // Sg.d
    public final long b() {
            r2 = this;
            long r0 = r2.f20630f
            return r0
    }

    @Override // Sg.d
    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = r0.f20626b
            return r0
    }

    @Override // Sg.d
    public final java.lang.String d() {
            r0 = this;
            java.lang.String r0 = r0.f20632h
            return r0
    }

    @Override // Sg.d
    public final java.lang.String e() {
            r0 = this;
            java.lang.String r0 = r0.f20629e
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L4
            goto L7e
        L4:
            boolean r0 = r5 instanceof Sg.d
            if (r0 == 0) goto L80
            Sg.d r5 = (Sg.d) r5
            java.lang.String r0 = r4.f20626b
            if (r0 != 0) goto L15
            java.lang.String r0 = r5.c()
            if (r0 != 0) goto L80
            goto L1f
        L15:
            java.lang.String r1 = r5.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L80
        L1f:
            Sg.c$a r0 = r5.f()
            Sg.c$a r1 = r4.f20627c
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L80
            java.lang.String r0 = r4.f20628d
            if (r0 != 0) goto L36
            java.lang.String r0 = r5.a()
            if (r0 != 0) goto L80
            goto L40
        L36:
            java.lang.String r1 = r5.a()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L80
        L40:
            java.lang.String r0 = r4.f20629e
            if (r0 != 0) goto L4b
            java.lang.String r0 = r5.e()
            if (r0 != 0) goto L80
            goto L55
        L4b:
            java.lang.String r1 = r5.e()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L80
        L55:
            long r0 = r4.f20630f
            long r2 = r5.b()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L80
            long r0 = r4.f20631g
            long r2 = r5.g()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L80
            java.lang.String r4 = r4.f20632h
            if (r4 != 0) goto L74
            java.lang.String r4 = r5.d()
            if (r4 != 0) goto L80
            goto L7e
        L74:
            java.lang.String r5 = r5.d()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L80
        L7e:
            r4 = 1
            return r4
        L80:
            r4 = 0
            return r4
    }

    @Override // Sg.d
    public final Sg.c.a f() {
            r0 = this;
            Sg.c$a r0 = r0.f20627c
            return r0
    }

    @Override // Sg.d
    public final long g() {
            r2 = this;
            long r0 = r2.f20631g
            return r0
    }

    public final Sg.a.C0206a h() {
            r3 = this;
            Sg.a$a r0 = new Sg.a$a
            r0.<init>()
            java.lang.String r1 = r3.f20626b
            r0.f20633a = r1
            Sg.c$a r1 = r3.f20627c
            r0.f20634b = r1
            java.lang.String r1 = r3.f20628d
            r0.f20635c = r1
            java.lang.String r1 = r3.f20629e
            r0.f20636d = r1
            long r1 = r3.f20630f
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r0.f20637e = r1
            long r1 = r3.f20631g
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r0.f20638f = r1
            java.lang.String r3 = r3.f20632h
            r0.f20639g = r3
            return r0
    }

    public final int hashCode() {
            r8 = this;
            r0 = 0
            java.lang.String r1 = r8.f20626b
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 1000003(0xf4243, float:1.401303E-39)
            r1 = r1 ^ r2
            int r1 = r1 * r2
            Sg.c$a r3 = r8.f20627c
            int r3 = r3.hashCode()
            r1 = r1 ^ r3
            int r1 = r1 * r2
            java.lang.String r3 = r8.f20628d
            if (r3 != 0) goto L1e
            r3 = r0
            goto L22
        L1e:
            int r3 = r3.hashCode()
        L22:
            r1 = r1 ^ r3
            int r1 = r1 * r2
            java.lang.String r3 = r8.f20629e
            if (r3 != 0) goto L2a
            r3 = r0
            goto L2e
        L2a:
            int r3 = r3.hashCode()
        L2e:
            r1 = r1 ^ r3
            int r1 = r1 * r2
            long r3 = r8.f20630f
            r5 = 32
            long r6 = r3 >>> r5
            long r3 = r3 ^ r6
            int r3 = (int) r3
            r1 = r1 ^ r3
            int r1 = r1 * r2
            long r3 = r8.f20631g
            long r5 = r3 >>> r5
            long r3 = r3 ^ r5
            int r3 = (int) r3
            r1 = r1 ^ r3
            int r1 = r1 * r2
            java.lang.String r8 = r8.f20632h
            if (r8 != 0) goto L47
            goto L4b
        L47:
            int r0 = r8.hashCode()
        L4b:
            r8 = r1 ^ r0
            return r8
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PersistedInstallationEntry{firebaseInstallationId="
            r0.<init>(r1)
            java.lang.String r1 = r3.f20626b
            r0.append(r1)
            java.lang.String r1 = ", registrationStatus="
            r0.append(r1)
            Sg.c$a r1 = r3.f20627c
            r0.append(r1)
            java.lang.String r1 = ", authToken="
            r0.append(r1)
            java.lang.String r1 = r3.f20628d
            r0.append(r1)
            java.lang.String r1 = ", refreshToken="
            r0.append(r1)
            java.lang.String r1 = r3.f20629e
            r0.append(r1)
            java.lang.String r1 = ", expiresInSecs="
            r0.append(r1)
            long r1 = r3.f20630f
            r0.append(r1)
            java.lang.String r1 = ", tokenCreationEpochInSecs="
            r0.append(r1)
            long r1 = r3.f20631g
            r0.append(r1)
            java.lang.String r1 = ", fisError="
            r0.append(r1)
            java.lang.String r3 = r3.f20632h
            java.lang.String r1 = "}"
            java.lang.String r3 = J3.B.a(r0, r3, r1)
            return r3
    }
}
