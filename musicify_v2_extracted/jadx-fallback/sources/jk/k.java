package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final jk.k f61402e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final jk.k f61403f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f61405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String[] f61406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String[] f61407d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f61408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String[] f61409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String[] f61410c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f61411d;

        public a() {
                r1 = this;
                r1.<init>()
                r0 = 1
                r1.f61408a = r0
                return
        }

        public final jk.k a() {
                r4 = this;
                jk.k r0 = new jk.k
                boolean r1 = r4.f61411d
                java.lang.String[] r2 = r4.f61409b
                java.lang.String[] r3 = r4.f61410c
                boolean r4 = r4.f61408a
                r0.<init>(r4, r1, r2, r3)
                return r0
        }

        public final void b(java.lang.String... r2) {
                r1 = this;
                java.lang.String r0 = "cipherSuites"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r0 = r1.f61408a
                if (r0 == 0) goto L1d
                int r0 = r2.length
                if (r0 == 0) goto L15
                java.lang.Object r2 = r2.clone()
                java.lang.String[] r2 = (java.lang.String[]) r2
                r1.f61409b = r2
                return
            L15:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "At least one cipher suite is required"
                r1.<init>(r2)
                throw r1
            L1d:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "no cipher suites for cleartext connections"
                r1.<init>(r2)
                throw r1
        }

        public final void c(jk.i... r6) {
                r5 = this;
                java.lang.String r0 = "cipherSuites"
                kotlin.jvm.internal.l.g(r6, r0)
                boolean r0 = r5.f61408a
                if (r0 == 0) goto L31
                java.util.ArrayList r0 = new java.util.ArrayList
                int r1 = r6.length
                r0.<init>(r1)
                int r1 = r6.length
                r2 = 0
                r3 = r2
            L12:
                if (r3 >= r1) goto L1e
                r4 = r6[r3]
                java.lang.String r4 = r4.f61401a
                r0.add(r4)
                int r3 = r3 + 1
                goto L12
            L1e:
                java.lang.String[] r6 = new java.lang.String[r2]
                java.lang.Object[] r6 = r0.toArray(r6)
                java.lang.String[] r6 = (java.lang.String[]) r6
                int r0 = r6.length
                java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r0)
                java.lang.String[] r6 = (java.lang.String[]) r6
                r5.b(r6)
                return
            L31:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r6 = "no cipher suites for cleartext connections"
                r5.<init>(r6)
                throw r5
        }

        public final void d(java.lang.String... r2) {
                r1 = this;
                java.lang.String r0 = "tlsVersions"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r0 = r1.f61408a
                if (r0 == 0) goto L1d
                int r0 = r2.length
                if (r0 == 0) goto L15
                java.lang.Object r2 = r2.clone()
                java.lang.String[] r2 = (java.lang.String[]) r2
                r1.f61410c = r2
                return
            L15:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "At least one TLS version is required"
                r1.<init>(r2)
                throw r1
            L1d:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "no TLS versions for cleartext connections"
                r1.<init>(r2)
                throw r1
        }

        public final void e(jk.H... r6) {
                r5 = this;
                boolean r0 = r5.f61408a
                if (r0 == 0) goto L2e
                java.util.ArrayList r0 = new java.util.ArrayList
                int r1 = r6.length
                r0.<init>(r1)
                int r1 = r6.length
                r2 = 0
                r3 = r2
            Ld:
                if (r3 >= r1) goto L1b
                r4 = r6[r3]
                java.lang.String r4 = r4.a()
                r0.add(r4)
                int r3 = r3 + 1
                goto Ld
            L1b:
                java.lang.String[] r6 = new java.lang.String[r2]
                java.lang.Object[] r6 = r0.toArray(r6)
                java.lang.String[] r6 = (java.lang.String[]) r6
                int r0 = r6.length
                java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r0)
                java.lang.String[] r6 = (java.lang.String[]) r6
                r5.d(r6)
                return
            L2e:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r6 = "no TLS versions for cleartext connections"
                r5.<init>(r6)
                throw r5
        }
    }

    static {
            jk.i r0 = jk.i.f61398r
            jk.i r1 = jk.i.f61399s
            jk.i r2 = jk.i.f61400t
            jk.i r3 = jk.i.l
            jk.i r4 = jk.i.f61394n
            jk.i r5 = jk.i.f61393m
            jk.i r6 = jk.i.f61395o
            jk.i r7 = jk.i.f61397q
            jk.i r8 = jk.i.f61396p
            jk.i[] r9 = new jk.i[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
            jk.i r10 = jk.i.f61391j
            jk.i r11 = jk.i.f61392k
            jk.i r12 = jk.i.f61389h
            jk.i r13 = jk.i.f61390i
            jk.i r14 = jk.i.f61387f
            jk.i r15 = jk.i.f61388g
            jk.i r16 = jk.i.f61386e
            r17 = r1
            r1 = r0
            r0 = r9
            r9 = r8
            r8 = r7
            r7 = r6
            r6 = r5
            r5 = r4
            r4 = r3
            r3 = r2
            r2 = r17
            jk.i[] r1 = new jk.i[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16}
            jk.k$a r2 = new jk.k$a
            r2.<init>()
            r3 = 9
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r3)
            jk.i[] r0 = (jk.i[]) r0
            r2.c(r0)
            jk.H r0 = jk.H.TLS_1_3
            jk.H r3 = jk.H.TLS_1_2
            jk.H[] r4 = new jk.H[]{r0, r3}
            r2.e(r4)
            boolean r4 = r2.f61408a
            java.lang.String r5 = "no TLS extensions for cleartext connections"
            if (r4 == 0) goto Lb7
            r4 = 1
            r2.f61411d = r4
            r2.a()
            jk.k$a r2 = new jk.k$a
            r2.<init>()
            r6 = 16
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r1, r6)
            jk.i[] r7 = (jk.i[]) r7
            r2.c(r7)
            jk.H[] r7 = new jk.H[]{r0, r3}
            r2.e(r7)
            boolean r7 = r2.f61408a
            if (r7 == 0) goto Lb1
            r2.f61411d = r4
            jk.k r2 = r2.a()
            jk.k.f61402e = r2
            jk.k$a r2 = new jk.k$a
            r2.<init>()
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r6)
            jk.i[] r1 = (jk.i[]) r1
            r2.c(r1)
            jk.H r1 = jk.H.TLS_1_1
            jk.H r6 = jk.H.TLS_1_0
            jk.H[] r0 = new jk.H[]{r0, r3, r1, r6}
            r2.e(r0)
            boolean r0 = r2.f61408a
            if (r0 == 0) goto Lab
            r2.f61411d = r4
            r2.a()
            jk.k r0 = new jk.k
            r1 = 0
            r2 = 0
            r0.<init>(r1, r1, r2, r2)
            jk.k.f61403f = r0
            return
        Lab:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r5)
            throw r0
        Lb1:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r5)
            throw r0
        Lb7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r5)
            throw r0
    }

    public k(boolean r1, boolean r2, java.lang.String[] r3, java.lang.String[] r4) {
            r0 = this;
            r0.<init>()
            r0.f61404a = r1
            r0.f61405b = r2
            r0.f61406c = r3
            r0.f61407d = r4
            return
    }

    public final java.util.List<jk.i> a() {
            r5 = this;
            java.lang.String[] r5 = r5.f61406c
            if (r5 == 0) goto L21
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.length
            r0.<init>(r1)
            int r1 = r5.length
            r2 = 0
        Lc:
            if (r2 >= r1) goto L1c
            r3 = r5[r2]
            jk.i$b r4 = jk.i.f61383b
            jk.i r3 = r4.b(r3)
            r0.add(r3)
            int r2 = r2 + 1
            goto Lc
        L1c:
            java.util.List r5 = p042bi.v.M0(r0)
            return r5
        L21:
            r5 = 0
            return r5
    }

    public final boolean b(javax.net.ssl.SSLSocket r4) {
            r3 = this;
            boolean r0 = r3.f61404a
            if (r0 != 0) goto L5
            goto L26
        L5:
            java.lang.String[] r0 = r3.f61407d
            if (r0 == 0) goto L16
            java.lang.String[] r1 = r4.getEnabledProtocols()
            di.b r2 = p086di.b.f56889a
            boolean r0 = kk.b.j(r0, r1, r2)
            if (r0 != 0) goto L16
            goto L26
        L16:
            java.lang.String[] r3 = r3.f61406c
            if (r3 == 0) goto L28
            java.lang.String[] r4 = r4.getEnabledCipherSuites()
            jk.i$a r0 = jk.i.f61384c
            boolean r3 = kk.b.j(r3, r4, r0)
            if (r3 != 0) goto L28
        L26:
            r3 = 0
            return r3
        L28:
            r3 = 1
            return r3
    }

    public final java.util.List<jk.H> c() {
            r5 = this;
            java.lang.String[] r5 = r5.f61407d
            if (r5 == 0) goto L24
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.length
            r0.<init>(r1)
            int r1 = r5.length
            r2 = 0
        Lc:
            if (r2 >= r1) goto L1f
            r3 = r5[r2]
            jk.H$a r4 = jk.H.Companion
            r4.getClass()
            jk.H r3 = jk.H.a.a(r3)
            r0.add(r3)
            int r2 = r2 + 1
            goto Lc
        L1f:
            java.util.List r5 = p042bi.v.M0(r0)
            return r5
        L24:
            r5 = 0
            return r5
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof jk.k
            if (r0 != 0) goto L5
            goto L2f
        L5:
            if (r3 != r2) goto L8
            goto L31
        L8:
            jk.k r3 = (jk.k) r3
            boolean r0 = r3.f61404a
            boolean r1 = r2.f61404a
            if (r1 == r0) goto L11
            goto L2f
        L11:
            if (r1 == 0) goto L31
            java.lang.String[] r0 = r2.f61406c
            java.lang.String[] r1 = r3.f61406c
            boolean r0 = java.util.Arrays.equals(r0, r1)
            if (r0 != 0) goto L1e
            goto L2f
        L1e:
            java.lang.String[] r0 = r2.f61407d
            java.lang.String[] r1 = r3.f61407d
            boolean r0 = java.util.Arrays.equals(r0, r1)
            if (r0 != 0) goto L29
            goto L2f
        L29:
            boolean r2 = r2.f61405b
            boolean r3 = r3.f61405b
            if (r2 == r3) goto L31
        L2f:
            r2 = 0
            return r2
        L31:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f61404a
            if (r0 == 0) goto L25
            r0 = 0
            java.lang.String[] r1 = r3.f61406c
            if (r1 == 0) goto Le
            int r1 = java.util.Arrays.hashCode(r1)
            goto Lf
        Le:
            r1 = r0
        Lf:
            r2 = 527(0x20f, float:7.38E-43)
            int r2 = r2 + r1
            int r2 = r2 * 31
            java.lang.String[] r1 = r3.f61407d
            if (r1 == 0) goto L1c
            int r0 = java.util.Arrays.hashCode(r1)
        L1c:
            int r2 = r2 + r0
            int r2 = r2 * 31
            boolean r3 = r3.f61405b
            r3 = r3 ^ 1
            int r2 = r2 + r3
            return r2
        L25:
            r3 = 17
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            boolean r0 = r3.f61404a
            if (r0 != 0) goto L7
            java.lang.String r3 = "ConnectionSpec()"
            return r3
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ConnectionSpec(cipherSuites="
            r0.<init>(r1)
            java.util.List r1 = r3.a()
            java.lang.String r2 = "[all enabled]"
            java.lang.String r1 = java.util.Objects.toString(r1, r2)
            r0.append(r1)
            java.lang.String r1 = ", tlsVersions="
            r0.append(r1)
            java.util.List r1 = r3.c()
            java.lang.String r1 = java.util.Objects.toString(r1, r2)
            r0.append(r1)
            java.lang.String r1 = ", supportsTlsExtensions="
            r0.append(r1)
            boolean r3 = r3.f61405b
            r1 = 41
            java.lang.String r3 = I8.a.a(r0, r3, r1)
            return r3
    }
}
