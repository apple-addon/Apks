package qk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements ok.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.List<java.lang.String> f74591g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.util.List<java.lang.String> f74592h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final nk.g f74593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ok.f f74594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qk.f f74595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile qk.r f74596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final jk.z f74597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f74598f;

    static {
            java.lang.String r8 = ":method"
            java.lang.String r9 = ":path"
            java.lang.String r0 = "connection"
            java.lang.String r1 = "host"
            java.lang.String r2 = "keep-alive"
            java.lang.String r3 = "proxy-connection"
            java.lang.String r4 = "te"
            java.lang.String r5 = "transfer-encoding"
            java.lang.String r6 = "encoding"
            java.lang.String r7 = "upgrade"
            java.lang.String r10 = ":scheme"
            java.lang.String r11 = ":authority"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11}
            java.util.List r0 = kk.b.l(r0)
            qk.p.f74591g = r0
            java.lang.String r5 = "te"
            java.lang.String r6 = "transfer-encoding"
            java.lang.String r1 = "connection"
            java.lang.String r2 = "host"
            java.lang.String r3 = "keep-alive"
            java.lang.String r4 = "proxy-connection"
            java.lang.String r7 = "encoding"
            java.lang.String r8 = "upgrade"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7, r8}
            java.util.List r0 = kk.b.l(r0)
            qk.p.f74592h = r0
            return
    }

    public p(jk.y r2, nk.g r3, ok.f r4, qk.f r5) {
            r1 = this;
            java.lang.String r0 = "client"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "http2Connection"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f74593a = r3
            r1.f74594b = r4
            r1.f74595c = r5
            jk.z r3 = jk.z.H2_PRIOR_KNOWLEDGE
            java.util.List<jk.z> r2 = r2.f61498V
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L23
            goto L25
        L23:
            jk.z r3 = jk.z.HTTP_2
        L25:
            r1.f74597e = r3
            return
    }

    @Override // ok.d
    public final void a() {
            r0 = this;
            qk.r r0 = r0.f74596d
            kotlin.jvm.internal.l.d(r0)
            qk.r$a r0 = r0.f()
            r0.close()
            return
    }

    @Override // ok.d
    public final nk.g b() {
            r0 = this;
            nk.g r0 = r0.f74593a
            return r0
    }

    @Override // ok.d
    public final wk.I c(jk.D r1) {
            r0 = this;
            qk.r r0 = r0.f74596d
            kotlin.jvm.internal.l.d(r0)
            qk.r$b r0 = r0.f74617i
            return r0
    }

    @Override // ok.d
    public final void cancel() {
            r1 = this;
            r0 = 1
            r1.f74598f = r0
            qk.r r1 = r1.f74596d
            if (r1 == 0) goto Lc
            qk.b r0 = qk.b.CANCEL
            r1.e(r0)
        Lc:
            return
    }

    @Override // ok.d
    public final void d(jk.A r13) {
            r12 = this;
            r0 = 1
            java.lang.String r1 = "request"
            kotlin.jvm.internal.l.g(r13, r1)
            qk.r r1 = r12.f74596d
            if (r1 == 0) goto Lb
            return
        Lb:
            jk.C r1 = r13.f61281d
            r2 = 0
            if (r1 == 0) goto L12
            r1 = r0
            goto L13
        L12:
            r1 = r2
        L13:
            java.util.ArrayList r3 = new java.util.ArrayList
            jk.t r4 = r13.f61280c
            int r5 = r4.size()
            int r5 = r5 + 4
            r3.<init>(r5)
            qk.c r5 = new qk.c
            wk.i r6 = qk.c.f74499f
            java.lang.String r7 = r13.f61279b
            r5.<init>(r6, r7)
            r3.add(r5)
            qk.c r5 = new qk.c
            wk.i r6 = qk.c.f74500g
            java.lang.String r7 = "url"
            jk.u r8 = r13.f61278a
            kotlin.jvm.internal.l.g(r8, r7)
            java.lang.String r7 = r8.b()
            java.lang.String r9 = r8.d()
            if (r9 == 0) goto L55
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r7)
            r7 = 63
            r10.append(r7)
            r10.append(r9)
            java.lang.String r7 = r10.toString()
        L55:
            r5.<init>(r6, r7)
            r3.add(r5)
            java.lang.String r5 = "Host"
            jk.t r13 = r13.f61280c
            java.lang.String r13 = r13.d(r5)
            if (r13 == 0) goto L6f
            qk.c r5 = new qk.c
            wk.i r6 = qk.c.f74502i
            r5.<init>(r6, r13)
            r3.add(r5)
        L6f:
            qk.c r13 = new qk.c
            wk.i r5 = qk.c.f74501h
            java.lang.String r6 = r8.f61452a
            r13.<init>(r5, r6)
            r3.add(r13)
            int r13 = r4.size()
            r5 = r2
        L80:
            if (r5 >= r13) goto Lc0
            java.lang.String r6 = r4.e(r5)
            java.util.Locale r7 = java.util.Locale.US
            java.lang.String r8 = "US"
            kotlin.jvm.internal.l.f(r7, r8)
            java.lang.String r6 = r6.toLowerCase(r7)
            java.lang.String r7 = "this as java.lang.String).toLowerCase(locale)"
            kotlin.jvm.internal.l.f(r6, r7)
            java.util.List<java.lang.String> r7 = qk.p.f74591g
            boolean r7 = r7.contains(r6)
            if (r7 == 0) goto Lb2
            java.lang.String r7 = "te"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto Lbe
            java.lang.String r7 = r4.q(r5)
            java.lang.String r8 = "trailers"
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto Lbe
        Lb2:
            qk.c r7 = new qk.c
            java.lang.String r8 = r4.q(r5)
            r7.<init>(r6, r8)
            r3.add(r7)
        Lbe:
            int r5 = r5 + r0
            goto L80
        Lc0:
            qk.f r8 = r12.f74595c
            r8.getClass()
            r9 = r1 ^ 1
            qk.s r13 = r8.f74538Y
            monitor-enter(r13)
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L159
            int r4 = r8.f74545e     // Catch: java.lang.Throwable -> Ld8
            r5 = 1073741823(0x3fffffff, float:1.9999999)
            if (r4 <= r5) goto Ldc
            qk.b r4 = qk.b.REFUSED_STREAM     // Catch: java.lang.Throwable -> Ld8
            r8.i(r4)     // Catch: java.lang.Throwable -> Ld8
            goto Ldc
        Ld8:
            r0 = move-exception
            r12 = r0
            goto L162
        Ldc:
            boolean r4 = r8.f74546f     // Catch: java.lang.Throwable -> Ld8
            if (r4 != 0) goto L15c
            int r7 = r8.f74545e     // Catch: java.lang.Throwable -> Ld8
            int r4 = r7 + 2
            r8.f74545e = r4     // Catch: java.lang.Throwable -> Ld8
            qk.r r6 = new qk.r     // Catch: java.lang.Throwable -> Ld8
            r11 = 0
            r10 = 0
            r6.<init>(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Ld8
            if (r1 == 0) goto L101
            long r4 = r8.f74535V     // Catch: java.lang.Throwable -> Ld8
            long r10 = r8.f74536W     // Catch: java.lang.Throwable -> Ld8
            int r1 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r1 >= 0) goto L101
            long r4 = r6.f74613e     // Catch: java.lang.Throwable -> Ld8
            long r10 = r6.f74614f     // Catch: java.lang.Throwable -> Ld8
            int r1 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r1 < 0) goto L100
            goto L101
        L100:
            r0 = r2
        L101:
            boolean r1 = r6.h()     // Catch: java.lang.Throwable -> Ld8
            if (r1 == 0) goto L110
            java.util.LinkedHashMap r1 = r8.f74542b     // Catch: java.lang.Throwable -> Ld8
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> Ld8
            r1.put(r2, r6)     // Catch: java.lang.Throwable -> Ld8
        L110:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Ld8
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L159
            qk.s r1 = r8.f74538Y     // Catch: java.lang.Throwable -> L159
            r1.i(r9, r7, r3)     // Catch: java.lang.Throwable -> L159
            monitor-exit(r13)
            if (r0 == 0) goto L120
            qk.s r13 = r8.f74538Y
            r13.flush()
        L120:
            r12.f74596d = r6
            boolean r13 = r12.f74598f
            if (r13 != 0) goto L147
            qk.r r13 = r12.f74596d
            kotlin.jvm.internal.l.d(r13)
            qk.r$c r13 = r13.f74619k
            ok.f r0 = r12.f74594b
            int r0 = r0.f67440g
            long r0 = (long) r0
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            r13.g(r0)
            qk.r r13 = r12.f74596d
            kotlin.jvm.internal.l.d(r13)
            qk.r$c r13 = r13.l
            ok.f r12 = r12.f74594b
            int r12 = r12.f67441h
            long r0 = (long) r12
            r13.g(r0)
            return
        L147:
            qk.r r12 = r12.f74596d
            kotlin.jvm.internal.l.d(r12)
            qk.b r13 = qk.b.CANCEL
            r12.e(r13)
            java.io.IOException r12 = new java.io.IOException
            java.lang.String r13 = "Canceled"
            r12.<init>(r13)
            throw r12
        L159:
            r0 = move-exception
            r12 = r0
            goto L164
        L15c:
            qk.a r12 = new qk.a     // Catch: java.lang.Throwable -> Ld8
            r12.<init>()     // Catch: java.lang.Throwable -> Ld8
            throw r12     // Catch: java.lang.Throwable -> Ld8
        L162:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L159
            throw r12     // Catch: java.lang.Throwable -> L159
        L164:
            monitor-exit(r13)
            throw r12
    }

    @Override // ok.d
    public final wk.G e(jk.A r1, long r2) {
            r0 = this;
            java.lang.String r2 = "request"
            kotlin.jvm.internal.l.g(r1, r2)
            qk.r r0 = r0.f74596d
            kotlin.jvm.internal.l.d(r0)
            qk.r$a r0 = r0.f()
            return r0
    }

    @Override // ok.d
    public final jk.D.a f(boolean r10) {
            r9 = this;
            qk.r r0 = r9.f74596d
            if (r0 == 0) goto Lc2
            monitor-enter(r0)
            qk.r$c r1 = r0.f74619k     // Catch: java.lang.Throwable -> La8
            r1.h()     // Catch: java.lang.Throwable -> La8
        La:
            java.util.ArrayDeque<jk.t> r1 = r0.f74615g     // Catch: java.lang.Throwable -> L1a
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L1d
            qk.b r1 = r0.f74620m     // Catch: java.lang.Throwable -> L1a
            if (r1 != 0) goto L1d
            r0.k()     // Catch: java.lang.Throwable -> L1a
            goto La
        L1a:
            r9 = move-exception
            goto Lba
        L1d:
            qk.r$c r1 = r0.f74619k     // Catch: java.lang.Throwable -> La8
            r1.k()     // Catch: java.lang.Throwable -> La8
            java.util.ArrayDeque<jk.t> r1 = r0.f74615g     // Catch: java.lang.Throwable -> La8
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> La8
            if (r1 != 0) goto Laa
            java.util.ArrayDeque<jk.t> r1 = r0.f74615g     // Catch: java.lang.Throwable -> La8
            java.lang.Object r1 = r1.removeFirst()     // Catch: java.lang.Throwable -> La8
            java.lang.String r2 = "headersQueue.removeFirst()"
            kotlin.jvm.internal.l.f(r1, r2)     // Catch: java.lang.Throwable -> La8
            jk.t r1 = (jk.t) r1     // Catch: java.lang.Throwable -> La8
            monitor-exit(r0)
            jk.z r9 = r9.f74597e
            java.lang.String r0 = "protocol"
            kotlin.jvm.internal.l.g(r9, r0)
            jk.t$a r0 = new jk.t$a
            r0.<init>()
            int r2 = r1.size()
            r3 = 0
            r4 = 0
            r5 = r3
        L4b:
            if (r4 >= r2) goto L7e
            java.lang.String r6 = r1.e(r4)
            java.lang.String r7 = r1.q(r4)
            java.lang.String r8 = ":status"
            boolean r8 = kotlin.jvm.internal.l.c(r6, r8)
            if (r8 == 0) goto L70
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "HTTP/1.1 "
            r5.<init>(r6)
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            ok.i r5 = ok.i.a.a(r5)
            goto L7b
        L70:
            java.util.List<java.lang.String> r8 = qk.p.f74592h
            boolean r8 = r8.contains(r6)
            if (r8 != 0) goto L7b
            r0.c(r6, r7)
        L7b:
            int r4 = r4 + 1
            goto L4b
        L7e:
            if (r5 == 0) goto La0
            jk.D$a r1 = new jk.D$a
            r1.<init>()
            r1.f61306b = r9
            int r9 = r5.f67448b
            r1.f61307c = r9
            java.lang.String r9 = r5.f67449c
            r1.f61308d = r9
            jk.t r9 = r0.e()
            r1.c(r9)
            if (r10 == 0) goto L9f
            int r9 = r1.f61307c
            r10 = 100
            if (r9 != r10) goto L9f
            return r3
        L9f:
            return r1
        La0:
            java.net.ProtocolException r9 = new java.net.ProtocolException
            java.lang.String r10 = "Expected ':status' header not present"
            r9.<init>(r10)
            throw r9
        La8:
            r9 = move-exception
            goto Lc0
        Laa:
            java.io.IOException r9 = r0.f74621n     // Catch: java.lang.Throwable -> La8
            if (r9 == 0) goto Laf
            goto Lb9
        Laf:
            qk.w r9 = new qk.w     // Catch: java.lang.Throwable -> La8
            qk.b r10 = r0.f74620m     // Catch: java.lang.Throwable -> La8
            kotlin.jvm.internal.l.d(r10)     // Catch: java.lang.Throwable -> La8
            r9.<init>(r10)     // Catch: java.lang.Throwable -> La8
        Lb9:
            throw r9     // Catch: java.lang.Throwable -> La8
        Lba:
            qk.r$c r10 = r0.f74619k     // Catch: java.lang.Throwable -> La8
            r10.k()     // Catch: java.lang.Throwable -> La8
            throw r9     // Catch: java.lang.Throwable -> La8
        Lc0:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La8
            throw r9
        Lc2:
            java.io.IOException r9 = new java.io.IOException
            java.lang.String r10 = "stream wasn't created"
            r9.<init>(r10)
            throw r9
    }

    @Override // ok.d
    public final void g() {
            r0 = this;
            qk.f r0 = r0.f74595c
            r0.flush()
            return
    }

    @Override // ok.d
    public final long h(jk.D r1) {
            r0 = this;
            boolean r0 = ok.e.a(r1)
            if (r0 != 0) goto L9
            r0 = 0
            return r0
        L9:
            long r0 = kk.b.k(r1)
            return r0
    }
}
