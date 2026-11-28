package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p202ja.r f60901a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60902b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f60903c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O2.e.a<java.lang.Double> f60904d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O2.e.a<java.lang.Double> f60905e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f60906f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f60907g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f60908h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f60909i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final O2.e.a<java.lang.Double> f60910j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final O2.e.a<java.lang.Double> f60911k = null;
    public static final O2.e.a<java.lang.String> l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final java.lang.String f60912m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60913n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile java.lang.Boolean f60914o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile java.lang.String f60915p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile java.lang.Boolean f60916q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final java.util.List<O2.e.a<java.lang.Double>> f60917r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ja.r.c f60918s = null;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.ConcertsPreferencesManager$cachedConcertSelectedLocationDisplayName$2$initial$1", f = "ConcertsPreferencesManager.kt", l = {171}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60919a;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.r$a r0 = new ja.r$a
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.r$a r0 = (ja.r.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f60919a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                return r6
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                ja.r r6 = p202ja.r.f60901a
                r6.getClass()
                ja.E0 r6 = p202ja.r.f()
                O2.e$a<java.lang.String> r1 = p202ja.r.f60909i
                java.lang.String r3 = ""
                Qj.g r6 = r6.c(r1, r3)
                ja.v r1 = new ja.v
                r3 = 2
                r4 = 0
                r1.<init>(r3, r4)
                Qj.b0 r3 = new Qj.b0
                r3.<init>(r6, r1)
                r5.f60919a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.v(r3, r5)
                if (r5 != r0) goto L3e
                return r0
            L3e:
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.ConcertsPreferencesManager$concertSelectedLocationFlow$1", f = "ConcertsPreferencesManager.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.s<java.lang.Double, java.lang.Double, java.lang.Boolean, java.lang.String, kotlin.coroutines.Continuation<? super p200j8.B>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ double f60920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ double f60921b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ boolean f60922c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ java.lang.String f60923d;

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r9)
                double r2 = r8.f60920a
                double r4 = r8.f60921b
                boolean r6 = r8.f60922c
                java.lang.String r8 = r8.f60923d
                r0 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
                int r9 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r9 != 0) goto L17
                goto L1b
            L17:
                int r9 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r9 != 0) goto L1d
            L1b:
                r8 = 0
                return r8
            L1d:
                j8.B r1 = new j8.B
                j8.J r9 = p200j8.J.f60277a
                r9.getClass()
                j8.K r7 = p200j8.J.i(r8)
                r1.<init>(r2, r4, r6, r7)
                return r1
        }

        @Override // p308oi.s
        public final java.lang.Object k(java.lang.Double r4, java.lang.Double r5, java.lang.Boolean r6, java.lang.String r7, kotlin.coroutines.Continuation<? super p200j8.B> r8) {
                r3 = this;
                java.lang.Number r4 = (java.lang.Number) r4
                double r3 = r4.doubleValue()
                java.lang.Number r5 = (java.lang.Number) r5
                double r0 = r5.doubleValue()
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r5 = r6.booleanValue()
                java.lang.String r7 = (java.lang.String) r7
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                ja.r$b r6 = new ja.r$b
                r2 = 5
                r6.<init>(r2, r8)
                r6.f60920a = r3
                r6.f60921b = r0
                r6.f60922c = r5
                r6.f60923d = r7
                kotlin.Unit r3 = kotlin.Unit.f62964a
                java.lang.Object r3 = r6.invokeSuspend(r3)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements K2.InterfaceC1577e<O2.e> {
        @Override // K2.InterfaceC1577e
        public final kotlin.Unit e() {
                r0 = this;
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @Override // K2.InterfaceC1577e
        public final java.lang.Object f(O2.e r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                O2.e r2 = (O2.e) r2
                java.util.Map r1 = r2.a()
                java.util.List<O2.e$a<java.lang.Double>> r2 = p202ja.r.f60917r
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                boolean r3 = r2 instanceof java.util.Collection
                r0 = 0
                if (r3 == 0) goto L19
                r3 = r2
                java.util.Collection r3 = (java.util.Collection) r3
                boolean r3 = r3.isEmpty()
                if (r3 == 0) goto L19
                goto L38
            L19:
                java.util.Iterator r2 = r2.iterator()
            L1d:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L38
                java.lang.Object r3 = r2.next()
                O2.e$a r3 = (O2.e.a) r3
                java.lang.String r3 = r3.f14422a
                O2.e$a r3 = O2.h.c(r3)
                java.lang.Object r3 = r1.get(r3)
                boolean r3 = r3 instanceof java.lang.Long
                if (r3 == 0) goto L1d
                r0 = 1
            L38:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                return r1
        }

        @Override // K2.InterfaceC1577e
        public final java.lang.Object g(java.lang.Object r5, K2.C1580h r6) {
                r4 = this;
                O2.e r5 = (O2.e) r5
                O2.a r4 = r5.d()
                java.util.Map r5 = r5.a()
                java.util.List<O2.e$a<java.lang.Double>> r6 = p202ja.r.f60917r
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.util.Iterator r6 = r6.iterator()
            L12:
                boolean r0 = r6.hasNext()
                if (r0 == 0) goto L43
                java.lang.Object r0 = r6.next()
                O2.e$a r0 = (O2.e.a) r0
                java.lang.String r1 = r0.f14422a
                O2.e$a r1 = O2.h.c(r1)
                java.lang.Object r1 = r5.get(r1)
                boolean r2 = r1 instanceof java.lang.Long
                if (r2 == 0) goto L2f
                java.lang.Long r1 = (java.lang.Long) r1
                goto L30
            L2f:
                r1 = 0
            L30:
                if (r1 == 0) goto L12
                long r1 = r1.longValue()
                double r1 = java.lang.Double.longBitsToDouble(r1)
                java.lang.Double r3 = new java.lang.Double
                r3.<init>(r1)
                r4.i(r0, r3)
                goto L12
            L43:
                O2.a r4 = r4.e()
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.ConcertsPreferencesManager$setConcertNearbyLocation$1", f = "ConcertsPreferencesManager.kt", l = {}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f60924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ double f60925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ double f60926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f60927d;

        public d(double r1, double r3, java.lang.String r5, kotlin.coroutines.Continuation<? super ja.r.d> r6) {
                r0 = this;
                r0.f60925b = r1
                r0.f60926c = r3
                r0.f60927d = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                ja.r$d r0 = new ja.r$d
                double r3 = r7.f60926c
                java.lang.String r5 = r7.f60927d
                double r1 = r7.f60925b
                r6 = r9
                r0.<init>(r1, r3, r5, r6)
                r0.f60924a = r8
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                O2.a r1 = (O2.a) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.r$d r0 = (ja.r.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.f60924a
                O2.a r5 = (O2.a) r5
                O2.e$a<java.lang.Double> r0 = p202ja.r.f60904d
                java.lang.Double r1 = new java.lang.Double
                double r2 = r4.f60925b
                r1.<init>(r2)
                r5.h(r0, r1)
                O2.e$a<java.lang.Double> r0 = p202ja.r.f60905e
                java.lang.Double r1 = new java.lang.Double
                double r2 = r4.f60926c
                r1.<init>(r2)
                r5.h(r0, r1)
                java.lang.String r4 = r4.f60927d
                if (r4 == 0) goto L2b
                O2.e$a<java.lang.String> r0 = p202ja.r.f60903c
                r5.h(r0, r4)
                goto L30
            L2b:
                O2.e$a<java.lang.String> r4 = p202ja.r.f60903c
                r5.g(r4)
            L30:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.ConcertsPreferencesManager$setConcertSelectedLocation$1", f = "ConcertsPreferencesManager.kt", l = {}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f60928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ double f60929b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ double f60930c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f60931d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f60932e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f60933f;

        public e(double r1, double r3, boolean r5, java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation<? super ja.r.e> r8) {
                r0 = this;
                r0.f60929b = r1
                r0.f60930c = r3
                r0.f60931d = r5
                r0.f60932e = r6
                r0.f60933f = r7
                r1 = 2
                r0.<init>(r1, r8)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
                r9 = this;
                ja.r$e r0 = new ja.r$e
                java.lang.String r6 = r9.f60932e
                java.lang.String r7 = r9.f60933f
                double r1 = r9.f60929b
                double r3 = r9.f60930c
                boolean r5 = r9.f60931d
                r8 = r11
                r0.<init>(r1, r3, r5, r6, r7, r8)
                r0.f60928a = r10
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                O2.a r1 = (O2.a) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.r$e r0 = (ja.r.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.f60928a
                O2.a r5 = (O2.a) r5
                O2.e$a<java.lang.Double> r0 = p202ja.r.f60910j
                java.lang.Double r1 = new java.lang.Double
                double r2 = r4.f60929b
                r1.<init>(r2)
                r5.h(r0, r1)
                O2.e$a<java.lang.Double> r0 = p202ja.r.f60911k
                java.lang.Double r1 = new java.lang.Double
                double r2 = r4.f60930c
                r1.<init>(r2)
                r5.h(r0, r1)
                O2.e$a<java.lang.Boolean> r0 = p202ja.r.f60902b
                boolean r1 = r4.f60931d
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                r5.h(r0, r1)
                O2.e$a<java.lang.String> r0 = p202ja.r.l
                java.lang.String r1 = r4.f60932e
                r5.h(r0, r1)
                java.lang.String r4 = r4.f60933f
                if (r4 == 0) goto L3d
                O2.e$a<java.lang.String> r0 = p202ja.r.f60909i
                r5.h(r0, r4)
                goto L42
            L3d:
                O2.e$a<java.lang.String> r4 = p202ja.r.f60909i
                r5.g(r4)
            L42:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    static {
            ja.r r0 = new ja.r
            r0.<init>()
            p202ja.r.f60901a = r0
            java.lang.String r0 = "key_concerts_is_selected_location_nearby"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.r.f60902b = r0
            java.lang.String r0 = "key_concerts_nearby_location_display_name"
            O2.e$a r0 = O2.h.d(r0)
            p202ja.r.f60903c = r0
            O2.e$a r0 = new O2.e$a
            java.lang.String r1 = "key_concerts_nearby_location_latitude"
            r0.<init>(r1)
            p202ja.r.f60904d = r0
            O2.e$a r1 = new O2.e$a
            java.lang.String r2 = "key_concerts_nearby_location_longitude"
            r1.<init>(r2)
            p202ja.r.f60905e = r1
            java.lang.String r2 = "key_concerts_recent_locations_latitudes"
            O2.e$a r2 = O2.h.d(r2)
            p202ja.r.f60906f = r2
            java.lang.String r2 = "key_concerts_recent_locations_longitudes"
            O2.e$a r2 = O2.h.d(r2)
            p202ja.r.f60907g = r2
            java.lang.String r2 = "key_concerts_recent_locations_types"
            O2.e$a r2 = O2.h.d(r2)
            p202ja.r.f60908h = r2
            java.lang.String r2 = "key_concerts_selected_location_city"
            O2.e$a r2 = O2.h.d(r2)
            p202ja.r.f60909i = r2
            O2.e$a r2 = new O2.e$a
            java.lang.String r3 = "key_concerts_selected_location_latitude"
            r2.<init>(r3)
            p202ja.r.f60910j = r2
            O2.e$a r3 = new O2.e$a
            java.lang.String r4 = "key_concerts_selected_location_longitude"
            r3.<init>(r4)
            p202ja.r.f60911k = r3
            java.lang.String r4 = "key_concerts_selected_location_type"
            O2.e$a r4 = O2.h.d(r4)
            p202ja.r.l = r4
            java.lang.String r4 = "LOCALITY"
            p202ja.r.f60912m = r4
            java.lang.String r4 = "key_concerts_tooltip_dismissed"
            O2.e$a r4 = O2.h.a(r4)
            p202ja.r.f60913n = r4
            O2.e$a[] r0 = new O2.e.a[]{r0, r1, r2, r3}
            java.util.List r0 = p042bi.o.t(r0)
            p202ja.r.f60917r = r0
            ja.r$c r0 = new ja.r$c
            r0.<init>()
            p202ja.r.f60918s = r0
            return
    }

    public static final java.lang.Object a(p150gi.c r1) {
            ja.r r0 = p202ja.r.f60901a
            r0.getClass()
            Qj.g r0 = b()
            java.lang.Object r1 = com.apple.android.music.library3.Q0.v(r0, r1)
            return r1
    }

    public static Qj.InterfaceC1832g b() {
            ja.E0 r0 = f()
            r1 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            O2.e$a<java.lang.Double> r2 = p202ja.r.f60910j
            Qj.g r0 = r0.c(r2, r1)
            ja.E0 r2 = f()
            O2.e$a<java.lang.Double> r3 = p202ja.r.f60911k
            Qj.g r1 = r2.c(r3, r1)
            ja.E0 r2 = f()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r4 = p202ja.r.f60902b
            Qj.g r2 = r2.c(r4, r3)
            ja.E0 r3 = f()
            O2.e$a<java.lang.String> r4 = p202ja.r.l
            java.lang.String r5 = p202ja.r.f60912m
            Qj.g r3 = r3.c(r4, r5)
            ja.r$b r4 = new ja.r$b
            r5 = 5
            r6 = 0
            r4.<init>(r5, r6)
            r5 = 4
            Qj.g[] r5 = new Qj.InterfaceC1832g[r5]
            r6 = 0
            r5[r6] = r0
            r0 = 1
            r5[r0] = r1
            r0 = 2
            r5[r0] = r2
            r0 = 3
            r5[r0] = r3
            Qj.e0 r0 = new Qj.e0
            r0.<init>(r5, r4)
            Qj.g r0 = com.apple.android.music.library3.Q0.o(r0)
            return r0
    }

    public static final java.lang.String c() {
            java.lang.String r0 = p202ja.r.f60915p
            if (r0 == 0) goto L5
            return r0
        L5:
            ja.r r0 = p202ja.r.f60901a
            monitor-enter(r0)
            java.lang.String r1 = p202ja.r.f60915p     // Catch: java.lang.Throwable -> L23
            if (r1 == 0) goto Le
            monitor-exit(r0)
            return r1
        Le:
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L23
            Xj.b r1 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L23
            ja.r$a r2 = new ja.r$a     // Catch: java.lang.Throwable -> L23
            r3 = 2
            r4 = 0
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L23
            java.lang.Object r1 = Nj.C1699g.d(r1, r2)     // Catch: java.lang.Throwable -> L23
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L23
            p202ja.r.f60915p = r1     // Catch: java.lang.Throwable -> L23
            monitor-exit(r0)
            return r1
        L23:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public static p202ja.E0 f() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
            ja.E0 r0 = r0.e()
            return r0
    }

    public static java.util.List g(java.lang.String r6) {
            bi.x r0 = p042bi.x.f36258a
            if (r6 == 0) goto L2b
            int r1 = r6.length()
            if (r1 != 0) goto Lb
            goto L2b
        Lb:
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: org.json.JSONException -> L2b
            r1.<init>(r6)     // Catch: org.json.JSONException -> L2b
            int r6 = r1.length()     // Catch: org.json.JSONException -> L2b
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: org.json.JSONException -> L2b
            r2.<init>(r6)     // Catch: org.json.JSONException -> L2b
            r3 = 0
        L1a:
            if (r3 >= r6) goto L2a
            double r4 = r1.getDouble(r3)     // Catch: org.json.JSONException -> L2b
            java.lang.Double r4 = java.lang.Double.valueOf(r4)     // Catch: org.json.JSONException -> L2b
            r2.add(r4)     // Catch: org.json.JSONException -> L2b
            int r3 = r3 + 1
            goto L1a
        L2a:
            return r2
        L2b:
            return r0
    }

    public static final void h(p200j8.B r11, java.lang.String r12) {
            r0 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
            if (r11 == 0) goto Lb
            double r2 = r11.f60240a
            r5 = r2
            goto Lc
        Lb:
            r5 = r0
        Lc:
            if (r11 == 0) goto L10
            double r0 = r11.f60241b
        L10:
            r7 = r0
            ja.r r11 = p202ja.r.f60901a
            r11.getClass()
            ja.E0 r11 = f()
            ja.r$d r4 = new ja.r$d
            r10 = 0
            r9 = r12
            r4.<init>(r5, r7, r9, r10)
            r11.b(r4)
            return
    }

    public static java.lang.Object i(java.util.List r6, p150gi.i r7) {
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            org.json.JSONArray r1 = new org.json.JSONArray
            r1.<init>()
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            java.util.Iterator r6 = r6.iterator()
        L13:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L33
            java.lang.Object r3 = r6.next()
            j8.B r3 = (p200j8.B) r3
            double r4 = r3.f60240a
            r0.put(r4)
            double r4 = r3.f60241b
            r1.put(r4)
            j8.K r3 = r3.f60243d
            java.lang.String r3 = r3.name()
            r2.put(r3)
            goto L13
        L33:
            ja.E0 r6 = f()
            K2.i<O2.e> r6 = r6.f60418a
            ja.A r3 = new ja.A
            r4 = 0
            r3.<init>(r0, r1, r2, r4)
            java.lang.Object r6 = O2.j.f(r6, r3, r7)
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            if (r6 != r7) goto L48
            return r6
        L48:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public static final void j(p200j8.B r13, java.lang.String r14) {
            r0 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
            if (r13 == 0) goto Lb
            double r2 = r13.f60240a
            r5 = r2
            goto Lc
        Lb:
            r5 = r0
        Lc:
            if (r13 == 0) goto L10
            double r0 = r13.f60241b
        L10:
            r7 = r0
            if (r13 == 0) goto L17
            boolean r0 = r13.f60242c
        L15:
            r9 = r0
            goto L19
        L17:
            r0 = 0
            goto L15
        L19:
            if (r13 == 0) goto L1f
            j8.K r0 = r13.f60243d
            if (r0 != 0) goto L21
        L1f:
            j8.K r0 = p200j8.K.LOCALITY
        L21:
            java.lang.String r10 = r0.name()
            if (r13 == 0) goto L29
        L27:
            r11 = r14
            goto L2b
        L29:
            r14 = 0
            goto L27
        L2b:
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r9)
            p202ja.r.f60914o = r13
            if (r11 != 0) goto L36
            java.lang.String r13 = ""
            goto L37
        L36:
            r13 = r11
        L37:
            p202ja.r.f60915p = r13
            ja.r r13 = p202ja.r.f60901a
            r13.getClass()
            ja.E0 r13 = f()
            ja.r$e r4 = new ja.r$e
            r12 = 0
            r4.<init>(r5, r7, r9, r10, r11, r12)
            r13.b(r4)
            return
    }

    public final java.lang.Object d(p150gi.c r12) {
            r11 = this;
            boolean r0 = r12 instanceof p202ja.C5146w
            if (r0 == 0) goto L13
            r0 = r12
            ja.w r0 = (p202ja.C5146w) r0
            int r1 = r0.f60996c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60996c = r1
            goto L18
        L13:
            ja.w r0 = new ja.w
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r11 = r0.f60994a
            fi.a r12 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f60996c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r11)
            goto L45
        L27:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L2f:
            p020ai.r.b(r11)
            ja.E0 r11 = f()
            K2.i<O2.e> r11 = r11.f60418a
            Qj.g r11 = r11.getData()
            r0.f60996c = r2
            java.lang.Object r11 = com.apple.android.music.library3.Q0.v(r11, r0)
            if (r11 != r12) goto L45
            return r12
        L45:
            O2.e r11 = (O2.e) r11
            O2.e$a<java.lang.Double> r12 = p202ja.r.f60904d
            java.lang.Object r12 = r11.c(r12)
            java.lang.Double r12 = (java.lang.Double) r12
            r0 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
            if (r12 == 0) goto L5c
            double r2 = r12.doubleValue()
            r5 = r2
            goto L5d
        L5c:
            r5 = r0
        L5d:
            O2.e$a<java.lang.Double> r12 = p202ja.r.f60905e
            java.lang.Object r11 = r11.c(r12)
            java.lang.Double r11 = (java.lang.Double) r11
            if (r11 == 0) goto L6d
            double r11 = r11.doubleValue()
            r7 = r11
            goto L6e
        L6d:
            r7 = r0
        L6e:
            int r11 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r11 != 0) goto L73
            goto L77
        L73:
            int r11 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r11 != 0) goto L79
        L77:
            r11 = 0
            return r11
        L79:
            j8.B r4 = new j8.B
            r9 = 1
            j8.K r10 = p200j8.K.LOCALITY
            r4.<init>(r5, r7, r9, r10)
            return r4
    }

    public final java.io.Serializable e(p150gi.c r13) {
            r12 = this;
            boolean r0 = r13 instanceof p202ja.C5148x
            if (r0 == 0) goto L13
            r0 = r13
            ja.x r0 = (p202ja.C5148x) r0
            int r1 = r0.f61001d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61001d = r1
            goto L18
        L13:
            ja.x r0 = new ja.x
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.f60999b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f61001d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            ja.r r12 = r0.f60998a
            p020ai.r.b(r13)
            goto L49
        L29:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L31:
            p020ai.r.b(r13)
            ja.E0 r13 = f()
            K2.i<O2.e> r13 = r13.f60418a
            Qj.g r13 = r13.getData()
            r0.f60998a = r12
            r0.f61001d = r3
            java.lang.Object r13 = com.apple.android.music.library3.Q0.v(r13, r0)
            if (r13 != r1) goto L49
            return r1
        L49:
            O2.e r13 = (O2.e) r13
            O2.e$a<java.lang.String> r0 = p202ja.r.f60906f
            java.lang.Object r0 = r13.c(r0)
            java.lang.String r0 = (java.lang.String) r0
            r12.getClass()
            java.util.List r12 = g(r0)
            O2.e$a<java.lang.String> r0 = p202ja.r.f60907g
            java.lang.Object r0 = r13.c(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.util.List r0 = g(r0)
            O2.e$a<java.lang.String> r1 = p202ja.r.f60908h
            java.lang.Object r13 = r13.c(r1)
            java.lang.String r13 = (java.lang.String) r13
            bi.x r1 = p042bi.x.f36258a
            r2 = 0
            if (r13 == 0) goto L96
            int r3 = r13.length()
            if (r3 != 0) goto L7a
            goto L96
        L7a:
            org.json.JSONArray r3 = new org.json.JSONArray     // Catch: org.json.JSONException -> L96
            r3.<init>(r13)     // Catch: org.json.JSONException -> L96
            int r13 = r3.length()     // Catch: org.json.JSONException -> L96
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: org.json.JSONException -> L96
            r4.<init>(r13)     // Catch: org.json.JSONException -> L96
            r5 = r2
        L89:
            if (r5 >= r13) goto L95
            java.lang.String r6 = r3.getString(r5)     // Catch: org.json.JSONException -> L96
            r4.add(r6)     // Catch: org.json.JSONException -> L96
            int r5 = r5 + 1
            goto L89
        L95:
            r1 = r4
        L96:
            int r13 = r12.size()
            int r3 = r0.size()
            int r13 = java.lang.Math.min(r13, r3)
            ui.f r13 = p425ui.j.n(r2, r13)
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r13, r3)
            r2.<init>(r3)
            java.util.Iterator r13 = r13.iterator()
        Lb5:
            r3 = r13
            ui.e r3 = (p425ui.e) r3
            boolean r3 = r3.f76981c
            if (r3 == 0) goto Lf9
            r3 = r13
            bi.D r3 = (p042bi.D) r3
            int r3 = r3.a()
            java.lang.Object r4 = p042bi.v.e0(r3, r1)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto Ld8
            j8.J r5 = p200j8.J.f60277a
            r5.getClass()
            j8.K r4 = p200j8.J.i(r4)
            if (r4 == 0) goto Ld8
        Ld6:
            r11 = r4
            goto Ldb
        Ld8:
            j8.K r4 = p200j8.K.LOCALITY
            goto Ld6
        Ldb:
            j8.B r5 = new j8.B
            java.lang.Object r4 = r12.get(r3)
            java.lang.Number r4 = (java.lang.Number) r4
            double r6 = r4.doubleValue()
            java.lang.Object r3 = r0.get(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            double r8 = r3.doubleValue()
            r10 = 0
            r5.<init>(r6, r8, r10, r11)
            r2.add(r5)
            goto Lb5
        Lf9:
            return r2
    }
}
