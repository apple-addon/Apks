package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends Hd.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f6248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Integer f6249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Hd.o f6250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f6251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.HashMap f6253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.Integer f6254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f6255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f6256i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f6257j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Hd.p.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f6258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Integer f6259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Hd.o f6260c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.Long f6261d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.lang.Long f6262e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.util.HashMap f6263f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.lang.Integer f6264g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public java.lang.String f6265h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public byte[] f6266i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public byte[] f6267j;

        public final Hd.j b() {
                r15 = this;
                java.lang.String r0 = r15.f6258a
                if (r0 != 0) goto L7
                java.lang.String r0 = " transportName"
                goto L9
            L7:
                java.lang.String r0 = ""
            L9:
                Hd.o r1 = r15.f6260c
                if (r1 != 0) goto L13
                java.lang.String r1 = " encodedPayload"
                java.lang.String r0 = r0.concat(r1)
            L13:
                java.lang.Long r1 = r15.f6261d
                if (r1 != 0) goto L1d
                java.lang.String r1 = " eventMillis"
                java.lang.String r0 = A.c.d(r0, r1)
            L1d:
                java.lang.Long r1 = r15.f6262e
                if (r1 != 0) goto L27
                java.lang.String r1 = " uptimeMillis"
                java.lang.String r0 = A.c.d(r0, r1)
            L27:
                java.util.HashMap r1 = r15.f6263f
                if (r1 != 0) goto L31
                java.lang.String r1 = " autoMetadata"
                java.lang.String r0 = A.c.d(r0, r1)
            L31:
                boolean r1 = r0.isEmpty()
                if (r1 == 0) goto L59
                Hd.j r2 = new Hd.j
                java.lang.String r3 = r15.f6258a
                java.lang.Integer r4 = r15.f6259b
                Hd.o r5 = r15.f6260c
                java.lang.Long r0 = r15.f6261d
                long r6 = r0.longValue()
                java.lang.Long r0 = r15.f6262e
                long r8 = r0.longValue()
                java.util.HashMap r10 = r15.f6263f
                java.lang.Integer r11 = r15.f6264g
                java.lang.String r12 = r15.f6265h
                byte[] r13 = r15.f6266i
                byte[] r14 = r15.f6267j
                r2.<init>(r3, r4, r5, r6, r8, r10, r11, r12, r13, r14)
                return r2
            L59:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r1 = "Missing required properties:"
                java.lang.String r0 = r1.concat(r0)
                r15.<init>(r0)
                throw r15
        }
    }

    public j() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public j(java.lang.String r1, java.lang.Integer r2, Hd.o r3, long r4, long r6, java.util.HashMap r8, java.lang.Integer r9, java.lang.String r10, byte[] r11, byte[] r12) {
            r0 = this;
            r0.<init>()
            r0.f6248a = r1
            r0.f6249b = r2
            r0.f6250c = r3
            r0.f6251d = r4
            r0.f6252e = r6
            r0.f6253f = r8
            r0.f6254g = r9
            r0.f6255h = r10
            r0.f6256i = r11
            r0.f6257j = r12
            return
    }

    @Override // Hd.p
    public final java.util.Map<java.lang.String, java.lang.String> b() {
            r0 = this;
            java.util.HashMap r0 = r0.f6253f
            return r0
    }

    @Override // Hd.p
    public final java.lang.Integer c() {
            r0 = this;
            java.lang.Integer r0 = r0.f6249b
            return r0
    }

    @Override // Hd.p
    public final Hd.o d() {
            r0 = this;
            Hd.o r0 = r0.f6250c
            return r0
    }

    @Override // Hd.p
    public final long e() {
            r2 = this;
            long r0 = r2.f6251d
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L4
            goto Laa
        L4:
            boolean r0 = r5 instanceof Hd.p
            if (r0 == 0) goto Lac
            Hd.p r5 = (Hd.p) r5
            java.lang.String r0 = r5.k()
            java.lang.String r1 = r4.f6248a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lac
            java.lang.Integer r0 = r4.f6249b
            if (r0 != 0) goto L21
            java.lang.Integer r0 = r5.c()
            if (r0 != 0) goto Lac
            goto L2b
        L21:
            java.lang.Integer r1 = r5.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lac
        L2b:
            Hd.o r0 = r4.f6250c
            Hd.o r1 = r5.d()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lac
            long r0 = r4.f6251d
            long r2 = r5.e()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Lac
            long r0 = r4.f6252e
            long r2 = r5.l()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Lac
            java.util.HashMap r0 = r4.f6253f
            java.util.Map r1 = r5.b()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lac
            java.lang.Integer r0 = r4.f6254g
            if (r0 != 0) goto L62
            java.lang.Integer r0 = r5.i()
            if (r0 != 0) goto Lac
            goto L6c
        L62:
            java.lang.Integer r1 = r5.i()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lac
        L6c:
            java.lang.String r0 = r4.f6255h
            if (r0 != 0) goto L77
            java.lang.String r0 = r5.j()
            if (r0 != 0) goto Lac
            goto L81
        L77:
            java.lang.String r1 = r5.j()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lac
        L81:
            boolean r0 = r5 instanceof Hd.j
            if (r0 == 0) goto L8b
            r1 = r5
            Hd.j r1 = (Hd.j) r1
            byte[] r1 = r1.f6256i
            goto L8f
        L8b:
            byte[] r1 = r5.f()
        L8f:
            byte[] r2 = r4.f6256i
            boolean r1 = java.util.Arrays.equals(r2, r1)
            if (r1 == 0) goto Lac
            if (r0 == 0) goto L9e
            Hd.j r5 = (Hd.j) r5
            byte[] r5 = r5.f6257j
            goto La2
        L9e:
            byte[] r5 = r5.g()
        La2:
            byte[] r4 = r4.f6257j
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto Lac
        Laa:
            r4 = 1
            return r4
        Lac:
            r4 = 0
            return r4
    }

    @Override // Hd.p
    public final byte[] f() {
            r0 = this;
            byte[] r0 = r0.f6256i
            return r0
    }

    @Override // Hd.p
    public final byte[] g() {
            r0 = this;
            byte[] r0 = r0.f6257j
            return r0
    }

    public final int hashCode() {
            r8 = this;
            java.lang.String r0 = r8.f6248a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            r2 = 0
            java.lang.Integer r3 = r8.f6249b
            if (r3 != 0) goto L12
            r3 = r2
            goto L16
        L12:
            int r3 = r3.hashCode()
        L16:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            Hd.o r3 = r8.f6250c
            int r3 = r3.hashCode()
            r0 = r0 ^ r3
            int r0 = r0 * r1
            long r3 = r8.f6251d
            r5 = 32
            long r6 = r3 >>> r5
            long r3 = r3 ^ r6
            int r3 = (int) r3
            r0 = r0 ^ r3
            int r0 = r0 * r1
            long r3 = r8.f6252e
            long r5 = r3 >>> r5
            long r3 = r3 ^ r5
            int r3 = (int) r3
            r0 = r0 ^ r3
            int r0 = r0 * r1
            java.util.HashMap r3 = r8.f6253f
            int r3 = r3.hashCode()
            r0 = r0 ^ r3
            int r0 = r0 * r1
            java.lang.Integer r3 = r8.f6254g
            if (r3 != 0) goto L40
            r3 = r2
            goto L44
        L40:
            int r3 = r3.hashCode()
        L44:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            java.lang.String r3 = r8.f6255h
            if (r3 != 0) goto L4b
            goto L4f
        L4b:
            int r2 = r3.hashCode()
        L4f:
            r0 = r0 ^ r2
            int r0 = r0 * r1
            byte[] r2 = r8.f6256i
            int r2 = java.util.Arrays.hashCode(r2)
            r0 = r0 ^ r2
            int r0 = r0 * r1
            byte[] r8 = r8.f6257j
            int r8 = java.util.Arrays.hashCode(r8)
            r8 = r8 ^ r0
            return r8
    }

    @Override // Hd.p
    public final java.lang.Integer i() {
            r0 = this;
            java.lang.Integer r0 = r0.f6254g
            return r0
    }

    @Override // Hd.p
    public final java.lang.String j() {
            r0 = this;
            java.lang.String r0 = r0.f6255h
            return r0
    }

    @Override // Hd.p
    public final java.lang.String k() {
            r0 = this;
            java.lang.String r0 = r0.f6248a
            return r0
    }

    @Override // Hd.p
    public final long l() {
            r2 = this;
            long r0 = r2.f6252e
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EventInternal{transportName="
            r0.<init>(r1)
            java.lang.String r1 = r3.f6248a
            r0.append(r1)
            java.lang.String r1 = ", code="
            r0.append(r1)
            java.lang.Integer r1 = r3.f6249b
            r0.append(r1)
            java.lang.String r1 = ", encodedPayload="
            r0.append(r1)
            Hd.o r1 = r3.f6250c
            r0.append(r1)
            java.lang.String r1 = ", eventMillis="
            r0.append(r1)
            long r1 = r3.f6251d
            r0.append(r1)
            java.lang.String r1 = ", uptimeMillis="
            r0.append(r1)
            long r1 = r3.f6252e
            r0.append(r1)
            java.lang.String r1 = ", autoMetadata="
            r0.append(r1)
            java.util.HashMap r1 = r3.f6253f
            r0.append(r1)
            java.lang.String r1 = ", productId="
            r0.append(r1)
            java.lang.Integer r1 = r3.f6254g
            r0.append(r1)
            java.lang.String r1 = ", pseudonymousId="
            r0.append(r1)
            java.lang.String r1 = r3.f6255h
            r0.append(r1)
            java.lang.String r1 = ", experimentIdsClear="
            r0.append(r1)
            byte[] r1 = r3.f6256i
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            java.lang.String r1 = ", experimentIdsEncrypted="
            r0.append(r1)
            byte[] r3 = r3.f6257j
            java.lang.String r3 = java.util.Arrays.toString(r3)
            r0.append(r3)
            java.lang.String r3 = "}"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
