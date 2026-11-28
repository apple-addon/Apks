package N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static N4.a f12826c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f12827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList<N4.m.b> f12828b;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        public void onProviderAdded(N4.m r1, N4.m.f r2) {
                r0 = this;
                return
        }

        public void onProviderChanged(N4.m r1, N4.m.f r2) {
                r0 = this;
                return
        }

        public void onProviderRemoved(N4.m r1, N4.m.f r2) {
                r0 = this;
                return
        }

        public void onRouteAdded(N4.m r1, N4.m.g r2) {
                r0 = this;
                return
        }

        public void onRouteChanged(N4.m r1, N4.m.g r2) {
                r0 = this;
                return
        }

        public void onRouteConnected(N4.m r1, N4.m.g r2, N4.m.g r3) {
                r0 = this;
                return
        }

        public void onRouteDisconnected(N4.m r1, N4.m.g r2, N4.m.g r3, int r4) {
                r0 = this;
                return
        }

        public void onRoutePresentationDisplayChanged(N4.m r1, N4.m.g r2) {
                r0 = this;
                return
        }

        public void onRouteRemoved(N4.m r1, N4.m.g r2) {
                r0 = this;
                return
        }

        @java.lang.Deprecated
        public void onRouteSelected(N4.m r1, N4.m.g r2) {
                r0 = this;
                return
        }

        public void onRouteSelected(N4.m r1, N4.m.g r2, int r3) {
                r0 = this;
                r0.onRouteSelected(r1, r2)
                return
        }

        public void onRouteSelected(N4.m r1, N4.m.g r2, int r3, N4.m.g r4) {
                r0 = this;
                r0.onRouteSelected(r1, r2, r3)
                return
        }

        @java.lang.Deprecated
        public void onRouteUnselected(N4.m r1, N4.m.g r2) {
                r0 = this;
                return
        }

        public void onRouteUnselected(N4.m r1, N4.m.g r2, int r3) {
                r0 = this;
                r0.onRouteUnselected(r1, r2)
                return
        }

        public void onRouteVolumeChanged(N4.m r1, N4.m.g r2) {
                r0 = this;
                return
        }

        public void onRouterParamsChanged(N4.m r1, N4.q r2) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final N4.m f12829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final N4.m.a f12830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public N4.l f12831c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12832d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f12833e;

        public b(N4.m r1, N4.m.a r2) {
                r0 = this;
                r0.<init>()
                r0.f12829a = r1
                r0.f12830b = r2
                N4.l r1 = N4.l.f12822c
                r0.f12831c = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
        public c() {
                r0 = this;
                r0.<init>()
                return
        }

        public void a(android.os.Bundle r1) {
                r0 = this;
                return
        }

        public void b(android.os.Bundle r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends N4.m.g {
        public final java.util.ArrayList w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final F.C1093a f12834x;

        public d(N4.m.f r2, java.lang.String r3, java.lang.String r4) {
                r1 = this;
                r0 = 0
                r1.<init>(r2, r3, r4, r0)
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r1.w = r2
                F.a r2 = new F.a
                r2.<init>()
                r1.f12834x = r2
                return
        }

        public final boolean n() {
                r1 = this;
                N4.m.b()
                N4.a r0 = N4.m.c()
                java.util.ArrayList r0 = r0.e()
                boolean r1 = r0.contains(r1)
                return r1
        }

        public final boolean o(N4.m.g r1) {
                r0 = this;
                F.a r0 = r0.f12834x
                java.lang.String r1 = r1.f12853c
                java.lang.Object r0 = r0.get(r1)
                N4.i$b$a r0 = (N4.i.b.a) r0
                if (r0 == 0) goto L12
                boolean r0 = r0.f12810d
                if (r0 == 0) goto L12
                r0 = 1
                return r0
            L12:
                r0 = 0
                return r0
        }

        public final void p(java.util.ArrayList r8) {
                r7 = this;
                java.util.ArrayList r0 = r7.f12871v
                r0.clear()
                java.util.ArrayList r0 = r7.w
                r0.clear()
                F.a r1 = r7.f12834x
                r1.clear()
                java.util.Iterator r8 = r8.iterator()
            L13:
                boolean r2 = r8.hasNext()
                if (r2 == 0) goto L5c
                java.lang.Object r2 = r8.next()
                N4.i$b$a r2 = (N4.i.b.a) r2
                N4.g r3 = r2.f12807a
                java.lang.String r3 = r3.d()
                N4.m$f r4 = r7.f12851a
                java.util.ArrayList r4 = r4.f12847b
                java.util.Iterator r4 = r4.iterator()
            L2d:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto L42
                java.lang.Object r5 = r4.next()
                N4.m$g r5 = (N4.m.g) r5
                java.lang.String r6 = r5.f12852b
                boolean r6 = r6.equals(r3)
                if (r6 == 0) goto L2d
                goto L43
            L42:
                r5 = 0
            L43:
                if (r5 != 0) goto L46
                goto L13
            L46:
                r0.add(r5)
                java.lang.String r3 = r5.f12853c
                r1.put(r3, r2)
                r3 = 2
                int r2 = r2.f12808b
                if (r2 == r3) goto L56
                r3 = 3
                if (r2 != r3) goto L13
            L56:
                java.util.ArrayList r2 = r7.f12871v
                r2.add(r5)
                goto L13
            L5c:
                N4.a r8 = N4.m.c()
                N4.a$b r8 = r8.f12717a
                r0 = 259(0x103, float:3.63E-43)
                r8.b(r0, r7)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final N4.i.e f12835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f12837c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final N4.m.g f12838d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final N4.m.g f12839e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final N4.m.g f12840f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final java.util.ArrayList f12841g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final java.lang.ref.WeakReference<N4.a> f12842h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public T1.c.d f12843i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f12844j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f12845k;

        public e(N4.a r3, N4.m.g r4, N4.i.e r5, int r6, boolean r7, N4.m.g r8, java.util.ArrayList r9) {
                r2 = this;
                r2.<init>()
                r0 = 0
                r2.f12843i = r0
                r1 = 0
                r2.f12844j = r1
                r2.f12845k = r1
                java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
                r1.<init>(r3)
                r2.f12842h = r1
                r2.f12839e = r4
                r2.f12835a = r5
                r2.f12836b = r6
                r2.f12837c = r7
                N4.m$g r4 = r3.f12720d
                r2.f12838d = r4
                r2.f12840f = r8
                if (r9 != 0) goto L23
                goto L28
            L23:
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>(r9)
            L28:
                r2.f12841g = r0
                J4.b r4 = new J4.b
                r5 = 1
                r4.<init>(r2, r5)
                r5 = 15000(0x3a98, double:7.411E-320)
                N4.a$b r2 = r3.f12717a
                r2.postDelayed(r4, r5)
                return
        }

        public final void a() {
                r1 = this;
                boolean r0 = r1.f12844j
                if (r0 != 0) goto L17
                boolean r0 = r1.f12845k
                if (r0 == 0) goto L9
                goto L17
            L9:
                r0 = 1
                r1.f12845k = r0
                N4.i$e r1 = r1.f12835a
                if (r1 == 0) goto L17
                r0 = 0
                r1.h(r0)
                r1.d()
            L17:
                return
        }

        public final void b() {
                r8 = this;
                N4.m.b()
                boolean r0 = r8.f12844j
                if (r0 != 0) goto Ldd
                boolean r0 = r8.f12845k
                if (r0 == 0) goto Ld
                goto Ldd
            Ld:
                java.lang.ref.WeakReference<N4.a> r0 = r8.f12842h
                java.lang.Object r1 = r0.get()
                N4.a r1 = (N4.a) r1
                if (r1 == 0) goto Lda
                N4.m$e r2 = r1.f12723g
                if (r2 != r8) goto Lda
                T1.c$d r2 = r8.f12843i
                if (r2 == 0) goto L27
                boolean r2 = r2.isCancelled()
                if (r2 == 0) goto L27
                goto Lda
            L27:
                r2 = 1
                r8.f12844j = r2
                r2 = 0
                r1.f12723g = r2
                java.lang.Object r1 = r0.get()
                N4.a r1 = (N4.a) r1
                int r3 = r8.f12836b
                N4.m$g r4 = r8.f12838d
                if (r1 == 0) goto L7f
                N4.m$g r5 = r1.f12720d
                if (r5 == r4) goto L3e
                goto L7f
            L3e:
                N4.a$b r5 = r1.f12717a
                r6 = 263(0x107, float:3.69E-43)
                android.os.Message r5 = r5.obtainMessage(r6, r4)
                r5.arg1 = r3
                r5.sendToTarget()
                N4.i$e r5 = r1.f12721e
                if (r5 == 0) goto L57
                r5.h(r3)
                N4.i$e r5 = r1.f12721e
                r5.d()
            L57:
                java.util.HashMap r5 = r1.f12718b
                boolean r6 = r5.isEmpty()
                if (r6 != 0) goto L7d
                java.util.Collection r6 = r5.values()
                java.util.Iterator r6 = r6.iterator()
            L67:
                boolean r7 = r6.hasNext()
                if (r7 == 0) goto L7a
                java.lang.Object r7 = r6.next()
                N4.i$e r7 = (N4.i.e) r7
                r7.h(r3)
                r7.d()
                goto L67
            L7a:
                r5.clear()
            L7d:
                r1.f12721e = r2
            L7f:
                java.lang.Object r0 = r0.get()
                N4.a r0 = (N4.a) r0
                if (r0 != 0) goto L88
                goto Ldd
            L88:
                N4.m$g r1 = r8.f12839e
                r0.f12720d = r1
                N4.i$e r2 = r8.f12835a
                r0.f12721e = r2
                boolean r2 = r8.f12837c
                N4.a$b r5 = r0.f12717a
                N4.m$g r6 = r8.f12840f
                if (r6 != 0) goto Lac
                r5.getClass()
                N4.a$i r6 = new N4.a$i
                r6.<init>(r4, r1, r2)
                r1 = 262(0x106, float:3.67E-43)
                android.os.Message r1 = r5.obtainMessage(r1, r6)
                r1.arg1 = r3
                r1.sendToTarget()
                goto Lbf
            Lac:
                r5.getClass()
                N4.a$i r4 = new N4.a$i
                r4.<init>(r6, r1, r2)
                r1 = 264(0x108, float:3.7E-43)
                android.os.Message r1 = r5.obtainMessage(r1, r4)
                r1.arg1 = r3
                r1.sendToTarget()
            Lbf:
                java.util.HashMap r1 = r0.f12718b
                r1.clear()
                r0.j()
                r0.o()
                java.util.ArrayList r8 = r8.f12841g
                if (r8 == 0) goto Ldd
                N4.m$g r0 = r0.f12720d
                N4.m$d r0 = r0.a()
                if (r0 == 0) goto Ldd
                r0.p(r8)
                return
            Lda:
                r8.a()
            Ldd:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final N4.i f12846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f12847b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f12848c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final N4.i.d f12849d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public N4.k f12850e;

        public f(N4.i r2, boolean r3) {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f12847b = r0
                r1.f12846a = r2
                N4.i$d r2 = r2.f12795b
                r1.f12849d = r2
                r1.f12848c = r3
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "MediaRouter.RouteProviderInfo{ packageName="
                r0.<init>(r1)
                N4.i$d r2 = r2.f12849d
                android.content.ComponentName r2 = r2.f12813a
                java.lang.String r2 = r2.getPackageName()
                r0.append(r2)
                java.lang.String r2 = " }"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final N4.m.f f12851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f12852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f12853c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.String f12854d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.lang.String f12855e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public android.net.Uri f12856f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f12857g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f12858h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f12859i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f12860j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final java.util.ArrayList<android.content.IntentFilter> f12861k;
        public int l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f12862m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f12863n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f12864o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f12865p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f12866q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f12867r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public android.os.Bundle f12868s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public android.content.IntentSender f12869t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public N4.g f12870u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public java.util.ArrayList f12871v;

        public g(N4.m.f r2, java.lang.String r3, java.lang.String r4, boolean r5) {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f12861k = r0
                r0 = -1
                r1.f12867r = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f12871v = r0
                r1.f12851a = r2
                r1.f12852b = r3
                r1.f12853c = r4
                r1.f12858h = r5
                return
        }

        public static N4.i.b b() {
                N4.m.b()
                N4.a r0 = N4.m.c()
                N4.i$e r0 = r0.f12721e
                boolean r1 = r0 instanceof N4.i.b
                if (r1 == 0) goto L10
                N4.i$b r0 = (N4.i.b) r0
                return r0
            L10:
                r0 = 0
                return r0
        }

        public final N4.m.d a() {
                r1 = this;
                boolean r0 = r1 instanceof N4.m.d
                if (r0 == 0) goto L7
                N4.m$d r1 = (N4.m.d) r1
                return r1
            L7:
                r1 = 0
                return r1
        }

        public final N4.i c() {
                r0 = this;
                N4.m$f r0 = r0.f12851a
                r0.getClass()
                N4.m.b()
                N4.i r0 = r0.f12846a
                return r0
        }

        public final boolean d() {
                r4 = this;
                N4.m.b()
                N4.a r0 = N4.m.c()
                N4.m$g r0 = r0.w
                if (r0 == 0) goto L41
                r1 = 0
                r2 = 1
                if (r0 != r4) goto L11
                r0 = r2
                goto L12
            L11:
                r0 = r1
            L12:
                if (r0 != 0) goto L40
                int r0 = r4.f12863n
                r3 = 3
                if (r0 != r3) goto L1a
                goto L40
            L1a:
                N4.i r0 = r4.c()
                N4.i$d r0 = r0.f12795b
                android.content.ComponentName r0 = r0.f12813a
                java.lang.String r0 = r0.getPackageName()
                java.lang.String r3 = "android"
                boolean r0 = android.text.TextUtils.equals(r0, r3)
                if (r0 == 0) goto L3f
                java.lang.String r0 = "android.media.intent.category.LIVE_AUDIO"
                boolean r0 = r4.m(r0)
                if (r0 == 0) goto L3f
                java.lang.String r0 = "android.media.intent.category.LIVE_VIDEO"
                boolean r4 = r4.m(r0)
                if (r4 != 0) goto L3f
                goto L40
            L3f:
                return r1
            L40:
                return r2
            L41:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "There is no default route.  The media router has not yet been fully initialized."
                r4.<init>(r0)
                throw r4
        }

        public final boolean e() {
                r0 = this;
                java.util.ArrayList r0 = r0.f12871v
                boolean r0 = r0.isEmpty()
                r0 = r0 ^ 1
                return r0
        }

        public final boolean f() {
                r1 = this;
                N4.g r0 = r1.f12870u
                if (r0 == 0) goto La
                boolean r1 = r1.f12857g
                if (r1 == 0) goto La
                r1 = 1
                return r1
            La:
                r1 = 0
                return r1
        }

        public final boolean g() {
                r1 = this;
                N4.m.b()
                N4.a r0 = N4.m.c()
                N4.m$g r0 = r0.h()
                if (r0 != r1) goto Lf
                r1 = 1
                return r1
            Lf:
                r1 = 0
                return r1
        }

        public final boolean h(N4.l r4) {
                r3 = this;
                if (r4 == 0) goto L45
                N4.m.b()
                java.util.ArrayList<android.content.IntentFilter> r3 = r3.f12861k
                if (r3 != 0) goto La
                goto L43
            La:
                r4.a()
                java.util.List<java.lang.String> r0 = r4.f12824b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L16
                goto L43
            L16:
                java.util.Iterator r3 = r3.iterator()
            L1a:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L43
                java.lang.Object r0 = r3.next()
                android.content.IntentFilter r0 = (android.content.IntentFilter) r0
                if (r0 != 0) goto L29
                goto L1a
            L29:
                java.util.List<java.lang.String> r1 = r4.f12824b
                java.util.Iterator r1 = r1.iterator()
            L2f:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L1a
                java.lang.Object r2 = r1.next()
                java.lang.String r2 = (java.lang.String) r2
                boolean r2 = r0.hasCategory(r2)
                if (r2 == 0) goto L2f
                r3 = 1
                return r3
            L43:
                r3 = 0
                return r3
            L45:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r4 = "selector must not be null"
                r3.<init>(r4)
                throw r3
        }

        public final int i(N4.g r15) {
                r14 = this;
                N4.g r0 = r14.f12870u
                r1 = 0
                if (r0 == r15) goto L248
                r14.f12870u = r15
                if (r15 == 0) goto L248
                java.lang.String r0 = r14.f12854d
                android.os.Bundle r2 = r15.f12787a
                java.lang.String r3 = "name"
                java.lang.String r4 = r2.getString(r3)
                boolean r0 = java.util.Objects.equals(r0, r4)
                r4 = 1
                if (r0 != 0) goto L22
                java.lang.String r0 = r2.getString(r3)
                r14.f12854d = r0
                r0 = r4
                goto L23
            L22:
                r0 = r1
            L23:
                java.lang.String r3 = r14.f12855e
                java.lang.String r5 = "status"
                java.lang.String r6 = r2.getString(r5)
                boolean r3 = java.util.Objects.equals(r3, r6)
                if (r3 != 0) goto L38
                java.lang.String r0 = r2.getString(r5)
                r14.f12855e = r0
                r0 = r4
            L38:
                android.net.Uri r3 = r14.f12856f
                java.lang.String r5 = "iconUri"
                java.lang.String r6 = r2.getString(r5)
                r7 = 0
                if (r6 != 0) goto L45
                r6 = r7
                goto L49
            L45:
                android.net.Uri r6 = android.net.Uri.parse(r6)
            L49:
                boolean r3 = java.util.Objects.equals(r3, r6)
                if (r3 != 0) goto L5e
                java.lang.String r0 = r2.getString(r5)
                if (r0 != 0) goto L57
                r0 = r7
                goto L5b
            L57:
                android.net.Uri r0 = android.net.Uri.parse(r0)
            L5b:
                r14.f12856f = r0
                r0 = r4
            L5e:
                boolean r3 = r14.f12857g
                java.lang.String r5 = "enabled"
                boolean r6 = r2.getBoolean(r5, r4)
                if (r3 == r6) goto L6f
                boolean r0 = r2.getBoolean(r5, r4)
                r14.f12857g = r0
                r0 = r4
            L6f:
                int r3 = r14.f12859i
                java.lang.String r5 = "connectionState"
                int r6 = r2.getInt(r5, r1)
                if (r3 == r6) goto L80
                int r0 = r2.getInt(r5, r1)
                r14.f12859i = r0
                r0 = r4
            L80:
                java.util.ArrayList<android.content.IntentFilter> r3 = r14.f12861k
                java.util.ArrayList r5 = r15.b()
                if (r3 != r5) goto L8a
                goto L10c
            L8a:
                if (r3 == 0) goto L101
                java.util.ListIterator r6 = r3.listIterator()
                java.util.ListIterator r5 = r5.listIterator()
            L94:
                boolean r8 = r6.hasNext()
                if (r8 == 0) goto Lf4
                boolean r8 = r5.hasNext()
                if (r8 == 0) goto Lf4
                java.lang.Object r8 = r6.next()
                android.content.IntentFilter r8 = (android.content.IntentFilter) r8
                java.lang.Object r9 = r5.next()
                android.content.IntentFilter r9 = (android.content.IntentFilter) r9
                if (r8 != r9) goto Laf
                goto L94
            Laf:
                if (r8 == 0) goto L101
                if (r9 != 0) goto Lb4
                goto L101
            Lb4:
                int r10 = r8.countActions()
                int r11 = r9.countActions()
                if (r10 == r11) goto Lbf
                goto L101
            Lbf:
                r11 = r1
            Lc0:
                if (r11 >= r10) goto Ld4
                java.lang.String r12 = r8.getAction(r11)
                java.lang.String r13 = r9.getAction(r11)
                boolean r12 = r12.equals(r13)
                if (r12 != 0) goto Ld1
                goto L101
            Ld1:
                int r11 = r11 + 1
                goto Lc0
            Ld4:
                int r10 = r8.countCategories()
                int r11 = r9.countCategories()
                if (r10 == r11) goto Ldf
                goto L101
            Ldf:
                r11 = r1
            Le0:
                if (r11 >= r10) goto L94
                java.lang.String r12 = r8.getCategory(r11)
                java.lang.String r13 = r9.getCategory(r11)
                boolean r12 = r12.equals(r13)
                if (r12 != 0) goto Lf1
                goto L101
            Lf1:
                int r11 = r11 + 1
                goto Le0
            Lf4:
                boolean r6 = r6.hasNext()
                if (r6 != 0) goto L101
                boolean r5 = r5.hasNext()
                if (r5 != 0) goto L101
                goto L10c
            L101:
                r3.clear()
                java.util.ArrayList r0 = r15.b()
                r3.addAll(r0)
                r0 = r4
            L10c:
                int r3 = r14.l
                java.lang.String r5 = "playbackType"
                int r6 = r2.getInt(r5, r4)
                if (r3 == r6) goto L11d
                int r0 = r2.getInt(r5, r4)
                r14.l = r0
                r0 = r4
            L11d:
                int r3 = r14.f12862m
                java.lang.String r5 = "playbackStream"
                r6 = -1
                int r8 = r2.getInt(r5, r6)
                if (r3 == r8) goto L12f
                int r0 = r2.getInt(r5, r6)
                r14.f12862m = r0
                r0 = r4
            L12f:
                int r3 = r14.f12863n
                java.lang.String r5 = "deviceType"
                int r8 = r2.getInt(r5)
                if (r3 == r8) goto L140
                int r0 = r2.getInt(r5)
                r14.f12863n = r0
                r0 = r4
            L140:
                int r3 = r14.f12864o
                java.lang.String r5 = "volumeHandling"
                int r8 = r2.getInt(r5, r1)
                r9 = 3
                if (r3 == r8) goto L152
                int r0 = r2.getInt(r5, r1)
                r14.f12864o = r0
                r0 = r9
            L152:
                int r3 = r14.f12865p
                java.lang.String r5 = "volume"
                int r8 = r2.getInt(r5)
                if (r3 == r8) goto L163
                int r0 = r2.getInt(r5)
                r14.f12865p = r0
                r0 = r9
            L163:
                int r3 = r14.f12866q
                java.lang.String r5 = "volumeMax"
                int r8 = r2.getInt(r5)
                if (r3 == r8) goto L174
                int r0 = r2.getInt(r5)
                r14.f12866q = r0
                goto L175
            L174:
                r9 = r0
            L175:
                int r0 = r14.f12867r
                java.lang.String r3 = "presentationDisplayId"
                int r5 = r2.getInt(r3, r6)
                if (r0 == r5) goto L187
                int r0 = r2.getInt(r3, r6)
                r14.f12867r = r0
                r9 = r9 | 5
            L187:
                android.os.Bundle r0 = r14.f12868s
                java.lang.String r3 = "extras"
                android.os.Bundle r5 = r2.getBundle(r3)
                boolean r0 = java.util.Objects.equals(r0, r5)
                if (r0 != 0) goto L19d
                android.os.Bundle r0 = r2.getBundle(r3)
                r14.f12868s = r0
                r9 = r9 | 1
            L19d:
                android.content.IntentSender r0 = r14.f12869t
                java.lang.String r3 = "settingsIntent"
                android.os.Parcelable r5 = r2.getParcelable(r3)
                android.content.IntentSender r5 = (android.content.IntentSender) r5
                boolean r0 = java.util.Objects.equals(r0, r5)
                if (r0 != 0) goto L1b7
                android.os.Parcelable r0 = r2.getParcelable(r3)
                android.content.IntentSender r0 = (android.content.IntentSender) r0
                r14.f12869t = r0
                r9 = r9 | 1
            L1b7:
                boolean r0 = r14.f12860j
                java.lang.String r3 = "canDisconnect"
                boolean r5 = r2.getBoolean(r3, r1)
                if (r0 == r5) goto L1c9
                boolean r0 = r2.getBoolean(r3, r1)
                r14.f12860j = r0
                r9 = r9 | 5
            L1c9:
                java.util.ArrayList r15 = r15.c()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                int r2 = r15.size()
                java.util.ArrayList r3 = r14.f12871v
                int r3 = r3.size()
                if (r2 == r3) goto L1df
                r1 = r4
            L1df:
                boolean r2 = r15.isEmpty()
                if (r2 != 0) goto L240
                N4.a r2 = N4.m.c()
                java.util.Iterator r15 = r15.iterator()
            L1ed:
                boolean r3 = r15.hasNext()
                if (r3 == 0) goto L240
                java.lang.Object r3 = r15.next()
                java.lang.String r3 = (java.lang.String) r3
                r2.getClass()
                N4.m$f r5 = r14.f12851a
                N4.i$d r5 = r5.f12849d
                android.content.ComponentName r5 = r5.f12813a
                java.lang.String r5 = r5.flattenToShortString()
                w2.b r6 = new w2.b
                r6.<init>(r5, r3)
                java.util.HashMap r3 = r2.l
                java.lang.Object r3 = r3.get(r6)
                java.lang.String r3 = (java.lang.String) r3
                java.util.ArrayList<N4.m$g> r5 = r2.f12726j
                java.util.Iterator r5 = r5.iterator()
            L219:
                boolean r6 = r5.hasNext()
                if (r6 == 0) goto L22e
                java.lang.Object r6 = r5.next()
                N4.m$g r6 = (N4.m.g) r6
                java.lang.String r8 = r6.f12853c
                boolean r8 = r8.equals(r3)
                if (r8 == 0) goto L219
                goto L22f
            L22e:
                r6 = r7
            L22f:
                if (r6 == 0) goto L1ed
                r0.add(r6)
                if (r1 != 0) goto L1ed
                java.util.ArrayList r3 = r14.f12871v
                boolean r3 = r3.contains(r6)
                if (r3 != 0) goto L1ed
                r1 = r4
                goto L1ed
            L240:
                if (r1 == 0) goto L247
                r14.f12871v = r0
                r14 = r9 | 1
                return r14
            L247:
                return r9
            L248:
                return r1
        }

        public final void j(int r4) {
                r3 = this;
                N4.m.b()
                N4.a r0 = N4.m.c()
                int r1 = r3.f12866q
                r2 = 0
                int r4 = java.lang.Math.max(r2, r4)
                int r4 = java.lang.Math.min(r1, r4)
                N4.i$e r3 = r0.g(r3)
                if (r3 == 0) goto L1b
                r3.f(r4)
            L1b:
                return
        }

        public final void k(int r2) {
                r1 = this;
                N4.m.b()
                if (r2 == 0) goto L12
                N4.a r0 = N4.m.c()
                N4.i$e r1 = r0.g(r1)
                if (r1 == 0) goto L12
                r1.i(r2)
            L12:
                return
        }

        public final void l(boolean r3) {
                r2 = this;
                N4.m.b()
                N4.a r0 = N4.m.c()
                r1 = 3
                r0.l(r2, r1, r3)
                return
        }

        public final boolean m(java.lang.String r2) {
                r1 = this;
                N4.m.b()
                java.util.ArrayList<android.content.IntentFilter> r1 = r1.f12861k
                java.util.Iterator r1 = r1.iterator()
            L9:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L1d
                java.lang.Object r0 = r1.next()
                android.content.IntentFilter r0 = (android.content.IntentFilter) r0
                boolean r0 = r0.hasCategory(r2)
                if (r0 == 0) goto L9
                r1 = 1
                return r1
            L1d:
                r1 = 0
                return r1
        }

        public final java.lang.String toString() {
                r4 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "MediaRouter.RouteInfo{ uniqueId="
                r0.<init>(r1)
                java.lang.String r1 = r4.f12853c
                r0.append(r1)
                java.lang.String r1 = ", name="
                r0.append(r1)
                java.lang.String r1 = r4.f12854d
                r0.append(r1)
                java.lang.String r1 = ", description="
                r0.append(r1)
                java.lang.String r1 = r4.f12855e
                r0.append(r1)
                java.lang.String r1 = ", iconUri="
                r0.append(r1)
                android.net.Uri r1 = r4.f12856f
                r0.append(r1)
                java.lang.String r1 = ", enabled="
                r0.append(r1)
                boolean r1 = r4.f12857g
                r0.append(r1)
                java.lang.String r1 = ", isSystemRoute="
                r0.append(r1)
                boolean r1 = r4.f12858h
                r0.append(r1)
                java.lang.String r1 = ", connectionState="
                r0.append(r1)
                int r1 = r4.f12859i
                r0.append(r1)
                java.lang.String r1 = ", canDisconnect="
                r0.append(r1)
                boolean r1 = r4.f12860j
                r0.append(r1)
                java.lang.String r1 = ", playbackType="
                r0.append(r1)
                int r1 = r4.l
                r0.append(r1)
                java.lang.String r1 = ", playbackStream="
                r0.append(r1)
                int r1 = r4.f12862m
                r0.append(r1)
                java.lang.String r1 = ", deviceType="
                r0.append(r1)
                int r1 = r4.f12863n
                r0.append(r1)
                java.lang.String r1 = ", volumeHandling="
                r0.append(r1)
                int r1 = r4.f12864o
                r0.append(r1)
                java.lang.String r1 = ", volume="
                r0.append(r1)
                int r1 = r4.f12865p
                r0.append(r1)
                java.lang.String r1 = ", volumeMax="
                r0.append(r1)
                int r1 = r4.f12866q
                r0.append(r1)
                java.lang.String r1 = ", presentationDisplayId="
                r0.append(r1)
                int r1 = r4.f12867r
                r0.append(r1)
                java.lang.String r1 = ", extras="
                r0.append(r1)
                android.os.Bundle r1 = r4.f12868s
                r0.append(r1)
                java.lang.String r1 = ", settingsIntent="
                r0.append(r1)
                android.content.IntentSender r1 = r4.f12869t
                r0.append(r1)
                java.lang.String r1 = ", providerPackageName="
                r0.append(r1)
                N4.m$f r1 = r4.f12851a
                N4.i$d r1 = r1.f12849d
                android.content.ComponentName r1 = r1.f12813a
                java.lang.String r1 = r1.getPackageName()
                r0.append(r1)
                boolean r1 = r4.e()
                if (r1 == 0) goto Lf6
                java.lang.String r1 = ", members=["
                r0.append(r1)
                java.util.ArrayList r1 = r4.f12871v
                int r1 = r1.size()
                r2 = 0
            Ld0:
                if (r2 >= r1) goto Lf1
                if (r2 <= 0) goto Ld9
                java.lang.String r3 = ", "
                r0.append(r3)
            Ld9:
                java.util.ArrayList r3 = r4.f12871v
                java.lang.Object r3 = r3.get(r2)
                if (r3 == r4) goto Lee
                java.util.ArrayList r3 = r4.f12871v
                java.lang.Object r3 = r3.get(r2)
                N4.m$g r3 = (N4.m.g) r3
                java.lang.String r3 = r3.f12853c
                r0.append(r3)
            Lee:
                int r2 = r2 + 1
                goto Ld0
            Lf1:
                r4 = 93
                r0.append(r4)
            Lf6:
                java.lang.String r4 = " }"
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                return r4
        }
    }

    static {
            java.lang.String r0 = "AxMediaRouter"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            return
    }

    public m(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f12828b = r0
            r1.f12827a = r2
            return
    }

    public static void b() {
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r0 != r1) goto Lb
            return
        Lb:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "The media router service must only be accessed on the application's main thread."
            r0.<init>(r1)
            throw r0
    }

    public static N4.a c() {
            N4.a r0 = N4.m.f12826c
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "getGlobalRouter cannot be called when sGlobal is null"
            r0.<init>(r1)
            throw r0
    }

    public static N4.m d(android.content.Context r4) {
            if (r4 == 0) goto L45
            b()
            N4.a r0 = N4.m.f12826c
            if (r0 != 0) goto L14
            N4.a r0 = new N4.a
            android.content.Context r1 = r4.getApplicationContext()
            r0.<init>(r1)
            N4.m.f12826c = r0
        L14:
            N4.a r0 = N4.m.f12826c
            java.util.ArrayList<java.lang.ref.WeakReference<N4.m>> r0 = r0.f12725i
            int r1 = r0.size()
        L1c:
            int r1 = r1 + (-1)
            if (r1 < 0) goto L37
            java.lang.Object r2 = r0.get(r1)
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            java.lang.Object r2 = r2.get()
            N4.m r2 = (N4.m) r2
            if (r2 != 0) goto L32
            r0.remove(r1)
            goto L1c
        L32:
            android.content.Context r3 = r2.f12827a
            if (r3 != r4) goto L1c
            return r2
        L37:
            N4.m r1 = new N4.m
            r1.<init>(r4)
            java.lang.ref.WeakReference r4 = new java.lang.ref.WeakReference
            r4.<init>(r1)
            r0.add(r4)
            return r1
        L45:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "context must not be null"
            r4.<init>(r0)
            throw r4
    }

    public static android.support.v4.media.session.MediaSessionCompat.Token e() {
            N4.a r0 = N4.m.f12826c
            if (r0 != 0) goto L5
            goto L1b
        L5:
            N4.a$c r1 = r0.f12714D
            if (r1 == 0) goto L12
            android.support.v4.media.session.MediaSessionCompat r0 = r1.f12745a
            if (r0 == 0) goto L1b
            android.support.v4.media.session.MediaSessionCompat$f r0 = r0.f29221a
            android.support.v4.media.session.MediaSessionCompat$Token r0 = r0.f29238b
            return r0
        L12:
            android.support.v4.media.session.MediaSessionCompat r0 = r0.f12715E
            if (r0 == 0) goto L1b
            android.support.v4.media.session.MediaSessionCompat$f r0 = r0.f29221a
            android.support.v4.media.session.MediaSessionCompat$Token r0 = r0.f29238b
            return r0
        L1b:
            r0 = 0
            return r0
    }

    public static java.util.ArrayList f() {
            b()
            N4.a r0 = c()
            java.util.ArrayList<N4.m$g> r0 = r0.f12726j
            return r0
    }

    public static N4.m.g g() {
            b()
            N4.a r0 = c()
            N4.m$g r0 = r0.h()
            return r0
    }

    public static boolean h() {
            N4.a r0 = N4.m.f12826c
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            N4.a r0 = c()
            N4.q r0 = r0.f12737v
            r2 = 1
            if (r0 == 0) goto L1d
            android.os.Bundle r0 = r0.f12883f
            if (r0 == 0) goto L1d
            java.lang.String r3 = "androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX"
            boolean r0 = r0.getBoolean(r3, r2)
            if (r0 == 0) goto L1c
            goto L1d
        L1c:
            return r1
        L1d:
            return r2
    }

    public static boolean i(N4.l r10, int r11) {
            if (r10 == 0) goto L65
            b()
            N4.a r0 = c()
            r0.getClass()
            boolean r1 = r10.d()
            r2 = 0
            if (r1 == 0) goto L14
            goto L64
        L14:
            r1 = r11 & 2
            r3 = 1
            if (r1 != 0) goto L1e
            boolean r1 = r0.f12732q
            if (r1 == 0) goto L1e
            goto L60
        L1e:
            N4.q r1 = r0.f12737v
            if (r1 == 0) goto L2e
            boolean r1 = r1.f12880c
            if (r1 == 0) goto L2e
            boolean r1 = r0.i()
            if (r1 == 0) goto L2e
            r1 = r3
            goto L2f
        L2e:
            r1 = r2
        L2f:
            java.util.ArrayList<N4.m$g> r4 = r0.f12726j
            int r5 = r4.size()
            r6 = r2
        L36:
            if (r6 >= r5) goto L64
            java.lang.Object r7 = r4.get(r6)
            N4.m$g r7 = (N4.m.g) r7
            r8 = r11 & 1
            if (r8 == 0) goto L49
            boolean r8 = r7.d()
            if (r8 == 0) goto L49
            goto L61
        L49:
            if (r1 == 0) goto L5a
            boolean r8 = r7.d()
            if (r8 != 0) goto L5a
            N4.i r8 = r7.c()
            N4.e r9 = r0.f12734s
            if (r8 == r9) goto L5a
            goto L61
        L5a:
            boolean r7 = r7.h(r10)
            if (r7 == 0) goto L61
        L60:
            return r3
        L61:
            int r6 = r6 + 1
            goto L36
        L64:
            return r2
        L65:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "selector must not be null"
            r10.<init>(r11)
            throw r10
    }

    public static void k(N4.y r3) {
            b()
            N4.a r0 = c()
            N4.e r0 = r0.f12734s
            if (r0 == 0) goto L1e
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 34
            if (r1 < r2) goto L1e
            if (r3 == 0) goto L18
            android.media.RouteListingPreference r3 = N4.y.a.a(r3)
            goto L19
        L18:
            r3 = 0
        L19:
            android.media.MediaRouter2 r0 = r0.f12765j
            N4.e.a.a(r0, r3)
        L1e:
            return
    }

    public static void l(N4.q r7) {
            b()
            N4.a r0 = c()
            N4.q r1 = r0.f12737v
            r0.f12737v = r7
            boolean r2 = r0.i()
            N4.a$b r3 = r0.f12717a
            if (r2 == 0) goto L60
            N4.e r2 = r0.f12734s
            r4 = 1
            if (r2 != 0) goto L2c
            N4.e r2 = new N4.e
            N4.a$d r5 = new N4.a$d
            r5.<init>(r0)
            android.content.Context r6 = r0.f12724h
            r2.<init>(r6, r5)
            r0.f12734s = r2
            r0.a(r2, r4)
            r0.n()
        L2c:
            N4.e r2 = r0.f12734s
            boolean r5 = r7.f12882e
            r2.f12761M = r5
            r2.i()
            N4.w r2 = r0.f12719c
            r2.f12953f = r5
            android.os.Handler r5 = r2.f12950c
            N4.w$b r2 = r2.f12956i
            r5.post(r2)
            if (r1 == 0) goto L48
            boolean r1 = r1.f12881d
            if (r1 == 0) goto L48
            r1 = r4
            goto L49
        L48:
            r1 = 0
        L49:
            boolean r2 = r7.f12881d
            if (r1 == r2) goto L8b
            N4.e r1 = r0.f12734s
            N4.h r0 = r0.f12712B
            r1.f12798e = r0
            boolean r0 = r1.f12799f
            if (r0 != 0) goto L8b
            r1.f12799f = r4
            N4.i$c r0 = r1.f12796c
            r1 = 2
            r0.sendEmptyMessage(r1)
            goto L8b
        L60:
            N4.e r1 = r0.f12734s
            if (r1 == 0) goto L8b
            N4.m$f r2 = r0.d(r1)
            r4 = 0
            if (r2 == 0) goto L80
            b()
            r1.f12797d = r4
            r1.g(r4)
            r0.p(r2, r4)
            r1 = 514(0x202, float:7.2E-43)
            r3.b(r1, r2)
            java.util.ArrayList<N4.m$f> r1 = r0.f12728m
            r1.remove(r2)
        L80:
            r0.f12734s = r4
            N4.w r0 = r0.f12719c
            android.os.Handler r1 = r0.f12950c
            N4.w$b r0 = r0.f12956i
            r1.post(r0)
        L8b:
            r0 = 769(0x301, float:1.078E-42)
            r3.b(r0, r7)
            return
    }

    public static void m(int r3) {
            if (r3 < 0) goto L1b
            r0 = 3
            if (r3 > r0) goto L1b
            b()
            N4.a r0 = c()
            N4.m$g r1 = r0.c()
            N4.m$g r2 = r0.h()
            if (r2 == r1) goto L1a
            r2 = 1
            r0.l(r1, r3, r2)
        L1a:
            return
        L1b:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unsupported reason to unselect route"
            r3.<init>(r0)
            throw r3
    }

    public final void a(N4.l r7, N4.m.a r8, int r9) {
            r6 = this;
            java.lang.String r0 = "selector must not be null"
            if (r7 == 0) goto Ld7
            if (r8 == 0) goto Lcf
            b()
            java.util.ArrayList<N4.m$b> r1 = r6.f12828b
            int r2 = r1.size()
            r3 = 0
            r4 = r3
        L11:
            if (r4 >= r2) goto L21
            java.lang.Object r5 = r1.get(r4)
            N4.m$b r5 = (N4.m.b) r5
            N4.m$a r5 = r5.f12830b
            if (r5 != r8) goto L1e
            goto L22
        L1e:
            int r4 = r4 + 1
            goto L11
        L21:
            r4 = -1
        L22:
            if (r4 >= 0) goto L2d
            N4.m$b r2 = new N4.m$b
            r2.<init>(r6, r8)
            r1.add(r2)
            goto L34
        L2d:
            java.lang.Object r6 = r1.get(r4)
            r2 = r6
            N4.m$b r2 = (N4.m.b) r2
        L34:
            int r6 = r2.f12832d
            r8 = 1
            if (r9 == r6) goto L3c
            r2.f12832d = r9
            r3 = r8
        L3c:
            long r4 = android.os.SystemClock.elapsedRealtime()
            r6 = r9 & 1
            if (r6 == 0) goto L45
            r3 = r8
        L45:
            r2.f12833e = r4
            N4.l r6 = r2.f12831c
            r6.a()
            r7.a()
            java.util.List<java.lang.String> r6 = r6.f12824b
            java.util.List<java.lang.String> r9 = r7.f12824b
            boolean r6 = r6.containsAll(r9)
            if (r6 != 0) goto Lc4
            N4.l r6 = r2.f12831c
            if (r6 == 0) goto Lbe
            r6.a()
            java.util.List<java.lang.String> r9 = r6.f12824b
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L70
            java.util.ArrayList r9 = new java.util.ArrayList
            java.util.List<java.lang.String> r6 = r6.f12824b
            r9.<init>(r6)
            goto L71
        L70:
            r9 = 0
        L71:
            java.util.ArrayList r6 = r7.c()
            boolean r7 = r6.isEmpty()
            if (r7 != 0) goto La6
            java.util.Iterator r6 = r6.iterator()
        L7f:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto La6
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L9e
            if (r9 != 0) goto L94
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
        L94:
            boolean r0 = r9.contains(r7)
            if (r0 != 0) goto L7f
            r9.add(r7)
            goto L7f
        L9e:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "category must not be null"
            r6.<init>(r7)
            throw r6
        La6:
            if (r9 != 0) goto Lab
            N4.l r6 = N4.l.f12822c
            goto Lbb
        Lab:
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            java.lang.String r7 = "controlCategories"
            r6.putStringArrayList(r7, r9)
            N4.l r7 = new N4.l
            r7.<init>(r6, r9)
            r6 = r7
        Lbb:
            r2.f12831c = r6
            goto Lc5
        Lbe:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r0)
            throw r6
        Lc4:
            r8 = r3
        Lc5:
            if (r8 == 0) goto Lce
            N4.a r6 = c()
            r6.n()
        Lce:
            return
        Lcf:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "callback must not be null"
            r6.<init>(r7)
            throw r6
        Ld7:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r0)
            throw r6
    }

    public final void j(N4.m.a r4) {
            r3 = this;
            if (r4 == 0) goto L2a
            b()
            java.util.ArrayList<N4.m$b> r3 = r3.f12828b
            int r0 = r3.size()
            r1 = 0
        Lc:
            if (r1 >= r0) goto L1c
            java.lang.Object r2 = r3.get(r1)
            N4.m$b r2 = (N4.m.b) r2
            N4.m$a r2 = r2.f12830b
            if (r2 != r4) goto L19
            goto L1d
        L19:
            int r1 = r1 + 1
            goto Lc
        L1c:
            r1 = -1
        L1d:
            if (r1 < 0) goto L29
            r3.remove(r1)
            N4.a r3 = c()
            r3.n()
        L29:
            return
        L2a:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "callback must not be null"
            r3.<init>(r4)
            throw r3
    }
}
