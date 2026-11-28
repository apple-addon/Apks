package com.apple.android.music.widget.charts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 L2\u00020\u0001:\u0002MNB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bH\u0094@¢\u0006\u0004\b\u0011\u0010\nJ\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u001a\u0010\nR/\u0010!\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u0017R+\u0010%\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010\u0017R7\u0010,\u001a\b\u0012\u0004\u0012\u00020&0\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020&0\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010\u001d\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R/\u00103\u001a\u0004\u0018\u00010-2\b\u0010\u001b\u001a\u0004\u0018\u00010-8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010\u001d\u001a\u0004\b/\u00100\"\u0004\b1\u00102R7\u00107\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010\u001d\u001a\u0004\b5\u0010)\"\u0004\b6\u0010+R+\u0010;\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010\u001d\u001a\u0004\b9\u0010\u001f\"\u0004\b:\u0010\u0017R/\u0010B\u001a\u0004\u0018\u00010<2\b\u0010\u001b\u001a\u0004\u0018\u00010<8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b=\u0010\u001d\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0018\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010ER\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0013\u0010K\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\bJ\u0010\u001f¨\u0006O"}, d2 = {"Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;", "Lcom/apple/android/music/widget/WidgetConfigViewModel;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "loadSelectedPlaylist", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "keyword", "", "Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;", "queryChartSections", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadPreview", "loadChartSections", "()V", "resetSearch", "query", "onSearchQueryChange", "(Ljava/lang/String;)V", "playlistId", "selectDataSource", "saveSelections", "<set-?>", "dataSourcePlaylistId$delegate", "Lz0/t0;", "getDataSourcePlaylistId", "()Ljava/lang/String;", "setDataSourcePlaylistId", "dataSourcePlaylistId", "previewTitle$delegate", "getPreviewTitle", "setPreviewTitle", "previewTitle", "Lsc/k;", "previewItems$delegate", "getPreviewItems", "()Ljava/util/List;", "setPreviewItems", "(Ljava/util/List;)V", "previewItems", "", "previewErrorReason$delegate", "getPreviewErrorReason", "()Ljava/lang/Integer;", "setPreviewErrorReason", "(Ljava/lang/Integer;)V", "previewErrorReason", "chartSections$delegate", "getChartSections", "setChartSections", "chartSections", "searchQuery$delegate", "getSearchQuery", "setSearchQuery", "searchQuery", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "dataSourcePlaylist$delegate", "getDataSourcePlaylist", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setDataSourcePlaylist", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "dataSourcePlaylist", "LNj/r0;", "loadJob", "LNj/r0;", "searchJob", "LNj/D;", "searchErrorHandler", "LNj/D;", "getDataSourceTitle", "dataSourceTitle", "Companion", "a", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChartsWidgetConfigViewModel extends com.apple.android.music.widget.WidgetConfigViewModel {
    public static final int $stable = 8;
    private static final java.lang.String COUNTRY_CHART_KEY = "daily-global-top";
    public static final com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.b Companion = null;
    private static final java.lang.String PLAYLISTS_TYPE = "playlists";
    private static final int PREVIEW_ITEM_COUNT = 5;
    private static final long SEARCH_DEBOUNCE_MS = 250;
    private static final java.lang.String TAG = "ChartsWidgetConfigViewModel";
    private final p506z0.InterfaceC7000t0 chartSections$delegate;
    private final p506z0.InterfaceC7000t0 dataSourcePlaylist$delegate;
    private final p506z0.InterfaceC7000t0 dataSourcePlaylistId$delegate;
    private Nj.InterfaceC1721r0 loadJob;
    private final p506z0.InterfaceC7000t0 previewErrorReason$delegate;
    private final p506z0.InterfaceC7000t0 previewItems$delegate;
    private final p506z0.InterfaceC7000t0 previewTitle$delegate;
    private final Nj.D searchErrorHandler;
    private Nj.InterfaceC1721r0 searchJob;
    private final p506z0.InterfaceC7000t0 searchQuery$delegate;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f51589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Integer f51590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList f51591c;

        public a(java.lang.String r1, java.lang.Integer r2, java.util.ArrayList r3) {
                r0 = this;
                r0.<init>()
                r0.f51589a = r1
                r0.f51590b = r2
                r0.f51591c = r3
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L2c
            L3:
                boolean r0 = r3 instanceof com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.a
                if (r0 != 0) goto L8
                goto L2a
            L8:
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$a r3 = (com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.a) r3
                java.lang.String r0 = r3.f51589a
                java.lang.String r1 = r2.f51589a
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 != 0) goto L15
                goto L2a
            L15:
                java.lang.Integer r0 = r2.f51590b
                java.lang.Integer r1 = r3.f51590b
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L20
                goto L2a
            L20:
                java.util.ArrayList r2 = r2.f51591c
                java.util.ArrayList r3 = r3.f51591c
                boolean r2 = r2.equals(r3)
                if (r2 != 0) goto L2c
            L2a:
                r2 = 0
                return r2
            L2c:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                r0 = 0
                java.lang.String r1 = r3.f51589a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                int r1 = r1 * 31
                java.lang.Integer r2 = r3.f51590b
                if (r2 != 0) goto L12
                goto L16
            L12:
                int r0 = r2.hashCode()
            L16:
                int r1 = r1 + r0
                int r1 = r1 * 31
                java.util.ArrayList r3 = r3.f51591c
                int r3 = r3.hashCode()
                int r3 = r3 + r1
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ChartSection(title="
                r0.<init>(r1)
                java.lang.String r1 = r2.f51589a
                r0.append(r1)
                java.lang.String r1 = ", titleRes="
                r0.append(r1)
                java.lang.Integer r1 = r2.f51590b
                r0.append(r1)
                java.lang.String r1 = ", items="
                r0.append(r1)
                java.util.ArrayList r2 = r2.f51591c
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$loadChartSections$1", f = "ChartsWidgetConfigViewModel.kt", l = {98}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel f51592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f51593b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel f51594c;

        public c(com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.c> r2) {
                r0 = this;
                r0.f51594c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$c r1 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$c
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r0 = r0.f51594c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$c r0 = (com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f51593b
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r4 = r4.f51592a
                p020ai.r.b(r5)
                goto L2b
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r5 = r4.f51594c
                r4.f51592a = r5
                r4.f51593b = r2
                r1 = 0
                java.lang.Object r4 = com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.access$queryChartSections(r5, r1, r4)
                if (r4 != r0) goto L28
                return r0
            L28:
                r3 = r5
                r5 = r4
                r4 = r3
            L2b:
                java.util.List r5 = (java.util.List) r5
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.access$setChartSections(r4, r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel", f = "ChartsWidgetConfigViewModel.kt", l = {65, 66, 79, 90}, m = "loadPreview")
    public static final class d extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel f51595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel f51596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f51597c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel f51598d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f51599e;

        public d(com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.d> r2) {
                r0 = this;
                r0.f51598d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f51597c = r2
                int r2 = r1.f51599e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f51599e = r2
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r2 = r1.f51598d
                java.lang.Object r1 = r2.loadPreview(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel", f = "ChartsWidgetConfigViewModel.kt", l = {161}, m = "loadSelectedPlaylist")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel f51600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f51601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel f51602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f51603d;

        public e(com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.e> r2) {
                r0 = this;
                r0.f51602c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f51601b = r2
                int r2 = r1.f51603d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f51603d = r2
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r2 = r1.f51602c
                java.lang.Object r1 = com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.access$loadSelectedPlaylist(r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$loadSelectedPlaylist$playlist$1", f = "ChartsWidgetConfigViewModel.kt", l = {162}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.MediaEntity>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f51605b;

        public f(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.f> r2) {
                r0 = this;
                r0.f51605b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$f r1 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$f
                java.lang.String r0 = r0.f51605b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.MediaEntity> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$f r0 = (com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f51604a
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L16
                if (r1 != r3) goto Le
                p020ai.r.b(r6)
                goto L31
            Le:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L16:
                p020ai.r.b(r6)
                w9.Q r6 = new w9.Q
                r6.<init>(r2)
                java.lang.String r1 = r5.f51605b
                java.util.List r1 = Bd.c.l(r1)
                r5.f51604a = r3
                bi.y r3 = p042bi.y.f36259a
                java.lang.String r4 = "playlists"
                java.lang.Object r6 = r6.H(r4, r1, r3, r5)
                if (r6 != r0) goto L31
                return r0
            L31:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r6
                if (r6 == 0) goto L42
                com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r6.getData()
                if (r5 == 0) goto L42
                java.lang.Object r5 = p042bi.n.W(r2, r5)
                com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
                return r5
            L42:
                r5 = 0
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$onSearchQueryChange$1", f = "ChartsWidgetConfigViewModel.kt", l = {120, 121}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel f51606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f51607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel f51608c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f51609d;

        public g(com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.g> r3) {
                r0 = this;
                r0.f51608c = r1
                r0.f51609d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$g r2 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$g
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r0 = r1.f51608c
                java.lang.String r1 = r1.f51609d
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$g r0 = (com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f51607b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r5 = r5.f51606a
                p020ai.r.b(r6)
                goto L4b
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                p020ai.r.b(r6)
                goto L2c
            L1e:
                p020ai.r.b(r6)
                r5.f51607b = r3
                r3 = 250(0xfa, double:1.235E-321)
                java.lang.Object r6 = Nj.S.b(r3, r5)
                if (r6 != r0) goto L2c
                goto L49
            L2c:
                java.lang.String r6 = r5.f51609d
                java.lang.CharSequence r6 = Gj.A.k0(r6)
                java.lang.String r6 = r6.toString()
                int r1 = r6.length()
                if (r1 != 0) goto L3d
                r6 = 0
            L3d:
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r1 = r5.f51608c
                r5.f51606a = r1
                r5.f51607b = r2
                java.lang.Object r6 = com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.access$queryChartSections(r1, r6, r5)
                if (r6 != r0) goto L4a
            L49:
                return r0
            L4a:
                r5 = r1
            L4b:
                java.util.List r6 = (java.util.List) r6
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.access$setChartSections(r5, r6)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel", f = "ChartsWidgetConfigViewModel.kt", l = {190}, m = "queryChartSections")
    public static final class h extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f51610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel f51611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f51612c;

        public h(com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.h> r2) {
                r0 = this;
                r0.f51611b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f51610a = r2
                int r2 = r1.f51612c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f51612c = r2
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r2 = r1.f51611b
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.access$queryChartSections(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$resetSearch$1", f = "ChartsWidgetConfigViewModel.kt", l = {107}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel f51613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f51614b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel f51615c;

        public i(com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.i> r2) {
                r0 = this;
                r0.f51615c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$i r1 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$i
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r0 = r0.f51615c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$i r0 = (com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.i) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f51614b
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r4 = r4.f51613a
                p020ai.r.b(r5)
                goto L2b
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r5 = r4.f51615c
                r4.f51613a = r5
                r4.f51614b = r2
                r1 = 0
                java.lang.Object r4 = com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.access$queryChartSections(r5, r1, r4)
                if (r4 != r0) goto L28
                return r0
            L28:
                r3 = r5
                r5 = r4
                r4 = r3
            L2b:
                java.util.List r5 = (java.util.List) r5
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.access$setChartSections(r4, r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel", f = "ChartsWidgetConfigViewModel.kt", l = {146, 150, 155}, m = "saveSelections")
    public static final class j extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel f51616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f51617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel f51618c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f51619d;

        public j(com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.j> r2) {
                r0 = this;
                r0.f51618c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f51617b = r2
                int r2 = r1.f51619d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f51619d = r2
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r2 = r1.f51618c
                java.lang.Object r1 = r2.saveSelections(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$saveSelections$entity$1$1", f = "ChartsWidgetConfigViewModel.kt", l = {151}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.MediaEntity>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f51621b;

        public k(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.k> r2) {
                r0 = this;
                r0.f51621b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$k r1 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$k
                java.lang.String r0 = r0.f51621b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.MediaEntity> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$k r0 = (com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.k) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f51620a
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L16
                if (r1 != r3) goto Le
                p020ai.r.b(r6)
                goto L31
            Le:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L16:
                p020ai.r.b(r6)
                w9.Q r6 = new w9.Q
                r6.<init>(r2)
                java.lang.String r1 = r5.f51621b
                java.util.List r1 = Bd.c.l(r1)
                r5.f51620a = r3
                bi.y r3 = p042bi.y.f36259a
                java.lang.String r4 = "playlists"
                java.lang.Object r6 = r6.H(r4, r1, r3, r5)
                if (r6 != r0) goto L31
                return r0
            L31:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r6
                if (r6 == 0) goto L42
                com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r6.getData()
                if (r5 == 0) goto L42
                java.lang.Object r5 = p042bi.n.W(r2, r5)
                com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
                return r5
            L42:
                r5 = 0
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$selectDataSource$2", f = "ChartsWidgetConfigViewModel.kt", l = {141}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel f51623b;

        public m(com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.m> r2) {
                r0 = this;
                r0.f51623b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$m r1 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$m
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r0 = r0.f51623b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$m r0 = (com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.m) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f51622a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f51622a = r2
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r4 = r3.f51623b
                java.lang.Object r3 = com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.access$loadSelectedPlaylist(r4, r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.access$getTAG$cp()
                return
        }
    }

    static {
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$b r0 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$b
            r0.<init>()
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.Companion = r0
            return
    }

    public ChartsWidgetConfigViewModel(android.app.Application r3, androidx.lifecycle.SavedStateHandle r4) {
            r2 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "savedStateHandle"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.<init>(r3, r4)
            r3 = 0
            z0.C0 r4 = C4.f.h(r3)
            r2.dataSourcePlaylistId$delegate = r4
            java.lang.String r4 = ""
            z0.C0 r0 = C4.f.h(r4)
            r2.previewTitle$delegate = r0
            bi.x r0 = p042bi.x.f36258a
            z0.C0 r1 = C4.f.h(r0)
            r2.previewItems$delegate = r1
            z0.C0 r1 = C4.f.h(r3)
            r2.previewErrorReason$delegate = r1
            z0.C0 r0 = C4.f.h(r0)
            r2.chartSections$delegate = r0
            z0.C0 r4 = C4.f.h(r4)
            r2.searchQuery$delegate = r4
            z0.C0 r3 = C4.f.h(r3)
            r2.dataSourcePlaylist$delegate = r3
            Nj.D$a r3 = Nj.D.a.f13561a
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$n r4 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$n
            r4.<init>(r3)
            r2.searchErrorHandler = r4
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.TAG
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$loadSelectedPlaylist(com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.loadSelectedPlaylist(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$queryChartSections(com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r0, java.lang.String r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.queryChartSections(r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$setChartSections(com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r0, java.util.List r1) {
            r0.setChartSections(r1)
            return
    }

    private final com.apple.android.music.mediaapi.models.MediaEntity getDataSourcePlaylist() {
            r0 = this;
            z0.t0 r0 = r0.dataSourcePlaylist$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            return r0
    }

    private final java.lang.Object loadSelectedPlaylist(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r6 = this;
            boolean r0 = r7 instanceof com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.e
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$e r0 = (com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.e) r0
            int r1 = r0.f51603d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51603d = r1
            goto L18
        L13:
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$e r0 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$e
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f51601b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51603d
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r6 = r0.f51600a
            p020ai.r.b(r7)
            goto L52
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            p020ai.r.b(r7)
            java.lang.String r7 = r6.getDataSourcePlaylistId()
            if (r7 != 0) goto L3e
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L3e:
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$f r5 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$f
            r5.<init>(r7, r4)
            r0.f51600a = r6
            r0.f51603d = r3
            java.lang.Object r7 = Nj.C1699g.f(r2, r5, r0)
            if (r7 != r1) goto L52
            return r1
        L52:
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            if (r7 != 0) goto L80
            gc.d r7 = p144gc.d.d()
            android.app.Application r0 = r6.getApplication()
            r7.getClass()
            boolean r7 = p144gc.d.f(r0)
            if (r7 != 0) goto L6f
            java.lang.Integer r4 = new java.lang.Integer
            r7 = 2132017672(0x7f140208, float:1.967363E38)
            r4.<init>(r7)
        L6f:
            r6.setPreviewErrorReason(r4)
            java.lang.Integer r7 = new java.lang.Integer
            r0 = 2132017649(0x7f1401f1, float:1.9673582E38)
            r7.<init>(r0)
            r6.setPreviewTitleRes(r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L80:
            r6.setPreviewErrorReason(r4)
            r6.setDataSourcePlaylist(r7)
            java.lang.String r0 = r7.getTitle()
            if (r0 != 0) goto L8e
            java.lang.String r0 = ""
        L8e:
            r6.setPreviewTitle(r0)
            nc.m r0 = p281nc.m.f65847c
            r0.getClass()
            java.util.ArrayList r7 = p281nc.m.l(r7)
            if (r7 == 0) goto La1
            r0 = 5
            java.util.ArrayList r4 = Ei.k0.k(r0, r7)
        La1:
            if (r4 != 0) goto La5
            bi.x r4 = p042bi.x.f36258a
        La5:
            r6.setPreviewItems(r4)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    private final java.lang.Object queryChartSections(java.lang.String r11, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.a>> r12) {
            r10 = this;
            boolean r0 = r12 instanceof com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.h
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$h r0 = (com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.h) r0
            int r1 = r0.f51612c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51612c = r1
            goto L18
        L13:
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$h r0 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$h
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r10 = r0.f51610a
            fi.a r12 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f51612c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r10)
            goto L3d
        L27:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L2f:
            p020ai.r.b(r10)
            nc.m r10 = p281nc.m.f65847c
            r0.f51612c = r2
            java.lang.Object r10 = r10.k(r11, r0)
            if (r10 != r12) goto L3d
            return r12
        L3d:
            com.apple.android.music.mediaapi.models.internals.TopChartsResult r10 = (com.apple.android.music.mediaapi.models.internals.TopChartsResult) r10
            bi.x r11 = p042bi.x.f36258a
            if (r10 != 0) goto L44
            return r11
        L44:
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity[] r12 = r10.getCityCharts()
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity[] r10 = r10.getDailyGlobalTopCharts()
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity[][] r10 = new com.apple.android.music.mediaapi.models.internals.TopChartsEntity[][]{r12, r10}
            java.util.List r10 = p042bi.n.P(r10)
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.Iterator r10 = r10.iterator()
        L5d:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L10e
            java.lang.Object r0 = r10.next()
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity[] r0 = (com.apple.android.music.mediaapi.models.internals.TopChartsEntity[]) r0
            java.lang.Object r0 = p042bi.n.S(r0)
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity r0 = (com.apple.android.music.mediaapi.models.internals.TopChartsEntity) r0
            r1 = 0
            if (r0 != 0) goto L74
            goto L107
        L74:
            java.lang.String r2 = r0.getChart()
            java.lang.String r3 = "daily-global-top"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L8e
            java.lang.String r3 = r0.getName()
            if (r3 == 0) goto L107
            boolean r3 = Gj.A.Q(r3)
            if (r3 == 0) goto L8e
            goto L107
        L8e:
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r0.getData()
            if (r3 == 0) goto Lbb
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r5 = r3.length
            r6 = 0
        L9b:
            if (r6 >= r5) goto Lbc
            r7 = r3[r6]
            java.lang.String r8 = r7.getId()
            if (r8 != 0) goto La7
            r9 = r1
            goto Lb3
        La7:
            Sa.Q r9 = new Sa.Q
            java.lang.String r7 = r7.getTitle()
            if (r7 != 0) goto Lb0
            r7 = r8
        Lb0:
            r9.<init>(r8, r7, r1)
        Lb3:
            if (r9 == 0) goto Lb8
            r4.add(r9)
        Lb8:
            int r6 = r6 + 1
            goto L9b
        Lbb:
            r4 = r1
        Lbc:
            if (r4 != 0) goto Lbf
            r4 = r11
        Lbf:
            boolean r3 = r4.isEmpty()
            if (r3 == 0) goto Lc6
            goto L107
        Lc6:
            if (r2 != 0) goto Lcd
            java.lang.String r0 = r0.getName()
            goto Lce
        Lcd:
            r0 = r1
        Lce:
            if (r2 == 0) goto Ld8
            java.lang.Integer r1 = new java.lang.Integer
            r2 = 2132017640(0x7f1401e8, float:1.9673564E38)
            r1.<init>(r2)
        Ld8:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r4 = r4.iterator()
        Le8:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L101
            java.lang.Object r5 = r4.next()
            r6 = r5
            Sa.Q r6 = (Sa.Q) r6
            java.io.Serializable r6 = r6.f19232a
            boolean r6 = r2.add(r6)
            if (r6 == 0) goto Le8
            r3.add(r5)
            goto Le8
        L101:
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$a r2 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$a
            r2.<init>(r0, r1, r3)
            r1 = r2
        L107:
            if (r1 == 0) goto L5d
            r12.add(r1)
            goto L5d
        L10e:
            return r12
    }

    private final void setChartSections(java.util.List<com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.a> r1) {
            r0 = this;
            z0.t0 r0 = r0.chartSections$delegate
            r0.setValue(r1)
            return
    }

    private final void setDataSourcePlaylist(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            z0.t0 r0 = r0.dataSourcePlaylist$delegate
            r0.setValue(r1)
            return
    }

    private final void setDataSourcePlaylistId(java.lang.String r1) {
            r0 = this;
            z0.t0 r0 = r0.dataSourcePlaylistId$delegate
            r0.setValue(r1)
            return
    }

    private final void setPreviewErrorReason(java.lang.Integer r1) {
            r0 = this;
            z0.t0 r0 = r0.previewErrorReason$delegate
            r0.setValue(r1)
            return
    }

    private final void setPreviewItems(java.util.List<p383sc.k> r1) {
            r0 = this;
            z0.t0 r0 = r0.previewItems$delegate
            r0.setValue(r1)
            return
    }

    private final void setPreviewTitle(java.lang.String r1) {
            r0 = this;
            z0.t0 r0 = r0.previewTitle$delegate
            r0.setValue(r1)
            return
    }

    private final void setSearchQuery(java.lang.String r1) {
            r0 = this;
            z0.t0 r0 = r0.searchQuery$delegate
            r0.setValue(r1)
            return
    }

    public final java.util.List<com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.a> getChartSections() {
            r0 = this;
            z0.t0 r0 = r0.chartSections$delegate
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public final java.lang.String getDataSourcePlaylistId() {
            r0 = this;
            z0.t0 r0 = r0.dataSourcePlaylistId$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final java.lang.String getDataSourceTitle() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getDataSourcePlaylist()
            if (r0 == 0) goto Lb
            java.lang.String r0 = r0.getTitle()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final java.lang.Integer getPreviewErrorReason() {
            r0 = this;
            z0.t0 r0 = r0.previewErrorReason$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            return r0
    }

    public final java.util.List<p383sc.k> getPreviewItems() {
            r0 = this;
            z0.t0 r0 = r0.previewItems$delegate
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public final java.lang.String getPreviewTitle() {
            r0 = this;
            z0.t0 r0 = r0.previewTitle$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final java.lang.String getSearchQuery() {
            r0 = this;
            z0.t0 r0 = r0.searchQuery$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final void loadChartSections() {
            r5 = this;
            java.util.List r0 = r5.getChartSections()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ld
            return
        Ld:
            Nj.r0 r0 = r5.searchJob
            r1 = 0
            if (r0 == 0) goto L15
            r0.a(r1)
        L15:
            u3.a r0 = androidx.lifecycle.c0.a(r5)
            Nj.D r2 = r5.searchErrorHandler
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$c r3 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$c
            r3.<init>(r5, r1)
            r4 = 2
            Nj.J0 r0 = Nj.C1699g.c(r0, r2, r1, r3, r4)
            r5.searchJob = r0
            return
    }

    @Override // com.apple.android.music.widget.WidgetConfigViewModel
    public java.lang.Object loadPreview(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            r8 = this;
            boolean r0 = r9 instanceof com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.d
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$d r0 = (com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.d) r0
            int r1 = r0.f51599e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51599e = r1
            goto L18
        L13:
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$d r0 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$d
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f51597c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51599e
            r3 = 0
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L51
            if (r2 == r7) goto L49
            if (r2 == r6) goto L41
            if (r2 == r5) goto L3a
            if (r2 != r4) goto L32
            p020ai.r.b(r9)
            goto L136
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r8 = r0.f51595a
            p020ai.r.b(r9)
            goto Lf1
        L41:
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r8 = r0.f51596b
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r2 = r0.f51595a
            p020ai.r.b(r9)
            goto L83
        L49:
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r8 = r0.f51596b
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r2 = r0.f51595a
            p020ai.r.b(r9)
            goto L6f
        L51:
            p020ai.r.b(r9)
            java.lang.String r9 = r8.getDataSourcePlaylistId()
            if (r9 != 0) goto Lae
            nc.m r9 = p281nc.m.f65847c
            int r2 = r8.getAppWidgetId()
            r0.f51595a = r8
            r0.f51596b = r8
            r0.f51599e = r7
            java.lang.Object r9 = r9.b(r2, r0)
            if (r9 != r1) goto L6e
            goto L135
        L6e:
            r2 = r8
        L6f:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto Laa
            nc.m r9 = p281nc.m.f65847c
            r0.f51595a = r2
            r0.f51596b = r8
            r0.f51599e = r6
            java.lang.Object r9 = r9.k(r3, r0)
            if (r9 != r1) goto L83
            goto L135
        L83:
            com.apple.android.music.mediaapi.models.internals.TopChartsResult r9 = (com.apple.android.music.mediaapi.models.internals.TopChartsResult) r9
            if (r9 == 0) goto La9
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity[] r9 = r9.getDailyGlobalTopCharts()
            if (r9 == 0) goto La9
            r6 = 0
            java.lang.Object r9 = p042bi.n.W(r6, r9)
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity r9 = (com.apple.android.music.mediaapi.models.internals.TopChartsEntity) r9
            if (r9 == 0) goto La9
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getData()
            if (r9 == 0) goto La9
            java.lang.Object r9 = p042bi.n.W(r6, r9)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            if (r9 == 0) goto La9
            java.lang.String r9 = r9.getId()
            goto Laa
        La9:
            r9 = r3
        Laa:
            r8.setDataSourcePlaylistId(r9)
            r8 = r2
        Lae:
            java.lang.String r9 = r8.getDataSourcePlaylistId()
            if (r9 != 0) goto Lde
            gc.d r9 = p144gc.d.d()
            android.app.Application r0 = r8.getApplication()
            r9.getClass()
            boolean r9 = p144gc.d.f(r0)
            if (r9 != 0) goto Lcd
            java.lang.Integer r3 = new java.lang.Integer
            r9 = 2132017672(0x7f140208, float:1.967363E38)
            r3.<init>(r9)
        Lcd:
            r8.setPreviewErrorReason(r3)
            java.lang.Integer r9 = new java.lang.Integer
            r0 = 2132017649(0x7f1401f1, float:1.9673582E38)
            r9.<init>(r0)
            r8.setPreviewTitleRes(r9)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lde:
            nc.m r9 = p281nc.m.f65847c
            int r2 = r8.getAppWidgetId()
            r0.f51595a = r8
            r0.f51596b = r3
            r0.f51599e = r5
            java.io.Serializable r9 = r9.a(r2, r0)
            if (r9 != r1) goto Lf1
            goto L135
        Lf1:
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            if (r9 == 0) goto L12b
            java.lang.String r2 = r9.getId()
            java.lang.String r5 = r8.getDataSourcePlaylistId()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r5)
            if (r2 == 0) goto L12b
            r8.setDataSourcePlaylist(r9)
            java.lang.String r0 = r9.getTitle()
            if (r0 != 0) goto L10e
            java.lang.String r0 = ""
        L10e:
            r8.setPreviewTitle(r0)
            nc.m r0 = p281nc.m.f65847c
            r0.getClass()
            java.util.ArrayList r9 = p281nc.m.l(r9)
            if (r9 == 0) goto L121
            r0 = 5
            java.util.ArrayList r3 = Ei.k0.k(r0, r9)
        L121:
            if (r3 != 0) goto L125
            bi.x r3 = p042bi.x.f36258a
        L125:
            r8.setPreviewItems(r3)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L12b:
            r0.f51595a = r3
            r0.f51599e = r4
            java.lang.Object r8 = r8.loadSelectedPlaylist(r0)
            if (r8 != r1) goto L136
        L135:
            return r1
        L136:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    public final void onSearchQueryChange(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "query"
            kotlin.jvm.internal.l.g(r5, r0)
            r4.setSearchQuery(r5)
            Nj.r0 r0 = r4.searchJob
            r1 = 0
            if (r0 == 0) goto L10
            r0.a(r1)
        L10:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Nj.D r2 = r4.searchErrorHandler
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$g r3 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$g
            r3.<init>(r4, r5, r1)
            r5 = 2
            Nj.J0 r5 = Nj.C1699g.c(r0, r2, r1, r3, r5)
            r4.searchJob = r5
            return
    }

    public final void resetSearch() {
            r5 = this;
            java.lang.String r0 = ""
            r5.setSearchQuery(r0)
            Nj.r0 r0 = r5.searchJob
            r1 = 0
            if (r0 == 0) goto Ld
            r0.a(r1)
        Ld:
            u3.a r0 = androidx.lifecycle.c0.a(r5)
            Nj.D r2 = r5.searchErrorHandler
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$i r3 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$i
            r3.<init>(r5, r1)
            r4 = 2
            Nj.J0 r0 = Nj.C1699g.c(r0, r2, r1, r3, r4)
            r5.searchJob = r0
            return
    }

    @Override // com.apple.android.music.widget.WidgetConfigViewModel
    public java.lang.Object saveSelections(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r7 = this;
            boolean r0 = r8 instanceof com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.j
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$j r0 = (com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.j) r0
            int r1 = r0.f51619d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51619d = r1
            goto L18
        L13:
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$j r0 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$j
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f51617b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51619d
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L42
            if (r2 == r5) goto L3c
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            p020ai.r.b(r8)
            goto L89
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r7 = r0.f51616a
            p020ai.r.b(r8)
            goto L70
        L3c:
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r7 = r0.f51616a
            p020ai.r.b(r8)
            goto L50
        L42:
            p020ai.r.b(r8)
            r0.f51616a = r7
            r0.f51619d = r5
            java.lang.Object r8 = super.saveSelections(r0)
            if (r8 != r1) goto L50
            goto L88
        L50:
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r7.getDataSourcePlaylist()
            if (r8 != 0) goto L74
            java.lang.String r8 = r7.getDataSourcePlaylistId()
            if (r8 == 0) goto L73
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$k r5 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$k
            r5.<init>(r8, r6)
            r0.f51616a = r7
            r0.f51619d = r4
            java.lang.Object r8 = Nj.C1699g.f(r2, r5, r0)
            if (r8 != r1) goto L70
            goto L88
        L70:
            com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8
            goto L74
        L73:
            r8 = r6
        L74:
            nc.m r2 = p281nc.m.f65847c
            int r4 = r7.getAppWidgetId()
            java.lang.String r7 = r7.getDataSourcePlaylistId()
            r0.f51616a = r6
            r0.f51619d = r3
            java.lang.Object r7 = r2.i(r4, r7, r8, r0)
            if (r7 != r1) goto L89
        L88:
            return r1
        L89:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    public final void selectDataSource(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "playlistId"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = r4.getDataSourcePlaylistId()
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L10
            return
        L10:
            r4.setDataSourcePlaylistId(r5)
            Nj.r0 r5 = r4.loadJob
            r0 = 0
            if (r5 == 0) goto L1b
            r5.a(r0)
        L1b:
            u3.a r5 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$l r1 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$l
            Nj.D$a r2 = Nj.D.a.f13561a
            r1.<init>(r2)
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$m r2 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$m
            r2.<init>(r4, r0)
            r3 = 2
            Nj.J0 r5 = Nj.C1699g.c(r5, r1, r0, r2, r3)
            r4.loadJob = r5
            return
    }
}
