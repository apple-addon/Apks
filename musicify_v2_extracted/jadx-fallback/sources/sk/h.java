package sk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile sk.h f75819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.logging.Logger f75820b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static java.util.ArrayList a(java.util.List r4) {
                java.lang.String r0 = "protocols"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.Iterable r4 = (java.lang.Iterable) r4
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.Iterator r4 = r4.iterator()
            L10:
                boolean r1 = r4.hasNext()
                if (r1 == 0) goto L25
                java.lang.Object r1 = r4.next()
                r2 = r1
                jk.z r2 = (jk.z) r2
                jk.z r3 = jk.z.HTTP_1_0
                if (r2 == r3) goto L10
                r0.add(r1)
                goto L10
            L25:
                java.util.ArrayList r4 = new java.util.ArrayList
                r1 = 10
                int r1 = p042bi.p.A(r0, r1)
                r4.<init>(r1)
                java.util.Iterator r0 = r0.iterator()
            L34:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L48
                java.lang.Object r1 = r0.next()
                jk.z r1 = (jk.z) r1
                java.lang.String r1 = r1.toString()
                r4.add(r1)
                goto L34
            L48:
                return r4
        }

        public static byte[] b(java.util.List r3) {
                java.lang.String r0 = "protocols"
                kotlin.jvm.internal.l.g(r3, r0)
                wk.f r0 = new wk.f
                r0.<init>()
                java.util.ArrayList r3 = a(r3)
                java.util.Iterator r3 = r3.iterator()
            L12:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L29
                java.lang.Object r1 = r3.next()
                java.lang.String r1 = (java.lang.String) r1
                int r2 = r1.length()
                r0.o0(r2)
                r0.M0(r1)
                goto L12
            L29:
                long r1 = r0.f82414b
                byte[] r3 = r0.n(r1)
                return r3
        }

        public static boolean c() {
                java.lang.String r0 = "java.vm.name"
                java.lang.String r0 = java.lang.System.getProperty(r0)
                java.lang.String r1 = "Dalvik"
                boolean r0 = r1.equals(r0)
                return r0
        }
    }

    static {
            boolean r0 = sk.h.a.c()
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L6f
            java.util.Map<java.lang.String, java.lang.String> r0 = tk.c.f76319b
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L58
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r3.getValue()
            java.lang.String r3 = (java.lang.String) r3
            java.util.logging.Logger r4 = java.util.logging.Logger.getLogger(r4)
            java.util.concurrent.CopyOnWriteArraySet<java.util.logging.Logger> r5 = tk.c.f76318a
            boolean r5 = r5.add(r4)
            if (r5 == 0) goto L12
            r4.setUseParentHandlers(r2)
            r5 = 3
            boolean r5 = android.util.Log.isLoggable(r3, r5)
            if (r5 == 0) goto L43
            java.util.logging.Level r3 = java.util.logging.Level.FINE
            goto L4f
        L43:
            r5 = 4
            boolean r3 = android.util.Log.isLoggable(r3, r5)
            if (r3 == 0) goto L4d
            java.util.logging.Level r3 = java.util.logging.Level.INFO
            goto L4f
        L4d:
            java.util.logging.Level r3 = java.util.logging.Level.WARNING
        L4f:
            r4.setLevel(r3)
            tk.d r3 = tk.d.f76320a
            r4.addHandler(r3)
            goto L12
        L58:
            boolean r0 = sk.a.f75800d
            if (r0 == 0) goto L62
            sk.a r0 = new sk.a
            r0.<init>()
            goto L63
        L62:
            r0 = r1
        L63:
            if (r0 != 0) goto L6c
            int r0 = sk.b.f75802c
            kotlin.jvm.internal.l.d(r1)
            goto L155
        L6c:
            r1 = r0
            goto L155
        L6f:
            java.security.Provider[] r0 = java.security.Security.getProviders()
            r0 = r0[r2]
            java.lang.String r0 = r0.getName()
            java.lang.String r3 = "Conscrypt"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L8f
            boolean r0 = sk.d.f75805d
            if (r0 == 0) goto L8b
            sk.d r0 = new sk.d
            r0.<init>()
            goto L8c
        L8b:
            r0 = r1
        L8c:
            if (r0 == 0) goto L8f
            goto L6c
        L8f:
            java.security.Provider[] r0 = java.security.Security.getProviders()
            r0 = r0[r2]
            java.lang.String r0 = r0.getName()
            java.lang.String r3 = "BC"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Laf
            boolean r0 = sk.c.f75803d
            if (r0 == 0) goto Lab
            sk.c r0 = new sk.c
            r0.<init>()
            goto Lac
        Lab:
            r0 = r1
        Lac:
            if (r0 == 0) goto Laf
            goto L6c
        Laf:
            java.security.Provider[] r0 = java.security.Security.getProviders()
            r0 = r0[r2]
            java.lang.String r0 = r0.getName()
            java.lang.String r2 = "OpenJSSE"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lcf
            boolean r0 = sk.g.f75817d
            if (r0 == 0) goto Lcb
            sk.g r0 = new sk.g
            r0.<init>()
            goto Lcc
        Lcb:
            r0 = r1
        Lcc:
            if (r0 == 0) goto Lcf
            goto L6c
        Lcf:
            boolean r0 = sk.f.f75816c
            if (r0 == 0) goto Ld9
            sk.f r0 = new sk.f
            r0.<init>()
            goto Lda
        Ld9:
            r0 = r1
        Lda:
            if (r0 == 0) goto Ldd
            goto L6c
        Ldd:
            java.lang.Class<javax.net.ssl.SSLSocket> r0 = javax.net.ssl.SSLSocket.class
            java.lang.String r2 = "java.specification.version"
            java.lang.String r3 = "unknown"
            java.lang.String r2 = java.lang.System.getProperty(r2, r3)
            java.lang.String r3 = "jvmVersion"
            kotlin.jvm.internal.l.f(r2, r3)     // Catch: java.lang.NumberFormatException -> Lf5
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> Lf5
            r3 = 9
            if (r2 < r3) goto Lf5
            goto L14b
        Lf5:
            java.lang.String r2 = "org.eclipse.jetty.alpn.ALPN"
            r3 = 1
            java.lang.Class r2 = java.lang.Class.forName(r2, r3, r1)     // Catch: java.lang.Throwable -> L14b
            java.lang.String r4 = "org.eclipse.jetty.alpn.ALPN$Provider"
            java.lang.Class r4 = java.lang.Class.forName(r4, r3, r1)     // Catch: java.lang.Throwable -> L14b
            java.lang.String r5 = "org.eclipse.jetty.alpn.ALPN$ClientProvider"
            java.lang.Class r10 = java.lang.Class.forName(r5, r3, r1)     // Catch: java.lang.Throwable -> L14b
            java.lang.String r5 = "org.eclipse.jetty.alpn.ALPN$ServerProvider"
            java.lang.Class r11 = java.lang.Class.forName(r5, r3, r1)     // Catch: java.lang.Throwable -> L14b
            java.lang.String r3 = "put"
            java.lang.Class[] r4 = new java.lang.Class[]{r0, r4}     // Catch: java.lang.Throwable -> L14b
            java.lang.reflect.Method r7 = r2.getMethod(r3, r4)     // Catch: java.lang.Throwable -> L14b
            java.lang.String r3 = "get"
            java.lang.Class[] r4 = new java.lang.Class[]{r0}     // Catch: java.lang.Throwable -> L14b
            java.lang.reflect.Method r8 = r2.getMethod(r3, r4)     // Catch: java.lang.Throwable -> L14b
            java.lang.String r3 = "remove"
            java.lang.Class[] r0 = new java.lang.Class[]{r0}     // Catch: java.lang.Throwable -> L14b
            java.lang.reflect.Method r9 = r2.getMethod(r3, r0)     // Catch: java.lang.Throwable -> L14b
            sk.e r6 = new sk.e     // Catch: java.lang.Throwable -> L14b
            java.lang.String r0 = "putMethod"
            kotlin.jvm.internal.l.f(r7, r0)     // Catch: java.lang.Throwable -> L14b
            java.lang.String r0 = "getMethod"
            kotlin.jvm.internal.l.f(r8, r0)     // Catch: java.lang.Throwable -> L14b
            java.lang.String r0 = "removeMethod"
            kotlin.jvm.internal.l.f(r9, r0)     // Catch: java.lang.Throwable -> L14b
            java.lang.String r0 = "clientProviderClass"
            kotlin.jvm.internal.l.f(r10, r0)     // Catch: java.lang.Throwable -> L14b
            java.lang.String r0 = "serverProviderClass"
            kotlin.jvm.internal.l.f(r11, r0)     // Catch: java.lang.Throwable -> L14b
            r6.<init>(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L14b
            r1 = r6
        L14b:
            if (r1 == 0) goto L14e
            goto L155
        L14e:
            sk.h r0 = new sk.h
            r0.<init>()
            goto L6c
        L155:
            sk.h.f75819a = r1
            java.lang.Class<jk.y> r0 = jk.y.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            sk.h.f75820b = r0
            return
    }

    public h() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void g(int r1, java.lang.String r2, java.lang.Throwable r3) {
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 5
            if (r1 != r0) goto Lb
            java.util.logging.Level r1 = java.util.logging.Level.WARNING
            goto Ld
        Lb:
            java.util.logging.Level r1 = java.util.logging.Level.INFO
        Ld:
            java.util.logging.Logger r0 = sk.h.f75820b
            r0.log(r1, r2, r3)
            return
    }

    public void a(javax.net.ssl.SSLSocket r1) {
            r0 = this;
            return
    }

    public vk.c b(javax.net.ssl.X509TrustManager r2) {
            r1 = this;
            vk.a r0 = new vk.a
            vk.b r1 = r1.c(r2)
            r0.<init>(r1)
            return r0
    }

    public vk.b c(javax.net.ssl.X509TrustManager r2) {
            r1 = this;
            vk.b r1 = new vk.b
            java.security.cert.X509Certificate[] r2 = r2.getAcceptedIssuers()
            java.lang.String r0 = "trustManager.acceptedIssuers"
            kotlin.jvm.internal.l.f(r2, r0)
            int r0 = r2.length
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r0)
            java.security.cert.X509Certificate[] r2 = (java.security.cert.X509Certificate[]) r2
            r1.<init>(r2)
            return r1
    }

    public void d(javax.net.ssl.SSLSocket r1, java.lang.String r2, java.util.List<jk.z> r3) {
            r0 = this;
            java.lang.String r0 = "protocols"
            kotlin.jvm.internal.l.g(r3, r0)
            return
    }

    public java.lang.String e(javax.net.ssl.SSLSocket r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean f(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "hostname"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1
            return r0
    }

    public javax.net.ssl.SSLContext h() {
            r1 = this;
            java.lang.String r1 = "TLS"
            javax.net.ssl.SSLContext r1 = javax.net.ssl.SSLContext.getInstance(r1)
            java.lang.String r0 = "getInstance(\"TLS\")"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public javax.net.ssl.SSLSocketFactory i(javax.net.ssl.X509TrustManager r3) {
            r2 = this;
            javax.net.ssl.SSLContext r2 = r2.h()     // Catch: java.security.GeneralSecurityException -> L18
            r0 = 1
            javax.net.ssl.TrustManager[] r0 = new javax.net.ssl.TrustManager[r0]     // Catch: java.security.GeneralSecurityException -> L18
            r1 = 0
            r0[r1] = r3     // Catch: java.security.GeneralSecurityException -> L18
            r3 = 0
            r2.init(r3, r0, r3)     // Catch: java.security.GeneralSecurityException -> L18
            javax.net.ssl.SSLSocketFactory r2 = r2.getSocketFactory()     // Catch: java.security.GeneralSecurityException -> L18
            java.lang.String r3 = "newSSLContext().apply {\n…ll)\n      }.socketFactory"
            kotlin.jvm.internal.l.f(r2, r3)     // Catch: java.security.GeneralSecurityException -> L18
            return r2
        L18:
            r2 = move-exception
            java.lang.AssertionError r3 = new java.lang.AssertionError
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "No System TLS: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r3.<init>(r0, r2)
            throw r3
    }

    public javax.net.ssl.X509TrustManager j() {
            r2 = this;
            java.lang.String r2 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm()
            javax.net.ssl.TrustManagerFactory r2 = javax.net.ssl.TrustManagerFactory.getInstance(r2)
            r0 = 0
            r2.init(r0)
            javax.net.ssl.TrustManager[] r2 = r2.getTrustManagers()
            kotlin.jvm.internal.l.d(r2)
            int r0 = r2.length
            r1 = 1
            if (r0 != r1) goto L26
            r0 = 0
            r0 = r2[r0]
            boolean r1 = r0 instanceof javax.net.ssl.X509TrustManager
            if (r1 == 0) goto L26
            java.lang.String r2 = "null cannot be cast to non-null type javax.net.ssl.X509TrustManager"
            kotlin.jvm.internal.l.e(r0, r2)
            javax.net.ssl.X509TrustManager r0 = (javax.net.ssl.X509TrustManager) r0
            return r0
        L26:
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

    public final java.lang.String toString() {
            r0 = this;
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            return r0
    }
}
