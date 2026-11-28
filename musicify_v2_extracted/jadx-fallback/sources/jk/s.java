package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk.H f61443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jk.i f61444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<java.security.cert.Certificate> f61445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p020ai.t f61446d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: jk.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0733a extends kotlin.jvm.internal.n implements p308oi.a<java.util.List<? extends java.security.cert.Certificate>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ java.util.List<java.security.cert.Certificate> f61447a;

            public C0733a(java.util.List<? extends java.security.cert.Certificate> r1) {
                    r0 = this;
                    r0.f61447a = r1
                    r1 = 0
                    r0.<init>(r1)
                    return
            }

            @Override // p308oi.a
            public final java.util.List<? extends java.security.cert.Certificate> invoke() {
                    r0 = this;
                    java.util.List<java.security.cert.Certificate> r0 = r0.f61447a
                    return r0
            }
        }

        public static jk.s a(javax.net.ssl.SSLSession r5) throws java.io.IOException {
                bi.x r0 = p042bi.x.f36258a
                java.lang.String r1 = r5.getCipherSuite()
                if (r1 == 0) goto L7e
                java.lang.String r2 = "TLS_NULL_WITH_NULL_NULL"
                boolean r2 = r1.equals(r2)
                if (r2 == 0) goto L12
                r2 = 1
                goto L18
            L12:
                java.lang.String r2 = "SSL_NULL_WITH_NULL_NULL"
                boolean r2 = r1.equals(r2)
            L18:
                if (r2 != 0) goto L72
                jk.i$b r2 = jk.i.f61383b
                jk.i r1 = r2.b(r1)
                java.lang.String r2 = r5.getProtocol()
                if (r2 == 0) goto L6a
                java.lang.String r3 = "NONE"
                boolean r3 = r3.equals(r2)
                if (r3 != 0) goto L62
                jk.H$a r3 = jk.H.Companion
                r3.getClass()
                jk.H r2 = jk.H.a.a(r2)
                java.security.cert.Certificate[] r3 = r5.getPeerCertificates()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L47
                if (r3 == 0) goto L47
                int r4 = r3.length     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L47
                java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L47
                java.util.List r3 = kk.b.l(r3)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L47
                goto L48
            L47:
                r3 = r0
            L48:
                jk.s r4 = new jk.s
                java.security.cert.Certificate[] r5 = r5.getLocalCertificates()
                if (r5 == 0) goto L59
                int r0 = r5.length
                java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r0)
                java.util.List r0 = kk.b.l(r5)
            L59:
                jk.s$a$a r5 = new jk.s$a$a
                r5.<init>(r3)
                r4.<init>(r2, r1, r0, r5)
                return r4
            L62:
                java.io.IOException r5 = new java.io.IOException
                java.lang.String r0 = "tlsVersion == NONE"
                r5.<init>(r0)
                throw r5
            L6a:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "tlsVersion == null"
                r5.<init>(r0)
                throw r5
            L72:
                java.io.IOException r5 = new java.io.IOException
                java.lang.String r0 = "cipherSuite == "
                java.lang.String r0 = r0.concat(r1)
                r5.<init>(r0)
                throw r5
            L7e:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "cipherSuite == null"
                r5.<init>(r0)
                throw r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<java.util.List<? extends java.security.cert.Certificate>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.n f61448a;

        public b(p308oi.a<? extends java.util.List<? extends java.security.cert.Certificate>> r1) {
                r0 = this;
                kotlin.jvm.internal.n r1 = (kotlin.jvm.internal.n) r1
                r0.f61448a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final java.util.List<? extends java.security.cert.Certificate> invoke() {
                r0 = this;
                kotlin.jvm.internal.n r0 = r0.f61448a     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L9
                java.lang.Object r0 = r0.invoke()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L9
                java.util.List r0 = (java.util.List) r0     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L9
                return r0
            L9:
                bi.x r0 = p042bi.x.f36258a
                return r0
        }
    }

    public s(jk.H r2, jk.i r3, java.util.List<? extends java.security.cert.Certificate> r4, p308oi.a<? extends java.util.List<? extends java.security.cert.Certificate>> r5) {
            r1 = this;
            java.lang.String r0 = "tlsVersion"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f61443a = r2
            r1.f61444b = r3
            r1.f61445c = r4
            jk.s$b r2 = new jk.s$b
            r2.<init>(r5)
            ai.t r2 = p020ai.l.b(r2)
            r1.f61446d = r2
            return
    }

    public final java.util.List<java.security.cert.Certificate> a() {
            r0 = this;
            ai.t r0 = r0.f61446d
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof jk.s
            if (r0 == 0) goto L30
            jk.s r3 = (jk.s) r3
            jk.H r0 = r3.f61443a
            jk.H r1 = r2.f61443a
            if (r0 != r1) goto L30
            jk.i r0 = r3.f61444b
            jk.i r1 = r2.f61444b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L30
            java.util.List r0 = r3.a()
            java.util.List r1 = r2.a()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L30
            java.util.List<java.security.cert.Certificate> r3 = r3.f61445c
            java.util.List<java.security.cert.Certificate> r2 = r2.f61445c
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 == 0) goto L30
            r2 = 1
            return r2
        L30:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            jk.H r0 = r2.f61443a
            int r0 = r0.hashCode()
            int r0 = r0 + 527
            int r0 = r0 * 31
            jk.i r1 = r2.f61444b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.util.List r0 = r2.a()
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.List<java.security.cert.Certificate> r2 = r2.f61445c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r6 = this;
            java.util.List r0 = r6.a()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r3 = p042bi.p.A(r0, r2)
            r1.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L15:
            boolean r3 = r0.hasNext()
            java.lang.String r4 = "type"
            if (r3 == 0) goto L3d
            java.lang.Object r3 = r0.next()
            java.security.cert.Certificate r3 = (java.security.cert.Certificate) r3
            boolean r5 = r3 instanceof java.security.cert.X509Certificate
            if (r5 == 0) goto L32
            java.security.cert.X509Certificate r3 = (java.security.cert.X509Certificate) r3
            java.security.Principal r3 = r3.getSubjectDN()
            java.lang.String r3 = r3.toString()
            goto L39
        L32:
            java.lang.String r3 = r3.getType()
            kotlin.jvm.internal.l.f(r3, r4)
        L39:
            r1.add(r3)
            goto L15
        L3d:
            java.lang.String r0 = r1.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Handshake{tlsVersion="
            r1.<init>(r3)
            jk.H r3 = r6.f61443a
            r1.append(r3)
            java.lang.String r3 = " cipherSuite="
            r1.append(r3)
            jk.i r3 = r6.f61444b
            r1.append(r3)
            java.lang.String r3 = " peerCertificates="
            r1.append(r3)
            r1.append(r0)
            java.lang.String r0 = " localCertificates="
            r1.append(r0)
            java.util.List<java.security.cert.Certificate> r6 = r6.f61445c
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = p042bi.p.A(r6, r2)
            r0.<init>(r2)
            java.util.Iterator r6 = r6.iterator()
        L75:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L9b
            java.lang.Object r2 = r6.next()
            java.security.cert.Certificate r2 = (java.security.cert.Certificate) r2
            boolean r3 = r2 instanceof java.security.cert.X509Certificate
            if (r3 == 0) goto L90
            java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2
            java.security.Principal r2 = r2.getSubjectDN()
            java.lang.String r2 = r2.toString()
            goto L97
        L90:
            java.lang.String r2 = r2.getType()
            kotlin.jvm.internal.l.f(r2, r4)
        L97:
            r0.add(r2)
            goto L75
        L9b:
            r1.append(r0)
            r6 = 125(0x7d, float:1.75E-43)
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            return r6
    }
}
