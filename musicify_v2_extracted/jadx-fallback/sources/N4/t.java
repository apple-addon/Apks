package N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class t extends N4.i {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends N4.t.b {
        @Override // N4.t.b
        @android.annotation.SuppressLint({"WrongConstant"})
        public final void n(N4.t.b.C0124b r1, N4.g.a r2) {
                r0 = this;
                super.n(r1, r2)
                android.media.MediaRouter$RouteInfo r0 = r1.f12904a
                int r0 = r0.getDeviceType()
                android.os.Bundle r1 = r2.f12788a
                java.lang.String r2 = "deviceType"
                r1.putInt(r2, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends N4.t {

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public static final java.util.ArrayList<android.content.IntentFilter> f12892U = null;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public static final java.util.ArrayList<android.content.IntentFilter> f12893V = null;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f12894H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public boolean f12895L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public boolean f12896M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public final java.util.ArrayList<N4.t.b.C0124b> f12897Q;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public final java.util.ArrayList<N4.t.b.c> f12898T;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final N4.a f12899j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final android.media.MediaRouter f12900k;
        public final N4.r l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final N4.s f12901x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final android.media.MediaRouter.RouteCategory f12902y;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends N4.i.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final android.media.MediaRouter.RouteInfo f12903a;

            public a(android.media.MediaRouter.RouteInfo r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f12903a = r1
                    return
            }

            @Override // N4.i.e
            public final void f(int r1) {
                    r0 = this;
                    android.media.MediaRouter$RouteInfo r0 = r0.f12903a
                    r0.requestSetVolume(r1)
                    return
            }

            @Override // N4.i.e
            public final void i(int r1) {
                    r0 = this;
                    android.media.MediaRouter$RouteInfo r0 = r0.f12903a
                    r0.requestUpdateVolume(r1)
                    return
            }
        }

        /* JADX INFO: renamed from: N4.t$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0124b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final android.media.MediaRouter.RouteInfo f12904a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.lang.String f12905b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public N4.g f12906c;

            public C0124b(android.media.MediaRouter.RouteInfo r1, java.lang.String r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f12904a = r1
                    r0.f12905b = r2
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final N4.m.g f12907a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final android.media.MediaRouter.UserRouteInfo f12908b;

            public c(N4.m.g r1, android.media.MediaRouter.UserRouteInfo r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f12907a = r1
                    r0.f12908b = r2
                    return
            }
        }

        static {
                android.content.IntentFilter r0 = new android.content.IntentFilter
                r0.<init>()
                java.lang.String r1 = "android.media.intent.category.LIVE_AUDIO"
                r0.addCategory(r1)
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                N4.t.b.f12892U = r1
                r1.add(r0)
                android.content.IntentFilter r0 = new android.content.IntentFilter
                r0.<init>()
                java.lang.String r1 = "android.media.intent.category.LIVE_VIDEO"
                r0.addCategory(r1)
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                N4.t.b.f12893V = r1
                r1.add(r0)
                return
        }

        public b(android.content.Context r5, N4.a r6) {
                r4 = this;
                N4.i$d r0 = new N4.i$d
                android.content.ComponentName r1 = new android.content.ComponentName
                java.lang.Class<N4.t> r2 = N4.t.class
                java.lang.String r2 = r2.getName()
                java.lang.String r3 = "android"
                r1.<init>(r3, r2)
                r0.<init>(r1)
                r4.<init>(r5, r0)
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r4.f12897Q = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r4.f12898T = r0
                r4.f12899j = r6
                java.lang.String r6 = "media_router"
                java.lang.Object r6 = r5.getSystemService(r6)
                android.media.MediaRouter r6 = (android.media.MediaRouter) r6
                r4.f12900k = r6
                N4.r r0 = new N4.r
                r0.<init>(r4)
                r4.l = r0
                N4.s r0 = new N4.s
                r0.<init>(r4)
                r4.f12901x = r0
                android.content.res.Resources r5 = r5.getResources()
                r0 = 2132018986(0x7f14072a, float:1.9676294E38)
                java.lang.String r5 = r5.getString(r0)
                r0 = 0
                android.media.MediaRouter$RouteCategory r5 = r6.createRouteCategory(r5, r0)
                r4.f12902y = r5
                r4.s()
                return
        }

        public static N4.t.b.c m(android.media.MediaRouter.RouteInfo r1) {
                java.lang.Object r1 = r1.getTag()
                boolean r0 = r1 instanceof N4.t.b.c
                if (r0 == 0) goto Lb
                N4.t$b$c r1 = (N4.t.b.c) r1
                return r1
            Lb:
                r1 = 0
                return r1
        }

        @android.annotation.SuppressLint({"WrongConstant"})
        public static void t(N4.t.b.c r2) {
                android.media.MediaRouter$UserRouteInfo r0 = r2.f12908b
                N4.m$g r2 = r2.f12907a
                java.lang.String r1 = r2.f12854d
                r0.setName(r1)
                int r1 = r2.l
                r0.setPlaybackType(r1)
                int r1 = r2.f12862m
                r0.setPlaybackStream(r1)
                int r1 = r2.f12865p
                r0.setVolume(r1)
                int r1 = r2.f12866q
                r0.setVolumeMax(r1)
                boolean r1 = r2.e()
                if (r1 == 0) goto L2b
                boolean r1 = N4.m.h()
                if (r1 != 0) goto L2b
                r1 = 0
                goto L2d
            L2b:
                int r1 = r2.f12864o
            L2d:
                r0.setVolumeHandling(r1)
                java.lang.String r2 = r2.f12855e
                r0.setDescription(r2)
                return
        }

        @Override // N4.i
        public final N4.i.e b(java.lang.String r1) {
                r0 = this;
                int r1 = r0.j(r1)
                if (r1 < 0) goto L16
                java.util.ArrayList<N4.t$b$b> r0 = r0.f12897Q
                java.lang.Object r0 = r0.get(r1)
                N4.t$b$b r0 = (N4.t.b.C0124b) r0
                N4.t$b$a r1 = new N4.t$b$a
                android.media.MediaRouter$RouteInfo r0 = r0.f12904a
                r1.<init>(r0)
                return r1
            L16:
                r0 = 0
                return r0
        }

        @Override // N4.i
        public final void e(N4.h r7) {
                r6 = this;
                r0 = 0
                if (r7 == 0) goto L3c
                r7.a()
                N4.l r1 = r7.f12793b
                java.util.ArrayList r1 = r1.c()
                int r2 = r1.size()
                r3 = r0
            L11:
                if (r0 >= r2) goto L35
                java.lang.Object r4 = r1.get(r0)
                java.lang.String r4 = (java.lang.String) r4
                java.lang.String r5 = "android.media.intent.category.LIVE_AUDIO"
                boolean r5 = r4.equals(r5)
                if (r5 == 0) goto L24
                r3 = r3 | 1
                goto L32
            L24:
                java.lang.String r5 = "android.media.intent.category.LIVE_VIDEO"
                boolean r4 = r4.equals(r5)
                if (r4 == 0) goto L2f
                r3 = r3 | 2
                goto L32
            L2f:
                r4 = 8388608(0x800000, float:1.1754944E-38)
                r3 = r3 | r4
            L32:
                int r0 = r0 + 1
                goto L11
            L35:
                boolean r0 = r7.b()
                r7 = r0
                r0 = r3
                goto L3d
            L3c:
                r7 = r0
            L3d:
                int r1 = r6.f12894H
                if (r1 != r0) goto L47
                boolean r1 = r6.f12895L
                if (r1 == r7) goto L46
                goto L47
            L46:
                return
            L47:
                r6.f12894H = r0
                r6.f12895L = r7
                r6.s()
                return
        }

        public final boolean h(android.media.MediaRouter.RouteInfo r5) {
                r4 = this;
                N4.t$b$c r0 = m(r5)
                if (r0 != 0) goto L75
                int r0 = r4.i(r5)
                if (r0 >= 0) goto L75
                android.media.MediaRouter r0 = r4.f12900k
                android.media.MediaRouter$RouteInfo r0 = r0.getDefaultRoute()
                if (r0 != r5) goto L17
                java.lang.String r0 = "DEFAULT_ROUTE"
                goto L2f
            L17:
                java.util.Locale r0 = java.util.Locale.US
                java.lang.String r1 = r4.l(r5)
                int r1 = r1.hashCode()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                java.lang.Object[] r1 = new java.lang.Object[]{r1}
                java.lang.String r2 = "ROUTE_%08x"
                java.lang.String r0 = java.lang.String.format(r0, r2, r1)
            L2f:
                int r1 = r4.j(r0)
                if (r1 >= 0) goto L36
                goto L54
            L36:
                r1 = 2
            L37:
                java.util.Locale r2 = java.util.Locale.US
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r0)
                java.lang.String r3 = "_"
                r2.append(r3)
                r2.append(r1)
                java.lang.String r2 = r2.toString()
                int r3 = r4.j(r2)
                if (r3 >= 0) goto L72
                r0 = r2
            L54:
                N4.t$b$b r1 = new N4.t$b$b
                r1.<init>(r5, r0)
                N4.g$a r2 = new N4.g$a
                java.lang.String r5 = r4.l(r5)
                r2.<init>(r0, r5)
                r4.n(r1, r2)
                N4.g r5 = r2.c()
                r1.f12906c = r5
                java.util.ArrayList<N4.t$b$b> r4 = r4.f12897Q
                r4.add(r1)
                r4 = 1
                return r4
            L72:
                int r1 = r1 + 1
                goto L37
            L75:
                r4 = 0
                return r4
        }

        public final int i(android.media.MediaRouter.RouteInfo r4) {
                r3 = this;
                java.util.ArrayList<N4.t$b$b> r3 = r3.f12897Q
                int r0 = r3.size()
                r1 = 0
            L7:
                if (r1 >= r0) goto L17
                java.lang.Object r2 = r3.get(r1)
                N4.t$b$b r2 = (N4.t.b.C0124b) r2
                android.media.MediaRouter$RouteInfo r2 = r2.f12904a
                if (r2 != r4) goto L14
                return r1
            L14:
                int r1 = r1 + 1
                goto L7
            L17:
                r3 = -1
                return r3
        }

        public final int j(java.lang.String r4) {
                r3 = this;
                java.util.ArrayList<N4.t$b$b> r3 = r3.f12897Q
                int r0 = r3.size()
                r1 = 0
            L7:
                if (r1 >= r0) goto L1b
                java.lang.Object r2 = r3.get(r1)
                N4.t$b$b r2 = (N4.t.b.C0124b) r2
                java.lang.String r2 = r2.f12905b
                boolean r2 = r2.equals(r4)
                if (r2 == 0) goto L18
                return r1
            L18:
                int r1 = r1 + 1
                goto L7
            L1b:
                r3 = -1
                return r3
        }

        public final int k(N4.m.g r4) {
                r3 = this;
                java.util.ArrayList<N4.t$b$c> r3 = r3.f12898T
                int r0 = r3.size()
                r1 = 0
            L7:
                if (r1 >= r0) goto L17
                java.lang.Object r2 = r3.get(r1)
                N4.t$b$c r2 = (N4.t.b.c) r2
                N4.m$g r2 = r2.f12907a
                if (r2 != r4) goto L14
                return r1
            L14:
                int r1 = r1 + 1
                goto L7
            L17:
                r3 = -1
                return r3
        }

        public final java.lang.String l(android.media.MediaRouter.RouteInfo r3) {
                r2 = this;
                android.content.Context r2 = r2.f12794a
                java.lang.CharSequence r0 = r3.getName(r2)
                boolean r1 = android.text.TextUtils.isEmpty(r0)
                if (r1 != 0) goto L11
                java.lang.String r2 = r0.toString()
                return r2
            L11:
                int r0 = r3.getSupportedTypes()
                r1 = 8388608(0x800000, float:1.1754944E-38)
                r0 = r0 & r1
                if (r0 != 0) goto L3b
                int r3 = r3.getDeviceType()
                r0 = 1
                if (r3 == r0) goto L33
                r0 = 2
                if (r3 == r0) goto L2f
                r0 = 3
                if (r3 == r0) goto L2b
                r3 = 2132018984(0x7f140728, float:1.967629E38)
                goto L36
            L2b:
                r3 = 2132018981(0x7f140725, float:1.9676284E38)
                goto L36
            L2f:
                r3 = 2132018982(0x7f140726, float:1.9676286E38)
                goto L36
            L33:
                r3 = 2132018983(0x7f140727, float:1.9676288E38)
            L36:
                java.lang.String r2 = r2.getString(r3)
                return r2
            L3b:
                java.lang.String r2 = ""
                return r2
        }

        public void n(N4.t.b.C0124b r4, N4.g.a r5) {
                r3 = this;
                android.media.MediaRouter$RouteInfo r3 = r4.f12904a
                int r3 = r3.getSupportedTypes()
                r0 = r3 & 1
                if (r0 == 0) goto Lf
                java.util.ArrayList<android.content.IntentFilter> r0 = N4.t.b.f12892U
                r5.a(r0)
            Lf:
                r0 = r3 & 2
                if (r0 == 0) goto L18
                java.util.ArrayList<android.content.IntentFilter> r0 = N4.t.b.f12893V
                r5.a(r0)
            L18:
                android.media.MediaRouter$RouteInfo r4 = r4.f12904a
                int r0 = r4.getPlaybackType()
                java.lang.String r1 = "playbackType"
                android.os.Bundle r5 = r5.f12788a
                r5.putInt(r1, r0)
                int r0 = r4.getPlaybackStream()
                java.lang.String r1 = "playbackStream"
                r5.putInt(r1, r0)
                int r0 = r4.getVolume()
                java.lang.String r1 = "volume"
                r5.putInt(r1, r0)
                int r0 = r4.getVolumeMax()
                java.lang.String r1 = "volumeMax"
                r5.putInt(r1, r0)
                int r0 = r4.getVolumeHandling()
                java.lang.String r1 = "volumeHandling"
                r5.putInt(r1, r0)
                r0 = 8388608(0x800000, float:1.1754944E-38)
                r3 = r3 & r0
                r0 = 1
                r1 = 0
                if (r3 != 0) goto L52
                r3 = r0
                goto L53
            L52:
                r3 = r1
            L53:
                java.lang.String r2 = "isSystemRoute"
                r5.putBoolean(r2, r3)
                boolean r3 = r4.isEnabled()
                if (r3 != 0) goto L63
                java.lang.String r3 = "enabled"
                r5.putBoolean(r3, r1)
            L63:
                boolean r3 = r4.isConnecting()
                if (r3 == 0) goto L6e
                java.lang.String r3 = "connectionState"
                r5.putInt(r3, r0)
            L6e:
                android.view.Display r3 = r4.getPresentationDisplay()
                if (r3 == 0) goto L7d
                int r3 = r3.getDisplayId()
                java.lang.String r0 = "presentationDisplayId"
                r5.putInt(r0, r3)
            L7d:
                java.lang.CharSequence r3 = r4.getDescription()
                if (r3 == 0) goto L8c
                java.lang.String r3 = r3.toString()
                java.lang.String r4 = "status"
                r5.putString(r4, r3)
            L8c:
                return
        }

        public final void o(N4.m.g r4) {
                r3 = this;
                N4.i r0 = r4.c()
                android.media.MediaRouter r1 = r3.f12900k
                if (r0 == r3) goto L27
                android.media.MediaRouter$RouteCategory r0 = r3.f12902y
                android.media.MediaRouter$UserRouteInfo r0 = r1.createUserRoute(r0)
                N4.t$b$c r2 = new N4.t$b$c
                r2.<init>(r4, r0)
                r0.setTag(r2)
                N4.s r4 = r3.f12901x
                r0.setVolumeCallback(r4)
                t(r2)
                java.util.ArrayList<N4.t$b$c> r3 = r3.f12898T
                r3.add(r2)
                r1.addUserRoute(r0)
                return
            L27:
                r0 = 8388611(0x800003, float:1.1754948E-38)
                android.media.MediaRouter$RouteInfo r0 = r1.getSelectedRoute(r0)
                int r0 = r3.i(r0)
                if (r0 < 0) goto L4a
                java.util.ArrayList<N4.t$b$b> r3 = r3.f12897Q
                java.lang.Object r3 = r3.get(r0)
                N4.t$b$b r3 = (N4.t.b.C0124b) r3
                java.lang.String r3 = r3.f12905b
                java.lang.String r0 = r4.f12852b
                boolean r3 = r3.equals(r0)
                if (r3 == 0) goto L4a
                r3 = 0
                r4.l(r3)
            L4a:
                return
        }

        public final void p(N4.m.g r3) {
                r2 = this;
                N4.i r0 = r3.c()
                if (r0 == r2) goto L24
                int r3 = r2.k(r3)
                if (r3 < 0) goto L24
                java.util.ArrayList<N4.t$b$c> r0 = r2.f12898T
                java.lang.Object r3 = r0.remove(r3)
                N4.t$b$c r3 = (N4.t.b.c) r3
                android.media.MediaRouter$UserRouteInfo r0 = r3.f12908b
                r1 = 0
                r0.setTag(r1)
                android.media.MediaRouter$UserRouteInfo r3 = r3.f12908b
                r3.setVolumeCallback(r1)
                android.media.MediaRouter r2 = r2.f12900k     // Catch: java.lang.IllegalArgumentException -> L24
                r2.removeUserRoute(r3)     // Catch: java.lang.IllegalArgumentException -> L24
            L24:
                return
        }

        public final void q(N4.m.g r4) {
                r3 = this;
                boolean r0 = r4.g()
                if (r0 != 0) goto L7
                goto L3b
            L7:
                N4.i r0 = r4.c()
                r1 = 8388611(0x800003, float:1.1754948E-38)
                android.media.MediaRouter r2 = r3.f12900k
                if (r0 == r3) goto L26
                int r4 = r3.k(r4)
                if (r4 < 0) goto L3b
                java.util.ArrayList<N4.t$b$c> r3 = r3.f12898T
                java.lang.Object r3 = r3.get(r4)
                N4.t$b$c r3 = (N4.t.b.c) r3
                android.media.MediaRouter$UserRouteInfo r3 = r3.f12908b
                r2.selectRoute(r1, r3)
                return
            L26:
                java.lang.String r4 = r4.f12852b
                int r4 = r3.j(r4)
                if (r4 < 0) goto L3b
                java.util.ArrayList<N4.t$b$b> r3 = r3.f12897Q
                java.lang.Object r3 = r3.get(r4)
                N4.t$b$b r3 = (N4.t.b.C0124b) r3
                android.media.MediaRouter$RouteInfo r3 = r3.f12904a
                r2.selectRoute(r1, r3)
            L3b:
                return
        }

        public final void r() {
                r7 = this;
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.ArrayList<N4.t$b$b> r1 = r7.f12897Q
                int r2 = r1.size()
                r3 = 0
                r4 = r3
            Ld:
                if (r4 >= r2) goto L35
                java.lang.Object r5 = r1.get(r4)
                N4.t$b$b r5 = (N4.t.b.C0124b) r5
                N4.g r5 = r5.f12906c
                if (r5 == 0) goto L2d
                boolean r6 = r0.contains(r5)
                if (r6 != 0) goto L25
                r0.add(r5)
                int r4 = r4 + 1
                goto Ld
            L25:
                java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "route descriptor already added"
                r7.<init>(r0)
                throw r7
            L2d:
                java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "route must not be null"
                r7.<init>(r0)
                throw r7
            L35:
                N4.k r1 = new N4.k
                r1.<init>(r0, r3)
                r7.f(r1)
                return
        }

        public final void s() {
                r6 = this;
                boolean r0 = r6.f12896M
                android.media.MediaRouter r1 = r6.f12900k
                N4.r r2 = r6.l
                if (r0 == 0) goto Lb
                r1.removeCallback(r2)
            Lb:
                r0 = 1
                r6.f12896M = r0
                boolean r0 = r6.f12895L
                r0 = r0 | 2
                int r3 = r6.f12894H
                r1.addCallback(r3, r2, r0)
                int r0 = r1.getRouteCount()
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>(r0)
                r3 = 0
                r4 = r3
            L22:
                if (r4 >= r0) goto L2e
                android.media.MediaRouter$RouteInfo r5 = r1.getRouteAt(r4)
                r2.add(r5)
                int r4 = r4 + 1
                goto L22
            L2e:
                java.util.Iterator r0 = r2.iterator()
            L32:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L44
                java.lang.Object r1 = r0.next()
                android.media.MediaRouter$RouteInfo r1 = (android.media.MediaRouter.RouteInfo) r1
                boolean r1 = r6.h(r1)
                r3 = r3 | r1
                goto L32
            L44:
                if (r3 == 0) goto L49
                r6.r()
            L49:
                return
        }
    }
}
