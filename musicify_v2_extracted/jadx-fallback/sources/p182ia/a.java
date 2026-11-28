package p182ia;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements J4.C1483x.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p182ia.a f59741a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f59742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.Set<p182ia.a.InterfaceC0705a> f59743c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.HashSet<ia.a.b> f59744d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile J4.D f59745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile J4.C1483x f59746f;

    /* JADX INFO: renamed from: ia.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0705a {
        default void onBrowserConnected(J4.C1483x r1) {
                r0 = this;
                java.lang.String r0 = "mediaBrowser"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }

        default void onConnectionFailed() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p182ia.a.InterfaceC0705a f59747a;
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        default J4.C1483x getMediaBrowser() {
                r0 = this;
                ia.a r0 = p182ia.a.f59741a
                r0.getClass()
                J4.x r0 = p182ia.a.f59746f
                return r0
        }
    }

    static {
            ia.a r0 = new ia.a
            r0.<init>()
            p182ia.a.f59741a = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            java.util.Set r0 = java.util.Collections.newSetFromMap(r0)
            java.lang.String r1 = "newSetFromMap(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            p182ia.a.f59743c = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            p182ia.a.f59744d = r0
            return
    }

    public static final void a(p182ia.a.InterfaceC0705a r1) {
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.Set<ia.a$a> r0 = p182ia.a.f59743c
            r0.add(r1)
            return
    }

    public static final void b() {
            r0 = 1
            r1 = 0
            J4.x r2 = p182ia.a.f59746f
            if (r2 == 0) goto L10
            J4.B$b r2 = r2.f7996c
            boolean r2 = r2.k()
            if (r2 != r0) goto L10
            r2 = r0
            goto L11
        L10:
            r2 = r1
        L11:
            boolean r3 = p182ia.a.f59742b
            if (r3 != 0) goto L94
            if (r2 == 0) goto L19
            goto L94
        L19:
            p182ia.a.f59742b = r0
            ia.a r8 = p182ia.a.f59741a
            r8.getClass()
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()
            J4.w4 r6 = new J4.w4
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.ComponentName r3 = new android.content.ComponentName
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.Class<com.apple.android.music.player.MediaPlaybackService> r7 = com.apple.android.music.player.MediaPlaybackService.class
            r3.<init>(r4, r7)
            r6.<init>(r2, r3)
            android.os.Bundle r7 = android.os.Bundle.EMPTY
            int r2 = C3.d0.f1720a
            android.os.Looper r2 = android.os.Looper.myLooper()
            if (r2 == 0) goto L46
        L44:
            r9 = r2
            goto L4b
        L46:
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            goto L44
        L4b:
            J4.D r10 = new J4.D
            r10.<init>(r9)
            J4.w4$a r2 = r6.f9097a
            boolean r2 = r2.B()
            if (r2 == 0) goto L69
            J4.e r2 = new J4.e
            F3.j$a r3 = new F3.j$a
            r3.<init>(r5)
            F3.j r4 = new F3.j
            r4.<init>(r3)
            r2.<init>(r4)
        L67:
            r11 = r2
            goto L6b
        L69:
            r2 = 0
            goto L67
        L6b:
            J4.x r4 = new J4.x
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            android.os.Handler r2 = new android.os.Handler
            r2.<init>(r9)
            J4.w r3 = new J4.w
            r3.<init>(r10, r1, r4)
            C3.d0.S(r2, r3)
            p182ia.a.f59745e = r10
            J4.D r1 = p182ia.a.f59745e
            if (r1 == 0) goto La0
            com.apple.android.music.search.fragments.viewpager.g r2 = new com.apple.android.music.search.fragments.viewpager.g
            r2.<init>(r1, r0)
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            java.util.concurrent.Executor r0 = r0.getMainExecutor()
            r1.o(r2, r0)
            return
        L94:
            if (r2 == 0) goto La0
            p182ia.a.f59742b = r1
            ia.a r0 = p182ia.a.f59741a
            r0.getClass()
            d()
        La0:
            return
    }

    public static void c(p182ia.a.InterfaceC0705a r1) {
            ia.a$b r0 = new ia.a$b
            r0.<init>()
            r0.f59747a = r1
            java.util.HashSet<ia.a$b> r1 = p182ia.a.f59744d
            r1.add(r0)
            b()
            return
    }

    public static void d() {
            J4.x r0 = p182ia.a.f59746f
            if (r0 == 0) goto L4f
            com.apple.android.music.player.e r1 = com.apple.android.music.player.C3890e.f46359a
            r0.Y(r1)
            java.util.Set<ia.a$a> r1 = p182ia.a.f59743c
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1f
            java.lang.Object r2 = r1.next()
            ia.a$a r2 = (p182ia.a.InterfaceC0705a) r2
            r2.onBrowserConnected(r0)     // Catch: java.lang.Exception -> Lf
            goto Lf
        L1f:
            java.util.HashSet<ia.a$b> r1 = p182ia.a.f59744d
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L4f
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r1)
            r1.clear()
            java.util.Iterator r1 = r2.iterator()
            java.lang.String r2 = "iterator(...)"
            kotlin.jvm.internal.l.f(r1, r2)
        L38:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L4f
            java.lang.Object r2 = r1.next()
            ia.a$b r2 = (ia.a.b) r2
            ia.a$a r3 = r2.f59747a     // Catch: java.lang.Exception -> L4b
            if (r3 == 0) goto L4b
            r3.onBrowserConnected(r0)     // Catch: java.lang.Exception -> L4b
        L4b:
            r3 = 0
            r2.f59747a = r3
            goto L38
        L4f:
            return
    }

    public static void e() {
            java.util.HashSet<ia.a$b> r0 = p182ia.a.f59744d
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L30
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r0.clear()
            java.util.Iterator r0 = r1.iterator()
            java.lang.String r1 = "iterator(...)"
            kotlin.jvm.internal.l.f(r0, r1)
        L19:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L30
            java.lang.Object r1 = r0.next()
            ia.a$b r1 = (ia.a.b) r1
            ia.a$a r2 = r1.f59747a     // Catch: java.lang.Exception -> L2c
            if (r2 == 0) goto L2c
            r2.onConnectionFailed()     // Catch: java.lang.Exception -> L2c
        L2c:
            r2 = 0
            r1.f59747a = r2
            goto L19
        L30:
            return
    }

    public static final void f(p182ia.a.InterfaceC0705a r1) {
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.Set<ia.a$a> r0 = p182ia.a.f59743c
            r0.remove(r1)
            return
    }

    @Override // J4.B.a
    public final Zf.q<J4.v4> i(J4.B r1, J4.r4 r2, android.os.Bundle r3) {
            r0 = this;
            java.lang.String r0 = "controller"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "args"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.player.e r0 = com.apple.android.music.player.C3890e.f46359a
            Zf.q r0 = r0.i(r1, r2, r3)
            return r0
    }

    @Override // J4.B.a
    public final void l(J4.B r2) {
            r1 = this;
            java.lang.String r1 = "controller"
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = 0
            p182ia.a.f59742b = r1
            r1 = 0
            p182ia.a.f59746f = r1
            J4.D r0 = p182ia.a.f59745e
            if (r0 == 0) goto L12
            J4.B.o0(r0)
        L12:
            p182ia.a.f59745e = r1
            com.apple.android.music.player.e r1 = com.apple.android.music.player.C3890e.f46359a
            r1.l(r2)
            return
    }

    @Override // J4.B.a
    public final void u(J4.B r1, android.os.Bundle r2) {
            r0 = this;
            java.lang.String r0 = "controller"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "extras"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.size()
            com.apple.android.music.player.e r0 = com.apple.android.music.player.C3890e.f46359a
            r0.u(r1, r2)
            return
    }
}
