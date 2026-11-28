package nk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends qk.f.b implements jk.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jk.G f66204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.net.Socket f66205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.net.Socket f66206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public jk.s f66207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public jk.z f66208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public qk.f f66209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public wk.C f66210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public wk.B f66211i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f66212j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f66213k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f66214m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f66215n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f66216o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final java.util.ArrayList f66217p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f66218q;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66219a = null;

        static {
                java.net.Proxy$Type[] r0 = java.net.Proxy.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                java.net.Proxy$Type r1 = java.net.Proxy.Type.DIRECT     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                java.net.Proxy$Type r1 = java.net.Proxy.Type.HTTP     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                nk.g.a.f66219a = r0
                return
        }
    }

    public g(nk.k r2, jk.G r3) {
            r1 = this;
            java.lang.String r0 = "connectionPool"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "route"
            kotlin.jvm.internal.l.g(r3, r2)
            r1.<init>()
            r1.f66204b = r3
            r2 = 1
            r1.f66216o = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f66217p = r2
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r1.f66218q = r2
            return
    }

    public static void d(jk.y r3, jk.G r4, java.io.IOException r5) {
            java.lang.String r0 = "client"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "failedRoute"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "failure"
            kotlin.jvm.internal.l.g(r5, r0)
            java.net.Proxy r0 = r4.f61321b
            java.net.Proxy$Type r0 = r0.type()
            java.net.Proxy$Type r1 = java.net.Proxy.Type.DIRECT
            if (r0 == r1) goto L2c
            jk.a r0 = r4.f61320a
            java.net.ProxySelector r1 = r0.f61330h
            jk.u r0 = r0.f61331i
            java.net.URI r0 = r0.i()
            java.net.Proxy r2 = r4.f61321b
            java.net.SocketAddress r2 = r2.address()
            r1.connectFailed(r0, r2, r5)
        L2c:
            V0.m0 r3 = r3.f61512e0
            monitor-enter(r3)
            java.lang.Object r5 = r3.f23292a     // Catch: java.lang.Throwable -> L38
            java.util.LinkedHashSet r5 = (java.util.LinkedHashSet) r5     // Catch: java.lang.Throwable -> L38
            r5.add(r4)     // Catch: java.lang.Throwable -> L38
            monitor-exit(r3)
            return
        L38:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L38
            throw r4
    }

    @Override // qk.f.b
    public final synchronized void a(qk.f r2, qk.v r3) {
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r2, r0)     // Catch: java.lang.Throwable -> L1e
            java.lang.String r2 = "settings"
            kotlin.jvm.internal.l.g(r3, r2)     // Catch: java.lang.Throwable -> L1e
            int r2 = r3.f74646a     // Catch: java.lang.Throwable -> L1e
            r2 = r2 & 16
            if (r2 == 0) goto L17
            int[] r2 = r3.f74647b     // Catch: java.lang.Throwable -> L1e
            r3 = 4
            r2 = r2[r3]     // Catch: java.lang.Throwable -> L1e
            goto L1a
        L17:
            r2 = 2147483647(0x7fffffff, float:NaN)
        L1a:
            r1.f66216o = r2     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r1)
            return
        L1e:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1e
            throw r2
    }

    @Override // qk.f.b
    public final void b(qk.r r2) throws java.io.IOException {
            r1 = this;
            qk.b r1 = qk.b.REFUSED_STREAM
            r0 = 0
            r2.c(r1, r0)
            return
    }

    public final void c(int r13, int r14, int r15, boolean r16, jk.InterfaceC5166e r17, jk.p r18) {
            r12 = this;
            r2 = r17
            r1 = r18
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "eventListener"
            kotlin.jvm.internal.l.g(r1, r0)
            jk.z r0 = r12.f66208f
            if (r0 != 0) goto L14e
            jk.G r0 = r12.f66204b
            jk.a r0 = r0.f61320a
            java.util.List<jk.k> r0 = r0.f61333k
            nk.b r7 = new nk.b
            r7.<init>(r0)
            jk.G r3 = r12.f66204b
            jk.a r3 = r3.f61320a
            javax.net.ssl.SSLSocketFactory r4 = r3.f61325c
            if (r4 != 0) goto L60
            jk.k r3 = jk.k.f61403f
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L53
            jk.G r0 = r12.f66204b
            jk.a r0 = r0.f61320a
            jk.u r0 = r0.f61331i
            java.lang.String r0 = r0.f61455d
            sk.h r3 = sk.h.f75819a
            sk.h r3 = sk.h.f75819a
            boolean r3 = r3.f(r0)
            if (r3 == 0) goto L40
            goto L6a
        L40:
            nk.l r12 = new nk.l
            java.net.UnknownServiceException r13 = new java.net.UnknownServiceException
            java.lang.String r14 = "CLEARTEXT communication to "
            java.lang.String r15 = " not permitted by network security policy"
            java.lang.String r14 = F9.j.c(r14, r0, r15)
            r13.<init>(r14)
            r12.<init>(r13)
            throw r12
        L53:
            nk.l r12 = new nk.l
            java.net.UnknownServiceException r13 = new java.net.UnknownServiceException
            java.lang.String r14 = "CLEARTEXT communication not enabled for client"
            r13.<init>(r14)
            r12.<init>(r13)
            throw r12
        L60:
            java.util.List<jk.z> r0 = r3.f61332j
            jk.z r3 = jk.z.H2_PRIOR_KNOWLEDGE
            boolean r0 = r0.contains(r3)
            if (r0 != 0) goto L141
        L6a:
            r8 = 0
            r9 = r8
        L6c:
            r10 = 1
            jk.G r0 = r12.f66204b     // Catch: java.io.IOException -> Ldc
            jk.a r3 = r0.f61320a     // Catch: java.io.IOException -> Lda
            javax.net.ssl.SSLSocketFactory r3 = r3.f61325c     // Catch: java.io.IOException -> Lda
            if (r3 == 0) goto L81
            java.net.Proxy r0 = r0.f61321b     // Catch: java.io.IOException -> Lda
            java.net.Proxy$Type r0 = r0.type()     // Catch: java.io.IOException -> Lda
            java.net.Proxy$Type r3 = java.net.Proxy.Type.HTTP     // Catch: java.io.IOException -> Lda
            if (r0 != r3) goto L81
            r0 = r10
            goto L82
        L81:
            r0 = 0
        L82:
            if (r0 == 0) goto L9d
            r3 = r14
            r4 = r15
            r6 = r1
            r5 = r2
            r1 = r12
            r2 = r13
            r1.f(r2, r3, r4, r5, r6)     // Catch: java.io.IOException -> L98
            r11 = r3
            r2 = r5
            r1 = r6
            java.net.Socket r0 = r12.f66205c     // Catch: java.io.IOException -> L95
            if (r0 != 0) goto La1
            goto Laf
        L95:
            r0 = move-exception
        L96:
            r6 = r0
            goto Ldf
        L98:
            r0 = move-exception
            r11 = r3
            r2 = r5
            r1 = r6
            goto L96
        L9d:
            r11 = r14
            r12.e(r13, r14, r2, r1)     // Catch: java.io.IOException -> L95
        La1:
            r12.g(r7, r2, r1)     // Catch: java.io.IOException -> L95
            jk.G r0 = r12.f66204b     // Catch: java.io.IOException -> L95
            java.net.InetSocketAddress r3 = r0.f61322c     // Catch: java.io.IOException -> L95
            java.net.Proxy r0 = r0.f61321b     // Catch: java.io.IOException -> L95
            jk.z r4 = r12.f66208f     // Catch: java.io.IOException -> L95
            r1.connectEnd(r2, r3, r0, r4)     // Catch: java.io.IOException -> L95
        Laf:
            jk.G r13 = r12.f66204b
            jk.a r14 = r13.f61320a
            javax.net.ssl.SSLSocketFactory r14 = r14.f61325c
            if (r14 == 0) goto Ld3
            java.net.Proxy r13 = r13.f61321b
            java.net.Proxy$Type r13 = r13.type()
            java.net.Proxy$Type r14 = java.net.Proxy.Type.HTTP
            if (r13 != r14) goto Ld3
            java.net.Socket r13 = r12.f66205c
            if (r13 == 0) goto Lc6
            goto Ld3
        Lc6:
            nk.l r12 = new nk.l
            java.net.ProtocolException r13 = new java.net.ProtocolException
            java.lang.String r14 = "Too many tunnel connections attempted: 21"
            r13.<init>(r14)
            r12.<init>(r13)
            throw r12
        Ld3:
            long r13 = java.lang.System.nanoTime()
            r12.f66218q = r13
            return
        Lda:
            r0 = move-exception
            goto Ldd
        Ldc:
            r0 = move-exception
        Ldd:
            r11 = r14
            goto L96
        Ldf:
            java.net.Socket r0 = r12.f66206d
            if (r0 == 0) goto Le6
            kk.b.e(r0)
        Le6:
            java.net.Socket r0 = r12.f66205c
            if (r0 == 0) goto Led
            kk.b.e(r0)
        Led:
            r12.f66206d = r8
            r12.f66205c = r8
            r12.f66210h = r8
            r12.f66211i = r8
            r12.f66207e = r8
            r12.f66208f = r8
            r12.f66209g = r8
            r12.f66216o = r10
            jk.G r0 = r12.f66204b
            java.net.InetSocketAddress r3 = r0.f61322c
            java.net.Proxy r4 = r0.f61321b
            r5 = 0
            r1.connectFailed(r2, r3, r4, r5, r6)
            if (r9 != 0) goto L10f
            nk.l r9 = new nk.l
            r9.<init>(r6)
            goto L116
        L10f:
            java.io.IOException r0 = r9.f66230a
            L0.a.g(r0, r6)
            r9.f66231b = r6
        L116:
            if (r16 == 0) goto L140
            r7.f66156d = r10
            boolean r0 = r7.f66155c
            if (r0 == 0) goto L140
            boolean r0 = r6 instanceof java.net.ProtocolException
            if (r0 != 0) goto L140
            boolean r0 = r6 instanceof java.io.InterruptedIOException
            if (r0 != 0) goto L140
            boolean r0 = r6 instanceof javax.net.ssl.SSLHandshakeException
            if (r0 == 0) goto L132
            java.lang.Throwable r0 = r6.getCause()
            boolean r0 = r0 instanceof java.security.cert.CertificateException
            if (r0 != 0) goto L140
        L132:
            boolean r0 = r6 instanceof javax.net.ssl.SSLPeerUnverifiedException
            if (r0 != 0) goto L140
            boolean r0 = r6 instanceof javax.net.ssl.SSLException
            if (r0 == 0) goto L140
            r2 = r17
            r1 = r18
            goto L6c
        L140:
            throw r9
        L141:
            nk.l r12 = new nk.l
            java.net.UnknownServiceException r13 = new java.net.UnknownServiceException
            java.lang.String r14 = "H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"
            r13.<init>(r14)
            r12.<init>(r13)
            throw r12
        L14e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "already connected"
            r12.<init>(r13)
            throw r12
    }

    public final void e(int r5, int r6, jk.InterfaceC5166e r7, jk.p r8) throws java.io.IOException {
            r4 = this;
            jk.G r0 = r4.f66204b
            java.net.Proxy r1 = r0.f61321b
            jk.a r0 = r0.f61320a
            java.net.Proxy$Type r2 = r1.type()
            if (r2 != 0) goto Le
            r2 = -1
            goto L16
        Le:
            int[] r3 = nk.g.a.f66219a
            int r2 = r2.ordinal()
            r2 = r3[r2]
        L16:
            r3 = 1
            if (r2 == r3) goto L22
            r3 = 2
            if (r2 == r3) goto L22
            java.net.Socket r0 = new java.net.Socket
            r0.<init>(r1)
            goto L2b
        L22:
            javax.net.SocketFactory r0 = r0.f61324b
            java.net.Socket r0 = r0.createSocket()
            kotlin.jvm.internal.l.d(r0)
        L2b:
            r4.f66205c = r0
            jk.G r2 = r4.f66204b
            java.net.InetSocketAddress r2 = r2.f61322c
            r8.connectStart(r7, r2, r1)
            r0.setSoTimeout(r6)
            sk.h r6 = sk.h.f75819a     // Catch: java.net.ConnectException -> L73
            sk.h r6 = sk.h.f75819a     // Catch: java.net.ConnectException -> L73
            jk.G r7 = r4.f66204b     // Catch: java.net.ConnectException -> L73
            java.net.InetSocketAddress r7 = r7.f61322c     // Catch: java.net.ConnectException -> L73
            r6.getClass()     // Catch: java.net.ConnectException -> L73
            java.lang.String r6 = "address"
            kotlin.jvm.internal.l.g(r7, r6)     // Catch: java.net.ConnectException -> L73
            r0.connect(r7, r5)     // Catch: java.net.ConnectException -> L73
            wk.d r5 = wk.v.e(r0)     // Catch: java.lang.NullPointerException -> L5f
            wk.C r5 = wk.v.b(r5)     // Catch: java.lang.NullPointerException -> L5f
            r4.f66210h = r5     // Catch: java.lang.NullPointerException -> L5f
            wk.c r5 = wk.v.d(r0)     // Catch: java.lang.NullPointerException -> L5f
            wk.B r5 = wk.v.a(r5)     // Catch: java.lang.NullPointerException -> L5f
            r4.f66211i = r5     // Catch: java.lang.NullPointerException -> L5f
            return
        L5f:
            r4 = move-exception
            java.lang.String r5 = r4.getMessage()
            java.lang.String r6 = "throw with null exception"
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 != 0) goto L6d
            return
        L6d:
            java.io.IOException r5 = new java.io.IOException
            r5.<init>(r4)
            throw r5
        L73:
            r5 = move-exception
            java.net.ConnectException r6 = new java.net.ConnectException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Failed to connect to "
            r7.<init>(r8)
            jk.G r4 = r4.f66204b
            java.net.InetSocketAddress r4 = r4.f61322c
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            r6.<init>(r4)
            r6.initCause(r5)
            throw r6
    }

    public final void f(int r13, int r14, int r15, jk.InterfaceC5166e r16, jk.p r17) throws java.io.IOException {
            r12 = this;
            jk.A$a r1 = new jk.A$a
            r1.<init>()
            jk.G r2 = r12.f66204b
            jk.a r3 = r2.f61320a
            java.lang.String r4 = "url"
            jk.u r3 = r3.f61331i
            kotlin.jvm.internal.l.g(r3, r4)
            r1.f61284a = r3
            java.lang.String r3 = "CONNECT"
            r4 = 0
            r1.f(r3, r4)
            jk.a r2 = r2.f61320a
            jk.u r3 = r2.f61331i
            r5 = 1
            java.lang.String r3 = kk.b.w(r3, r5)
            java.lang.String r6 = "Host"
            r1.d(r6, r3)
            java.lang.String r3 = "Proxy-Connection"
            java.lang.String r6 = "Keep-Alive"
            r1.d(r3, r6)
            java.lang.String r3 = "User-Agent"
            java.lang.String r6 = "okhttp/4.12.0"
            r1.d(r3, r6)
            jk.A r1 = r1.b()
            jk.D$a r3 = new jk.D$a
            r3.<init>()
            r3.f61305a = r1
            jk.z r6 = jk.z.HTTP_1_1
            java.lang.String r7 = "protocol"
            kotlin.jvm.internal.l.g(r6, r7)
            r3.f61306b = r6
            r6 = 407(0x197, float:5.7E-43)
            r3.f61307c = r6
            java.lang.String r7 = "Preemptive Authenticate"
            r3.f61308d = r7
            jk.E r7 = kk.b.f62959c
            r3.f61311g = r7
            r7 = -1
            r3.f61315k = r7
            r3.l = r7
            jk.t$a r9 = r3.f61310f
            r9.getClass()
            java.lang.String r10 = "Proxy-Authenticate"
            jk.t.b.a(r10)
            java.lang.String r11 = "OkHttp-Preemptive"
            jk.t.b.b(r11, r10)
            r9.g(r10)
            r9.c(r10, r11)
            r3.a()
            jk.b r3 = r2.f61328f
            r3.getClass()
            r3 = r16
            r9 = r17
            r12.e(r13, r14, r3, r9)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r3 = "CONNECT "
            r13.<init>(r3)
            jk.u r3 = r1.f61278a
            java.lang.String r3 = kk.b.w(r3, r5)
            r13.append(r3)
            java.lang.String r3 = " HTTP/1.1"
            r13.append(r3)
            java.lang.String r13 = r13.toString()
            wk.C r3 = r12.f66210h
            kotlin.jvm.internal.l.d(r3)
            wk.B r5 = r12.f66211i
            kotlin.jvm.internal.l.d(r5)
            pk.b r9 = new pk.b
            r9.<init>(r4, r12, r3, r5)
            wk.I r12 = r3.f82376a
            wk.J r12 = r12.q()
            long r10 = (long) r14
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            r12.g(r10)
            wk.G r12 = r5.f82373a
            wk.J r12 = r12.q()
            long r10 = (long) r15
            r12.g(r10)
            jk.t r12 = r1.f61280c
            r9.k(r12, r13)
            r9.a()
            r12 = 0
            jk.D$a r12 = r9.f(r12)
            kotlin.jvm.internal.l.d(r12)
            r12.f61305a = r1
            jk.D r12 = r12.a()
            long r0 = kk.b.k(r12)
            int r13 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r13 != 0) goto Ldb
            goto Le8
        Ldb:
            pk.b$d r13 = r9.j(r0)
            r0 = 2147483647(0x7fffffff, float:NaN)
            kk.b.u(r13, r0)
            r13.close()
        Le8:
            r13 = 200(0xc8, float:2.8E-43)
            int r12 = r12.f61296d
            if (r12 == r13) goto L109
            if (r12 != r6) goto Lfd
            jk.b r12 = r2.f61328f
            r12.getClass()
            java.io.IOException r12 = new java.io.IOException
            java.lang.String r13 = "Failed to authenticate with proxy"
            r12.<init>(r13)
            throw r12
        Lfd:
            java.io.IOException r13 = new java.io.IOException
            java.lang.String r0 = "Unexpected response code for CONNECT: "
            java.lang.String r12 = F9.c.a(r12, r0)
            r13.<init>(r12)
            throw r13
        L109:
            wk.f r12 = r3.f82377b
            boolean r12 = r12.h()
            if (r12 == 0) goto L11a
            wk.f r12 = r5.f82374b
            boolean r12 = r12.h()
            if (r12 == 0) goto L11a
            return
        L11a:
            java.io.IOException r12 = new java.io.IOException
            java.lang.String r13 = "TLS tunnel buffered too many bytes!"
            r12.<init>(r13)
            throw r12
    }

    public final void g(nk.b r11, jk.InterfaceC5166e r12, jk.p r13) throws java.io.IOException {
            r10 = this;
            jk.G r0 = r10.f66204b
            jk.a r0 = r0.f61320a
            javax.net.ssl.SSLSocketFactory r1 = r0.f61325c
            if (r1 != 0) goto L25
            java.util.List<jk.z> r11 = r0.f61332j
            jk.z r12 = jk.z.H2_PRIOR_KNOWLEDGE
            boolean r11 = r11.contains(r12)
            if (r11 == 0) goto L1c
            java.net.Socket r11 = r10.f66205c
            r10.f66206d = r11
            r10.f66208f = r12
            r10.l()
            return
        L1c:
            java.net.Socket r11 = r10.f66205c
            r10.f66206d = r11
            jk.z r11 = jk.z.HTTP_1_1
            r10.f66208f = r11
            return
        L25:
            r13.secureConnectStart(r12)
            java.lang.String r0 = "Hostname "
            java.lang.String r1 = "\n              |Hostname "
            jk.G r2 = r10.f66204b
            jk.a r2 = r2.f61320a
            javax.net.ssl.SSLSocketFactory r3 = r2.f61325c
            r4 = 0
            kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.Throwable -> L1a0
            java.net.Socket r5 = r10.f66205c     // Catch: java.lang.Throwable -> L1a0
            jk.u r6 = r2.f61331i     // Catch: java.lang.Throwable -> L1a0
            java.lang.String r7 = r6.f61455d     // Catch: java.lang.Throwable -> L1a0
            int r6 = r6.f61456e     // Catch: java.lang.Throwable -> L1a0
            r8 = 1
            java.net.Socket r3 = r3.createSocket(r5, r7, r6, r8)     // Catch: java.lang.Throwable -> L1a0
            java.lang.String r5 = "null cannot be cast to non-null type javax.net.ssl.SSLSocket"
            kotlin.jvm.internal.l.e(r3, r5)     // Catch: java.lang.Throwable -> L1a0
            javax.net.ssl.SSLSocket r3 = (javax.net.ssl.SSLSocket) r3     // Catch: java.lang.Throwable -> L1a0
            jk.k r11 = r11.a(r3)     // Catch: java.lang.Throwable -> L60
            boolean r5 = r11.f61405b     // Catch: java.lang.Throwable -> L60
            if (r5 == 0) goto L64
            sk.h r5 = sk.h.f75819a     // Catch: java.lang.Throwable -> L60
            sk.h r5 = sk.h.f75819a     // Catch: java.lang.Throwable -> L60
            jk.u r6 = r2.f61331i     // Catch: java.lang.Throwable -> L60
            java.lang.String r6 = r6.f61455d     // Catch: java.lang.Throwable -> L60
            java.util.List<jk.z> r7 = r2.f61332j     // Catch: java.lang.Throwable -> L60
            r5.d(r3, r6, r7)     // Catch: java.lang.Throwable -> L60
            goto L64
        L60:
            r10 = move-exception
            r4 = r3
            goto L1a1
        L64:
            r3.startHandshake()     // Catch: java.lang.Throwable -> L60
            javax.net.ssl.SSLSession r5 = r3.getSession()     // Catch: java.lang.Throwable -> L60
            java.lang.String r6 = "sslSocketSession"
            kotlin.jvm.internal.l.f(r5, r6)     // Catch: java.lang.Throwable -> L60
            jk.s r6 = jk.s.a.a(r5)     // Catch: java.lang.Throwable -> L60
            javax.net.ssl.HostnameVerifier r7 = r2.f61326d     // Catch: java.lang.Throwable -> L60
            kotlin.jvm.internal.l.d(r7)     // Catch: java.lang.Throwable -> L60
            jk.u r8 = r2.f61331i     // Catch: java.lang.Throwable -> L60
            java.lang.String r8 = r8.f61455d     // Catch: java.lang.Throwable -> L60
            boolean r5 = r7.verify(r8, r5)     // Catch: java.lang.Throwable -> L60
            if (r5 != 0) goto L135
            java.util.List r10 = r6.a()     // Catch: java.lang.Throwable -> L60
            r11 = r10
            java.util.Collection r11 = (java.util.Collection) r11     // Catch: java.lang.Throwable -> L60
            boolean r11 = r11.isEmpty()     // Catch: java.lang.Throwable -> L60
            if (r11 != 0) goto L11a
            r11 = 0
            java.lang.Object r10 = r10.get(r11)     // Catch: java.lang.Throwable -> L60
            java.lang.String r11 = "null cannot be cast to non-null type java.security.cert.X509Certificate"
            kotlin.jvm.internal.l.e(r10, r11)     // Catch: java.lang.Throwable -> L60
            java.security.cert.X509Certificate r10 = (java.security.cert.X509Certificate) r10     // Catch: java.lang.Throwable -> L60
            javax.net.ssl.SSLPeerUnverifiedException r11 = new javax.net.ssl.SSLPeerUnverifiedException     // Catch: java.lang.Throwable -> L60
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L60
            r12.<init>(r1)     // Catch: java.lang.Throwable -> L60
            jk.u r13 = r2.f61331i     // Catch: java.lang.Throwable -> L60
            java.lang.String r13 = r13.f61455d     // Catch: java.lang.Throwable -> L60
            r12.append(r13)     // Catch: java.lang.Throwable -> L60
            java.lang.String r13 = " not verified:\n              |    certificate: "
            r12.append(r13)     // Catch: java.lang.Throwable -> L60
            jk.g r13 = jk.C5168g.f61377c     // Catch: java.lang.Throwable -> L60
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L60
            java.lang.String r0 = "sha256/"
            r13.<init>(r0)     // Catch: java.lang.Throwable -> L60
            wk.i r0 = wk.C6719i.f82416d     // Catch: java.lang.Throwable -> L60
            java.security.PublicKey r0 = r10.getPublicKey()     // Catch: java.lang.Throwable -> L60
            byte[] r0 = r0.getEncoded()     // Catch: java.lang.Throwable -> L60
            java.lang.String r1 = "publicKey.encoded"
            kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.Throwable -> L60
            wk.i r0 = wk.C6719i.a.d(r0)     // Catch: java.lang.Throwable -> L60
            java.lang.String r1 = "SHA-256"
            wk.i r0 = r0.g(r1)     // Catch: java.lang.Throwable -> L60
            java.lang.String r0 = r0.a()     // Catch: java.lang.Throwable -> L60
            r13.append(r0)     // Catch: java.lang.Throwable -> L60
            java.lang.String r13 = r13.toString()     // Catch: java.lang.Throwable -> L60
            r12.append(r13)     // Catch: java.lang.Throwable -> L60
            java.lang.String r13 = "\n              |    DN: "
            r12.append(r13)     // Catch: java.lang.Throwable -> L60
            java.security.Principal r13 = r10.getSubjectDN()     // Catch: java.lang.Throwable -> L60
            java.lang.String r13 = r13.getName()     // Catch: java.lang.Throwable -> L60
            r12.append(r13)     // Catch: java.lang.Throwable -> L60
            java.lang.String r13 = "\n              |    subjectAltNames: "
            r12.append(r13)     // Catch: java.lang.Throwable -> L60
            r13 = 7
            java.util.List r13 = vk.d.a(r10, r13)     // Catch: java.lang.Throwable -> L60
            r0 = 2
            java.util.List r10 = vk.d.a(r10, r0)     // Catch: java.lang.Throwable -> L60
            java.util.Collection r13 = (java.util.Collection) r13     // Catch: java.lang.Throwable -> L60
            java.lang.Iterable r10 = (java.lang.Iterable) r10     // Catch: java.lang.Throwable -> L60
            java.util.ArrayList r10 = p042bi.v.u0(r10, r13)     // Catch: java.lang.Throwable -> L60
            r12.append(r10)     // Catch: java.lang.Throwable -> L60
            java.lang.String r10 = "\n              "
            r12.append(r10)     // Catch: java.lang.Throwable -> L60
            java.lang.String r10 = r12.toString()     // Catch: java.lang.Throwable -> L60
            java.lang.String r10 = Gj.s.m(r10)     // Catch: java.lang.Throwable -> L60
            r11.<init>(r10)     // Catch: java.lang.Throwable -> L60
            throw r11     // Catch: java.lang.Throwable -> L60
        L11a:
            javax.net.ssl.SSLPeerUnverifiedException r10 = new javax.net.ssl.SSLPeerUnverifiedException     // Catch: java.lang.Throwable -> L60
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L60
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L60
            jk.u r12 = r2.f61331i     // Catch: java.lang.Throwable -> L60
            java.lang.String r12 = r12.f61455d     // Catch: java.lang.Throwable -> L60
            r11.append(r12)     // Catch: java.lang.Throwable -> L60
            java.lang.String r12 = " not verified (no certificates)"
            r11.append(r12)     // Catch: java.lang.Throwable -> L60
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L60
            r10.<init>(r11)     // Catch: java.lang.Throwable -> L60
            throw r10     // Catch: java.lang.Throwable -> L60
        L135:
            jk.g r0 = r2.f61327e     // Catch: java.lang.Throwable -> L60
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> L60
            jk.s r1 = new jk.s     // Catch: java.lang.Throwable -> L60
            jk.H r5 = r6.f61443a     // Catch: java.lang.Throwable -> L60
            jk.i r7 = r6.f61444b     // Catch: java.lang.Throwable -> L60
            java.util.List<java.security.cert.Certificate> r8 = r6.f61445c     // Catch: java.lang.Throwable -> L60
            nk.h r9 = new nk.h     // Catch: java.lang.Throwable -> L60
            r9.<init>(r0, r6, r2)     // Catch: java.lang.Throwable -> L60
            r1.<init>(r5, r7, r8, r9)     // Catch: java.lang.Throwable -> L60
            r10.f66207e = r1     // Catch: java.lang.Throwable -> L60
            jk.u r1 = r2.f61331i     // Catch: java.lang.Throwable -> L60
            java.lang.String r1 = r1.f61455d     // Catch: java.lang.Throwable -> L60
            nk.i r2 = new nk.i     // Catch: java.lang.Throwable -> L60
            r2.<init>(r10)     // Catch: java.lang.Throwable -> L60
            r0.a(r1, r2)     // Catch: java.lang.Throwable -> L60
            boolean r11 = r11.f61405b     // Catch: java.lang.Throwable -> L60
            if (r11 == 0) goto L164
            sk.h r11 = sk.h.f75819a     // Catch: java.lang.Throwable -> L60
            sk.h r11 = sk.h.f75819a     // Catch: java.lang.Throwable -> L60
            java.lang.String r4 = r11.e(r3)     // Catch: java.lang.Throwable -> L60
        L164:
            r10.f66206d = r3     // Catch: java.lang.Throwable -> L60
            wk.d r11 = wk.v.e(r3)     // Catch: java.lang.Throwable -> L60
            wk.C r11 = wk.v.b(r11)     // Catch: java.lang.Throwable -> L60
            r10.f66210h = r11     // Catch: java.lang.Throwable -> L60
            wk.c r11 = wk.v.d(r3)     // Catch: java.lang.Throwable -> L60
            wk.B r11 = wk.v.a(r11)     // Catch: java.lang.Throwable -> L60
            r10.f66211i = r11     // Catch: java.lang.Throwable -> L60
            if (r4 == 0) goto L186
            jk.z$a r11 = jk.z.Companion     // Catch: java.lang.Throwable -> L60
            r11.getClass()     // Catch: java.lang.Throwable -> L60
            jk.z r11 = jk.z.a.a(r4)     // Catch: java.lang.Throwable -> L60
            goto L188
        L186:
            jk.z r11 = jk.z.HTTP_1_1     // Catch: java.lang.Throwable -> L60
        L188:
            r10.f66208f = r11     // Catch: java.lang.Throwable -> L60
            sk.h r11 = sk.h.f75819a
            sk.h r11 = sk.h.f75819a
            r11.a(r3)
            jk.s r11 = r10.f66207e
            r13.secureConnectEnd(r12, r11)
            jk.z r11 = r10.f66208f
            jk.z r12 = jk.z.HTTP_2
            if (r11 != r12) goto L19f
            r10.l()
        L19f:
            return
        L1a0:
            r10 = move-exception
        L1a1:
            if (r4 == 0) goto L1aa
            sk.h r11 = sk.h.f75819a
            sk.h r11 = sk.h.f75819a
            r11.a(r4)
        L1aa:
            if (r4 == 0) goto L1af
            kk.b.e(r4)
        L1af:
            throw r10
    }

    public final boolean h(jk.C5162a r9, java.util.ArrayList r10) {
            r8 = this;
            byte[] r0 = kk.b.f62957a
            java.util.ArrayList r0 = r8.f66217p
            int r0 = r0.size()
            int r1 = r8.f66216o
            r2 = 0
            if (r0 >= r1) goto Ld1
            boolean r0 = r8.f66212j
            if (r0 == 0) goto L13
            goto Ld1
        L13:
            jk.G r0 = r8.f66204b
            jk.a r1 = r0.f61320a
            boolean r1 = r1.a(r9)
            if (r1 != 0) goto L1f
            goto Ld1
        L1f:
            jk.u r1 = r9.f61331i
            java.lang.String r3 = r1.f61455d
            jk.a r4 = r0.f61320a
            jk.u r5 = r4.f61331i
            java.lang.String r5 = r5.f61455d
            boolean r3 = kotlin.jvm.internal.l.c(r3, r5)
            r5 = 1
            if (r3 == 0) goto L31
            return r5
        L31:
            qk.f r3 = r8.f66209g
            if (r3 != 0) goto L37
            goto Ld1
        L37:
            if (r10 == 0) goto Ld1
            boolean r3 = r10.isEmpty()
            if (r3 == 0) goto L41
            goto Ld1
        L41:
            java.util.Iterator r10 = r10.iterator()
        L45:
            boolean r3 = r10.hasNext()
            if (r3 == 0) goto Ld1
            java.lang.Object r3 = r10.next()
            jk.G r3 = (jk.G) r3
            java.net.Proxy r6 = r3.f61321b
            java.net.Proxy$Type r6 = r6.type()
            java.net.Proxy$Type r7 = java.net.Proxy.Type.DIRECT
            if (r6 != r7) goto L45
            java.net.Proxy r6 = r0.f61321b
            java.net.Proxy$Type r6 = r6.type()
            if (r6 != r7) goto L45
            java.net.InetSocketAddress r3 = r3.f61322c
            java.net.InetSocketAddress r6 = r0.f61322c
            boolean r3 = kotlin.jvm.internal.l.c(r6, r3)
            if (r3 == 0) goto L45
            vk.d r10 = vk.d.f77934a
            javax.net.ssl.HostnameVerifier r0 = r9.f61326d
            if (r0 == r10) goto L74
            goto Ld1
        L74:
            byte[] r10 = kk.b.f62957a
            jk.u r10 = r4.f61331i
            int r0 = r10.f61456e
            int r3 = r1.f61456e
            if (r3 == r0) goto L7f
            goto Ld1
        L7f:
            java.lang.String r10 = r10.f61455d
            java.lang.String r0 = r1.f61455d
            boolean r10 = kotlin.jvm.internal.l.c(r0, r10)
            if (r10 == 0) goto L8a
            goto Lb0
        L8a:
            boolean r10 = r8.f66213k
            if (r10 != 0) goto Ld1
            jk.s r10 = r8.f66207e
            if (r10 == 0) goto Ld1
            java.util.List r10 = r10.a()
            r1 = r10
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto Ld1
            java.lang.Object r10 = r10.get(r2)
            java.lang.String r1 = "null cannot be cast to non-null type java.security.cert.X509Certificate"
            kotlin.jvm.internal.l.e(r10, r1)
            java.security.cert.X509Certificate r10 = (java.security.cert.X509Certificate) r10
            boolean r10 = vk.d.c(r0, r10)
            if (r10 == 0) goto Ld1
        Lb0:
            jk.g r9 = r9.f61327e     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld1
            kotlin.jvm.internal.l.d(r9)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld1
            jk.s r8 = r8.f66207e     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld1
            kotlin.jvm.internal.l.d(r8)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld1
            java.util.List r8 = r8.a()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld1
            java.lang.String r10 = "hostname"
            kotlin.jvm.internal.l.g(r0, r10)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld1
            java.lang.String r10 = "peerCertificates"
            kotlin.jvm.internal.l.g(r8, r10)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld1
            jk.h r10 = new jk.h     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld1
            r10.<init>(r9, r8, r0)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld1
            r9.a(r0, r10)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld1
            return r5
        Ld1:
            return r2
    }

    public final boolean i(boolean r10) {
            r9 = this;
            byte[] r0 = kk.b.f62957a
            long r0 = java.lang.System.nanoTime()
            java.net.Socket r2 = r9.f66205c
            kotlin.jvm.internal.l.d(r2)
            java.net.Socket r3 = r9.f66206d
            kotlin.jvm.internal.l.d(r3)
            wk.C r4 = r9.f66210h
            kotlin.jvm.internal.l.d(r4)
            boolean r2 = r2.isClosed()
            r5 = 0
            if (r2 != 0) goto L7c
            boolean r2 = r3.isClosed()
            if (r2 != 0) goto L7c
            boolean r2 = r3.isInputShutdown()
            if (r2 != 0) goto L7c
            boolean r2 = r3.isOutputShutdown()
            if (r2 == 0) goto L2f
            goto L7c
        L2f:
            qk.f r2 = r9.f66209g
            r6 = 1
            if (r2 == 0) goto L51
            monitor-enter(r2)
            boolean r9 = r2.f74546f     // Catch: java.lang.Throwable -> L4b
            if (r9 == 0) goto L3b
            monitor-exit(r2)
            return r5
        L3b:
            long r9 = r2.f74529H     // Catch: java.lang.Throwable -> L4b
            long r3 = r2.f74552y     // Catch: java.lang.Throwable -> L4b
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 >= 0) goto L4d
            long r9 = r2.f74530L     // Catch: java.lang.Throwable -> L4b
            int r9 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r9 < 0) goto L4d
            monitor-exit(r2)
            return r5
        L4b:
            r9 = move-exception
            goto L4f
        L4d:
            monitor-exit(r2)
            return r6
        L4f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4b
            throw r9
        L51:
            monitor-enter(r9)
            long r7 = r9.f66218q     // Catch: java.lang.Throwable -> L79
            long r0 = r0 - r7
            monitor-exit(r9)
            r7 = 10000000000(0x2540be400, double:4.9406564584E-314)
            int r9 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r9 < 0) goto L78
            if (r10 == 0) goto L78
            int r9 = r3.getSoTimeout()     // Catch: java.net.SocketTimeoutException -> L76 java.io.IOException -> L77
            r3.setSoTimeout(r6)     // Catch: java.lang.Throwable -> L71
            boolean r10 = r4.a()     // Catch: java.lang.Throwable -> L71
            r10 = r10 ^ r6
            r3.setSoTimeout(r9)     // Catch: java.net.SocketTimeoutException -> L76 java.io.IOException -> L77
            return r10
        L71:
            r10 = move-exception
            r3.setSoTimeout(r9)     // Catch: java.net.SocketTimeoutException -> L76 java.io.IOException -> L77
            throw r10     // Catch: java.net.SocketTimeoutException -> L76 java.io.IOException -> L77
        L76:
            r5 = r6
        L77:
            return r5
        L78:
            return r6
        L79:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        L7c:
            return r5
    }

    public final ok.d j(jk.y r7, ok.f r8) throws java.net.SocketException {
            r6 = this;
            java.lang.String r0 = "client"
            kotlin.jvm.internal.l.g(r7, r0)
            java.net.Socket r0 = r6.f66206d
            kotlin.jvm.internal.l.d(r0)
            wk.C r1 = r6.f66210h
            kotlin.jvm.internal.l.d(r1)
            wk.B r2 = r6.f66211i
            kotlin.jvm.internal.l.d(r2)
            qk.f r3 = r6.f66209g
            if (r3 == 0) goto L1e
            qk.p r0 = new qk.p
            r0.<init>(r7, r6, r8, r3)
            return r0
        L1e:
            int r3 = r8.f67440g
            r0.setSoTimeout(r3)
            wk.I r0 = r1.f82376a
            wk.J r0 = r0.q()
            long r3 = (long) r3
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS
            r0.g(r3)
            wk.G r0 = r2.f82373a
            wk.J r0 = r0.q()
            int r8 = r8.f67441h
            long r3 = (long) r8
            r0.g(r3)
            pk.b r8 = new pk.b
            r8.<init>(r7, r6, r1, r2)
            return r8
    }

    public final synchronized void k() {
            r1 = this;
            monitor-enter(r1)
            r0 = 1
            r1.f66212j = r0     // Catch: java.lang.Throwable -> L6
            monitor-exit(r1)
            return
        L6:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L6
            throw r0
    }

    public final void l() throws java.io.IOException {
            r15 = this;
            java.net.Socket r0 = r15.f66206d
            kotlin.jvm.internal.l.d(r0)
            wk.C r1 = r15.f66210h
            kotlin.jvm.internal.l.d(r1)
            wk.B r2 = r15.f66211i
            kotlin.jvm.internal.l.d(r2)
            r3 = 0
            r0.setSoTimeout(r3)
            qk.f$a r4 = new qk.f$a
            mk.d r5 = mk.d.f65635h
            r4.<init>(r5)
            jk.G r6 = r15.f66204b
            jk.a r6 = r6.f61320a
            jk.u r6 = r6.f61331i
            java.lang.String r6 = r6.f61455d
            java.lang.String r7 = "peerName"
            kotlin.jvm.internal.l.g(r6, r7)
            r4.f74554b = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r7 = kk.b.f62963g
            r0.append(r7)
            r7 = 32
            r0.append(r7)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r6 = "<set-?>"
            kotlin.jvm.internal.l.g(r0, r6)
            r4.f74555c = r0
            r4.f74556d = r1
            r4.f74557e = r2
            r4.f74558f = r15
            qk.f r0 = new qk.f
            r0.<init>(r4)
            r15.f66209g = r0
            qk.v r1 = qk.f.f74528b0
            int r2 = r1.f74646a
            r2 = r2 & 16
            r4 = 4
            if (r2 == 0) goto L61
            int[] r1 = r1.f74647b
            r1 = r1[r4]
            goto L64
        L61:
            r1 = 2147483647(0x7fffffff, float:NaN)
        L64:
            r15.f66216o = r1
            qk.s r15 = r0.f74538Y
            java.lang.String r1 = ">> CONNECTION "
            monitor-enter(r15)
            boolean r2 = r15.f74637d     // Catch: java.lang.Throwable -> L95
            if (r2 != 0) goto L151
            java.util.logging.Logger r2 = qk.s.f74633f     // Catch: java.lang.Throwable -> L95
            java.util.logging.Level r6 = java.util.logging.Level.FINE     // Catch: java.lang.Throwable -> L95
            boolean r6 = r2.isLoggable(r6)     // Catch: java.lang.Throwable -> L95
            if (r6 == 0) goto L98
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L95
            wk.i r1 = qk.e.f74524b     // Catch: java.lang.Throwable -> L95
            java.lang.String r1 = r1.o()     // Catch: java.lang.Throwable -> L95
            r6.append(r1)     // Catch: java.lang.Throwable -> L95
            java.lang.String r1 = r6.toString()     // Catch: java.lang.Throwable -> L95
            java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L95
            java.lang.String r1 = kk.b.i(r1, r6)     // Catch: java.lang.Throwable -> L95
            r2.fine(r1)     // Catch: java.lang.Throwable -> L95
            goto L98
        L95:
            r0 = move-exception
            goto L159
        L98:
            wk.B r1 = r15.f74634a     // Catch: java.lang.Throwable -> L95
            wk.i r2 = qk.e.f74524b     // Catch: java.lang.Throwable -> L95
            r1.X(r2)     // Catch: java.lang.Throwable -> L95
            wk.B r1 = r15.f74634a     // Catch: java.lang.Throwable -> L95
            r1.flush()     // Catch: java.lang.Throwable -> L95
            monitor-exit(r15)
            qk.s r1 = r0.f74538Y
            qk.v r15 = r0.f74531M
            monitor-enter(r1)
            java.lang.String r2 = "settings"
            kotlin.jvm.internal.l.g(r15, r2)     // Catch: java.lang.Throwable -> L10f
            boolean r2 = r1.f74637d     // Catch: java.lang.Throwable -> L10f
            if (r2 != 0) goto L147
            int r2 = r15.f74646a     // Catch: java.lang.Throwable -> L10f
            int r2 = java.lang.Integer.bitCount(r2)     // Catch: java.lang.Throwable -> L10f
            int r2 = r2 * 6
            r1.c(r3, r2, r4, r3)     // Catch: java.lang.Throwable -> L10f
            r2 = r3
        Lbf:
            r6 = 10
            if (r2 >= r6) goto L11c
            r6 = 1
            int r7 = r6 << r2
            int r8 = r15.f74646a     // Catch: java.lang.Throwable -> L10f
            r7 = r7 & r8
            if (r7 == 0) goto Lcc
            goto Lcd
        Lcc:
            r6 = r3
        Lcd:
            if (r6 == 0) goto L119
            if (r2 == r4) goto Ld8
            r6 = 7
            if (r2 == r6) goto Ld6
            r6 = r2
            goto Ld9
        Ld6:
            r6 = r4
            goto Ld9
        Ld8:
            r6 = 3
        Ld9:
            wk.B r7 = r1.f74634a     // Catch: java.lang.Throwable -> L10f
            boolean r8 = r7.f82375c     // Catch: java.lang.Throwable -> L10f
            if (r8 != 0) goto L111
            wk.f r8 = r7.f82374b     // Catch: java.lang.Throwable -> L10f
            r9 = 2
            wk.D r10 = r8.S(r9)     // Catch: java.lang.Throwable -> L10f
            int r11 = r10.f82382c     // Catch: java.lang.Throwable -> L10f
            int r12 = r11 + 1
            int r13 = r6 >>> 8
            r13 = r13 & 255(0xff, float:3.57E-43)
            byte r13 = (byte) r13     // Catch: java.lang.Throwable -> L10f
            byte[] r14 = r10.f82380a     // Catch: java.lang.Throwable -> L10f
            r14[r11] = r13     // Catch: java.lang.Throwable -> L10f
            int r11 = r11 + r9
            r6 = r6 & 255(0xff, float:3.57E-43)
            byte r6 = (byte) r6     // Catch: java.lang.Throwable -> L10f
            r14[r12] = r6     // Catch: java.lang.Throwable -> L10f
            r10.f82382c = r11     // Catch: java.lang.Throwable -> L10f
            long r9 = r8.f82414b     // Catch: java.lang.Throwable -> L10f
            r11 = 2
            long r9 = r9 + r11
            r8.f82414b = r9     // Catch: java.lang.Throwable -> L10f
            r7.a()     // Catch: java.lang.Throwable -> L10f
            wk.B r6 = r1.f74634a     // Catch: java.lang.Throwable -> L10f
            int[] r7 = r15.f74647b     // Catch: java.lang.Throwable -> L10f
            r7 = r7[r2]     // Catch: java.lang.Throwable -> L10f
            r6.b(r7)     // Catch: java.lang.Throwable -> L10f
            goto L119
        L10f:
            r15 = move-exception
            goto L14f
        L111:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L10f
            java.lang.String r0 = "closed"
            r15.<init>(r0)     // Catch: java.lang.Throwable -> L10f
            throw r15     // Catch: java.lang.Throwable -> L10f
        L119:
            int r2 = r2 + 1
            goto Lbf
        L11c:
            wk.B r15 = r1.f74634a     // Catch: java.lang.Throwable -> L10f
            r15.flush()     // Catch: java.lang.Throwable -> L10f
            monitor-exit(r1)
            qk.v r15 = r0.f74531M
            int r15 = r15.a()
            r1 = 65535(0xffff, float:9.1834E-41)
            if (r15 == r1) goto L134
            qk.s r2 = r0.f74538Y
            int r15 = r15 - r1
            long r6 = (long) r15
            r2.l(r3, r6)
        L134:
            mk.c r15 = r5.e()
            java.lang.String r1 = r0.f74543c
            qk.f$c r0 = r0.f74539Z
            mk.b r2 = new mk.b
            r2.<init>(r1, r0)
            r0 = 0
            r15.c(r2, r0)
            return
        L147:
            java.io.IOException r15 = new java.io.IOException     // Catch: java.lang.Throwable -> L10f
            java.lang.String r0 = "closed"
            r15.<init>(r0)     // Catch: java.lang.Throwable -> L10f
            throw r15     // Catch: java.lang.Throwable -> L10f
        L14f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10f
            throw r15
        L151:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L95
            java.lang.String r1 = "closed"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L95
            throw r0     // Catch: java.lang.Throwable -> L95
        L159:
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L95
            throw r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Connection{"
            r0.<init>(r1)
            jk.G r1 = r3.f66204b
            jk.a r2 = r1.f61320a
            jk.u r2 = r2.f61331i
            java.lang.String r2 = r2.f61455d
            r0.append(r2)
            r2 = 58
            r0.append(r2)
            jk.a r2 = r1.f61320a
            jk.u r2 = r2.f61331i
            int r2 = r2.f61456e
            r0.append(r2)
            java.lang.String r2 = ", proxy="
            r0.append(r2)
            java.net.Proxy r2 = r1.f61321b
            r0.append(r2)
            java.lang.String r2 = " hostAddress="
            r0.append(r2)
            java.net.InetSocketAddress r1 = r1.f61322c
            r0.append(r1)
            java.lang.String r1 = " cipherSuite="
            r0.append(r1)
            jk.s r1 = r3.f66207e
            if (r1 == 0) goto L41
            jk.i r1 = r1.f61444b
            if (r1 != 0) goto L43
        L41:
            java.lang.String r1 = "none"
        L43:
            r0.append(r1)
            java.lang.String r1 = " protocol="
            r0.append(r1)
            jk.z r3 = r3.f66208f
            r0.append(r3)
            r3 = 125(0x7d, float:1.75E-43)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
