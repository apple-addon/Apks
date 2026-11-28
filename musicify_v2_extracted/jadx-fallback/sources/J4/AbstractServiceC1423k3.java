package J4;

/* JADX INFO: renamed from: J4.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceC1423k3 extends androidx.lifecycle.F {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f8673k = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f8674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Handler f8675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public J4.AbstractServiceC1423k3.b f8676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public J4.C1442o2 f8677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public J4.C1434n f8678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F.C1093a f8679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.music.player.MediaPlaybackService.a f8680h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8681j;

    /* JADX INFO: renamed from: J4.k3$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J4.AbstractServiceC1423k3 f8682a;

        public a(J4.AbstractServiceC1423k3 r1) {
                r0 = this;
                r0.<init>()
                r0.f8682a = r1
                return
        }

        public final Zf.q<java.lang.Boolean> a(J4.C1452q2 r3) {
                r2 = this;
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 31
                if (r0 < r1) goto L4c
                r1 = 33
                if (r0 < r1) goto Lb
                goto L4c
            Lb:
                android.os.Looper r0 = android.os.Looper.myLooper()
                android.os.Looper r1 = android.os.Looper.getMainLooper()
                if (r0 == r1) goto L31
                D9.l r0 = new D9.l
                r0.<init>(r2, r3)
                J4.k3 r2 = r2.f8682a
                android.os.Handler r2 = r2.f8675c
                java.util.Objects.requireNonNull(r2)
                Zf.w r3 = new Zf.w
                r3.<init>()
                Zf.w$a r1 = new Zf.w$a
                r1.<init>(r3, r0)
                r3.f28438h = r1
                r2.post(r3)
                return r3
            L31:
                J4.k3 r0 = r2.f8682a
                int r1 = J4.AbstractServiceC1423k3.f8673k
                J4.o2 r0 = r0.c()
                boolean r0 = r0.f8890x
                if (r0 != 0) goto L45
                J4.k3 r2 = r2.f8682a
                r0 = 1
                Zf.a$a r2 = r2.g(r3, r0)
                return r2
            L45:
                java.lang.Boolean r2 = java.lang.Boolean.TRUE
                Zf.o r2 = Zf.m.j1(r2)
                return r2
            L4c:
                java.lang.Boolean r2 = java.lang.Boolean.TRUE
                Zf.o r2 = Zf.m.j1(r2)
                return r2
        }
    }

    /* JADX INFO: renamed from: J4.k3$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends J4.InterfaceC1458s.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.ref.WeakReference<J4.AbstractServiceC1423k3> f8683f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final android.os.Handler f8684g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final java.util.Set<J4.InterfaceC1449q> f8685h;

        public b(J4.AbstractServiceC1423k3 r2) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = "androidx.media3.session.IMediaSessionService"
                r1.attachInterface(r1, r0)
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r0.<init>(r2)
                r1.f8683f = r0
                android.content.Context r2 = r2.getApplicationContext()
                android.os.Handler r0 = new android.os.Handler
                android.os.Looper r2 = r2.getMainLooper()
                r0.<init>(r2)
                r1.f8684g = r0
                java.util.HashSet r2 = new java.util.HashSet
                r2.<init>()
                java.util.Set r2 = java.util.Collections.synchronizedSet(r2)
                r1.f8685h = r2
                return
        }

        @Override // J4.InterfaceC1458s
        public final void R1(J4.InterfaceC1449q r9, android.os.Bundle r10) {
                r8 = this;
                if (r9 == 0) goto L4
                if (r10 != 0) goto L7
            L4:
                r2 = r9
                goto L8c
            L7:
                J4.l r4 = J4.C1424l.a(r10)     // Catch: java.lang.RuntimeException -> L80
                java.lang.ref.WeakReference<J4.k3> r10 = r8.f8683f
                java.lang.Object r10 = r10.get()
                J4.k3 r10 = (J4.AbstractServiceC1423k3) r10
                if (r10 != 0) goto L19
                com.apple.android.music.library3.librarypin.o.h(r9)
                return
            L19:
                int r0 = android.os.Binder.getCallingPid()
                int r1 = android.os.Binder.getCallingUid()
                long r6 = android.os.Binder.clearCallingIdentity()
                if (r0 == 0) goto L28
                goto L2a
            L28:
                int r0 = r4.f8695d
            L2a:
                java.lang.String r2 = r4.f8694c
                int r3 = com.apple.android.music.library3.librarypin.o.e(r1, r10, r2)
                if (r3 == 0) goto L54
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                java.lang.String r10 = "Ignoring connection from invalid package name "
                r8.<init>(r10)
                r8.append(r2)
                java.lang.String r10 = " (uid="
                r8.append(r10)
                r8.append(r1)
                java.lang.String r10 = ")"
                r8.append(r10)
                java.lang.String r8 = r8.toString()
                C3.C1005x.g(r8)
                com.apple.android.music.library3.librarypin.o.h(r9)
                return
            L54:
                K4.B$b r3 = new K4.B$b
                r3.<init>(r2, r0, r1)
                android.content.Context r10 = r10.getApplicationContext()
                K4.B r10 = K4.B.a(r10)
                boolean r5 = r10.b(r3)
                java.util.Set<J4.q> r10 = r8.f8685h
                r10.add(r9)
                android.os.Handler r10 = r8.f8684g     // Catch: java.lang.Throwable -> L7a
                J4.l3 r0 = new J4.l3     // Catch: java.lang.Throwable -> L7a
                r1 = r8
                r2 = r9
                r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L7a
                r10.post(r0)     // Catch: java.lang.Throwable -> L7a
                android.os.Binder.restoreCallingIdentity(r6)
                return
            L7a:
                r0 = move-exception
                r8 = r0
                android.os.Binder.restoreCallingIdentity(r6)
                throw r8
            L80:
                r0 = move-exception
                r2 = r9
                r8 = r0
                java.lang.String r9 = "Ignoring malformed Bundle for ConnectionRequest"
                C3.C1005x.h(r9, r8)
                com.apple.android.music.library3.librarypin.o.h(r2)
                return
            L8c:
                com.apple.android.music.library3.librarypin.o.h(r2)
                return
        }
    }

    public AbstractServiceC1423k3() {
            r2 = this;
            r2.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f8674b = r0
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r2.f8675c = r0
            F.a r0 = new F.a
            r0.<init>()
            r2.f8679g = r0
            return
    }

    public static J4.C1452q2.e b(android.content.Intent r10) {
            android.content.ComponentName r0 = r10.getComponent()
            if (r0 == 0) goto Lb
            java.lang.String r0 = r0.getPackageName()
            goto Ld
        Lb:
            java.lang.String r0 = "androidx.media3.session.MediaSessionService"
        Ld:
            java.lang.String r1 = "androidx.media3.session.hint.controller_info_type"
            java.lang.String r2 = "android.intent.action.MEDIA_BUTTON"
            android.os.Bundle r9 = F9.g.d(r1, r2)
            android.os.Bundle r1 = r10.getExtras()
            if (r1 == 0) goto L20
            java.lang.String r2 = "androidx.media3.session.hint.intent_extras"
            r9.putBundle(r2, r1)
        L20:
            android.net.Uri r10 = r10.getData()
            if (r10 == 0) goto L5a
            J4.v4 r1 = J4.G2.f8071E
            java.util.List r1 = r10.getPathSegments()
            java.lang.String r2 = r10.getScheme()
            java.lang.String r3 = "androidx"
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L53
            java.lang.String r10 = r10.getAuthority()
            java.lang.String r2 = "media3.session"
            boolean r10 = java.util.Objects.equals(r10, r2)
            if (r10 == 0) goto L53
            boolean r10 = r1.isEmpty()
            if (r10 == 0) goto L4b
            goto L53
        L4b:
            r10 = 0
            java.lang.Object r10 = r1.get(r10)
            java.lang.String r10 = (java.lang.String) r10
            goto L55
        L53:
            java.lang.String r10 = ""
        L55:
            java.lang.String r1 = "androidx.media3.session.hint.session_id"
            r9.putString(r1, r10)
        L5a:
            J4.q2$e r3 = new J4.q2$e
            K4.B$b r4 = new K4.B$b
            r10 = -1
            r4.<init>(r0, r10, r10)
            r7 = 0
            r8 = 0
            r5 = 1010001300(0x3c336594, float:0.010949511)
            r6 = 9
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r3
    }

    public final void a(J4.C1452q2 r5) {
            r4 = this;
            J4.G2 r0 = r5.f8937a
            boolean r0 = r0.p()
            r1 = 1
            r0 = r0 ^ r1
            java.lang.String r2 = "session is already released"
            F3.m.m(r2, r0)
            java.lang.Object r0 = r4.f8674b
            monitor-enter(r0)
            F.a r2 = r4.f8679g     // Catch: java.lang.Throwable -> L3f
            J4.G2 r3 = r5.f8937a     // Catch: java.lang.Throwable -> L3f
            java.lang.String r3 = r3.f8085i     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Throwable -> L3f
            J4.q2 r2 = (J4.C1452q2) r2     // Catch: java.lang.Throwable -> L3f
            if (r2 == 0) goto L22
            if (r2 != r5) goto L21
            goto L22
        L21:
            r1 = 0
        L22:
            java.lang.String r3 = "Session ID should be unique"
            F3.m.m(r3, r1)     // Catch: java.lang.Throwable -> L3f
            F.a r1 = r4.f8679g     // Catch: java.lang.Throwable -> L3f
            J4.G2 r3 = r5.f8937a     // Catch: java.lang.Throwable -> L3f
            java.lang.String r3 = r3.f8085i     // Catch: java.lang.Throwable -> L3f
            r1.put(r3, r5)     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            if (r2 != 0) goto L3e
            android.os.Handler r0 = r4.f8675c
            J4.t2 r1 = new J4.t2
            r2 = 1
            r1.<init>(r4, r2, r5)
            C3.d0.S(r0, r1)
        L3e:
            return
        L3f:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            throw r4
    }

    public final J4.C1442o2 c() {
            r3 = this;
            J4.o2 r0 = r3.f8677e
            if (r0 != 0) goto L38
            android.content.Context r0 = r3.getBaseContext()
            java.lang.String r1 = "Accessing service context before onCreate()"
            F3.m.u(r0, r1)
            J4.p$a r0 = new J4.p$a
            android.content.Context r1 = r3.getApplicationContext()
            r0.<init>(r1)
            boolean r1 = r0.f8918d
            r2 = 1
            r1 = r1 ^ r2
            F3.m.y(r1)
            J4.p r1 = new J4.p
            r1.<init>(r0)
            r0.f8918d = r2
            J4.o2 r0 = new J4.o2
            J4.n r2 = r3.f8678f
            if (r2 != 0) goto L31
            J4.n r2 = new J4.n
            r2.<init>(r3)
            r3.f8678f = r2
        L31:
            J4.n r2 = r3.f8678f
            r0.<init>(r3, r1, r2)
            r3.f8677e = r0
        L38:
            J4.o2 r3 = r3.f8677e
            return r3
    }

    public final java.util.ArrayList d() {
            r2 = this;
            java.lang.Object r0 = r2.f8674b
            monitor-enter(r0)
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L10
            F.a r2 = r2.f8679g     // Catch: java.lang.Throwable -> L10
            java.util.Collection r2 = r2.values()     // Catch: java.lang.Throwable -> L10
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L10
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return r1
        L10:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r2
    }

    public final boolean e(J4.C1452q2 r2) {
            r1 = this;
            java.lang.Object r0 = r1.f8674b
            monitor-enter(r0)
            F.a r1 = r1.f8679g     // Catch: java.lang.Throwable -> Lf
            J4.G2 r2 = r2.f8937a     // Catch: java.lang.Throwable -> Lf
            java.lang.String r2 = r2.f8085i     // Catch: java.lang.Throwable -> Lf
            boolean r1 = r1.containsKey(r2)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r1
        Lf:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
    }

    public abstract J4.A1.b f(J4.C1452q2.e r1);

    public final Zf.a.C0322a g(J4.C1452q2 r3, boolean r4) {
            r2 = this;
            J4.o2 r0 = r2.c()
            boolean r4 = r0.d(r4)
            J4.o2 r0 = r2.c()
            r0.getClass()
            J4.g2 r1 = new J4.g2
            r1.<init>(r0, r3, r4)
            T1.c$d r3 = T1.c.a(r1)
            J3.c r4 = new J3.c
            r0 = 2
            r4.<init>(r0)
            java.util.concurrent.Executor r0 = r2.getMainExecutor()
            Zf.f$a r3 = Zf.m.k1(r3, r4, r0)
            C2.d r4 = new C2.d
            r4.<init>(r2)
            java.util.concurrent.Executor r2 = r2.getMainExecutor()
            Zf.a$a r2 = Zf.m.h1(r3, r4, r2)
            return r2
    }

    public final void h(J4.C1452q2 r4) {
            r3 = this;
            java.lang.Object r0 = r3.f8674b
            monitor-enter(r0)
            F.a r1 = r3.f8679g     // Catch: java.lang.Throwable -> L28
            J4.G2 r2 = r4.f8937a     // Catch: java.lang.Throwable -> L28
            java.lang.String r2 = r2.f8085i     // Catch: java.lang.Throwable -> L28
            boolean r1 = r1.containsKey(r2)     // Catch: java.lang.Throwable -> L28
            java.lang.String r2 = "session not found"
            F3.m.m(r2, r1)     // Catch: java.lang.Throwable -> L28
            F.a r1 = r3.f8679g     // Catch: java.lang.Throwable -> L28
            J4.G2 r2 = r4.f8937a     // Catch: java.lang.Throwable -> L28
            java.lang.String r2 = r2.f8085i     // Catch: java.lang.Throwable -> L28
            r1.remove(r2)     // Catch: java.lang.Throwable -> L28
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            android.os.Handler r0 = r3.f8675c
            J4.w r1 = new J4.w
            r2 = 2
            r1.<init>(r3, r2, r4)
            C3.d0.S(r0, r1)
            return
        L28:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            throw r3
    }

    @android.annotation.SuppressLint({"InlinedApi"})
    public final void i() {
            r4 = this;
            r0 = 2
            J4.o2 r1 = r4.c()     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2b
            android.util.Pair r1 = r1.a(r4)     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2b
            java.lang.Object r2 = r1.first     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2b
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2b
            int r2 = r2.intValue()     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2b
            java.lang.Object r1 = r1.second     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2b
            android.app.Notification r1 = (android.app.Notification) r1     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2b
            int r3 = C3.d0.f1720a     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2b
            r4.startForeground(r2, r1, r0)     // Catch: java.lang.Throwable -> L29 java.lang.RuntimeException -> L2d
            J4.o2 r1 = r4.c()     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2b
            r1.b()     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2b
            r1 = 1
            r4.stopForeground(r1)     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2b
            r4.stopSelf()
            return
        L29:
            r0 = move-exception
            goto L4f
        L2b:
            r1 = move-exception
            goto L34
        L2d:
            r1 = move-exception
            java.lang.String r2 = "The service must be declared with a foregroundServiceType that includes mediaPlayback"
            C3.C1005x.d(r2)     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2b
            throw r1     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2b
        L34:
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L29
            r3 = 31
            if (r2 < r3) goto L4e
            boolean r2 = J4.C1387d2.a(r1)     // Catch: java.lang.Throwable -> L29
            if (r2 == 0) goto L4e
            android.os.Handler r1 = r4.f8675c     // Catch: java.lang.Throwable -> L29
            Gf.A r2 = new Gf.A     // Catch: java.lang.Throwable -> L29
            r2.<init>(r4, r0)     // Catch: java.lang.Throwable -> L29
            r1.post(r2)     // Catch: java.lang.Throwable -> L29
            r4.stopSelf()
            return
        L4e:
            throw r1     // Catch: java.lang.Throwable -> L29
        L4f:
            r4.stopSelf()
            throw r0
    }

    @Override // androidx.lifecycle.F, android.app.Service
    public android.os.IBinder onBind(android.content.Intent r8) {
            r7 = this;
            int r0 = C3.d0.f1720a
            super.onBind(r8)
            java.lang.String r8 = r8.getAction()
            if (r8 != 0) goto Lc
            goto L36
        Lc:
            java.lang.String r0 = "androidx.media3.session.MediaSessionService"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L67
            java.lang.String r0 = "android.media.browse.MediaBrowserService"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L1d
            goto L36
        L1d:
            K4.B$b r1 = new K4.B$b
            java.lang.String r8 = "android.media.session.MediaController"
            r0 = -1
            r1.<init>(r8, r0, r0)
            J4.q2$e r0 = new J4.q2$e
            android.os.Bundle r6 = android.os.Bundle.EMPTY
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            J4.A1$b r8 = r7.f(r0)
            if (r8 != 0) goto L38
        L36:
            r7 = 0
            return r7
        L38:
            r7.a(r8)
            J4.G2 r7 = r8.f8937a
            java.lang.Object r8 = r7.f8077a
            monitor-enter(r8)
            J4.n3 r0 = r7.f8098x     // Catch: java.lang.Throwable -> L53
            if (r0 != 0) goto L56
            J4.a3 r0 = r7.f8084h     // Catch: java.lang.Throwable -> L53
            K4.A r0 = r0.l     // Catch: java.lang.Throwable -> L53
            K4.A$f r0 = r0.f10471a     // Catch: java.lang.Throwable -> L53
            K4.A$h r0 = r0.f10481c     // Catch: java.lang.Throwable -> L53
            J4.n3 r0 = r7.c(r0)     // Catch: java.lang.Throwable -> L53
            r7.f8098x = r0     // Catch: java.lang.Throwable -> L53
            goto L56
        L53:
            r0 = move-exception
            r7 = r0
            goto L65
        L56:
            J4.n3 r7 = r7.f8098x     // Catch: java.lang.Throwable -> L53
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L53
            android.content.Intent r8 = new android.content.Intent
            java.lang.String r0 = "android.media.browse.MediaBrowserService"
            r8.<init>(r0)
            android.os.IBinder r7 = r7.onBind(r8)
            return r7
        L65:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L53
            throw r7
        L67:
            J4.k3$b r7 = r7.f8676d
            r7.getClass()
            return r7
    }

    @Override // androidx.lifecycle.F, android.app.Service
    public void onCreate() {
            r1 = this;
            super.onCreate()
            J4.k3$b r0 = new J4.k3$b
            r0.<init>(r1)
            r1.f8676d = r0
            return
    }

    @Override // androidx.lifecycle.F, android.app.Service
    public void onDestroy() {
            r4 = this;
            super.onDestroy()
            J4.o2 r0 = r4.f8677e
            if (r0 == 0) goto La
            r0.b()
        La:
            J4.k3$b r0 = r4.f8676d
            if (r0 == 0) goto L34
            java.lang.ref.WeakReference<J4.k3> r1 = r0.f8683f
            r1.clear()
            android.os.Handler r1 = r0.f8684g
            r2 = 0
            r1.removeCallbacksAndMessages(r2)
            java.util.Set<J4.q> r0 = r0.f8685h
            java.util.Iterator r1 = r0.iterator()
        L1f:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L2f
            java.lang.Object r3 = r1.next()
            J4.q r3 = (J4.InterfaceC1449q) r3
            com.apple.android.music.library3.librarypin.o.h(r3)
            goto L1f
        L2f:
            r0.clear()
            r4.f8676d = r2
        L34:
            return
    }

    @Override // android.app.Service
    @android.annotation.SuppressLint({"InlinedApi"})
    public int onStartCommand(android.content.Intent r7, int r8, int r9) {
            r6 = this;
            super.onStartCommand(r7, r8, r9)
            r8 = 1
            if (r7 != 0) goto L8
            goto L11e
        L8:
            J4.n r9 = r6.f8678f
            if (r9 != 0) goto L13
            J4.n r9 = new J4.n
            r9.<init>(r6)
            r6.f8678f = r9
        L13:
            J4.n r9 = r6.f8678f
            android.net.Uri r0 = r7.getData()
            r9.getClass()
            java.lang.String r9 = "android.intent.action.MEDIA_BUTTON"
            java.lang.String r1 = r7.getAction()
            boolean r9 = r9.equals(r1)
            if (r9 != 0) goto L34
            java.lang.String r9 = "androidx.media3.session.CUSTOM_NOTIFICATION_ACTION"
            java.lang.String r1 = r7.getAction()
            boolean r9 = r9.equals(r1)
            if (r9 == 0) goto Lf6
        L34:
            r9 = 0
            if (r0 == 0) goto L6a
            java.lang.Object r1 = r6.f8674b
            monitor-enter(r1)
            F.a r2 = r6.f8679g     // Catch: java.lang.Throwable -> L63
            java.util.Collection r2 = r2.values()     // Catch: java.lang.Throwable -> L63
            F.a$e r2 = (F.C1093a.e) r2     // Catch: java.lang.Throwable -> L63
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L63
        L46:
            r3 = r2
            F.e r3 = (F.AbstractC1097e) r3     // Catch: java.lang.Throwable -> L63
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L63
            if (r4 == 0) goto L66
            java.lang.Object r3 = r3.next()     // Catch: java.lang.Throwable -> L63
            J4.q2 r3 = (J4.C1452q2) r3     // Catch: java.lang.Throwable -> L63
            J4.G2 r4 = r3.b()     // Catch: java.lang.Throwable -> L63
            android.net.Uri r4 = r4.f8078b     // Catch: java.lang.Throwable -> L63
            boolean r4 = java.util.Objects.equals(r4, r0)     // Catch: java.lang.Throwable -> L63
            if (r4 == 0) goto L46
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L63
            goto L6b
        L63:
            r0 = move-exception
            r6 = r0
            goto L68
        L66:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L63
            goto L6a
        L68:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L63
            throw r6
        L6a:
            r3 = r9
        L6b:
            if (r3 != 0) goto L82
            J4.q2$e r0 = b(r7)
            J4.A1$b r3 = r6.f(r0)
            if (r3 != 0) goto L7f
            boolean r7 = r6.f8681j
            if (r7 != 0) goto L11e
            r6.i()
            return r8
        L7f:
            r6.a(r3)
        L82:
            r2 = r3
            java.lang.String r0 = "android.intent.action.MEDIA_BUTTON"
            java.lang.String r1 = r7.getAction()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L9e
            J4.G2 r9 = r2.b()
            android.os.Handler r0 = r9.l
            J4.j3 r1 = new J4.j3
            r1.<init>(r9, r7)
            r0.post(r1)
            goto Lf6
        L9e:
            android.os.Bundle r0 = r7.getExtras()
            if (r0 == 0) goto Lab
            java.lang.String r1 = "androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION"
            java.lang.Object r0 = r0.get(r1)
            goto Lac
        Lab:
            r0 = r9
        Lac:
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lb4
            java.lang.String r0 = (java.lang.String) r0
            r3 = r0
            goto Lb5
        Lb4:
            r3 = r9
        Lb5:
            if (r3 != 0) goto Lbf
            boolean r7 = r6.f8681j
            if (r7 != 0) goto L11e
            r6.i()
            return r8
        Lbf:
            android.os.Bundle r0 = r7.getExtras()
            if (r0 == 0) goto Lcb
            java.lang.String r9 = "androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS"
            java.lang.Object r9 = r0.get(r9)
        Lcb:
            boolean r0 = r9 instanceof android.os.Bundle
            if (r0 == 0) goto Ld3
            android.os.Bundle r9 = (android.os.Bundle) r9
        Ld1:
            r4 = r9
            goto Ld6
        Ld3:
            android.os.Bundle r9 = android.os.Bundle.EMPTY
            goto Ld1
        Ld6:
            J4.o2 r1 = r6.c()
            J4.B r5 = r1.c(r2)
            if (r5 != 0) goto Le1
            goto Lf6
        Le1:
            android.os.Handler r9 = new android.os.Handler
            z3.F r0 = r2.c()
            android.os.Looper r0 = r0.getApplicationLooper()
            r9.<init>(r0)
            J4.f2 r0 = new J4.f2
            r0.<init>(r1, r2, r3, r4, r5)
            C3.d0.S(r9, r0)
        Lf6:
            boolean r9 = r6.f8681j
            if (r9 != 0) goto L11e
            java.lang.String r9 = "androidx.media3.session.intent.uid"
            boolean r9 = r7.hasExtra(r9)
            if (r9 == 0) goto L11e
            java.lang.String r9 = "androidx.media3.session.intent.uid"
            java.lang.String r7 = r7.getStringExtra(r9)
            J4.o2 r9 = r6.c()
            java.lang.String r9 = r9.f8886g
            boolean r7 = java.util.Objects.equals(r9, r7)
            r6.f8681j = r7
            if (r7 != 0) goto L11e
            java.lang.String r7 = "Terminating service that was started by a stale start intent"
            C3.C1005x.g(r7)
            r6.i()
        L11e:
            return r8
    }

    @Override // android.app.Service
    public void onTaskRemoved(android.content.Intent r4) {
            r3 = this;
            J4.o2 r4 = r3.c()
            boolean r4 = r4.f8890x
            r0 = 0
            if (r4 == 0) goto L28
            java.util.ArrayList r4 = r3.d()
            r1 = r0
        Le:
            int r2 = r4.size()
            if (r1 >= r2) goto L28
            java.lang.Object r2 = r4.get(r1)
            J4.q2 r2 = (J4.C1452q2) r2
            z3.F r2 = r2.c()
            boolean r2 = r2.isPlaying()
            if (r2 == 0) goto L25
            return
        L25:
            int r1 = r1 + 1
            goto Le
        L28:
            J4.o2 r4 = r3.c()
            r4.b()
            java.util.ArrayList r4 = r3.d()
            r1 = r0
        L34:
            int r2 = r4.size()
            if (r1 >= r2) goto L4a
            java.lang.Object r2 = r4.get(r1)
            J4.q2 r2 = (J4.C1452q2) r2
            z3.F r2 = r2.c()
            r2.setPlayWhenReady(r0)
            int r1 = r1 + 1
            goto L34
        L4a:
            r3.stopSelf()
            return
    }
}
