package sk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends sk.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f75805d = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.security.Provider f75806c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static boolean a() {
                org.conscrypt.Conscrypt$Version r0 = org.conscrypt.Conscrypt.version()
                int r1 = r0.major()
                r2 = 2
                r3 = 1
                if (r1 == r2) goto L13
                int r0 = r0.major()
                if (r0 <= r2) goto L27
                goto L26
            L13:
                int r1 = r0.minor()
                if (r1 == r3) goto L20
                int r0 = r0.minor()
                if (r0 <= r3) goto L27
                goto L26
            L20:
                int r0 = r0.patch()
                if (r0 < 0) goto L27
            L26:
                return r3
            L27:
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements org.conscrypt.ConscryptHostnameVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final sk.d.b f75807a = null;

        static {
                sk.d$b r0 = new sk.d$b
                r0.<init>()
                sk.d.b.f75807a = r0
                return
        }
    }

    static {
            r0 = 0
            java.lang.String r1 = "org.conscrypt.Conscrypt$Version"
            java.lang.Class<sk.d$a> r2 = sk.d.a.class
            java.lang.ClassLoader r2 = r2.getClassLoader()     // Catch: java.lang.Throwable -> L19
            java.lang.Class.forName(r1, r0, r2)     // Catch: java.lang.Throwable -> L19
            boolean r1 = org.conscrypt.Conscrypt.isAvailable()     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L19
            boolean r1 = sk.d.a.a()     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L19
            r0 = 1
        L19:
            sk.d.f75805d = r0
            return
    }

    public d() {
            r2 = this;
            r2.<init>()
            java.security.Provider r0 = org.conscrypt.Conscrypt.newProvider()
            java.lang.String r1 = "newProvider()"
            kotlin.jvm.internal.l.f(r0, r1)
            r2.f75806c = r0
            return
    }

    @Override // sk.h
    public final void d(javax.net.ssl.SSLSocket r3, java.lang.String r4, java.util.List<jk.z> r5) {
            r2 = this;
            java.lang.String r2 = "protocols"
            kotlin.jvm.internal.l.g(r5, r2)
            boolean r2 = org.conscrypt.Conscrypt.isConscrypt(r3)
            if (r2 == 0) goto L5e
            r2 = 1
            org.conscrypt.Conscrypt.setUseSessionTickets(r3, r2)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r4 = r5.iterator()
        L1a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L2f
            java.lang.Object r5 = r4.next()
            r0 = r5
            jk.z r0 = (jk.z) r0
            jk.z r1 = jk.z.HTTP_1_0
            if (r0 == r1) goto L1a
            r2.add(r5)
            goto L1a
        L2f:
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 10
            int r5 = p042bi.p.A(r2, r5)
            r4.<init>(r5)
            java.util.Iterator r2 = r2.iterator()
        L3e:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L52
            java.lang.Object r5 = r2.next()
            jk.z r5 = (jk.z) r5
            java.lang.String r5 = r5.toString()
            r4.add(r5)
            goto L3e
        L52:
            r2 = 0
            java.lang.String[] r2 = new java.lang.String[r2]
            java.lang.Object[] r2 = r4.toArray(r2)
            java.lang.String[] r2 = (java.lang.String[]) r2
            org.conscrypt.Conscrypt.setApplicationProtocols(r3, r2)
        L5e:
            return
    }

    @Override // sk.h
    public final java.lang.String e(javax.net.ssl.SSLSocket r1) {
            r0 = this;
            boolean r0 = org.conscrypt.Conscrypt.isConscrypt(r1)
            if (r0 == 0) goto Lb
            java.lang.String r0 = org.conscrypt.Conscrypt.getApplicationProtocol(r1)
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // sk.h
    public final javax.net.ssl.SSLContext h() {
            r1 = this;
            java.lang.String r0 = "TLS"
            java.security.Provider r1 = r1.f75806c
            javax.net.ssl.SSLContext r1 = javax.net.ssl.SSLContext.getInstance(r0, r1)
            java.lang.String r0 = "getInstance(\"TLS\", provider)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // sk.h
    public final javax.net.ssl.SSLSocketFactory i(javax.net.ssl.X509TrustManager r4) {
            r3 = this;
            javax.net.ssl.SSLContext r3 = r3.h()
            r0 = 0
            r1 = 1
            javax.net.ssl.TrustManager[] r1 = new javax.net.ssl.TrustManager[r1]
            r2 = 0
            r1[r2] = r4
            r3.init(r0, r1, r0)
            javax.net.ssl.SSLSocketFactory r3 = r3.getSocketFactory()
            java.lang.String r4 = "newSSLContext().apply {\n…null)\n    }.socketFactory"
            kotlin.jvm.internal.l.f(r3, r4)
            return r3
    }

    @Override // sk.h
    public final javax.net.ssl.X509TrustManager j() {
            r2 = this;
            java.lang.String r2 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm()
            javax.net.ssl.TrustManagerFactory r2 = javax.net.ssl.TrustManagerFactory.getInstance(r2)
            r0 = 0
            r2.init(r0)
            javax.net.ssl.TrustManager[] r2 = r2.getTrustManagers()
            kotlin.jvm.internal.l.d(r2)
            int r0 = r2.length
            r1 = 1
            if (r0 != r1) goto L2d
            r0 = 0
            r0 = r2[r0]
            boolean r1 = r0 instanceof javax.net.ssl.X509TrustManager
            if (r1 == 0) goto L2d
            java.lang.String r2 = "null cannot be cast to non-null type javax.net.ssl.X509TrustManager"
            kotlin.jvm.internal.l.e(r0, r2)
            javax.net.ssl.X509TrustManager r0 = (javax.net.ssl.X509TrustManager) r0
            sk.d$b r2 = sk.d.b.f75807a
            org.conscrypt.ConscryptHostnameVerifier r2 = (org.conscrypt.ConscryptHostnameVerifier) r2
            org.conscrypt.Conscrypt.setHostnameVerifier(r0, r2)
            return r0
        L2d:
            java.lang.String r2 = java.util.Arrays.toString(r2)
            java.lang.String r0 = "toString(this)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.String r0 = "Unexpected default trust managers: "
            java.lang.String r2 = r0.concat(r2)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
    }
}
