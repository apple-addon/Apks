package N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends N4.i {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ int f12758V = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final N4.e.c f12759H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final K3.A f12760L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f12761M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.util.ArrayList f12762Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final android.util.ArrayMap f12763T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public java.lang.String f12764U;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.media.MediaRouter2 f12765j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final N4.a.d f12766k;
    public final android.util.ArrayMap l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final android.media.MediaRouter2.RouteCallback f12767x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final N4.e.h f12768y;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static void a(android.media.MediaRouter2 r0, android.media.RouteListingPreference r1) {
                r0.setRouteListingPreference(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends android.media.MediaRouter2.ControllerCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ N4.e f12769a;

        public c(N4.e r1) {
                r0 = this;
                r0.f12769a = r1
                r0.<init>()
                return
        }

        @Override // android.media.MediaRouter2.ControllerCallback
        public final void onControllerUpdated(android.media.MediaRouter2.RoutingController r1) {
                r0 = this;
                N4.e r0 = r0.f12769a
                r0.j(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends N4.i.b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.String f12770f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final android.media.MediaRouter2.RoutingController f12771g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final android.os.Messenger f12772h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final android.os.Messenger f12773i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final android.util.SparseArray<N4.m.c> f12774j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final android.os.Handler f12775k;
        public final java.util.concurrent.atomic.AtomicInteger l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final N4.f f12776m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f12777n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public N4.g f12778o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final /* synthetic */ N4.e f12779p;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends android.os.Handler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ N4.e.d f12780a;

            public a(N4.e.d r1) {
                    r0 = this;
                    r0.f12780a = r1
                    android.os.Looper r1 = android.os.Looper.getMainLooper()
                    r0.<init>(r1)
                    return
            }

            @Override // android.os.Handler
            public final void handleMessage(android.os.Message r5) {
                    r4 = this;
                    int r0 = r5.what
                    int r1 = r5.arg1
                    java.lang.Object r2 = r5.obj
                    android.os.Bundle r5 = r5.peekData()
                    N4.e$d r4 = r4.f12780a
                    android.util.SparseArray<N4.m$c> r3 = r4.f12774j
                    java.lang.Object r3 = r3.get(r1)
                    N4.m$c r3 = (N4.m.c) r3
                    if (r3 != 0) goto L17
                    goto L22
                L17:
                    android.util.SparseArray<N4.m$c> r4 = r4.f12774j
                    r4.remove(r1)
                    r4 = 3
                    if (r0 == r4) goto L31
                    r4 = 4
                    if (r0 == r4) goto L23
                L22:
                    return
                L23:
                    if (r5 != 0) goto L26
                    goto L2b
                L26:
                    java.lang.String r4 = "error"
                    r5.getString(r4)
                L2b:
                    android.os.Bundle r2 = (android.os.Bundle) r2
                    r3.a(r2)
                    return
                L31:
                    android.os.Bundle r2 = (android.os.Bundle) r2
                    r3.b(r2)
                    return
            }
        }

        public d(N4.e r2, android.media.MediaRouter2.RoutingController r3, java.lang.String r4) {
                r1 = this;
                r1.f12779p = r2
                r1.<init>()
                android.util.SparseArray r2 = new android.util.SparseArray
                r2.<init>()
                r1.f12774j = r2
                java.util.concurrent.atomic.AtomicInteger r2 = new java.util.concurrent.atomic.AtomicInteger
                r0 = 1
                r2.<init>(r0)
                r1.l = r2
                N4.f r2 = new N4.f
                r2.<init>(r1)
                r1.f12776m = r2
                r2 = -1
                r1.f12777n = r2
                r1.f12771g = r3
                r1.f12770f = r4
                int r2 = N4.e.f12758V
                android.os.Bundle r2 = r3.getControlHints()
                r3 = 0
                if (r2 != 0) goto L2d
                r2 = r3
                goto L35
            L2d:
                java.lang.String r4 = "androidx.mediarouter.media.KEY_MESSENGER"
                android.os.Parcelable r2 = r2.getParcelable(r4)
                android.os.Messenger r2 = (android.os.Messenger) r2
            L35:
                r1.f12772h = r2
                if (r2 != 0) goto L3a
                goto L44
            L3a:
                android.os.Messenger r3 = new android.os.Messenger
                N4.e$d$a r2 = new N4.e$d$a
                r2.<init>(r1)
                r3.<init>(r2)
            L44:
                r1.f12773i = r3
                android.os.Handler r2 = new android.os.Handler
                android.os.Looper r3 = android.os.Looper.getMainLooper()
                r2.<init>(r3)
                r1.f12775k = r2
                return
        }

        @Override // N4.i.e
        public final void d() {
                r0 = this;
                android.media.MediaRouter2$RoutingController r0 = r0.f12771g
                r0.release()
                return
        }

        @Override // N4.i.e
        public final void f(int r3) {
                r2 = this;
                android.media.MediaRouter2$RoutingController r0 = r2.f12771g
                if (r0 != 0) goto L5
                return
            L5:
                r0.setVolume(r3)
                r2.f12777n = r3
                android.os.Handler r3 = r2.f12775k
                N4.f r2 = r2.f12776m
                r3.removeCallbacks(r2)
                r0 = 1000(0x3e8, double:4.94E-321)
                r3.postDelayed(r2, r0)
                return
        }

        @Override // N4.i.e
        public final void i(int r3) {
                r2 = this;
                android.media.MediaRouter2$RoutingController r0 = r2.f12771g
                if (r0 != 0) goto L5
                return
            L5:
                int r1 = r2.f12777n
                if (r1 >= 0) goto Ld
                int r1 = r0.getVolume()
            Ld:
                int r1 = r1 + r3
                int r3 = r0.getVolumeMax()
                int r3 = java.lang.Math.min(r1, r3)
                r1 = 0
                int r3 = java.lang.Math.max(r1, r3)
                r2.f12777n = r3
                r0.setVolume(r3)
                android.os.Handler r3 = r2.f12775k
                N4.f r2 = r2.f12776m
                r3.removeCallbacks(r2)
                r0 = 1000(0x3e8, double:4.94E-321)
                r3.postDelayed(r2, r0)
                return
        }

        @Override // N4.i.b
        public final void m(java.lang.String r2) {
                r1 = this;
                if (r2 == 0) goto L17
                boolean r0 = r2.isEmpty()
                if (r0 == 0) goto L9
                goto L17
            L9:
                N4.e r0 = r1.f12779p
                android.media.MediaRoute2Info r2 = r0.h(r2)
                if (r2 != 0) goto L12
                return
            L12:
                android.media.MediaRouter2$RoutingController r1 = r1.f12771g
                r1.selectRoute(r2)
            L17:
                return
        }

        @Override // N4.i.b
        public final void n(java.lang.String r2) {
                r1 = this;
                if (r2 == 0) goto L17
                boolean r0 = r2.isEmpty()
                if (r0 == 0) goto L9
                goto L17
            L9:
                N4.e r0 = r1.f12779p
                android.media.MediaRoute2Info r2 = r0.h(r2)
                if (r2 != 0) goto L12
                return
            L12:
                android.media.MediaRouter2$RoutingController r1 = r1.f12771g
                r1.deselectRoute(r2)
            L17:
                return
        }

        @Override // N4.i.b
        public final void o(java.util.ArrayList r2) {
                r1 = this;
                boolean r0 = r2.isEmpty()
                if (r0 == 0) goto L7
                goto L16
            L7:
                r0 = 0
                java.lang.Object r2 = r2.get(r0)
                java.lang.String r2 = (java.lang.String) r2
                N4.e r1 = r1.f12779p
                android.media.MediaRoute2Info r2 = r1.h(r2)
                if (r2 != 0) goto L17
            L16:
                return
            L17:
                android.media.MediaRouter2 r1 = r1.f12765j
                r1.transferTo(r2)
                return
        }
    }

    /* JADX INFO: renamed from: N4.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0123e extends N4.i.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f12781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final N4.e.d f12782b;

        public C0123e(java.lang.String r1, N4.e.d r2) {
                r0 = this;
                r0.<init>()
                r0.f12781a = r1
                r0.f12782b = r2
                return
        }

        @Override // N4.i.e
        public final void f(int r6) {
                r5 = this;
                java.lang.String r0 = r5.f12781a
                if (r0 == 0) goto L40
                N4.e$d r5 = r5.f12782b
                if (r5 != 0) goto L9
                goto L40
            L9:
                android.media.MediaRouter2$RoutingController r1 = r5.f12771g
                if (r1 == 0) goto L40
                boolean r1 = r1.isReleased()
                if (r1 != 0) goto L40
                android.os.Messenger r1 = r5.f12772h
                if (r1 != 0) goto L18
                goto L40
            L18:
                java.util.concurrent.atomic.AtomicInteger r2 = r5.l
                int r2 = r2.getAndIncrement()
                android.os.Message r3 = android.os.Message.obtain()
                r4 = 7
                r3.what = r4
                r3.arg1 = r2
                android.os.Bundle r2 = new android.os.Bundle
                r2.<init>()
                java.lang.String r4 = "volume"
                r2.putInt(r4, r6)
                java.lang.String r6 = "routeId"
                r2.putString(r6, r0)
                r3.setData(r2)
                android.os.Messenger r5 = r5.f12773i
                r3.replyTo = r5
                r1.send(r3)     // Catch: java.lang.Throwable -> L40
            L40:
                return
        }

        @Override // N4.i.e
        public final void i(int r6) {
                r5 = this;
                java.lang.String r0 = r5.f12781a
                if (r0 == 0) goto L41
                N4.e$d r5 = r5.f12782b
                if (r5 != 0) goto L9
                goto L41
            L9:
                android.media.MediaRouter2$RoutingController r1 = r5.f12771g
                if (r1 == 0) goto L41
                boolean r1 = r1.isReleased()
                if (r1 != 0) goto L41
                android.os.Messenger r1 = r5.f12772h
                if (r1 != 0) goto L18
                goto L41
            L18:
                java.util.concurrent.atomic.AtomicInteger r2 = r5.l
                int r2 = r2.getAndIncrement()
                android.os.Message r3 = android.os.Message.obtain()
                r4 = 8
                r3.what = r4
                r3.arg1 = r2
                android.os.Bundle r2 = new android.os.Bundle
                r2.<init>()
                java.lang.String r4 = "volume"
                r2.putInt(r4, r6)
                java.lang.String r6 = "routeId"
                r2.putString(r6, r0)
                r3.setData(r2)
                android.os.Messenger r5 = r5.f12773i
                r3.replyTo = r5
                r1.send(r3)     // Catch: java.lang.Throwable -> L41
            L41:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f extends android.media.MediaRouter2.RouteCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ N4.e f12783a;

        public f(N4.e r1) {
                r0 = this;
                r0.f12783a = r1
                r0.<init>()
                return
        }

        @Override // android.media.MediaRouter2.RouteCallback
        public final void onRoutesAdded(java.util.List<android.media.MediaRoute2Info> r1) {
                r0 = this;
                N4.e r0 = r0.f12783a
                r0.i()
                return
        }

        @Override // android.media.MediaRouter2.RouteCallback
        public final void onRoutesChanged(java.util.List<android.media.MediaRoute2Info> r1) {
                r0 = this;
                N4.e r0 = r0.f12783a
                r0.i()
                return
        }

        @Override // android.media.MediaRouter2.RouteCallback
        public final void onRoutesRemoved(java.util.List<android.media.MediaRoute2Info> r1) {
                r0 = this;
                N4.e r0 = r0.f12783a
                r0.i()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g extends android.media.MediaRouter2.RouteCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ N4.e f12784a;

        public g(N4.e r1) {
                r0 = this;
                r0.f12784a = r1
                r0.<init>()
                return
        }

        @Override // android.media.MediaRouter2.RouteCallback
        public final void onRoutesUpdated(java.util.List<android.media.MediaRoute2Info> r1) {
                r0 = this;
                N4.e r0 = r0.f12784a
                r0.i()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h extends android.media.MediaRouter2.TransferCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ N4.e f12785a;

        public h(N4.e r1) {
                r0 = this;
                r0.f12785a = r1
                r0.<init>()
                return
        }

        @Override // android.media.MediaRouter2.TransferCallback
        public final void onStop(android.media.MediaRouter2.RoutingController r3) {
                r2 = this;
                r0 = 0
                N4.e r2 = r2.f12785a
                r2.f12764U = r0
                android.util.ArrayMap r0 = r2.l
                java.lang.Object r0 = r0.remove(r3)
                N4.i$e r0 = (N4.i.e) r0
                if (r0 == 0) goto L2a
                N4.a$d r2 = r2.f12766k
                N4.a r2 = r2.f12748a
                N4.i$e r3 = r2.f12721e
                if (r0 != r3) goto L27
                N4.m$g r3 = r2.c()
                N4.m$g r0 = r2.h()
                if (r0 == r3) goto L26
                r0 = 1
                r1 = 2
                r2.m(r3, r1, r0)
            L26:
                return
            L27:
                int r2 = N4.a.f12710G
                return
            L2a:
                java.util.Objects.toString(r3)
                return
        }

        @Override // android.media.MediaRouter2.TransferCallback
        public final void onTransfer(android.media.MediaRouter2.RoutingController r9, android.media.MediaRouter2.RoutingController r10) {
                r8 = this;
                N4.e r8 = r8.f12785a
                r0 = 0
                r8.f12764U = r0
                android.util.ArrayMap r1 = r8.l
                r1.remove(r9)
                android.media.MediaRouter2 r9 = r8.f12765j
                android.media.MediaRouter2$RoutingController r9 = r9.getSystemController()
                r2 = 1
                N4.a$d r3 = r8.f12766k
                r4 = 3
                if (r10 != r9) goto L26
                N4.a r8 = r3.f12748a
                N4.m$g r9 = r8.c()
                N4.m$g r10 = r8.h()
                if (r10 == r9) goto L30
                r8.m(r9, r4, r2)
                return
            L26:
                java.util.List r9 = r10.getSelectedRoutes()
                boolean r5 = r9.isEmpty()
                if (r5 == 0) goto L31
            L30:
                return
            L31:
                r5 = 0
                java.lang.Object r9 = r9.get(r5)
                android.media.MediaRoute2Info r9 = (android.media.MediaRoute2Info) r9
                java.lang.String r9 = r9.getId()
                N4.e$d r5 = new N4.e$d
                r5.<init>(r8, r10, r9)
                r1.put(r10, r5)
                N4.a r1 = r3.f12748a
                java.util.ArrayList<N4.m$g> r3 = r1.f12726j
                java.util.Iterator r3 = r3.iterator()
            L4c:
                boolean r5 = r3.hasNext()
                if (r5 == 0) goto L6a
                java.lang.Object r5 = r3.next()
                N4.m$g r5 = (N4.m.g) r5
                N4.i r6 = r5.c()
                N4.e r7 = r1.f12734s
                if (r6 == r7) goto L61
                goto L4c
            L61:
                java.lang.String r6 = r5.f12852b
                boolean r6 = android.text.TextUtils.equals(r9, r6)
                if (r6 == 0) goto L4c
                r0 = r5
            L6a:
                if (r0 != 0) goto L6d
                goto L70
            L6d:
                r1.m(r0, r4, r2)
            L70:
                r8.j(r10)
                return
        }

        @Override // android.media.MediaRouter2.TransferCallback
        public final void onTransferFailure(android.media.MediaRoute2Info r2) {
                r1 = this;
                N4.e r1 = r1.f12785a
                r0 = 0
                r1.f12764U = r0
                java.util.Objects.toString(r2)
                return
        }
    }

    static {
            java.lang.String r0 = "MR2Provider"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            return
    }

    public e(android.content.Context r2, N4.a.d r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            android.util.ArrayMap r0 = new android.util.ArrayMap
            r0.<init>()
            r1.l = r0
            N4.e$h r0 = new N4.e$h
            r0.<init>(r1)
            r1.f12768y = r0
            N4.e$c r0 = new N4.e$c
            r0.<init>(r1)
            r1.f12759H = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f12762Q = r0
            android.util.ArrayMap r0 = new android.util.ArrayMap
            r0.<init>()
            r1.f12763T = r0
            android.media.MediaRouter2 r2 = android.media.MediaRouter2.getInstance(r2)
            r1.f12765j = r2
            r1.f12766k = r3
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            r2.<init>(r3)
            K3.A r3 = new K3.A
            r3.<init>(r2)
            r1.f12760L = r3
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 34
            if (r2 < r3) goto L4d
            N4.e$g r2 = new N4.e$g
            r2.<init>(r1)
            r1.f12767x = r2
            return
        L4d:
            N4.e$f r2 = new N4.e$f
            r2.<init>(r1)
            r1.f12767x = r2
            return
    }

    @Override // N4.i
    public final N4.i.b a(java.lang.String r2, N4.i.f r3) {
            r1 = this;
            android.util.ArrayMap r1 = r1.l
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        La:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L25
            java.lang.Object r3 = r1.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getValue()
            N4.e$d r3 = (N4.e.d) r3
            java.lang.String r0 = r3.f12770f
            boolean r0 = android.text.TextUtils.equals(r2, r0)
            if (r0 == 0) goto La
            return r3
        L25:
            r1 = 0
            return r1
    }

    @Override // N4.i
    public final N4.i.e b(java.lang.String r2) {
            r1 = this;
            android.util.ArrayMap r1 = r1.f12763T
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            N4.e$e r2 = new N4.e$e
            r0 = 0
            r2.<init>(r1, r0)
            return r2
    }

    @Override // N4.i
    public final N4.i.e d(java.lang.String r3, java.lang.String r4) {
            r2 = this;
            android.util.ArrayMap r0 = r2.f12763T
            java.lang.Object r3 = r0.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            android.util.ArrayMap r2 = r2.l
            java.util.Collection r2 = r2.values()
            java.util.Iterator r2 = r2.iterator()
        L12:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L39
            java.lang.Object r0 = r2.next()
            N4.e$d r0 = (N4.e.d) r0
            N4.g r1 = r0.f12778o
            if (r1 == 0) goto L27
            java.lang.String r1 = r1.d()
            goto L2d
        L27:
            android.media.MediaRouter2$RoutingController r1 = r0.f12771g
            java.lang.String r1 = r1.getId()
        L2d:
            boolean r1 = android.text.TextUtils.equals(r4, r1)
            if (r1 == 0) goto L12
            N4.e$e r2 = new N4.e$e
            r2.<init>(r3, r0)
            return r2
        L39:
            N4.e$e r2 = new N4.e$e
            r4 = 0
            r2.<init>(r3, r4)
            return r2
    }

    @Override // N4.i
    public final void e(N4.h r12) {
            r11 = this;
            java.lang.String r0 = "android.media.intent.category.LIVE_AUDIO"
            r1 = 0
            N4.a r2 = N4.m.f12826c
            if (r2 != 0) goto L9
            r2 = r1
            goto Lf
        L9:
            N4.a r2 = N4.m.c()
            int r2 = r2.f12713C
        Lf:
            N4.e$c r3 = r11.f12759H
            N4.e$h r4 = r11.f12768y
            android.media.MediaRouter2$RouteCallback r5 = r11.f12767x
            android.media.MediaRouter2 r6 = r11.f12765j
            if (r2 <= 0) goto L151
            N4.a r2 = N4.m.c()
            N4.q r2 = r2.f12737v
            if (r2 != 0) goto L23
            r2 = r1
            goto L25
        L23:
            boolean r2 = r2.f12881d
        L25:
            if (r12 != 0) goto L2e
            N4.h r12 = new N4.h
            N4.l r7 = N4.l.f12822c
            r12.<init>(r7, r1)
        L2e:
            r12.a()
            N4.l r7 = r12.f12793b
            java.util.ArrayList r7 = r7.c()
            if (r2 == 0) goto L43
            boolean r2 = r7.contains(r0)
            if (r2 != 0) goto L46
            r7.add(r0)
            goto L46
        L43:
            r7.remove(r0)
        L46:
            boolean r2 = r7.isEmpty()
            r8 = 0
            if (r2 != 0) goto L79
            java.util.Iterator r2 = r7.iterator()
            r7 = r8
        L52:
            boolean r9 = r2.hasNext()
            if (r9 == 0) goto L7a
            java.lang.Object r9 = r2.next()
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L71
            if (r7 != 0) goto L67
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L67:
            boolean r10 = r7.contains(r9)
            if (r10 != 0) goto L52
            r7.add(r9)
            goto L52
        L71:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "category must not be null"
            r11.<init>(r12)
            throw r11
        L79:
            r7 = r8
        L7a:
            if (r7 != 0) goto L7f
            N4.l r2 = N4.l.f12822c
            goto L8f
        L7f:
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r9 = "controlCategories"
            r2.putStringArrayList(r9, r7)
            N4.l r9 = new N4.l
            r9.<init>(r2, r7)
            r2 = r9
        L8f:
            boolean r12 = r12.b()
            if (r2 == 0) goto L149
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            android.os.Bundle r9 = r2.f12823a
            java.lang.String r10 = "selector"
            r7.putBundle(r10, r9)
            java.lang.String r9 = "activeScan"
            r7.putBoolean(r9, r12)
            r2.a()
            java.util.List<java.lang.String> r12 = r2.f12824b
            boolean r12 = r12.contains(r8)
            if (r12 == 0) goto Lc1
            android.media.RouteDiscoveryPreference$Builder r12 = new android.media.RouteDiscoveryPreference$Builder
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r12.<init>(r0, r1)
            android.media.RouteDiscoveryPreference r12 = r12.build()
            goto L13d
        Lc1:
            boolean r12 = r7.getBoolean(r9)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r2 = r2.c()
            java.util.Iterator r2 = r2.iterator()
        Ld2:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L134
            java.lang.Object r8 = r2.next()
            java.lang.String r8 = (java.lang.String) r8
            r8.getClass()
            r9 = -1
            int r10 = r8.hashCode()
            switch(r10) {
                case -2065577523: goto L114;
                case 956939050: goto L10b;
                case 975975375: goto L100;
                case 1601181366: goto Lf5;
                case 1693091761: goto Lea;
                default: goto Le9;
            }
        Le9:
            goto L11e
        Lea:
            java.lang.String r10 = "android.media.intent.category.REMOTE_VIDEO_PLAYBACK"
            boolean r10 = r8.equals(r10)
            if (r10 != 0) goto Lf3
            goto L11e
        Lf3:
            r9 = 4
            goto L11e
        Lf5:
            java.lang.String r10 = "android.media.intent.category.REMOTE_AUDIO_PLAYBACK"
            boolean r10 = r8.equals(r10)
            if (r10 != 0) goto Lfe
            goto L11e
        Lfe:
            r9 = 3
            goto L11e
        L100:
            java.lang.String r10 = "android.media.intent.category.LIVE_VIDEO"
            boolean r10 = r8.equals(r10)
            if (r10 != 0) goto L109
            goto L11e
        L109:
            r9 = 2
            goto L11e
        L10b:
            boolean r10 = r8.equals(r0)
            if (r10 != 0) goto L112
            goto L11e
        L112:
            r9 = 1
            goto L11e
        L114:
            java.lang.String r10 = "android.media.intent.category.REMOTE_PLAYBACK"
            boolean r10 = r8.equals(r10)
            if (r10 != 0) goto L11d
            goto L11e
        L11d:
            r9 = r1
        L11e:
            switch(r9) {
                case 0: goto L12e;
                case 1: goto L12b;
                case 2: goto L128;
                case 3: goto L125;
                case 4: goto L122;
                default: goto L121;
            }
        L121:
            goto L130
        L122:
            java.lang.String r8 = "android.media.route.feature.REMOTE_VIDEO_PLAYBACK"
            goto L130
        L125:
            java.lang.String r8 = "android.media.route.feature.REMOTE_AUDIO_PLAYBACK"
            goto L130
        L128:
            java.lang.String r8 = "android.media.route.feature.LIVE_VIDEO"
            goto L130
        L12b:
            java.lang.String r8 = "android.media.route.feature.LIVE_AUDIO"
            goto L130
        L12e:
            java.lang.String r8 = "android.media.route.feature.REMOTE_PLAYBACK"
        L130:
            r7.add(r8)
            goto Ld2
        L134:
            android.media.RouteDiscoveryPreference$Builder r0 = new android.media.RouteDiscoveryPreference$Builder
            r0.<init>(r7, r12)
            android.media.RouteDiscoveryPreference r12 = r0.build()
        L13d:
            K3.A r11 = r11.f12760L
            r6.registerRouteCallback(r11, r5, r12)
            r6.registerTransferCallback(r11, r4)
            r6.registerControllerCallback(r11, r3)
            return
        L149:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "selector must not be null"
            r11.<init>(r12)
            throw r11
        L151:
            r6.unregisterRouteCallback(r5)
            r6.unregisterTransferCallback(r4)
            r6.unregisterControllerCallback(r3)
            return
    }

    public final android.media.MediaRoute2Info h(java.lang.String r3) {
            r2 = this;
            if (r3 != 0) goto L3
            goto L20
        L3:
            java.util.ArrayList r2 = r2.f12762Q
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L20
            java.lang.Object r0 = r2.next()
            android.media.MediaRoute2Info r0 = (android.media.MediaRoute2Info) r0
            java.lang.String r1 = r0.getId()
            boolean r1 = android.text.TextUtils.equals(r1, r3)
            if (r1 == 0) goto L9
            return r0
        L20:
            r2 = 0
            return r2
    }

    public final void i() {
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.util.ArraySet r1 = new android.util.ArraySet
            r1.<init>()
            android.media.MediaRouter2 r2 = r7.f12765j
            java.util.List r2 = r2.getRoutes()
            java.util.Iterator r2 = r2.iterator()
        L14:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L5c
            java.lang.Object r3 = r2.next()
            android.media.MediaRoute2Info r3 = (android.media.MediaRoute2Info) r3
            if (r3 == 0) goto L14
            boolean r4 = r1.contains(r3)
            if (r4 != 0) goto L14
            boolean r4 = r3.isSystemRoute()
            if (r4 == 0) goto L2f
            goto L14
        L2f:
            boolean r4 = r7.f12761M
            if (r4 == 0) goto L55
            java.lang.String r4 = r3.getId()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            android.content.Context r6 = r7.f12794a
            java.lang.String r6 = r6.getPackageName()
            r5.append(r6)
            java.lang.String r6 = "/"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            boolean r4 = r4.startsWith(r5)
            if (r4 != 0) goto L55
            goto L14
        L55:
            r1.add(r3)
            r0.add(r3)
            goto L14
        L5c:
            java.util.ArrayList r1 = r7.f12762Q
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L65
            return
        L65:
            r7.f12762Q = r0
            android.util.ArrayMap r0 = r7.f12763T
            r0.clear()
            java.util.ArrayList r1 = r7.f12762Q
            java.util.Iterator r1 = r1.iterator()
        L72:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L9d
            java.lang.Object r2 = r1.next()
            android.media.MediaRoute2Info r2 = (android.media.MediaRoute2Info) r2
            android.os.Bundle r3 = r2.getExtras()
            if (r3 == 0) goto L99
            java.lang.String r4 = "androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"
            java.lang.String r5 = r3.getString(r4)
            if (r5 != 0) goto L8d
            goto L99
        L8d:
            java.lang.String r2 = r2.getId()
            java.lang.String r3 = r3.getString(r4)
            r0.put(r2, r3)
            goto L72
        L99:
            r2.toString()
            goto L72
        L9d:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = r7.f12762Q
            java.util.Iterator r1 = r1.iterator()
        La8:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lbe
            java.lang.Object r2 = r1.next()
            android.media.MediaRoute2Info r2 = (android.media.MediaRoute2Info) r2
            N4.g r2 = N4.o.b(r2)
            if (r2 == 0) goto La8
            r0.add(r2)
            goto La8
        Lbe:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto Lf5
            java.util.Iterator r0 = r0.iterator()
        Lcd:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lf5
            java.lang.Object r2 = r0.next()
            N4.g r2 = (N4.g) r2
            if (r2 == 0) goto Led
            boolean r3 = r1.contains(r2)
            if (r3 != 0) goto Le5
            r1.add(r2)
            goto Lcd
        Le5:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "route descriptor already added"
            r7.<init>(r0)
            throw r7
        Led:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "route must not be null"
            r7.<init>(r0)
            throw r7
        Lf5:
            N4.k r0 = new N4.k
            r2 = 1
            r0.<init>(r1, r2)
            r7.f(r0)
            return
    }

    public final void j(android.media.MediaRouter2.RoutingController r14) {
            r13 = this;
            android.util.ArrayMap r0 = r13.l
            java.lang.Object r0 = r0.get(r14)
            N4.e$d r0 = (N4.e.d) r0
            if (r0 != 0) goto Le
            java.util.Objects.toString(r14)
            return
        Le:
            java.util.List r1 = r14.getSelectedRoutes()
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L1c
            r14.toString()
            return
        L1c:
            java.util.ArrayList r2 = N4.o.a(r1)
            r3 = 0
            java.lang.Object r1 = r1.get(r3)
            android.media.MediaRoute2Info r1 = (android.media.MediaRoute2Info) r1
            N4.g r1 = N4.o.b(r1)
            android.os.Bundle r3 = r14.getControlHints()
            r4 = 2132018978(0x7f140722, float:1.9676278E38)
            android.content.Context r5 = r13.f12794a
            java.lang.String r4 = r5.getString(r4)
            r5 = 0
            if (r3 == 0) goto L56
            java.lang.String r6 = "androidx.mediarouter.media.KEY_SESSION_NAME"
            java.lang.String r6 = r3.getString(r6)     // Catch: java.lang.Exception -> L56
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Exception -> L56
            if (r7 != 0) goto L48
            r4 = r6
        L48:
            java.lang.String r6 = "androidx.mediarouter.media.KEY_GROUP_ROUTE"
            android.os.Bundle r3 = r3.getBundle(r6)     // Catch: java.lang.Exception -> L56
            if (r3 == 0) goto L56
            N4.g r6 = new N4.g     // Catch: java.lang.Exception -> L56
            r6.<init>(r3)     // Catch: java.lang.Exception -> L56
            r5 = r6
        L56:
            r3 = 1
            if (r5 != 0) goto L70
            N4.g$a r5 = new N4.g$a
            java.lang.String r6 = r14.getId()
            r5.<init>(r6, r4)
            java.lang.String r4 = "connectionState"
            android.os.Bundle r6 = r5.f12788a
            r7 = 2
            r6.putInt(r4, r7)
            java.lang.String r4 = "playbackType"
            r6.putInt(r4, r3)
            goto L76
        L70:
            N4.g$a r4 = new N4.g$a
            r4.<init>(r5)
            r5 = r4
        L76:
            int r4 = r14.getVolume()
            java.lang.String r6 = "volume"
            android.os.Bundle r7 = r5.f12788a
            r7.putInt(r6, r4)
            int r4 = r14.getVolumeMax()
            java.lang.String r6 = "volumeMax"
            r7.putInt(r6, r4)
            int r4 = r14.getVolumeHandling()
            java.lang.String r6 = "volumeHandling"
            r7.putInt(r6, r4)
            java.util.ArrayList r4 = r5.f12790c
            r4.clear()
            java.util.ArrayList r1 = r1.b()
            r5.a(r1)
            java.util.ArrayList r1 = r5.f12789b
            r1.clear()
            r5.b(r2)
            N4.g r1 = r5.c()
            java.util.List r4 = r14.getSelectableRoutes()
            java.util.ArrayList r4 = N4.o.a(r4)
            java.util.List r14 = r14.getDeselectableRoutes()
            java.util.ArrayList r14 = N4.o.a(r14)
            N4.k r13 = r13.f12800g
            if (r13 != 0) goto Lc0
            return
        Lc0:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.List<N4.g> r13 = r13.f12820a
            boolean r6 = r13.isEmpty()
            if (r6 != 0) goto Lfe
            java.util.Iterator r13 = r13.iterator()
        Ld1:
            boolean r6 = r13.hasNext()
            if (r6 == 0) goto Lfe
            java.lang.Object r6 = r13.next()
            r8 = r6
            N4.g r8 = (N4.g) r8
            java.lang.String r6 = r8.d()
            boolean r7 = r2.contains(r6)
            if (r7 == 0) goto Leb
            r7 = 3
            r9 = r7
            goto Lec
        Leb:
            r9 = r3
        Lec:
            boolean r11 = r4.contains(r6)
            boolean r10 = r14.contains(r6)
            N4.i$b$a r7 = new N4.i$b$a
            r12 = 1
            r7.<init>(r8, r9, r10, r11, r12)
            r5.add(r7)
            goto Ld1
        Lfe:
            r0.f12778o = r1
            r0.l(r1, r5)
            return
    }
}
