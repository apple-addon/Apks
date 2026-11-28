package p382sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends jk.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f75561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f75562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f75563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f75564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f75565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f75566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f75567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f75568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f75569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f75570j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f75571k;
    public java.lang.String l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public java.lang.String f75572m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f75573n;

    public b() {
            r2 = this;
            r2.<init>()
            r0 = -1
            r2.f75561a = r0
            r2.f75562b = r0
            r2.f75563c = r0
            r2.f75564d = r0
            r2.f75565e = r0
            r2.f75566f = r0
            r2.f75567g = r0
            r2.f75568h = r0
            r2.f75569i = r0
            r2.f75570j = r0
            r2.f75571k = r0
            java.lang.String r0 = ""
            r2.l = r0
            r2.f75572m = r0
            return
    }

    public final p321pb.a a() {
            r28 = this;
            r0 = r28
            pb.a r1 = new pb.a
            r2 = r1
            java.lang.String r1 = r0.l
            r3 = r2
            java.lang.String r2 = r0.f75572m
            r4 = r3
            boolean r3 = r0.f75573n
            r6 = r4
            long r4 = r0.f75562b
            r8 = r6
            long r6 = r0.f75563c
            r10 = r8
            long r8 = r0.f75564d
            r12 = r10
            long r10 = r0.f75565e
            r14 = r12
            long r12 = r0.f75566f
            r16 = r14
            long r14 = r0.f75567g
            r17 = r1
            r18 = r2
            long r1 = r0.f75568h
            r19 = r1
            long r1 = r0.f75569i
            r21 = r1
            long r1 = r0.f75570j
            r24 = r1
            long r0 = r0.f75571k
            r2 = r18
            r26 = r0
            r0 = r16
            r1 = r17
            r16 = r19
            r18 = r21
            r20 = r24
            r22 = r26
            r0.<init>(r1, r2, r3, r4, r6, r8, r10, r12, r14, r16, r18, r20, r22)
            r16 = r0
            return r16
    }

    @Override // jk.p
    public final void callEnd(jk.InterfaceC5166e r5) {
            r4 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r5, r0)
            long r0 = r4.f75571k
            long r2 = r4.f75561a
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto L13
            long r0 = java.lang.System.currentTimeMillis()
            r4.f75571k = r0
        L13:
            lb.a r5 = Oc.c.h()
            com.apple.android.music.metrics.f r5 = r5.f64291c
            if (r5 == 0) goto L3b
            pb.a r4 = r4.a()     // Catch: java.lang.Exception -> L3b
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.f45424q     // Catch: java.lang.Exception -> L3b
            boolean r0 = r0.get()     // Catch: java.lang.Exception -> L3b
            if (r0 != 0) goto L28
            goto L39
        L28:
            java.util.Objects.toString(r4)     // Catch: java.lang.Exception -> L3b
            com.apple.android.music.figarometrics.events.LoadUrlEvent r0 = new com.apple.android.music.figarometrics.events.LoadUrlEvent     // Catch: java.lang.Exception -> L3b
            r0.<init>(r4)     // Catch: java.lang.Exception -> L3b
            boolean r4 = r5.e(r0)     // Catch: java.lang.Exception -> L3b
            if (r4 == 0) goto L39
            r5.d(r0)     // Catch: java.lang.Exception -> L3b
        L39:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L3b
        L3b:
            return
    }

    @Override // jk.p
    public final void callFailed(jk.InterfaceC5166e r5, java.io.IOException r6) {
            r4 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r5 = "ioe"
            kotlin.jvm.internal.l.g(r6, r5)
            long r0 = r4.f75571k
            long r2 = r4.f75561a
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto L18
            long r0 = java.lang.System.currentTimeMillis()
            r4.f75571k = r0
        L18:
            lb.a r5 = Oc.c.h()
            com.apple.android.music.metrics.f r5 = r5.f64291c
            if (r5 == 0) goto L37
            pb.a r4 = r4.a()     // Catch: java.lang.Exception -> L37
            r6.getMessage()     // Catch: java.lang.Exception -> L37
            com.apple.android.music.figarometrics.events.LoadUrlEvent r6 = new com.apple.android.music.figarometrics.events.LoadUrlEvent     // Catch: java.lang.Exception -> L37
            r6.<init>(r4)     // Catch: java.lang.Exception -> L37
            boolean r4 = r5.e(r6)     // Catch: java.lang.Exception -> L37
            if (r4 == 0) goto L35
            r5.d(r6)     // Catch: java.lang.Exception -> L37
        L35:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L37
        L37:
            return
    }

    @Override // jk.p
    public final void callStart(jk.InterfaceC5166e r3) {
            r2 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r3, r0)
            long r0 = java.lang.System.currentTimeMillis()
            r2.f75562b = r0
            jk.A r0 = r3.u()
            jk.u r0 = r0.f61278a
            java.lang.String r0 = r0.f61460i
            r2.l = r0
            jk.A r3 = r3.u()
            java.lang.String r3 = r3.f61279b
            r2.f75572m = r3
            return
    }

    @Override // jk.p
    public final void connectEnd(jk.InterfaceC5166e r1, java.net.InetSocketAddress r2, java.net.Proxy r3, jk.z r4) {
            r0 = this;
            java.lang.String r4 = "call"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r1 = "inetSocketAddress"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "proxy"
            kotlin.jvm.internal.l.g(r3, r1)
            long r1 = java.lang.System.currentTimeMillis()
            r0.f75566f = r1
            return
    }

    @Override // jk.p
    public final void connectStart(jk.InterfaceC5166e r2, java.net.InetSocketAddress r3, java.net.Proxy r4) {
            r1 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "inetSocketAddress"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "proxy"
            kotlin.jvm.internal.l.g(r4, r2)
            long r2 = java.lang.System.currentTimeMillis()
            r1.f75565e = r2
            return
    }

    @Override // jk.p
    public final void connectionAcquired(jk.InterfaceC5166e r3, jk.j r4) {
            r2 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r3 = "connection"
            kotlin.jvm.internal.l.g(r4, r3)
            long r3 = r2.f75565e
            long r0 = r2.f75561a
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L14
            r3 = 1
            goto L15
        L14:
            r3 = 0
        L15:
            r2.f75573n = r3
            return
    }

    @Override // jk.p
    public final void dnsEnd(jk.InterfaceC5166e r2, java.lang.String r3, java.util.List<? extends java.net.InetAddress> r4) {
            r1 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "domainName"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "inetAddressList"
            kotlin.jvm.internal.l.g(r4, r2)
            long r2 = java.lang.System.currentTimeMillis()
            r1.f75564d = r2
            return
    }

    @Override // jk.p
    public final void dnsStart(jk.InterfaceC5166e r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "domainName"
            kotlin.jvm.internal.l.g(r3, r2)
            long r2 = java.lang.System.currentTimeMillis()
            r1.f75563c = r2
            return
    }

    @Override // jk.p
    public final void requestBodyStart(jk.InterfaceC5166e r5) {
            r4 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r5, r0)
            long r0 = r4.f75569i
            long r2 = r4.f75561a
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto L13
            long r0 = java.lang.System.currentTimeMillis()
            r4.f75569i = r0
        L13:
            return
    }

    @Override // jk.p
    public final void requestHeadersStart(jk.InterfaceC5166e r5) {
            r4 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r5, r0)
            long r0 = r4.f75569i
            long r2 = r4.f75561a
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto L13
            long r0 = java.lang.System.currentTimeMillis()
            r4.f75569i = r0
        L13:
            return
    }

    @Override // jk.p
    public final void responseBodyEnd(jk.InterfaceC5166e r1, long r2) {
            r0 = this;
            java.lang.String r2 = "call"
            kotlin.jvm.internal.l.g(r1, r2)
            long r1 = java.lang.System.currentTimeMillis()
            r0.f75571k = r1
            return
    }

    @Override // jk.p
    public final void responseBodyStart(jk.InterfaceC5166e r5) {
            r4 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r5, r0)
            long r0 = r4.f75570j
            long r2 = r4.f75561a
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto L13
            long r0 = java.lang.System.currentTimeMillis()
            r4.f75570j = r0
        L13:
            return
    }

    @Override // jk.p
    public final void responseHeadersStart(jk.InterfaceC5166e r5) {
            r4 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r5, r0)
            long r0 = r4.f75570j
            long r2 = r4.f75561a
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto L13
            long r0 = java.lang.System.currentTimeMillis()
            r4.f75570j = r0
        L13:
            return
    }

    @Override // jk.p
    public final void secureConnectEnd(jk.InterfaceC5166e r1, jk.s r2) {
            r0 = this;
            java.lang.String r2 = "call"
            kotlin.jvm.internal.l.g(r1, r2)
            long r1 = java.lang.System.currentTimeMillis()
            r0.f75568h = r1
            return
    }

    @Override // jk.p
    public final void secureConnectStart(jk.InterfaceC5166e r3) {
            r2 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r3, r0)
            long r0 = java.lang.System.currentTimeMillis()
            r2.f75567g = r0
            return
    }
}
