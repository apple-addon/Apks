package Xc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile Xc.l f26306d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Xc.l.c f26307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashSet f26308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26309c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p103ed.g<android.net.ConnectivityManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f26310a;

        public a(android.content.Context r1) {
                r0 = this;
                r0.<init>()
                r0.f26310a = r1
                return
        }

        @Override // p103ed.g
        public final android.net.ConnectivityManager get() {
                r1 = this;
                android.content.Context r1 = r1.f26310a
                java.lang.String r0 = "connectivity"
                java.lang.Object r1 = r1.getSystemService(r0)
                android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Xc.a.InterfaceC0277a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Xc.l f26311a;

        public b(Xc.l r1) {
                r0 = this;
                r0.<init>()
                r0.f26311a = r1
                return
        }

        @Override // Xc.a.InterfaceC0277a
        public final void a(boolean r3) {
                r2 = this;
                p103ed.l.a()
                Xc.l r0 = r2.f26311a
                monitor-enter(r0)
                java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L25
                Xc.l r2 = r2.f26311a     // Catch: java.lang.Throwable -> L25
                java.util.HashSet r2 = r2.f26308b     // Catch: java.lang.Throwable -> L25
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L25
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L25
                java.util.Iterator r2 = r1.iterator()
            L14:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L24
                java.lang.Object r0 = r2.next()
                Xc.a$a r0 = (Xc.a.InterfaceC0277a) r0
                r0.a(r3)
                goto L14
            L24:
                return
            L25:
                r2 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L25
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f26312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Xc.l.b f26313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p103ed.f f26314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Xc.l.c.a f26315d;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends android.net.ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Xc.l.c f26316a;

            public a(Xc.l.c r1) {
                    r0 = this;
                    r0.f26316a = r1
                    r0.<init>()
                    return
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onAvailable(android.net.Network r2) {
                    r1 = this;
                    Xc.m r2 = new Xc.m
                    r0 = 1
                    r2.<init>(r1, r0)
                    android.os.Handler r1 = p103ed.l.f()
                    r1.post(r2)
                    return
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLost(android.net.Network r2) {
                    r1 = this;
                    Xc.m r2 = new Xc.m
                    r0 = 0
                    r2.<init>(r1, r0)
                    android.os.Handler r1 = p103ed.l.f()
                    r1.post(r2)
                    return
            }
        }

        public c(p103ed.f r2, Xc.l.b r3) {
                r1 = this;
                r1.<init>()
                Xc.l$c$a r0 = new Xc.l$c$a
                r0.<init>(r1)
                r1.f26315d = r0
                r1.f26314c = r2
                r1.f26313b = r3
                return
        }
    }

    public l(android.content.Context r3) {
            r2 = this;
            r2.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r2.f26308b = r0
            Xc.l$a r0 = new Xc.l$a
            r0.<init>(r3)
            ed.f r3 = new ed.f
            r3.<init>(r0)
            Xc.l$b r0 = new Xc.l$b
            r0.<init>(r2)
            Xc.l$c r1 = new Xc.l$c
            r1.<init>(r3, r0)
            r2.f26307a = r1
            return
    }

    public static Xc.l a(android.content.Context r2) {
            Xc.l r0 = Xc.l.f26306d
            if (r0 != 0) goto L1d
            java.lang.Class<Xc.l> r0 = Xc.l.class
            monitor-enter(r0)
            Xc.l r1 = Xc.l.f26306d     // Catch: java.lang.Throwable -> L17
            if (r1 != 0) goto L19
            Xc.l r1 = new Xc.l     // Catch: java.lang.Throwable -> L17
            android.content.Context r2 = r2.getApplicationContext()     // Catch: java.lang.Throwable -> L17
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L17
            Xc.l.f26306d = r1     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r2 = move-exception
            goto L1b
        L19:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            goto L1d
        L1b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            throw r2
        L1d:
            Xc.l r2 = Xc.l.f26306d
            return r2
    }

    public final void b() {
            r5 = this;
            boolean r0 = r5.f26309c
            if (r0 != 0) goto L39
            java.util.HashSet r0 = r5.f26308b
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Ld
            goto L39
        Ld:
            Xc.l$c r0 = r5.f26307a
            ed.f r1 = r0.f26314c
            java.lang.Object r2 = r1.get()
            android.net.ConnectivityManager r2 = (android.net.ConnectivityManager) r2
            android.net.Network r2 = r2.getActiveNetwork()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L21
            r2 = r4
            goto L22
        L21:
            r2 = r3
        L22:
            r0.f26312a = r2
            java.lang.Object r1 = r1.get()     // Catch: java.lang.RuntimeException -> L31
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1     // Catch: java.lang.RuntimeException -> L31
            Xc.l$c$a r0 = r0.f26315d     // Catch: java.lang.RuntimeException -> L31
            r1.registerDefaultNetworkCallback(r0)     // Catch: java.lang.RuntimeException -> L31
            r3 = r4
            goto L37
        L31:
            java.lang.String r0 = "ConnectivityMonitor"
            r1 = 5
            android.util.Log.isLoggable(r0, r1)
        L37:
            r5.f26309c = r3
        L39:
            return
    }
}
