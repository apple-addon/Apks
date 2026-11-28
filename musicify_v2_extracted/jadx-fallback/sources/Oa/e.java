package Oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends android.net.ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Oa.e f14891a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.Set<android.net.Network> f14892b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Qj.y0 f14893c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Qj.l0 f14894d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile android.net.ConnectivityManager f14895e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Qj.InterfaceC1832g<java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.l0 f14896a;

        /* JADX INFO: renamed from: Oa.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0151a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h f14897a;

            /* JADX INFO: renamed from: Oa.e$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.settings.util.NetworkChangeHandler$special$$inlined$map$1$2", f = "NetworkChangeHandler.kt", l = {50}, m = "emit")
            public static final class C0152a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f14898a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f14899b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Oa.e.a.C0151a f14900c;

                public C0152a(Oa.e.a.C0151a r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        r0.f14900c = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f14898a = r2
                        int r2 = r1.f14899b
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f14899b = r2
                        Oa.e$a$a r2 = r1.f14900c
                        r0 = 0
                        java.lang.Object r1 = r2.emit(r0, r1)
                        return r1
                }
            }

            public C0151a(Qj.InterfaceC1833h r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f14897a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    r4 = this;
                    boolean r0 = r6 instanceof Oa.e.a.C0151a.C0152a
                    if (r0 == 0) goto L13
                    r0 = r6
                    Oa.e$a$a$a r0 = (Oa.e.a.C0151a.C0152a) r0
                    int r1 = r0.f14899b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f14899b = r1
                    goto L18
                L13:
                    Oa.e$a$a$a r0 = new Oa.e$a$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f14898a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f14899b
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    p020ai.r.b(r6)
                    goto L45
                L27:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L2f:
                    p020ai.r.b(r6)
                    Oa.f r5 = (Oa.f) r5
                    boolean r5 = r5 instanceof Oa.f.a
                    java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                    r0.f14899b = r3
                    Qj.h r4 = r4.f14897a
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L45
                    return r1
                L45:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public a(Qj.l0 r1) {
                r0 = this;
                r0.<init>()
                r0.f14896a = r1
                return
        }

        @Override // Qj.InterfaceC1832g
        public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Boolean> r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                Oa.e$a$a r0 = new Oa.e$a$a
                r0.<init>(r2)
                Qj.l0 r1 = r1.f14896a
                Qj.j0 r1 = r1.f16135a
                java.lang.Object r1 = r1.collect(r0, r3)
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                if (r1 != r2) goto L12
                return r1
            L12:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    static {
            Oa.e r0 = new Oa.e
            r0.<init>()
            Oa.e.f14891a = r0
            Nj.L0 r0 = Gj.p.c()
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            Uj.d r0 = Nj.H.a(r0)
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            java.util.Set r1 = java.util.Collections.synchronizedSet(r1)
            Oa.e.f14892b = r1
            Oa.f$c r1 = Oa.f.c.f14903a
            Qj.y0 r1 = Qj.z0.a(r1)
            Oa.e.f14893c = r1
            Qj.l0 r1 = com.apple.android.music.library3.Q0.f(r1)
            Oa.e$a r2 = new Oa.e$a
            r2.<init>(r1)
            E5.c r1 = Qj.u0.a.f16218a
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            Qj.l0 r0 = com.apple.android.music.library3.Q0.E(r2, r0, r1, r3)
            Oa.e.f14894d = r0
            return
    }

    public static Oa.g a() {
            android.net.ConnectivityManager r0 = Oa.e.f14895e
            if (r0 != 0) goto L7
            Oa.g r0 = Oa.g.UNKNOWN
            return r0
        L7:
            android.net.Network r1 = r0.getActiveNetwork()
            if (r1 != 0) goto L10
            Oa.g r0 = Oa.g.UNKNOWN
            return r0
        L10:
            android.net.NetworkCapabilities r0 = r0.getNetworkCapabilities(r1)
            if (r0 != 0) goto L19
            Oa.g r0 = Oa.g.UNKNOWN
            return r0
        L19:
            r1 = 1
            boolean r1 = r0.hasTransport(r1)
            if (r1 == 0) goto L23
            Oa.g r0 = Oa.g.WIFI
            return r0
        L23:
            r1 = 0
            boolean r1 = r0.hasTransport(r1)
            if (r1 == 0) goto L2d
            Oa.g r0 = Oa.g.CELLULAR
            return r0
        L2d:
            r1 = 3
            boolean r1 = r0.hasTransport(r1)
            if (r1 != 0) goto L40
            r1 = 8
            boolean r0 = r0.hasTransport(r1)
            if (r0 == 0) goto L3d
            goto L40
        L3d:
            Oa.g r0 = Oa.g.UNKNOWN
            return r0
        L40:
            Oa.g r0 = Oa.g.WIRED
            return r0
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(android.net.Network r9) {
            r8 = this;
            java.lang.String r8 = "network"
            kotlin.jvm.internal.l.g(r9, r8)
            java.util.Set<android.net.Network> r8 = Oa.e.f14892b
            java.lang.String r0 = "availableNetworks"
            kotlin.jvm.internal.l.f(r8, r0)
            monitor-enter(r8)
            r8.add(r9)     // Catch: java.lang.Throwable -> L41
            Oa.e r9 = Oa.e.f14891a     // Catch: java.lang.Throwable -> L41
            r9.getClass()     // Catch: java.lang.Throwable -> L41
            Oa.g r9 = a()     // Catch: java.lang.Throwable -> L41
            Qj.y0 r0 = Oa.e.f14893c     // Catch: java.lang.Throwable -> L41
            Oa.f$a r1 = new Oa.f$a     // Catch: java.lang.Throwable -> L41
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L41
            r0.getClass()     // Catch: java.lang.Throwable -> L41
            r9 = 0
            r0.j(r9, r1)     // Catch: java.lang.Throwable -> L41
            r2 = r8
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Throwable -> L41
            r7 = 63
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            p042bi.v.j0(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L41
            P9.a r0 = new P9.a     // Catch: java.lang.Throwable -> L41
            com.apple.android.music.viewmodel.e r1 = com.apple.android.music.viewmodel.e.NETWORK_AVAILABILITY_CHANGE     // Catch: java.lang.Throwable -> L41
            r0.<init>(r1, r9)     // Catch: java.lang.Throwable -> L41
            P9.f.a(r0)     // Catch: java.lang.Throwable -> L41
            kotlin.Unit r9 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L41
            monitor-exit(r8)
            return
        L41:
            r0 = move-exception
            r9 = r0
            monitor-exit(r8)
            throw r9
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(android.net.Network r8) {
            r7 = this;
            java.lang.String r7 = "network"
            kotlin.jvm.internal.l.g(r8, r7)
            java.util.Set<android.net.Network> r7 = Oa.e.f14892b
            java.lang.String r0 = "availableNetworks"
            kotlin.jvm.internal.l.f(r7, r0)
            monitor-enter(r7)
            r7.remove(r8)     // Catch: java.lang.Throwable -> L3d
            r1 = r7
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L3d
            r6 = 63
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            p042bi.v.j0(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L3d
            r8.toString()     // Catch: java.lang.Throwable -> L3d
            boolean r8 = r7.isEmpty()     // Catch: java.lang.Throwable -> L3d
            if (r8 == 0) goto L40
            Oa.e r8 = Oa.e.f14891a     // Catch: java.lang.Throwable -> L3d
            r8.getClass()     // Catch: java.lang.Throwable -> L3d
            Qj.y0 r8 = Oa.e.f14893c     // Catch: java.lang.Throwable -> L3d
            Oa.f$b r0 = Oa.f.b.f14902a     // Catch: java.lang.Throwable -> L3d
            r8.setValue(r0)     // Catch: java.lang.Throwable -> L3d
            P9.a r8 = new P9.a     // Catch: java.lang.Throwable -> L3d
            com.apple.android.music.viewmodel.e r0 = com.apple.android.music.viewmodel.e.NETWORK_AVAILABILITY_CHANGE     // Catch: java.lang.Throwable -> L3d
            r1 = 0
            r8.<init>(r0, r1)     // Catch: java.lang.Throwable -> L3d
            P9.f.a(r8)     // Catch: java.lang.Throwable -> L3d
            goto L40
        L3d:
            r0 = move-exception
            r8 = r0
            goto L44
        L40:
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r7)
            return
        L44:
            monitor-exit(r7)
            throw r8
    }
}
