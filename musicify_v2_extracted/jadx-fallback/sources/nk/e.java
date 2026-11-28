package nk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements jk.InterfaceC5166e {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public volatile boolean f66184H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public volatile nk.c f66185L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public volatile nk.g f66186M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk.y f66187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jk.A f66188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final nk.k f66189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final jk.p f66190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final nk.f f66191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f66192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.Throwable f66193g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public nk.d f66194h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public nk.g f66195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public nk.c f66196k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f66197x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f66198y;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final jk.InterfaceC5167f f66199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile java.util.concurrent.atomic.AtomicInteger f66200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ nk.e f66201c;

        public a(nk.e r1, jk.InterfaceC5167f r2) {
                r0 = this;
                r0.<init>()
                r0.f66201c = r1
                r0.f66199a = r2
                java.util.concurrent.atomic.AtomicInteger r1 = new java.util.concurrent.atomic.AtomicInteger
                r2 = 0
                r1.<init>(r2)
                r0.f66200b = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r10 = this;
                java.lang.String r0 = "Callback failure for "
                java.lang.String r1 = "canceled due to "
                nk.e r2 = r10.f66201c
                jk.A r2 = r2.f66188b
                jk.u r2 = r2.f61278a
                java.lang.String r2 = r2.h()
                java.lang.String r3 = "OkHttp "
                java.lang.String r2 = r3.concat(r2)
                nk.e r3 = r10.f66201c
                java.lang.Thread r4 = java.lang.Thread.currentThread()
                java.lang.String r5 = r4.getName()
                r4.setName(r2)
                nk.f r2 = r3.f66191e     // Catch: java.lang.Throwable -> L3a
                r2.h()     // Catch: java.lang.Throwable -> L3a
                r2 = 0
                jk.D r2 = r3.f()     // Catch: java.lang.Throwable -> L43 java.io.IOException -> L66
                r6 = 1
                jk.f r7 = r10.f66199a     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L40
                r7.onResponse(r3, r2)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L40
                jk.y r0 = r3.f66187a     // Catch: java.lang.Throwable -> L3a
                jk.n r0 = r0.f61503a     // Catch: java.lang.Throwable -> L3a
            L35:
                r0.c(r10)     // Catch: java.lang.Throwable -> L3a
                goto Laf
            L3a:
                r10 = move-exception
                goto Lbb
            L3d:
                r0 = move-exception
                r2 = r6
                goto L44
            L40:
                r1 = move-exception
                r2 = r6
                goto L67
            L43:
                r0 = move-exception
            L44:
                r3.cancel()     // Catch: java.lang.Throwable -> L63
                if (r2 != 0) goto L65
                java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L63
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
                r6.<init>(r1)     // Catch: java.lang.Throwable -> L63
                r6.append(r0)     // Catch: java.lang.Throwable -> L63
                java.lang.String r1 = r6.toString()     // Catch: java.lang.Throwable -> L63
                r2.<init>(r1)     // Catch: java.lang.Throwable -> L63
                L0.a.g(r2, r0)     // Catch: java.lang.Throwable -> L63
                jk.f r1 = r10.f66199a     // Catch: java.lang.Throwable -> L63
                r1.onFailure(r3, r2)     // Catch: java.lang.Throwable -> L63
                goto L65
            L63:
                r0 = move-exception
                goto Lb3
            L65:
                throw r0     // Catch: java.lang.Throwable -> L63
            L66:
                r1 = move-exception
            L67:
                if (r2 == 0) goto La5
                sk.h r2 = sk.h.f75819a     // Catch: java.lang.Throwable -> L63
                sk.h r2 = sk.h.f75819a     // Catch: java.lang.Throwable -> L63
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
                r6.<init>(r0)     // Catch: java.lang.Throwable -> L63
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
                r0.<init>()     // Catch: java.lang.Throwable -> L63
                boolean r7 = r3.f66184H     // Catch: java.lang.Throwable -> L63
                if (r7 == 0) goto L7e
                java.lang.String r7 = "canceled "
                goto L80
            L7e:
                java.lang.String r7 = ""
            L80:
                java.lang.String r8 = "call"
                java.lang.String r9 = " to "
                T1.a.a(r0, r7, r8, r9)     // Catch: java.lang.Throwable -> L63
                jk.A r7 = r3.f66188b     // Catch: java.lang.Throwable -> L63
                jk.u r7 = r7.f61278a     // Catch: java.lang.Throwable -> L63
                java.lang.String r7 = r7.h()     // Catch: java.lang.Throwable -> L63
                r0.append(r7)     // Catch: java.lang.Throwable -> L63
                java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L63
                r6.append(r0)     // Catch: java.lang.Throwable -> L63
                java.lang.String r0 = r6.toString()     // Catch: java.lang.Throwable -> L63
                r2.getClass()     // Catch: java.lang.Throwable -> L63
                r2 = 4
                sk.h.g(r2, r0, r1)     // Catch: java.lang.Throwable -> L63
                goto Laa
            La5:
                jk.f r0 = r10.f66199a     // Catch: java.lang.Throwable -> L63
                r0.onFailure(r3, r1)     // Catch: java.lang.Throwable -> L63
            Laa:
                jk.y r0 = r3.f66187a     // Catch: java.lang.Throwable -> L3a
                jk.n r0 = r0.f61503a     // Catch: java.lang.Throwable -> L3a
                goto L35
            Laf:
                r4.setName(r5)
                return
            Lb3:
                jk.y r1 = r3.f66187a     // Catch: java.lang.Throwable -> L3a
                jk.n r1 = r1.f61503a     // Catch: java.lang.Throwable -> L3a
                r1.c(r10)     // Catch: java.lang.Throwable -> L3a
                throw r0     // Catch: java.lang.Throwable -> L3a
            Lbb:
                r4.setName(r5)
                throw r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends java.lang.ref.WeakReference<nk.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Throwable f66202a;

        public b(nk.e r2, java.lang.Throwable r3) {
                r1 = this;
                java.lang.String r0 = "referent"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>(r2)
                r1.f66202a = r3
                return
        }
    }

    public e(jk.y r3, jk.A r4) {
            r2 = this;
            java.lang.String r0 = "client"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "originalRequest"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.<init>()
            r2.f66187a = r3
            r2.f66188b = r4
            I.k1 r4 = r3.f61505b
            java.lang.Object r4 = r4.f6792a
            nk.k r4 = (nk.k) r4
            r2.f66189c = r4
            J4.R2 r4 = r3.f61511e
            java.lang.Object r4 = r4.f8253a
            jk.p r4 = (jk.p) r4
            java.lang.String r0 = "$this_asFactory"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.f66190d = r4
            nk.f r4 = new nk.f
            r4.<init>(r2)
            int r3 = r3.f61502Z
            long r0 = (long) r3
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            r4.g(r0)
            r2.f66191e = r4
            java.util.concurrent.atomic.AtomicBoolean r3 = new java.util.concurrent.atomic.AtomicBoolean
            r3.<init>()
            r2.f66192f = r3
            r3 = 1
            r2.f66198y = r3
            return
    }

    public final void a(nk.g r3) {
            r2 = this;
            byte[] r0 = kk.b.f62957a
            nk.g r0 = r2.f66195j
            if (r0 != 0) goto L15
            r2.f66195j = r3
            java.util.ArrayList r3 = r3.f66217p
            nk.e$b r0 = new nk.e$b
            java.lang.Throwable r1 = r2.f66193g
            r0.<init>(r2, r1)
            r3.add(r0)
            return
        L15:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Check failed."
            r2.<init>(r3)
            throw r2
    }

    public final <E extends java.io.IOException> E b(E r4) {
            r3 = this;
            byte[] r0 = kk.b.f62957a
            nk.g r0 = r3.f66195j
            if (r0 == 0) goto L29
            monitor-enter(r0)
            java.net.Socket r1 = r3.i()     // Catch: java.lang.Throwable -> L26
            monitor-exit(r0)
            nk.g r2 = r3.f66195j
            if (r2 != 0) goto L1b
            if (r1 == 0) goto L15
            kk.b.e(r1)
        L15:
            jk.p r1 = r3.f66190d
            r1.connectionReleased(r3, r0)
            goto L29
        L1b:
            if (r1 != 0) goto L1e
            goto L29
        L1e:
            java.lang.String r3 = "Check failed."
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>(r3)
            throw r4
        L26:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        L29:
            nk.f r0 = r3.f66191e
            boolean r0 = r0.i()
            if (r0 != 0) goto L33
            r0 = r4
            goto L3f
        L33:
            java.io.InterruptedIOException r0 = new java.io.InterruptedIOException
            java.lang.String r1 = "timeout"
            r0.<init>(r1)
            if (r4 == 0) goto L3f
            r0.initCause(r4)
        L3f:
            if (r4 == 0) goto L4a
            jk.p r4 = r3.f66190d
            kotlin.jvm.internal.l.d(r0)
            r4.callFailed(r3, r0)
            return r0
        L4a:
            jk.p r4 = r3.f66190d
            r4.callEnd(r3)
            return r0
    }

    public final void c() {
            r2 = this;
            sk.h r0 = sk.h.f75819a
            sk.h r0 = sk.h.f75819a
            r0.getClass()
            java.util.logging.Logger r0 = sk.h.f75820b
            java.util.logging.Level r1 = java.util.logging.Level.FINE
            boolean r0 = r0.isLoggable(r1)
            if (r0 == 0) goto L19
            java.lang.Throwable r0 = new java.lang.Throwable
            java.lang.String r1 = "response.body().close()"
            r0.<init>(r1)
            goto L1a
        L19:
            r0 = 0
        L1a:
            r2.f66193g = r0
            jk.p r0 = r2.f66190d
            r0.callStart(r2)
            return
    }

    @Override // jk.InterfaceC5166e
    public final void cancel() {
            r1 = this;
            boolean r0 = r1.f66184H
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r1.f66184H = r0
            nk.c r0 = r1.f66185L
            if (r0 == 0) goto L11
            ok.d r0 = r0.f66160d
            r0.cancel()
        L11:
            nk.g r0 = r1.f66186M
            if (r0 == 0) goto L1c
            java.net.Socket r0 = r0.f66205c
            if (r0 == 0) goto L1c
            kk.b.e(r0)
        L1c:
            jk.p r0 = r1.f66190d
            r0.canceled(r1)
            return
    }

    public final java.lang.Object clone() {
            r2 = this;
            nk.e r0 = new nk.e
            jk.y r1 = r2.f66187a
            jk.A r2 = r2.f66188b
            r0.<init>(r1, r2)
            return r0
    }

    @Override // jk.InterfaceC5166e
    public final jk.D d() {
            r3 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.f66192f
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L40
            nk.f r0 = r3.f66191e
            r0.h()
            r3.c()
            jk.y r0 = r3.f66187a     // Catch: java.lang.Throwable -> L2e
            jk.n r0 = r0.f61503a     // Catch: java.lang.Throwable -> L2e
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L2e
            java.util.ArrayDeque<nk.e> r1 = r0.f61435d     // Catch: java.lang.Throwable -> L30
            r1.add(r3)     // Catch: java.lang.Throwable -> L30
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2e
            jk.D r0 = r3.f()     // Catch: java.lang.Throwable -> L2e
            jk.y r1 = r3.f66187a
            jk.n r1 = r1.f61503a
            r1.getClass()
            java.util.ArrayDeque<nk.e> r2 = r1.f61435d
            r1.b(r2, r3)
            return r0
        L2e:
            r0 = move-exception
            goto L33
        L30:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            throw r1     // Catch: java.lang.Throwable -> L2e
        L33:
            jk.y r1 = r3.f66187a
            jk.n r1 = r1.f61503a
            r1.getClass()
            java.util.ArrayDeque<nk.e> r2 = r1.f61435d
            r1.b(r2, r3)
            throw r0
        L40:
            java.lang.String r3 = "Already Executed"
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r3)
            throw r0
    }

    public final void e(boolean r4) {
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.f66198y     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L1f
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)
            r0 = 0
            if (r4 == 0) goto L1a
            nk.c r4 = r3.f66185L
            if (r4 == 0) goto L1a
            ok.d r1 = r4.f66160d
            r1.cancel()
            r1 = 1
            nk.e r2 = r4.f66157a
            r2.g(r4, r1, r1, r0)
        L1a:
            r3.f66196k = r0
            return
        L1d:
            r4 = move-exception
            goto L27
        L1f:
            java.lang.String r4 = "released"
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1d
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L1d
            throw r0     // Catch: java.lang.Throwable -> L1d
        L27:
            monitor-exit(r3)
            throw r4
    }

    public final jk.D f() throws java.io.IOException {
            r9 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            jk.y r0 = r9.f66187a
            java.util.List<jk.v> r0 = r0.f61507c
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            p042bi.s.D(r0, r2)
            ok.h r0 = new ok.h
            jk.y r1 = r9.f66187a
            r0.<init>(r1)
            r2.add(r0)
            ok.a r0 = new ok.a
            jk.y r1 = r9.f66187a
            jk.m r1 = r1.f61517k
            r0.<init>(r1)
            r2.add(r0)
            lk.a r0 = new lk.a
            jk.y r1 = r9.f66187a
            jk.c r1 = r1.l
            r0.<init>(r1)
            r2.add(r0)
            nk.a r0 = nk.a.f66152a
            r2.add(r0)
            jk.y r0 = r9.f66187a
            java.util.List<jk.v> r0 = r0.f61509d
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            p042bi.s.D(r0, r2)
            ok.b r0 = new ok.b
            r0.<init>()
            r2.add(r0)
            ok.f r0 = new ok.f
            jk.A r5 = r9.f66188b
            jk.y r1 = r9.f66187a
            int r6 = r1.f61504a0
            int r7 = r1.f61506b0
            int r8 = r1.f61508c0
            r3 = 0
            r4 = 0
            r1 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9 = 0
            r2 = 0
            jk.A r3 = r1.f66188b     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L75
            jk.D r0 = r0.b(r3)     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L75
            boolean r3 = r1.f66184H     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L75
            if (r3 != 0) goto L68
            r1.h(r9)
            return r0
        L68:
            kk.b.d(r0)     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L75
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L75
            java.lang.String r3 = "Canceled"
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L75
            throw r0     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L75
        L73:
            r0 = move-exception
            goto L81
        L75:
            r0 = move-exception
            r2 = 1
            java.io.IOException r0 = r1.h(r0)     // Catch: java.lang.Throwable -> L73
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Throwable"
            kotlin.jvm.internal.l.e(r0, r3)     // Catch: java.lang.Throwable -> L73
            throw r0     // Catch: java.lang.Throwable -> L73
        L81:
            if (r2 != 0) goto L86
            r1.h(r9)
        L86:
            throw r0
    }

    public final <E extends java.io.IOException> E g(nk.c r3, boolean r4, boolean r5, E r6) {
            r2 = this;
            java.lang.String r0 = "exchange"
            kotlin.jvm.internal.l.g(r3, r0)
            nk.c r0 = r2.f66185L
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto Le
            goto L60
        Le:
            monitor-enter(r2)
            r3 = 1
            r0 = 0
            if (r4 == 0) goto L1a
            boolean r1 = r2.l     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L20
            goto L1a
        L18:
            r3 = move-exception
            goto L61
        L1a:
            if (r5 == 0) goto L41
            boolean r1 = r2.f66197x     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L41
        L20:
            if (r4 == 0) goto L24
            r2.l = r0     // Catch: java.lang.Throwable -> L18
        L24:
            if (r5 == 0) goto L28
            r2.f66197x = r0     // Catch: java.lang.Throwable -> L18
        L28:
            boolean r4 = r2.l     // Catch: java.lang.Throwable -> L18
            if (r4 != 0) goto L32
            boolean r5 = r2.f66197x     // Catch: java.lang.Throwable -> L18
            if (r5 != 0) goto L32
            r5 = r3
            goto L33
        L32:
            r5 = r0
        L33:
            if (r4 != 0) goto L3e
            boolean r4 = r2.f66197x     // Catch: java.lang.Throwable -> L18
            if (r4 != 0) goto L3e
            boolean r4 = r2.f66198y     // Catch: java.lang.Throwable -> L18
            if (r4 != 0) goto L3e
            r0 = r3
        L3e:
            r4 = r0
            r0 = r5
            goto L42
        L41:
            r4 = r0
        L42:
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L18
            monitor-exit(r2)
            if (r0 == 0) goto L59
            r5 = 0
            r2.f66185L = r5
            nk.g r5 = r2.f66195j
            if (r5 == 0) goto L59
            monitor-enter(r5)
            int r0 = r5.f66214m     // Catch: java.lang.Throwable -> L56
            int r0 = r0 + r3
            r5.f66214m = r0     // Catch: java.lang.Throwable -> L56
            monitor-exit(r5)
            goto L59
        L56:
            r2 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L56
            throw r2
        L59:
            if (r4 == 0) goto L60
            java.io.IOException r2 = r2.b(r6)
            return r2
        L60:
            return r6
        L61:
            monitor-exit(r2)
            throw r3
    }

    public final java.io.IOException h(java.io.IOException r3) {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f66198y     // Catch: java.lang.Throwable -> L12
            r1 = 0
            if (r0 == 0) goto L14
            r2.f66198y = r1     // Catch: java.lang.Throwable -> L12
            boolean r0 = r2.l     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L14
            boolean r0 = r2.f66197x     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L14
            r1 = 1
            goto L14
        L12:
            r3 = move-exception
            goto L1f
        L14:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)
            if (r1 == 0) goto L1e
            java.io.IOException r2 = r2.b(r3)
            return r2
        L1e:
            return r3
        L1f:
            monitor-exit(r2)
            throw r3
    }

    public final java.net.Socket i() {
            r7 = this;
            r0 = 1
            nk.g r1 = r7.f66195j
            kotlin.jvm.internal.l.d(r1)
            byte[] r2 = kk.b.f62957a
            java.util.ArrayList r2 = r1.f66217p
            java.util.Iterator r3 = r2.iterator()
            r4 = 0
        Lf:
            boolean r5 = r3.hasNext()
            r6 = -1
            if (r5 == 0) goto L29
            java.lang.Object r5 = r3.next()
            java.lang.ref.Reference r5 = (java.lang.ref.Reference) r5
            java.lang.Object r5 = r5.get()
            boolean r5 = kotlin.jvm.internal.l.c(r5, r7)
            if (r5 == 0) goto L27
            goto L2a
        L27:
            int r4 = r4 + r0
            goto Lf
        L29:
            r4 = r6
        L2a:
            if (r4 == r6) goto L6d
            r2.remove(r4)
            r3 = 0
            r7.f66195j = r3
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L6c
            long r4 = java.lang.System.nanoTime()
            r1.f66218q = r4
            nk.k r7 = r7.f66189c
            r7.getClass()
            byte[] r2 = kk.b.f62957a
            boolean r2 = r1.f66212j
            mk.c r4 = r7.f66227c
            if (r2 != 0) goto L56
            int r2 = r7.f66225a
            if (r2 != 0) goto L50
            goto L56
        L50:
            nk.j r7 = r7.f66228d
            mk.c.d(r4, r7)
            return r3
        L56:
            r1.f66212j = r0
            java.util.concurrent.ConcurrentLinkedQueue<nk.g> r7 = r7.f66229e
            r7.remove(r1)
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L66
            r4.a()
        L66:
            java.net.Socket r7 = r1.f66206d
            kotlin.jvm.internal.l.d(r7)
            return r7
        L6c:
            return r3
        L6d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            r7.<init>(r0)
            throw r7
    }

    @Override // jk.InterfaceC5166e
    public final boolean isCanceled() {
            r0 = this;
            boolean r0 = r0.f66184H
            return r0
    }

    @Override // jk.InterfaceC5166e
    public final jk.A u() {
            r0 = this;
            jk.A r0 = r0.f66188b
            return r0
    }

    @Override // jk.InterfaceC5166e
    public final void z0(jk.InterfaceC5167f r5) {
            r4 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.f66192f
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L78
            r4.c()
            jk.y r0 = r4.f66187a
            jk.n r0 = r0.f61503a
            nk.e$a r1 = new nk.e$a
            r1.<init>(r4, r5)
            r0.getClass()
            monitor-enter(r0)
            java.util.ArrayDeque<nk.e$a> r5 = r0.f61433b     // Catch: java.lang.Throwable -> L75
            r5.add(r1)     // Catch: java.lang.Throwable -> L75
            jk.A r4 = r4.f66188b     // Catch: java.lang.Throwable -> L75
            jk.u r4 = r4.f61278a     // Catch: java.lang.Throwable -> L75
            java.lang.String r4 = r4.f61455d     // Catch: java.lang.Throwable -> L75
            java.util.ArrayDeque<nk.e$a> r5 = r0.f61434c     // Catch: java.lang.Throwable -> L75
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L75
        L2b:
            boolean r2 = r5.hasNext()     // Catch: java.lang.Throwable -> L75
            if (r2 == 0) goto L46
            java.lang.Object r2 = r5.next()     // Catch: java.lang.Throwable -> L75
            nk.e$a r2 = (nk.e.a) r2     // Catch: java.lang.Throwable -> L75
            nk.e r3 = r2.f66201c     // Catch: java.lang.Throwable -> L75
            jk.A r3 = r3.f66188b     // Catch: java.lang.Throwable -> L75
            jk.u r3 = r3.f61278a     // Catch: java.lang.Throwable -> L75
            java.lang.String r3 = r3.f61455d     // Catch: java.lang.Throwable -> L75
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)     // Catch: java.lang.Throwable -> L75
            if (r3 == 0) goto L2b
            goto L68
        L46:
            java.util.ArrayDeque<nk.e$a> r5 = r0.f61433b     // Catch: java.lang.Throwable -> L75
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L75
        L4c:
            boolean r2 = r5.hasNext()     // Catch: java.lang.Throwable -> L75
            if (r2 == 0) goto L67
            java.lang.Object r2 = r5.next()     // Catch: java.lang.Throwable -> L75
            nk.e$a r2 = (nk.e.a) r2     // Catch: java.lang.Throwable -> L75
            nk.e r3 = r2.f66201c     // Catch: java.lang.Throwable -> L75
            jk.A r3 = r3.f66188b     // Catch: java.lang.Throwable -> L75
            jk.u r3 = r3.f61278a     // Catch: java.lang.Throwable -> L75
            java.lang.String r3 = r3.f61455d     // Catch: java.lang.Throwable -> L75
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)     // Catch: java.lang.Throwable -> L75
            if (r3 == 0) goto L4c
            goto L68
        L67:
            r2 = 0
        L68:
            if (r2 == 0) goto L6e
            java.util.concurrent.atomic.AtomicInteger r4 = r2.f66200b     // Catch: java.lang.Throwable -> L75
            r1.f66200b = r4     // Catch: java.lang.Throwable -> L75
        L6e:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L75
            monitor-exit(r0)
            r0.d()
            return
        L75:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        L78:
            java.lang.String r4 = "Already Executed"
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            r5.<init>(r4)
            throw r5
    }
}
