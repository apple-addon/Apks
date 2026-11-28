package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001@B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u0012J\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u001c\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001f\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010%R\u001f\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060&8\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010*R \u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060.0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010%R#\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060.0&8\u0006¢\u0006\f\n\u0004\b0\u0010(\u001a\u0004\b1\u0010*R\u001c\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010%R\u001f\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150&8\u0006¢\u0006\f\n\u0004\b3\u0010(\u001a\u0004\b4\u0010*R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R#\u0010<\u001a\b\u0012\u0004\u0012\u00020;0&8\u0006¢\u0006\u0012\n\u0004\b<\u0010(\u0012\u0004\b>\u0010\u0012\u001a\u0004\b=\u0010*¨\u0006A"}, d2 = {"Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;", "Landroidx/lifecycle/b0;", "Lj8/u;", "dataSource", "<init>", "(Lj8/u;)V", "Lj8/C;", "locationOption", "Lkotlin/Function0;", "", "onSuccess", "updateSelection", "(Lj8/C;Loi/a;)V", "Landroid/location/Location;", "location", "updateNearbyLocation", "(Landroid/location/Location;)V", "fetchNearbyLocation", "()V", "onCleared", "clearRecentLocations", "", "query", "onQueryChanged", "(Ljava/lang/String;)V", "LPe/a;", "locationClient", "getCurrentLocation", "(LPe/a;)V", "initUIStatesFromSharedPreferences", "Lj8/B;", "selectedCoordinate", "updateRecentLocations", "(Lj8/B;)V", "Lj8/u;", "LQj/j0;", "_selectedLocationStateFlow", "LQj/j0;", "LQj/x0;", "selectedLocationStateFlow", "LQj/x0;", "getSelectedLocationStateFlow", "()LQj/x0;", "_nearbyLocationStateFlow", "nearbyLocationStateFlow", "getNearbyLocationStateFlow", "LSb/B3;", "_recentLocationsStateFlow", "recentLocationsStateFlow", "getRecentLocationsStateFlow", "_searchQueryStateFlow", "searchQueryStateFlow", "getSearchQueryStateFlow", "LZj/a;", "recentLocationsMutex", "LZj/a;", "LVe/a;", "cancellationTokenSource", "LVe/a;", "Lcom/apple/android/music/concerts/z;", "searchResultUiStateFlow", "getSearchResultUiStateFlow", "getSearchResultUiStateFlow$annotations", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConcertHubLocationViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    public static final com.apple.android.music.concerts.ConcertHubLocationViewModel.a Companion = null;
    public static final int RECENT_MAX_SIZE = 20;
    private static final java.lang.String TAG = "ConcertHubLocationViewModel";
    private static long searchDebounceDuration = 300;
    private final Qj.j0<p200j8.C> _nearbyLocationStateFlow;
    private final Qj.j0<Sb.B3<p200j8.C>> _recentLocationsStateFlow;
    private final Qj.j0<java.lang.String> _searchQueryStateFlow;
    private final Qj.j0<p200j8.C> _selectedLocationStateFlow;
    private Ve.C2598a cancellationTokenSource;
    private final p200j8.u dataSource;
    private final Qj.x0<p200j8.C> nearbyLocationStateFlow;
    private final Zj.a recentLocationsMutex;
    private final Qj.x0<Sb.B3<p200j8.C>> recentLocationsStateFlow;
    private final Qj.x0<java.lang.String> searchQueryStateFlow;
    private final Qj.x0<com.apple.android.music.concerts.z> searchResultUiStateFlow;
    private final Qj.x0<p200j8.C> selectedLocationStateFlow;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$clearRecentLocations$1", f = "ConcertHubLocationViewModel.kt", l = {290, 163, 164}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Zj.a f42770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.concerts.ConcertHubLocationViewModel f42771b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f42772c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubLocationViewModel f42773d;

        public b(com.apple.android.music.concerts.ConcertHubLocationViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.concerts.ConcertHubLocationViewModel.b> r2) {
                r0 = this;
                r0.f42773d = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.concerts.ConcertHubLocationViewModel$b r1 = new com.apple.android.music.concerts.ConcertHubLocationViewModel$b
                com.apple.android.music.concerts.ConcertHubLocationViewModel r0 = r0.f42773d
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.concerts.ConcertHubLocationViewModel$b r0 = (com.apple.android.music.concerts.ConcertHubLocationViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f42772c
                bi.x r2 = p042bi.x.f36258a
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r1 == 0) goto L3a
                if (r1 == r5) goto L30
                if (r1 == r4) goto L23
                if (r1 != r3) goto L1b
                Zj.a r7 = r7.f42770a
                p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L18
                goto L78
            L18:
                r8 = move-exception
                goto L86
            L1b:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L23:
                com.apple.android.music.concerts.ConcertHubLocationViewModel r1 = r7.f42771b
                Zj.a r4 = r7.f42770a
                p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L2d
                r8 = r1
                r1 = r4
                goto L62
            L2d:
                r8 = move-exception
                r7 = r4
                goto L86
            L30:
                com.apple.android.music.concerts.ConcertHubLocationViewModel r1 = r7.f42771b
                Zj.a r5 = r7.f42770a
                p020ai.r.b(r8)
                r8 = r1
                r1 = r5
                goto L50
            L3a:
                p020ai.r.b(r8)
                com.apple.android.music.concerts.ConcertHubLocationViewModel r8 = r7.f42773d
                Zj.a r1 = com.apple.android.music.concerts.ConcertHubLocationViewModel.access$getRecentLocationsMutex$p(r8)
                r7.f42770a = r1
                r7.f42771b = r8
                r7.f42772c = r5
                java.lang.Object r5 = r1.a(r7)
                if (r5 != r0) goto L50
                goto L76
            L50:
                ja.r r5 = p202ja.r.f60901a     // Catch: java.lang.Throwable -> L80
                r7.f42770a = r1     // Catch: java.lang.Throwable -> L80
                r7.f42771b = r8     // Catch: java.lang.Throwable -> L80
                r7.f42772c = r4     // Catch: java.lang.Throwable -> L80
                r5.getClass()     // Catch: java.lang.Throwable -> L83
                java.lang.Object r4 = p202ja.r.i(r2, r7)     // Catch: java.lang.Throwable -> L83
                if (r4 != r0) goto L62
                goto L76
            L62:
                Qj.j0 r8 = com.apple.android.music.concerts.ConcertHubLocationViewModel.access$get_recentLocationsStateFlow$p(r8)     // Catch: java.lang.Throwable -> L80
                Sb.B3 r2 = C4.f.m(r2)     // Catch: java.lang.Throwable -> L80
                r7.f42770a = r1     // Catch: java.lang.Throwable -> L80
                r7.f42771b = r6     // Catch: java.lang.Throwable -> L80
                r7.f42772c = r3     // Catch: java.lang.Throwable -> L80
                java.lang.Object r7 = r8.emit(r2, r7)     // Catch: java.lang.Throwable -> L80
                if (r7 != r0) goto L77
            L76:
                return r0
            L77:
                r7 = r1
            L78:
                kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L18
                r7.b(r6)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L80:
                r8 = move-exception
            L81:
                r7 = r1
                goto L86
            L83:
                r7 = move-exception
                r8 = r7
                goto L81
            L86:
                r7.b(r6)
                throw r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$initUIStatesFromSharedPreferences$1", f = "ConcertHubLocationViewModel.kt", l = {172, 173, 175, 176}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubLocationViewModel f42775b;

        public c(com.apple.android.music.concerts.ConcertHubLocationViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.concerts.ConcertHubLocationViewModel.c> r2) {
                r0 = this;
                r0.f42775b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.concerts.ConcertHubLocationViewModel$c r1 = new com.apple.android.music.concerts.ConcertHubLocationViewModel$c
                com.apple.android.music.concerts.ConcertHubLocationViewModel r0 = r0.f42775b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.concerts.ConcertHubLocationViewModel$c r0 = (com.apple.android.music.concerts.ConcertHubLocationViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f42774a
                com.apple.android.music.concerts.ConcertHubLocationViewModel r2 = r7.f42775b
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L2c
                if (r1 == r6) goto L28
                if (r1 == r5) goto L24
                if (r1 == r4) goto L20
                if (r1 != r3) goto L18
                p020ai.r.b(r8)
                goto L67
            L18:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L20:
                p020ai.r.b(r8)
                goto L54
            L24:
                p020ai.r.b(r8)
                goto L49
            L28:
                p020ai.r.b(r8)
                goto L3a
            L2c:
                p020ai.r.b(r8)
                j8.J r8 = p200j8.J.f60277a
                r7.f42774a = r6
                java.lang.Object r8 = r8.h(r7)
                if (r8 != r0) goto L3a
                goto L66
            L3a:
                j8.C r8 = (p200j8.C) r8
                Qj.j0 r1 = com.apple.android.music.concerts.ConcertHubLocationViewModel.access$get_selectedLocationStateFlow$p(r2)
                r7.f42774a = r5
                java.lang.Object r8 = r1.emit(r8, r7)
                if (r8 != r0) goto L49
                goto L66
            L49:
                j8.J r8 = p200j8.J.f60277a
                r7.f42774a = r4
                java.lang.Object r8 = r8.g(r7)
                if (r8 != r0) goto L54
                goto L66
            L54:
                java.util.List r8 = (java.util.List) r8
                Qj.j0 r1 = com.apple.android.music.concerts.ConcertHubLocationViewModel.access$get_recentLocationsStateFlow$p(r2)
                Sb.B3 r8 = C4.f.m(r8)
                r7.f42774a = r3
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto L67
            L66:
                return r0
            L67:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$onQueryChanged$1", f = "ConcertHubLocationViewModel.kt", l = {265}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubLocationViewModel f42777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42778c;

        public d(com.apple.android.music.concerts.ConcertHubLocationViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.concerts.ConcertHubLocationViewModel.d> r3) {
                r0 = this;
                r0.f42777b = r1
                r0.f42778c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.concerts.ConcertHubLocationViewModel$d r2 = new com.apple.android.music.concerts.ConcertHubLocationViewModel$d
                com.apple.android.music.concerts.ConcertHubLocationViewModel r0 = r1.f42777b
                java.lang.String r1 = r1.f42778c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.concerts.ConcertHubLocationViewModel$d r0 = (com.apple.android.music.concerts.ConcertHubLocationViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f42776a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.concerts.ConcertHubLocationViewModel r4 = r3.f42777b
                Qj.j0 r4 = com.apple.android.music.concerts.ConcertHubLocationViewModel.access$get_searchQueryStateFlow$p(r4)
                r3.f42776a = r2
                java.lang.String r1 = r3.f42778c
                java.lang.Object r3 = r4.emit(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$searchResultUiStateFlow$1$1", f = "ConcertHubLocationViewModel.kt", l = {208, 211, 253}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.concerts.z>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42780b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42781c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubLocationViewModel f42782d;

        public e(com.apple.android.music.concerts.ConcertHubLocationViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f42781c = r2
                r0.f42782d = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.concerts.ConcertHubLocationViewModel$e r0 = new com.apple.android.music.concerts.ConcertHubLocationViewModel$e
                java.lang.String r1 = r2.f42781c
                com.apple.android.music.concerts.ConcertHubLocationViewModel r2 = r2.f42782d
                r0.<init>(r2, r1, r4)
                r0.f42780b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.concerts.z> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.concerts.ConcertHubLocationViewModel$e r0 = (com.apple.android.music.concerts.ConcertHubLocationViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
                r22 = this;
                r0 = r22
                r1 = 1
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                int r3 = r0.f42779a
                r4 = 3
                r5 = 2
                r6 = 0
                if (r3 == 0) goto L2d
                if (r3 == r1) goto L29
                if (r3 == r5) goto L1f
                if (r3 != r4) goto L17
                p020ai.r.b(r23)
                goto L11e
            L17:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1f:
                java.lang.Object r3 = r0.f42780b
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                p020ai.r.b(r23)
                r5 = r23
                goto L69
            L29:
                p020ai.r.b(r23)
                goto L48
            L2d:
                p020ai.r.b(r23)
                java.lang.Object r3 = r0.f42780b
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                java.lang.String r7 = r0.f42781c
                int r8 = r7.length()
                if (r8 != 0) goto L4b
                com.apple.android.music.concerts.z$a r4 = com.apple.android.music.concerts.z.a.f42902a
                r0.f42779a = r1
                java.lang.Object r0 = r3.emit(r4, r0)
                if (r0 != r2) goto L48
                goto L11d
            L48:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L4b:
                com.apple.android.music.concerts.ConcertHubLocationViewModel r8 = r0.f42782d
                j8.u r8 = com.apple.android.music.concerts.ConcertHubLocationViewModel.access$getDataSource$p(r8)
                r0.f42780b = r3
                r0.f42779a = r5
                r8.getClass()
                Xj.c r5 = Nj.Y.f13596a
                Xj.b r5 = Xj.b.f26480b
                j8.s r8 = new j8.s
                r8.<init>(r7, r6)
                java.lang.Object r5 = Nj.C1699g.f(r5, r8, r0)
                if (r5 != r2) goto L69
                goto L11d
            L69:
                k9.l r5 = (p222k9.l) r5
                if (r5 == 0) goto L70
                k9.m[] r7 = r5.f62632a
                goto L71
            L70:
                r7 = r6
            L71:
                if (r5 == 0) goto L76
                com.apple.android.music.mediaapi.models.Error[] r5 = r5.f62633b
                goto L77
            L76:
                r5 = r6
            L77:
                if (r5 == 0) goto L84
                int r5 = r5.length
                if (r5 != 0) goto L7d
                goto L84
            L7d:
                com.apple.android.music.concerts.z$b r1 = new com.apple.android.music.concerts.z$b
                r1.<init>()
                goto L113
            L84:
                if (r7 == 0) goto L111
                int r5 = r7.length
                if (r5 != 0) goto L8b
                goto L111
            L8b:
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                int r8 = r7.length
                r9 = 0
            L92:
                if (r9 >= r8) goto L107
                r10 = r7[r9]
                k9.k r11 = r10.f62637b
                if (r11 == 0) goto L9d
                java.lang.Double r12 = r11.f62628a
                goto L9e
            L9d:
                r12 = r6
            L9e:
                if (r11 == 0) goto La3
                java.lang.Double r11 = r11.f62629b
                goto La4
            La3:
                r11 = r6
            La4:
                if (r12 == 0) goto Lff
                if (r11 == 0) goto Lff
                j8.B r14 = new j8.B
                double r12 = r12.doubleValue()
                double r16 = r11.doubleValue()
                j8.J r11 = p200j8.J.f60277a
                java.lang.String r15 = r10.f62639d
                r11.getClass()
                j8.K r18 = p200j8.J.i(r15)
                r19 = 4
                r20 = r12
                r13 = r14
                r14 = r20
                r13.<init>(r14, r16, r18, r19)
                r14 = r13
                java.lang.String r15 = p200j8.J.f(r14)
                java.lang.String[] r11 = r10.f62636a
                if (r11 == 0) goto Ld9
                java.lang.Object r12 = p042bi.n.S(r11)
                java.lang.String r12 = (java.lang.String) r12
                r17 = r12
                goto Ldb
            Ld9:
                r17 = r6
            Ldb:
                if (r11 == 0) goto Le9
                java.lang.Object r11 = p042bi.n.W(r1, r11)
                java.lang.String r11 = (java.lang.String) r11
                if (r11 != 0) goto Le6
                goto Le9
            Le6:
                r18 = r11
                goto Lec
            Le9:
                java.lang.String r11 = ""
                goto Le6
            Lec:
                if (r15 == 0) goto Lff
                if (r17 == 0) goto Lff
                j8.C r13 = new j8.C
                java.lang.String r10 = r10.f62642g
                if (r10 != 0) goto Lf9
                r16 = r17
                goto Lfb
            Lf9:
                r16 = r10
            Lfb:
                r13.<init>(r14, r15, r16, r17, r18)
                goto L100
            Lff:
                r13 = r6
            L100:
                if (r13 == 0) goto L105
                r5.add(r13)
            L105:
                int r9 = r9 + r1
                goto L92
            L107:
                com.apple.android.music.concerts.z$c r1 = new com.apple.android.music.concerts.z$c
                Sb.B3 r5 = C4.f.m(r5)
                r1.<init>(r5)
                goto L113
            L111:
                com.apple.android.music.concerts.z$a r1 = com.apple.android.music.concerts.z.a.f42902a
            L113:
                r0.f42780b = r6
                r0.f42779a = r4
                java.lang.Object r0 = r3.emit(r1, r0)
                if (r0 != r2) goto L11e
            L11d:
                return r2
            L11e:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$special$$inlined$flatMapLatest$1", f = "ConcertHubLocationViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.concerts.z>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f42784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42785c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubLocationViewModel f42786d;

        public f(com.apple.android.music.concerts.ConcertHubLocationViewModel r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f42786d = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.concerts.z> r2, java.lang.String r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.concerts.ConcertHubLocationViewModel$f r0 = new com.apple.android.music.concerts.ConcertHubLocationViewModel$f
                com.apple.android.music.concerts.ConcertHubLocationViewModel r1 = r1.f42786d
                r0.<init>(r1, r4)
                r0.f42784b = r2
                r0.f42785c = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f42783a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L34
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                Qj.h r7 = r6.f42784b
                java.lang.Object r1 = r6.f42785c
                java.lang.String r1 = (java.lang.String) r1
                com.apple.android.music.concerts.ConcertHubLocationViewModel$e r3 = new com.apple.android.music.concerts.ConcertHubLocationViewModel$e
                com.apple.android.music.concerts.ConcertHubLocationViewModel r4 = r6.f42786d
                r5 = 0
                r3.<init>(r4, r1, r5)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r6.f42783a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.q(r7, r1, r6)
                if (r6 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$updateNearbyLocation$1", f = "ConcertHubLocationViewModel.kt", l = {100, 100, 102}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p200j8.B f42787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f42788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.location.Location f42789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubLocationViewModel f42790d;

        public g(android.location.Location r1, com.apple.android.music.concerts.ConcertHubLocationViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.concerts.ConcertHubLocationViewModel.g> r3) {
                r0 = this;
                r0.f42789c = r1
                r0.f42790d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.concerts.ConcertHubLocationViewModel$g r2 = new com.apple.android.music.concerts.ConcertHubLocationViewModel$g
                android.location.Location r0 = r1.f42789c
                com.apple.android.music.concerts.ConcertHubLocationViewModel r1 = r1.f42790d
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.concerts.ConcertHubLocationViewModel$g r0 = (com.apple.android.music.concerts.ConcertHubLocationViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.f42788b
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L26
                if (r1 == r5) goto L20
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L14
                p020ai.r.b(r14)
                goto L73
            L14:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L1c:
                p020ai.r.b(r14)
                goto L5a
            L20:
                j8.B r1 = r13.f42787a
                p020ai.r.b(r14)
                goto L49
            L26:
                p020ai.r.b(r14)
                j8.B r6 = new j8.B
                android.location.Location r14 = r13.f42789c
                double r7 = r14.getLatitude()
                double r9 = r14.getLongitude()
                r12 = 8
                r11 = 0
                r6.<init>(r7, r9, r11, r12)
                j8.J r14 = p200j8.J.f60277a
                r13.f42787a = r6
                r13.f42788b = r5
                java.lang.Object r14 = r14.c(r6, r13)
                if (r14 != r0) goto L48
                goto L72
            L48:
                r1 = r6
            L49:
                j8.C r14 = (p200j8.C) r14
                if (r14 != 0) goto L5c
                j8.J r14 = p200j8.J.f60277a
                r13.f42787a = r2
                r13.f42788b = r4
                java.lang.Object r14 = r14.d(r1, r13)
                if (r14 != r0) goto L5a
                goto L72
            L5a:
                j8.C r14 = (p200j8.C) r14
            L5c:
                com.apple.android.music.concerts.ConcertHubLocationViewModel.access$getTAG$cp()
                java.util.Objects.toString(r14)
                com.apple.android.music.concerts.ConcertHubLocationViewModel r1 = r13.f42790d
                Qj.j0 r1 = com.apple.android.music.concerts.ConcertHubLocationViewModel.access$get_nearbyLocationStateFlow$p(r1)
                r13.f42787a = r2
                r13.f42788b = r3
                java.lang.Object r13 = r1.emit(r14, r13)
                if (r13 != r0) goto L73
            L72:
                return r0
            L73:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$updateRecentLocations$1", f = "ConcertHubLocationViewModel.kt", l = {290, 183, 190, 196, 196}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f42791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p200j8.B f42792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f42793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubLocationViewModel f42794d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p200j8.B f42795e;

        public h(com.apple.android.music.concerts.ConcertHubLocationViewModel r1, p200j8.B r2, kotlin.coroutines.Continuation<? super com.apple.android.music.concerts.ConcertHubLocationViewModel.h> r3) {
                r0 = this;
                r0.f42794d = r1
                r0.f42795e = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.concerts.ConcertHubLocationViewModel$h r2 = new com.apple.android.music.concerts.ConcertHubLocationViewModel$h
                com.apple.android.music.concerts.ConcertHubLocationViewModel r0 = r1.f42794d
                j8.B r1 = r1.f42795e
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.concerts.ConcertHubLocationViewModel$h r0 = (com.apple.android.music.concerts.ConcertHubLocationViewModel.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.f42793c
                com.apple.android.music.concerts.ConcertHubLocationViewModel r2 = r13.f42794d
                r3 = 5
                r4 = 4
                r5 = 3
                r6 = 2
                r7 = 1
                r8 = 0
                if (r1 == 0) goto L54
                if (r1 == r7) goto L48
                if (r1 == r6) goto L3a
                if (r1 == r5) goto L2e
                if (r1 == r4) goto L25
                if (r1 != r3) goto L1d
                p020ai.r.b(r14)
                goto Lf6
            L1d:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L25:
                java.lang.Object r1 = r13.f42791a
                Qj.j0 r1 = (Qj.j0) r1
                p020ai.r.b(r14)
                goto Le5
            L2e:
                java.lang.Object r1 = r13.f42791a
                Zj.a r1 = (Zj.a) r1
                p020ai.r.b(r14)     // Catch: java.lang.Throwable -> L37
                goto Lcf
            L37:
                r13 = move-exception
                goto Lf9
            L3a:
                j8.B r1 = r13.f42792b
                java.lang.Object r6 = r13.f42791a
                Zj.a r6 = (Zj.a) r6
                p020ai.r.b(r14)     // Catch: java.lang.Throwable -> L44
                goto L82
            L44:
                r13 = move-exception
                r1 = r6
                goto Lf9
            L48:
                j8.B r1 = r13.f42792b
                java.lang.Object r7 = r13.f42791a
                Zj.a r7 = (Zj.a) r7
                p020ai.r.b(r14)
                r14 = r1
                r1 = r7
                goto L6e
            L54:
                p020ai.r.b(r14)
                Zj.a r14 = com.apple.android.music.concerts.ConcertHubLocationViewModel.access$getRecentLocationsMutex$p(r2)
                r13.f42791a = r14
                j8.B r1 = r13.f42795e
                r13.f42792b = r1
                r13.f42793c = r7
                java.lang.Object r7 = r14.a(r13)
                if (r7 != r0) goto L6b
                goto Lf5
            L6b:
                r12 = r1
                r1 = r14
                r14 = r12
            L6e:
                ja.r r7 = p202ja.r.f60901a     // Catch: java.lang.Throwable -> L37
                r13.f42791a = r1     // Catch: java.lang.Throwable -> L37
                r13.f42792b = r14     // Catch: java.lang.Throwable -> L37
                r13.f42793c = r6     // Catch: java.lang.Throwable -> L37
                java.io.Serializable r6 = r7.e(r13)     // Catch: java.lang.Throwable -> L37
                if (r6 != r0) goto L7e
                goto Lf5
            L7e:
                r12 = r1
                r1 = r14
                r14 = r6
                r6 = r12
            L82:
                java.util.List r14 = (java.util.List) r14     // Catch: java.lang.Throwable -> L44
                com.apple.android.music.concerts.ConcertHubLocationViewModel.access$getTAG$cp()     // Catch: java.lang.Throwable -> L44
                r14.size()     // Catch: java.lang.Throwable -> L44
                java.util.List r7 = Bd.c.l(r1)     // Catch: java.lang.Throwable -> L44
                java.util.Collection r7 = (java.util.Collection) r7     // Catch: java.lang.Throwable -> L44
                java.lang.Iterable r14 = (java.lang.Iterable) r14     // Catch: java.lang.Throwable -> L44
                java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L44
                r9.<init>()     // Catch: java.lang.Throwable -> L44
                java.util.Iterator r14 = r14.iterator()     // Catch: java.lang.Throwable -> L44
            L9b:
                boolean r10 = r14.hasNext()     // Catch: java.lang.Throwable -> L44
                if (r10 == 0) goto Lb2
                java.lang.Object r10 = r14.next()     // Catch: java.lang.Throwable -> L44
                r11 = r10
                j8.B r11 = (p200j8.B) r11     // Catch: java.lang.Throwable -> L44
                boolean r11 = kotlin.jvm.internal.l.c(r11, r1)     // Catch: java.lang.Throwable -> L44
                if (r11 != 0) goto L9b
                r9.add(r10)     // Catch: java.lang.Throwable -> L44
                goto L9b
            Lb2:
                java.util.ArrayList r14 = p042bi.v.u0(r9, r7)     // Catch: java.lang.Throwable -> L44
                r1 = 20
                java.util.List r14 = p042bi.v.G0(r14, r1)     // Catch: java.lang.Throwable -> L44
                ja.r r1 = p202ja.r.f60901a     // Catch: java.lang.Throwable -> L44
                r13.f42791a = r6     // Catch: java.lang.Throwable -> L44
                r13.f42792b = r8     // Catch: java.lang.Throwable -> L44
                r13.f42793c = r5     // Catch: java.lang.Throwable -> L44
                r1.getClass()     // Catch: java.lang.Throwable -> L44
                java.lang.Object r14 = p202ja.r.i(r14, r13)     // Catch: java.lang.Throwable -> L44
                if (r14 != r0) goto Lce
                goto Lf5
            Lce:
                r1 = r6
            Lcf:
                kotlin.Unit r14 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L37
                r1.b(r8)
                Qj.j0 r1 = com.apple.android.music.concerts.ConcertHubLocationViewModel.access$get_recentLocationsStateFlow$p(r2)
                j8.J r14 = p200j8.J.f60277a
                r13.f42791a = r1
                r13.f42793c = r4
                java.lang.Object r14 = r14.g(r13)
                if (r14 != r0) goto Le5
                goto Lf5
            Le5:
                java.util.List r14 = (java.util.List) r14
                Sb.B3 r14 = C4.f.m(r14)
                r13.f42791a = r8
                r13.f42793c = r3
                java.lang.Object r13 = r1.emit(r14, r13)
                if (r13 != r0) goto Lf6
            Lf5:
                return r0
            Lf6:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
            Lf9:
                r1.b(r8)
                throw r13
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$updateSelection$1", f = "ConcertHubLocationViewModel.kt", l = {79, 84}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p200j8.B f42797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubLocationViewModel f42798c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p200j8.C f42799d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f42800e;

        public i(p200j8.B r1, com.apple.android.music.concerts.ConcertHubLocationViewModel r2, p200j8.C r3, p308oi.a<kotlin.Unit> r4, kotlin.coroutines.Continuation<? super com.apple.android.music.concerts.ConcertHubLocationViewModel.i> r5) {
                r0 = this;
                r0.f42797b = r1
                r0.f42798c = r2
                r0.f42799d = r3
                r0.f42800e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.concerts.ConcertHubLocationViewModel$i r0 = new com.apple.android.music.concerts.ConcertHubLocationViewModel$i
                j8.C r3 = r6.f42799d
                oi.a<kotlin.Unit> r4 = r6.f42800e
                j8.B r1 = r6.f42797b
                com.apple.android.music.concerts.ConcertHubLocationViewModel r2 = r6.f42798c
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.concerts.ConcertHubLocationViewModel$i r0 = (com.apple.android.music.concerts.ConcertHubLocationViewModel.i) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f42796a
                j8.C r2 = r6.f42799d
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L12
                p020ai.r.b(r7)
                goto L61
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                p020ai.r.b(r7)
                goto L2e
            L1e:
                p020ai.r.b(r7)
                j8.J r7 = p200j8.J.f60277a
                r6.f42796a = r4
                j8.B r1 = r6.f42797b
                java.lang.Object r7 = r7.c(r1, r6)
                if (r7 != r0) goto L2e
                goto L60
            L2e:
                j8.C r7 = (p200j8.C) r7
                if (r7 == 0) goto L52
                j8.B r1 = r7.f60244a
                java.lang.String r7 = r7.f60246c
                p202ja.r.j(r1, r7)
                java.lang.String r1 = com.apple.android.music.concerts.ConcertHubLocationViewModel.access$getTAG$cp()
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r5 = "updateLocation(): geocodedLocation displayName = "
                r4.<init>(r5)
                r4.append(r7)
                java.lang.String r7 = r4.toString()
                int r7 = android.util.Log.d(r1, r7)
                Nj.K.c(r7)
            L52:
                com.apple.android.music.concerts.ConcertHubLocationViewModel r7 = r6.f42798c
                Qj.j0 r7 = com.apple.android.music.concerts.ConcertHubLocationViewModel.access$get_selectedLocationStateFlow$p(r7)
                r6.f42796a = r3
                java.lang.Object r7 = r7.emit(r2, r6)
                if (r7 != r0) goto L61
            L60:
                return r0
            L61:
                if (r2 == 0) goto L68
                oi.a<kotlin.Unit> r6 = r6.f42800e
                r6.invoke()
            L68:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    static {
            com.apple.android.music.concerts.ConcertHubLocationViewModel$a r0 = new com.apple.android.music.concerts.ConcertHubLocationViewModel$a
            r0.<init>()
            com.apple.android.music.concerts.ConcertHubLocationViewModel.Companion = r0
            return
    }

    public ConcertHubLocationViewModel() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public ConcertHubLocationViewModel(p200j8.u r7) {
            r6 = this;
            java.lang.String r0 = "dataSource"
            kotlin.jvm.internal.l.g(r7, r0)
            r6.<init>()
            r6.dataSource = r7
            r7 = 0
            Qj.y0 r0 = Qj.z0.a(r7)
            r6._selectedLocationStateFlow = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r6.selectedLocationStateFlow = r0
            Qj.y0 r0 = Qj.z0.a(r7)
            r6._nearbyLocationStateFlow = r0
            r6.nearbyLocationStateFlow = r0
            bi.x r0 = p042bi.x.f36258a
            Sb.B3 r0 = C4.f.m(r0)
            Qj.y0 r0 = Qj.z0.a(r0)
            r6._recentLocationsStateFlow = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r6.recentLocationsStateFlow = r0
            Qj.y0 r0 = Qj.z0.a(r7)
            r6._searchQueryStateFlow = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r6.searchQueryStateFlow = r0
            Zj.c r1 = Zj.d.a()
            r6.recentLocationsMutex = r1
            r6.initUIStatesFromSharedPreferences()
            Qj.a0 r1 = new Qj.a0
            r1.<init>(r0)
            long r2 = com.apple.android.music.concerts.ConcertHubLocationViewModel.searchDebounceDuration
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 < 0) goto L7e
            if (r0 != 0) goto L56
            goto L66
        L56:
            Qj.o r0 = new Qj.o
            r4 = 0
            r0.<init>(r2, r4)
            Qj.p r2 = new Qj.p
            r2.<init>(r0, r1, r7)
            E7.l r1 = new E7.l
            r1.<init>(r2)
        L66:
            com.apple.android.music.concerts.ConcertHubLocationViewModel$f r0 = new com.apple.android.music.concerts.ConcertHubLocationViewModel$f
            r0.<init>(r6, r7)
            Rj.k r7 = com.apple.android.music.library3.Q0.H(r1, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r6)
            Qj.v0 r1 = Qj.u0.a.f16219b
            com.apple.android.music.concerts.z$a r2 = com.apple.android.music.concerts.z.a.f42902a
            Qj.l0 r7 = com.apple.android.music.library3.Q0.E(r7, r0, r1, r2)
            r6.searchResultUiStateFlow = r7
            return
        L7e:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Debounce timeout should not be negative"
            r6.<init>(r7)
            throw r6
    }

    public /* synthetic */ ConcertHubLocationViewModel(p200j8.u r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L9
            j8.u r1 = new j8.u
            r1.<init>()
        L9:
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.concerts.ConcertHubLocationViewModel r0, Pe.C1817a r1, java.lang.Exception r2) {
            fetchNearbyLocation$lambda$2(r0, r1, r2)
            return
    }

    public static final /* synthetic */ p200j8.u access$getDataSource$p(com.apple.android.music.concerts.ConcertHubLocationViewModel r0) {
            j8.u r0 = r0.dataSource
            return r0
    }

    public static final /* synthetic */ Zj.a access$getRecentLocationsMutex$p(com.apple.android.music.concerts.ConcertHubLocationViewModel r0) {
            Zj.a r0 = r0.recentLocationsMutex
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.concerts.ConcertHubLocationViewModel.TAG
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_nearbyLocationStateFlow$p(com.apple.android.music.concerts.ConcertHubLocationViewModel r0) {
            Qj.j0<j8.C> r0 = r0._nearbyLocationStateFlow
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_recentLocationsStateFlow$p(com.apple.android.music.concerts.ConcertHubLocationViewModel r0) {
            Qj.j0<Sb.B3<j8.C>> r0 = r0._recentLocationsStateFlow
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_searchQueryStateFlow$p(com.apple.android.music.concerts.ConcertHubLocationViewModel r0) {
            Qj.j0<java.lang.String> r0 = r0._searchQueryStateFlow
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_selectedLocationStateFlow$p(com.apple.android.music.concerts.ConcertHubLocationViewModel r0) {
            Qj.j0<j8.C> r0 = r0._selectedLocationStateFlow
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.android.music.concerts.ConcertHubLocationViewModel r0, android.location.Location r1) {
            kotlin.Unit r0 = getCurrentLocation$lambda$3(r0, r1)
            return r0
    }

    public static /* synthetic */ void c(V.C2534z r0, java.lang.Object r1) {
            fetchNearbyLocation$lambda$1(r0, r1)
            return
    }

    public static /* synthetic */ kotlin.Unit d(com.apple.android.music.concerts.ConcertHubLocationViewModel r0, Pe.C1817a r1, android.location.Location r2) {
            kotlin.Unit r0 = fetchNearbyLocation$lambda$0(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ void e(Aa.a r0, java.lang.Object r1) {
            getCurrentLocation$lambda$4(r0, r1)
            return
    }

    public static /* synthetic */ void f(java.lang.Exception r0) {
            getCurrentLocation$lambda$5(r0)
            return
    }

    private static final kotlin.Unit fetchNearbyLocation$lambda$0(com.apple.android.music.concerts.ConcertHubLocationViewModel r0, Pe.C1817a r1, android.location.Location r2) {
            if (r2 == 0) goto L6
            r0.updateNearbyLocation(r2)
            goto L9
        L6:
            r0.getCurrentLocation(r1)
        L9:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final void fetchNearbyLocation$lambda$1(p308oi.l r0, java.lang.Object r1) {
            r0.invoke(r1)
            return
    }

    private static final void fetchNearbyLocation$lambda$2(com.apple.android.music.concerts.ConcertHubLocationViewModel r1, Pe.C1817a r2, java.lang.Exception r3) {
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r3, r0)
            r3.printStackTrace()
            r1.getCurrentLocation(r2)
            return
    }

    private final void getCurrentLocation(Pe.C1817a r3) {
            r2 = this;
            Ve.a r0 = r2.cancellationTokenSource
            if (r0 == 0) goto L7
            r0.a()
        L7:
            Ve.a r0 = new Ve.a
            r0.<init>()
            r2.cancellationTokenSource = r0
            E5.b r0 = r0.f24185a
            Ve.F r3 = r3.e(r0)
            Aa.a r0 = new Aa.a
            r1 = 14
            r0.<init>(r2, r1)
            J4.j1 r2 = new J4.j1
            r2.<init>(r0)
            r3.getClass()
            Ve.E r0 = Ve.m.f24188a
            r3.g(r0, r2)
            J3.G r2 = new J3.G
            r0 = 8
            r2.<init>(r0)
            r3.d(r2)
            return
    }

    private static final kotlin.Unit getCurrentLocation$lambda$3(com.apple.android.music.concerts.ConcertHubLocationViewModel r0, android.location.Location r1) {
            if (r1 == 0) goto L5
            r0.updateNearbyLocation(r1)
        L5:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final void getCurrentLocation$lambda$4(p308oi.l r0, java.lang.Object r1) {
            r0.invoke(r1)
            return
    }

    private static final void getCurrentLocation$lambda$5(java.lang.Exception r1) {
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.printStackTrace()
            return
    }

    public static /* synthetic */ void getSearchResultUiStateFlow$annotations() {
            return
    }

    private final void initUIStatesFromSharedPreferences() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.concerts.ConcertHubLocationViewModel$c r1 = new com.apple.android.music.concerts.ConcertHubLocationViewModel$c
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    private final void updateRecentLocations(p200j8.B r4) {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.concerts.ConcertHubLocationViewModel$h r1 = new com.apple.android.music.concerts.ConcertHubLocationViewModel$h
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void clearRecentLocations() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.concerts.ConcertHubLocationViewModel$b r1 = new com.apple.android.music.concerts.ConcertHubLocationViewModel$b
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void fetchNearbyLocation() {
            r8 = this;
            r0 = 3
            lb.a r1 = Oc.c.h()
            Ck.b0 r1 = r1.a()
            java.lang.Object r1 = r1.f2301a
            r3 = r1
            android.content.Context r3 = (android.content.Context) r3
            ke.a<ke.a$d$c> r1 = Pe.C1819c.f15407a
            Pe.a r2 = new Pe.a
            ke.a$d$c r6 = ke.a.d.f62857G
            Ei.k0 r1 = new Ei.k0
            r4 = 9
            r1.<init>(r4)
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            ke.f$a r7 = new ke.f$a
            r7.<init>(r1, r4)
            r4 = 0
            ke.a<ke.a$d$c> r5 = Pe.C1819c.f15407a
            r2.<init>(r3, r4, r5, r6, r7)
            le.p$a r1 = p245le.AbstractC5411p.a()
            B5.c r3 = new B5.c
            r3.<init>(r2, r0)
            r1.f64446a = r3
            r3 = 2414(0x96e, float:3.383E-42)
            r1.f64449d = r3
            le.P r1 = r1.a()
            r3 = 0
            Ve.F r1 = r2.d(r3, r1)
            V.z r3 = new V.z
            r3.<init>(r8, r0, r2)
            C2.a r0 = new C2.a
            r4 = 7
            r0.<init>(r3, r4)
            r1.getClass()
            Ve.E r3 = Ve.m.f24188a
            r1.g(r3, r0)
            j8.d r0 = new j8.d
            r0.<init>(r8, r2)
            r1.d(r0)
            return
    }

    public final Qj.x0<p200j8.C> getNearbyLocationStateFlow() {
            r0 = this;
            Qj.x0<j8.C> r0 = r0.nearbyLocationStateFlow
            return r0
    }

    public final Qj.x0<Sb.B3<p200j8.C>> getRecentLocationsStateFlow() {
            r0 = this;
            Qj.x0<Sb.B3<j8.C>> r0 = r0.recentLocationsStateFlow
            return r0
    }

    public final Qj.x0<java.lang.String> getSearchQueryStateFlow() {
            r0 = this;
            Qj.x0<java.lang.String> r0 = r0.searchQueryStateFlow
            return r0
    }

    public final Qj.x0<com.apple.android.music.concerts.z> getSearchResultUiStateFlow() {
            r0 = this;
            Qj.x0<com.apple.android.music.concerts.z> r0 = r0.searchResultUiStateFlow
            return r0
    }

    public final Qj.x0<p200j8.C> getSelectedLocationStateFlow() {
            r0 = this;
            Qj.x0<j8.C> r0 = r0.selectedLocationStateFlow
            return r0
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r1 = this;
            Ve.a r0 = r1.cancellationTokenSource
            if (r0 == 0) goto L7
            r0.a()
        L7:
            super.onCleared()
            return
    }

    public final void onQueryChanged(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "query"
            kotlin.jvm.internal.l.g(r4, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.concerts.ConcertHubLocationViewModel$d r1 = new com.apple.android.music.concerts.ConcertHubLocationViewModel$d
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void updateNearbyLocation(android.location.Location r4) {
            r3 = this;
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r4, r0)
            r4.toString()
            u3.a r0 = androidx.lifecycle.c0.a(r3)     // Catch: java.lang.SecurityException -> L17
            com.apple.android.music.concerts.ConcertHubLocationViewModel$g r1 = new com.apple.android.music.concerts.ConcertHubLocationViewModel$g     // Catch: java.lang.SecurityException -> L17
            r2 = 0
            r1.<init>(r4, r3, r2)     // Catch: java.lang.SecurityException -> L17
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)     // Catch: java.lang.SecurityException -> L17
            return
        L17:
            r3 = move-exception
            r3.printStackTrace()
            return
    }

    public final void updateSelection(p200j8.C r9, p308oi.a<kotlin.Unit> r10) {
            r8 = this;
            java.lang.String r0 = "onSuccess"
            kotlin.jvm.internal.l.g(r10, r0)
            java.util.Objects.toString(r9)
            r0 = 0
            if (r9 == 0) goto Lf
            j8.B r1 = r9.f60244a
            r3 = r1
            goto L10
        Lf:
            r3 = r0
        L10:
            if (r9 == 0) goto L15
            java.lang.String r1 = r9.f60246c
            goto L16
        L15:
            r1 = r0
        L16:
            p202ja.r.j(r3, r1)
            u3.a r1 = androidx.lifecycle.c0.a(r8)
            com.apple.android.music.concerts.ConcertHubLocationViewModel$i r2 = new com.apple.android.music.concerts.ConcertHubLocationViewModel$i
            r7 = 0
            r4 = r8
            r5 = r9
            r6 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            r8 = 3
            Nj.C1699g.c(r1, r0, r0, r2, r8)
            if (r3 == 0) goto L35
            j8.B r8 = r5.f60244a
            boolean r8 = r8.f60242c
            if (r8 != 0) goto L35
            r4.updateRecentLocations(r3)
        L35:
            return
    }
}
