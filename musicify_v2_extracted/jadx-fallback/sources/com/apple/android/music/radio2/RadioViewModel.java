package com.apple.android.music.radio2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 z2\u00020\u0001:\u0001{B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\n0\t¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\bJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0018\u001a\u001a\u0012\u0006\b\u0001\u0012\u00020\u0016\u0018\u00010\u0015j\f\u0012\u0006\b\u0001\u0012\u00020\u0016\u0018\u0001`\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001e\u0010\u001dJ\u0015\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b'\u0010%J\r\u0010(\u001a\u00020\u0010¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\u00062\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002¢\u0006\u0004\b+\u0010,JE\u00105\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-2\f\u00100\u001a\b\u0012\u0004\u0012\u00020-0/2\u001e\u00104\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00120201H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u0010\bR\u001b\u0010=\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010:\u001a\u0004\b@\u0010AR!\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00100\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010:\u001a\u0004\bD\u0010\u000eR\u001b\u0010J\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010:\u001a\u0004\bH\u0010IR,\u0010K\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u001202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR(\u0010N\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\n0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR/\u0010T\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\n0P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010:\u001a\u0004\bR\u0010SR/\u0010W\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020-\u0018\u00010/0\n0P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010:\u001a\u0004\bV\u0010SR/\u0010\\\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020Y\u0018\u00010X0\n0P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010:\u001a\u0004\b[\u0010SR\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020]0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\"\u0010`\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010-0\n0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010_R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020b0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010:R$\u0010e\u001a\u0004\u0018\u00010d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR%\u0010l\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\n0\t8F¢\u0006\u0006\u001a\u0004\bk\u0010\u000eR%\u0010n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020-\u0018\u00010/0\n0\t8F¢\u0006\u0006\u001a\u0004\bm\u0010\u000eR%\u0010p\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020Y\u0018\u00010X0\n0\t8F¢\u0006\u0006\u001a\u0004\bo\u0010\u000eR\u001f\u0010r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010-0\n0P8F¢\u0006\u0006\u001a\u0004\bq\u0010SR\u0017\u0010t\u001a\b\u0012\u0004\u0012\u00020]0\t8F¢\u0006\u0006\u001a\u0004\bs\u0010\u000eR\u001b\u0010y\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\bu\u0010v*\u0004\bw\u0010x¨\u0006|"}, d2 = {"Lcom/apple/android/music/radio2/RadioViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "Lcom/apple/android/music/mediaapi/models/EditorialElement;", "loadRadioGroupings", "()Landroidx/lifecycle/H;", "fetchRadioRecentlyPlayed", "", "stationId", "Lcom/apple/android/music/mediaapi/models/StationEvent;", "getCurrentlyPlayingShow", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/StationEvent;", "Ljava/util/ArrayList;", "Lcom/apple/android/music/model/RadioShow;", "Lkotlin/collections/ArrayList;", "getUpcomingShows", "(Ljava/lang/String;)Ljava/util/ArrayList;", "Lcom/apple/android/music/radio2/RadioEpoxyController;", "epoxyCtrl", "onSaveInstanceState", "(Lcom/apple/android/music/radio2/RadioEpoxyController;)V", "onRestoreInstanceState", "Landroidx/lifecycle/C;", "owner", "refreshForBanner", "(Landroidx/lifecycle/C;)V", "url", "getPersonalStationItem", "(Ljava/lang/String;)V", "genreStationUrl", "getGenreStationId", "getMediaApiDefaultDomain", "()Ljava/lang/String;", "groupings", "buildMultiplyRadioShowsMap", "(Ljava/util/List;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "station", "", "eventsArray", "", "Lcom/apple/android/music/utils/z0;", "", "stationIdToShowsMap", "populateShowsForStation", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)V", "purgeSubscriptionUpsell", "Lcom/apple/android/music/common/Q0;", "mStateInterpreter$delegate", "Lai/k;", "getMStateInterpreter", "()Lcom/apple/android/music/common/Q0;", "mStateInterpreter", "Lw9/a;", "mMediaApi$delegate", "getMMediaApi", "()Lw9/a;", "mMediaApi", "mCipEligibleLiveData$delegate", "getMCipEligibleLiveData", "mCipEligibleLiveData", "Landroid/os/Bundle;", "mEpoxyBundle$delegate", "getMEpoxyBundle", "()Landroid/os/Bundle;", "mEpoxyBundle", "mMultiplyStationIdToShowsMap", "Ljava/util/Map;", "Landroidx/lifecycle/K;", "mInternalGroupingsObs", "Landroidx/lifecycle/K;", "Landroidx/lifecycle/MutableLiveData;", "mInternalGroupingsLiveResult$delegate", "getMInternalGroupingsLiveResult", "()Landroidx/lifecycle/MutableLiveData;", "mInternalGroupingsLiveResult", "mInternalRecentsLiveResult$delegate", "getMInternalRecentsLiveResult", "mInternalRecentsLiveResult", "LR7/a;", "Lcom/apple/android/music/common/w0;", "mInternalBannerResult$delegate", "getMInternalBannerResult", "mInternalBannerResult", "LX8/o0;", "mInternalPageIdResult", "Landroidx/lifecycle/MutableLiveData;", "mInternalGenreStationItemResult", "Lai/k;", "LAh/a;", "mCompDisposableDelegate", "Ljava/util/Date;", "nextLiveRadioUpdateTime", "Ljava/util/Date;", "getNextLiveRadioUpdateTime", "()Ljava/util/Date;", "setNextLiveRadioUpdateTime", "(Ljava/util/Date;)V", "getRadioGroupingsLiveResult", "radioGroupingsLiveResult", "getRadioRecentsLiveResult", "radioRecentsLiveResult", "getBannerLiveResult", "bannerLiveResult", "getPersonalGenreStationItemResult", "personalGenreStationItemResult", "getPageIdResult", "pageIdResult", "getMCompDisposable", "()LAh/a;", "getMCompDisposable$delegate", "(Lcom/apple/android/music/radio2/RadioViewModel;)Ljava/lang/Object;", "mCompDisposable", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.radio2.RadioViewModel.a Companion = null;
    private static final boolean DEBUG = false;
    private static final int MAX_FUTURE_SHOWS_RETURNED = 12;
    private static final java.lang.String TAG = "RadioViewModel";
    private final p020ai.k mCipEligibleLiveData$delegate;
    private final p020ai.k<Ah.a> mCompDisposableDelegate;
    private final p020ai.k mEpoxyBundle$delegate;
    private final p020ai.k mInternalBannerResult$delegate;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity>> mInternalGenreStationItemResult;
    private final p020ai.k mInternalGroupingsLiveResult$delegate;
    private final androidx.lifecycle.K<com.apple.android.music.common.T0<java.util.List<com.apple.android.music.mediaapi.models.EditorialElement>>> mInternalGroupingsObs;
    private final androidx.lifecycle.MutableLiveData<X8.o0> mInternalPageIdResult;
    private final p020ai.k mInternalRecentsLiveResult$delegate;
    private final p020ai.k mMediaApi$delegate;
    private final java.util.Map<java.lang.String, com.apple.android.music.utils.C4187z0<java.lang.Long, com.apple.android.music.mediaapi.models.StationEvent>> mMultiplyStationIdToShowsMap;
    private final p020ai.k mStateInterpreter$delegate;
    private java.util.Date nextLiveRadioUpdateTime;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio2.RadioViewModel f48131a;

        public b(com.apple.android.music.radio2.RadioViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f48131a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.radio2.RadioViewModel.access$getTAG$cp()
                com.apple.android.music.radio2.RadioViewModel r2 = r2.f48131a
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.radio2.RadioViewModel.access$getMInternalRecentsLiveResult(r2)
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                r1 = 0
                r3.<init>(r0, r1, r4)
                r2.postValue(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio2.RadioViewModel$fetchRadioRecentlyPlayed$1", f = "RadioViewModel.kt", l = {218}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48133b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio2.RadioViewModel f48134c;

        public c(com.apple.android.music.radio2.RadioViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.radio2.RadioViewModel.c> r2) {
                r0 = this;
                r0.f48134c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.radio2.RadioViewModel$c r0 = new com.apple.android.music.radio2.RadioViewModel$c
                com.apple.android.music.radio2.RadioViewModel r1 = r1.f48134c
                r0.<init>(r1, r3)
                r0.f48133b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.radio2.RadioViewModel$c r0 = (com.apple.android.music.radio2.RadioViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f48132a
                com.apple.android.music.radio2.RadioViewModel r2 = r4.f48134c
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 != r3) goto L13
                java.lang.Object r4 = r4.f48133b
                Nj.G r4 = (Nj.G) r4
                p020ai.r.b(r5)
                goto L33
            L13:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1b:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.f48133b
                Nj.G r5 = (Nj.G) r5
                w9.a r1 = com.apple.android.music.radio2.RadioViewModel.access$getMMediaApi(r2)
                r4.f48133b = r5
                r4.f48132a = r3
                bi.y r5 = p042bi.y.f36259a
                java.lang.Object r5 = r1.d(r5, r4)
                if (r5 != r0) goto L33
                return r0
            L33:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
                r4 = 0
                if (r5 == 0) goto L4d
                com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r5.getData()
                if (r0 == 0) goto L4d
                androidx.lifecycle.MutableLiveData r5 = com.apple.android.music.radio2.RadioViewModel.access$getMInternalRecentsLiveResult(r2)
                com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.SUCCESS
                r1.<init>(r2, r0, r4)
                r5.postValue(r1)
                goto L7c
            L4d:
                java.lang.Exception r0 = new java.lang.Exception
                if (r5 == 0) goto L56
                com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getData()
                goto L57
            L56:
                r5 = r4
            L57:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = "Null response for Radio recently played stations. Server response: "
                r1.<init>(r3)
                r1.append(r5)
                java.lang.String r5 = r1.toString()
                r0.<init>(r5)
                com.apple.android.music.radio2.RadioViewModel.access$getTAG$cp()
                r0.getMessage()
                androidx.lifecycle.MutableLiveData r5 = com.apple.android.music.radio2.RadioViewModel.access$getMInternalRecentsLiveResult(r2)
                com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.FAIL
                r1.<init>(r2, r4, r0)
                r5.postValue(r1)
            L7c:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio2.RadioViewModel f48135a;

        public d(com.apple.android.music.radio2.RadioViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f48135a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.radio2.RadioViewModel.access$getTAG$cp()
                com.apple.android.music.radio2.RadioViewModel r2 = r2.f48135a
                androidx.lifecycle.MutableLiveData r2 = r2.getPersonalGenreStationItemResult()
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                r1 = 0
                r3.<init>(r0, r1, r4)
                r2.postValue(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio2.RadioViewModel$getGenreStationId$1", f = "RadioViewModel.kt", l = {528}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.HashMap f48136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48137b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48138c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio2.RadioViewModel f48139d;

        public e(java.lang.String r1, com.apple.android.music.radio2.RadioViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.radio2.RadioViewModel.e> r3) {
                r0 = this;
                r0.f48138c = r1
                r0.f48139d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.radio2.RadioViewModel$e r2 = new com.apple.android.music.radio2.RadioViewModel$e
                java.lang.String r0 = r1.f48138c
                com.apple.android.music.radio2.RadioViewModel r1 = r1.f48139d
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.radio2.RadioViewModel$e r0 = (com.apple.android.music.radio2.RadioViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f48137b
                com.apple.android.music.radio2.RadioViewModel r2 = r8.f48139d
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 != r3) goto L11
                java.util.HashMap r8 = r8.f48136a
                p020ai.r.b(r9)
                goto L6b
            L11:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L19:
                p020ai.r.b(r9)
                java.lang.String r9 = r8.f48138c
                android.net.Uri r9 = android.net.Uri.parse(r9)
                java.util.HashMap r1 = new java.util.HashMap
                r1.<init>()
                java.util.Set r4 = r9.getQueryParameterNames()
                java.util.Iterator r4 = r4.iterator()
            L2f:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto L54
                java.lang.Object r5 = r4.next()
                java.lang.String r5 = (java.lang.String) r5
                java.lang.String r6 = "filter["
                java.lang.String r7 = "]"
                java.lang.String r6 = F9.j.c(r6, r5, r7)
                java.lang.String r7 = r9.getQueryParameter(r5)
                if (r7 == 0) goto L2f
                java.lang.String r5 = r9.getQueryParameter(r5)
                kotlin.jvm.internal.l.d(r5)
                r1.put(r6, r5)
                goto L2f
            L54:
                java.lang.String r9 = "with"
                java.lang.String r4 = "broadcastStations"
                r1.put(r9, r4)
                w9.a r9 = com.apple.android.music.radio2.RadioViewModel.access$getMMediaApi(r2)
                r8.f48136a = r1
                r8.f48137b = r3
                java.lang.Object r9 = r9.n0(r1, r8)
                if (r9 != r0) goto L6a
                return r0
            L6a:
                r8 = r1
            L6b:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r9 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r9
                r0 = 0
                if (r9 == 0) goto L7d
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r9.getData()
                if (r1 == 0) goto L7d
                java.lang.Object r1 = p042bi.n.Q(r1)
                com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
                goto L7e
            L7d:
                r1 = r0
            L7e:
                com.apple.android.music.radio2.RadioViewModel.access$getTAG$cp()
                if (r9 == 0) goto L86
                r9.getData()
            L86:
                java.util.Objects.toString(r1)
                java.util.Objects.toString(r8)
                if (r1 == 0) goto L9c
                androidx.lifecycle.MutableLiveData r8 = r2.getPersonalGenreStationItemResult()
                com.apple.android.music.common.T0 r9 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.SUCCESS
                r9.<init>(r2, r1, r0)
                r8.postValue(r9)
            L9c:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio2.RadioViewModel f48140a;

        public f(com.apple.android.music.radio2.RadioViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f48140a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.radio2.RadioViewModel.access$getTAG$cp()
                com.apple.android.music.radio2.RadioViewModel r2 = r2.f48140a
                androidx.lifecycle.MutableLiveData r2 = r2.getPersonalGenreStationItemResult()
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                r1 = 0
                r3.<init>(r0, r1, r4)
                r2.postValue(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio2.RadioViewModel$getPersonalStationItem$1", f = "RadioViewModel.kt", l = {498}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio2.RadioViewModel f48143c;

        public g(java.lang.String r1, com.apple.android.music.radio2.RadioViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.radio2.RadioViewModel.g> r3) {
                r0 = this;
                r0.f48142b = r1
                r0.f48143c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.radio2.RadioViewModel$g r2 = new com.apple.android.music.radio2.RadioViewModel$g
                java.lang.String r0 = r1.f48142b
                com.apple.android.music.radio2.RadioViewModel r1 = r1.f48143c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.radio2.RadioViewModel$g r0 = (com.apple.android.music.radio2.RadioViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f48141a
                com.apple.android.music.radio2.RadioViewModel r2 = r5.f48143c
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r6)
                goto L4a
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                p020ai.r.b(r6)
                java.util.HashMap r6 = new java.util.HashMap
                r6.<init>()
                java.lang.String r1 = r5.f48142b
                boolean r4 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.c(r1)
                if (r4 == 0) goto L34
                android.net.Uri r1 = android.net.Uri.parse(r1)
                java.lang.String r1 = r1.getLastPathSegment()
                java.lang.String r1 = java.lang.String.valueOf(r1)
                goto L36
            L34:
                java.lang.String r1 = "personal"
            L36:
                java.lang.String r4 = "filter[identity]"
                r6.put(r4, r1)
                w9.a r1 = com.apple.android.music.radio2.RadioViewModel.access$getMMediaApi(r2)
                r5.f48141a = r3
                java.lang.String r3 = "stations"
                java.lang.Object r6 = r1.G(r3, r6, r5)
                if (r6 != r0) goto L4a
                return r0
            L4a:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r6
                if (r6 == 0) goto L74
                com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r6.getData()
                if (r5 == 0) goto L74
                java.lang.Object r5 = p042bi.n.S(r5)
                com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
                if (r5 == 0) goto L74
                com.apple.android.music.radio2.RadioViewModel.access$getTAG$cp()
                r5.getId()
                r5.getTitle()
                androidx.lifecycle.MutableLiveData r6 = r2.getPersonalGenreStationItemResult()
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
                r2 = 0
                r0.<init>(r1, r5, r2)
                r6.postValue(r0)
            L74:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio2.RadioViewModel f48144a;

        public h(com.apple.android.music.radio2.RadioViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f48144a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.radio2.RadioViewModel.access$getTAG$cp()
                boolean r3 = r4 instanceof java.net.SocketTimeoutException
                r0 = 0
                com.apple.android.music.radio2.RadioViewModel r2 = r2.f48144a
                if (r3 != 0) goto L4a
                java.lang.Throwable r3 = r4.getCause()
                boolean r3 = r3 instanceof java.net.SocketTimeoutException
                if (r3 == 0) goto L13
                goto L4a
            L13:
                boolean r3 = r4 instanceof android.accounts.NetworkErrorException
                if (r3 != 0) goto L3b
                java.lang.Throwable r3 = r4.getCause()
                boolean r3 = r3 instanceof android.accounts.NetworkErrorException
                if (r3 != 0) goto L3b
                boolean r3 = r4 instanceof java.net.ConnectException
                if (r3 != 0) goto L3b
                java.lang.Throwable r3 = r4.getCause()
                boolean r3 = r3 instanceof java.net.ConnectException
                if (r3 == 0) goto L2c
                goto L3b
            L2c:
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.radio2.RadioViewModel.access$getMInternalGroupingsLiveResult(r2)
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
                r3.<init>(r1, r0, r4)
                r2.postValue(r3)
                return
            L3b:
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.radio2.RadioViewModel.access$getMInternalGroupingsLiveResult(r2)
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.NETWORK_FAIL
                r3.<init>(r1, r0, r4)
                r2.postValue(r3)
                return
            L4a:
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.radio2.RadioViewModel.access$getMInternalGroupingsLiveResult(r2)
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL_RETRY_SUGGESTED
                r3.<init>(r1, r0, r4)
                r2.postValue(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio2.RadioViewModel$loadRadioGroupings$1", f = "RadioViewModel.kt", l = {186}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f48145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio2.RadioViewModel f48147c;

        public i(com.apple.android.music.radio2.RadioViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.radio2.RadioViewModel.i> r2) {
                r0 = this;
                r0.f48147c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.radio2.RadioViewModel$i r1 = new com.apple.android.music.radio2.RadioViewModel$i
                com.apple.android.music.radio2.RadioViewModel r0 = r0.f48147c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.radio2.RadioViewModel$i r0 = (com.apple.android.music.radio2.RadioViewModel.i) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f48146b
                com.apple.android.music.radio2.RadioViewModel r2 = r12.f48147c
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 != r3) goto L13
                java.lang.String r12 = r12.f48145a
                p020ai.r.b(r13)
                r7 = r12
                goto L8f
            L13:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1b:
                p020ai.r.b(r13)
                com.apple.android.music.common.Q0 r13 = com.apple.android.music.radio2.RadioViewModel.access$getMStateInterpreter(r2)
                r13.getClass()
                Qb.a r13 = Qb.a.f15781a
                r13.getClass()
                boolean r13 = Qb.a.h()
                if (r13 == 0) goto L33
                java.lang.String r13 = "subscriber"
                goto L35
            L33:
                java.lang.String r13 = "nonsubscriber"
            L35:
                com.apple.android.music.radio2.RadioViewModel.access$getTAG$cp()
                com.apple.android.music.common.Q0 r1 = com.apple.android.music.radio2.RadioViewModel.access$getMStateInterpreter(r2)
                r1.getClass()
                Qb.a.h()
                w9.a r1 = com.apple.android.music.radio2.RadioViewModel.access$getMMediaApi(r2)
                kotlin.Pair r4 = new kotlin.Pair
                java.lang.String r5 = "name"
                java.lang.String r6 = "radio"
                r4.<init>(r5, r6)
                kotlin.Pair r5 = new kotlin.Pair
                java.lang.String r6 = "platform"
                java.lang.String r7 = "android"
                r5.<init>(r6, r7)
                kotlin.Pair r6 = new kotlin.Pair
                java.lang.String r7 = "tabs"
                r6.<init>(r7, r13)
                kotlin.Pair r7 = new kotlin.Pair
                java.lang.String r8 = "extend[stations]"
                java.lang.String r9 = "editorialArtwork"
                r7.<init>(r8, r9)
                kotlin.Pair r8 = new kotlin.Pair
                java.lang.String r9 = "include[stations]"
                java.lang.String r10 = "events"
                r8.<init>(r9, r10)
                kotlin.Pair r9 = new kotlin.Pair
                java.lang.String r10 = "art[station-events:url]"
                java.lang.String r11 = "c"
                r9.<init>(r10, r11)
                kotlin.Pair[] r4 = new kotlin.Pair[]{r4, r5, r6, r7, r8, r9}
                java.util.Map r4 = p042bi.H.s(r4)
                r12.f48145a = r13
                r12.f48146b = r3
                java.lang.Object r12 = r1.i0(r4, r12)
                if (r12 != r0) goto L8d
                return r0
            L8d:
                r7 = r13
                r13 = r12
            L8f:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r13
                com.apple.android.music.groupings.a$a r12 = com.apple.android.music.groupings.a.f43278a
                if (r13 == 0) goto La3
                com.apple.android.music.mediaapi.models.MediaEntity[] r13 = r13.getData()
                if (r13 == 0) goto La3
                java.lang.Object r13 = p042bi.n.S(r13)
                com.apple.android.music.mediaapi.models.MediaEntity r13 = (com.apple.android.music.mediaapi.models.MediaEntity) r13
            La1:
                r3 = r13
                goto La5
            La3:
                r13 = 0
                goto La1
            La5:
                com.apple.android.music.radio2.z r4 = new com.apple.android.music.radio2.z
                r4.<init>()
                androidx.lifecycle.MutableLiveData r5 = com.apple.android.music.radio2.RadioViewModel.access$getMInternalGroupingsLiveResult(r2)
                androidx.lifecycle.MutableLiveData r6 = com.apple.android.music.radio2.RadioViewModel.access$getMInternalPageIdResult$p(r2)
                r12.getClass()
                java.lang.String r8 = "Radio"
                com.apple.android.music.groupings.a.C0516a.a(r3, r4, r5, r6, r7, r8)
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j<T> implements java.util.Comparator {
        @Override // java.util.Comparator
        public final int compare(T r4, T r5) {
                r3 = this;
                com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
                boolean r3 = r4 instanceof com.apple.android.music.mediaapi.models.StationEvent
                r0 = 0
                if (r3 == 0) goto La
                com.apple.android.music.mediaapi.models.StationEvent r4 = (com.apple.android.music.mediaapi.models.StationEvent) r4
                goto Lb
            La:
                r4 = r0
            Lb:
                r1 = -1
                if (r4 == 0) goto L1a
                java.util.Date r3 = r4.getStartTime()
                if (r3 == 0) goto L1a
                long r3 = r3.getTime()
                goto L1b
            L1a:
                r3 = r1
            L1b:
                java.lang.Long r3 = java.lang.Long.valueOf(r3)
                com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
                boolean r4 = r5 instanceof com.apple.android.music.mediaapi.models.StationEvent
                if (r4 == 0) goto L28
                r0 = r5
                com.apple.android.music.mediaapi.models.StationEvent r0 = (com.apple.android.music.mediaapi.models.StationEvent) r0
            L28:
                if (r0 == 0) goto L34
                java.util.Date r4 = r0.getStartTime()
                if (r4 == 0) goto L34
                long r1 = r4.getTime()
            L34:
                java.lang.Long r4 = java.lang.Long.valueOf(r1)
                int r3 = com.apple.android.music.library3.librarypin.o.g(r3, r4)
                return r3
        }
    }

    static {
            com.apple.android.music.radio2.RadioViewModel$a r0 = new com.apple.android.music.radio2.RadioViewModel$a
            r0.<init>()
            com.apple.android.music.radio2.RadioViewModel.Companion = r0
            return
    }

    public RadioViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            Sa.f r2 = new Sa.f
            r0 = 3
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mStateInterpreter$delegate = r2
            Ck.p r2 = new Ck.p
            r0 = 5
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mMediaApi$delegate = r2
            Sa.g r2 = new Sa.g
            r0 = 3
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mCipEligibleLiveData$delegate = r2
            Sa.h r2 = new Sa.h
            r0 = 4
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mEpoxyBundle$delegate = r2
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r1.mMultiplyStationIdToShowsMap = r2
            com.apple.android.music.radio2.y r2 = new com.apple.android.music.radio2.y
            r2.<init>(r1)
            r1.mInternalGroupingsObs = r2
            Ba.J r2 = new Ba.J
            r0 = 6
            r2.<init>(r1, r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mInternalGroupingsLiveResult$delegate = r2
            Ba.K r2 = new Ba.K
            r0 = 4
            r2.<init>(r1, r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mInternalRecentsLiveResult$delegate = r2
            G5.h r2 = new G5.h
            r0 = 4
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mInternalBannerResult$delegate = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.mInternalPageIdResult = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.mInternalGenreStationItemResult = r2
            Sa.d r2 = new Sa.d
            r0 = 4
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mCompDisposableDelegate = r2
            return
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData a() {
            androidx.lifecycle.MutableLiveData r0 = mInternalBannerResult_delegate$lambda$9()
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getMInternalGroupingsLiveResult(com.apple.android.music.radio2.RadioViewModel r0) {
            androidx.lifecycle.MutableLiveData r0 = r0.getMInternalGroupingsLiveResult()
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getMInternalPageIdResult$p(com.apple.android.music.radio2.RadioViewModel r0) {
            androidx.lifecycle.MutableLiveData<X8.o0> r0 = r0.mInternalPageIdResult
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getMInternalRecentsLiveResult(com.apple.android.music.radio2.RadioViewModel r0) {
            androidx.lifecycle.MutableLiveData r0 = r0.getMInternalRecentsLiveResult()
            return r0
    }

    public static final /* synthetic */ p455w9.InterfaceC6589a access$getMMediaApi(com.apple.android.music.radio2.RadioViewModel r0) {
            w9.a r0 = r0.getMMediaApi()
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.common.Q0 access$getMStateInterpreter(com.apple.android.music.radio2.RadioViewModel r0) {
            com.apple.android.music.common.Q0 r0 = r0.getMStateInterpreter()
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.radio2.RadioViewModel.TAG
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData b(com.apple.android.music.radio2.RadioViewModel r0) {
            androidx.lifecycle.MutableLiveData r0 = mInternalGroupingsLiveResult_delegate$lambda$6(r0)
            return r0
    }

    private final void buildMultiplyRadioShowsMap(java.util.List<? extends com.apple.android.music.mediaapi.models.EditorialElement> r6) {
            r5 = this;
            if (r6 == 0) goto La4
            java.util.Iterator r6 = r6.iterator()
        L6:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto La4
            java.lang.Object r0 = r6.next()
            com.apple.android.music.mediaapi.models.EditorialElement r0 = (com.apple.android.music.mediaapi.models.EditorialElement) r0
            java.lang.String r1 = r0.getKind()
            if (r1 == 0) goto L21
            int r1 = java.lang.Integer.parseInt(r1)
            r2 = 488(0x1e8, float:6.84E-43)
            if (r1 != r2) goto L21
            goto L2f
        L21:
            java.lang.String r1 = r0.getKind()
            if (r1 == 0) goto L6
            int r1 = java.lang.Integer.parseInt(r1)
            r2 = 316(0x13c, float:4.43E-43)
            if (r1 != r2) goto L6
        L2f:
            java.util.Map r6 = r0.getRelationships()
            if (r6 == 0) goto La4
            java.lang.String r0 = "children"
            java.lang.Object r6 = r6.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = (com.apple.android.music.mediaapi.models.internals.Relationship) r6
            if (r6 == 0) goto La4
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getEntities()
            if (r6 == 0) goto La4
            int r0 = r6.length
            r1 = 0
        L47:
            if (r1 >= r0) goto La4
            r2 = r6[r1]
            java.lang.String r3 = r2.getKind()
            if (r3 == 0) goto L5a
            int r3 = java.lang.Integer.parseInt(r3)
            r4 = 489(0x1e9, float:6.85E-43)
            if (r3 != r4) goto L5a
            goto L68
        L5a:
            java.lang.String r3 = r2.getKind()
            if (r3 == 0) goto La1
            int r3 = java.lang.Integer.parseInt(r3)
            r4 = 383(0x17f, float:5.37E-43)
            if (r3 != r4) goto La1
        L68:
            java.util.Map r2 = r2.getRelationships()
            if (r2 == 0) goto La1
            java.lang.String r3 = "contents"
            java.lang.Object r2 = r2.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto La1
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto La1
            java.lang.Object r2 = p042bi.n.S(r2)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            if (r2 == 0) goto La1
            java.util.Map r3 = r2.getRelationships()
            if (r3 == 0) goto La1
            java.lang.String r4 = "events"
            java.lang.Object r3 = r3.get(r4)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            if (r3 == 0) goto La1
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getEntities()
            if (r3 == 0) goto La1
            java.util.Map<java.lang.String, com.apple.android.music.utils.z0<java.lang.Long, com.apple.android.music.mediaapi.models.StationEvent>> r4 = r5.mMultiplyStationIdToShowsMap
            r5.populateShowsForStation(r2, r3, r4)
        La1:
            int r1 = r1 + 1
            goto L47
        La4:
            return
    }

    public static /* synthetic */ Ah.a c() {
            Ah.a r0 = mCompDisposableDelegate$lambda$10()
            return r0
    }

    public static /* synthetic */ Ah.b d(com.apple.android.music.radio2.RadioViewModel r0) {
            Ah.b r0 = refreshForBanner$lambda$30(r0)
            return r0
    }

    public static /* synthetic */ void e(com.apple.android.music.radio2.RadioViewModel r0, com.apple.android.music.common.T0 r1) {
            mInternalGroupingsObs$lambda$4(r0, r1)
            return
    }

    public static /* synthetic */ androidx.lifecycle.H f() {
            androidx.lifecycle.H r0 = mCipEligibleLiveData_delegate$lambda$2()
            return r0
    }

    public static /* synthetic */ p455w9.InterfaceC6589a g() {
            w9.a r0 = mMediaApi_delegate$lambda$1()
            return r0
    }

    private final androidx.lifecycle.H<java.lang.String> getMCipEligibleLiveData() {
            r0 = this;
            ai.k r0 = r0.mCipEligibleLiveData$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.H r0 = (androidx.lifecycle.H) r0
            return r0
    }

    private final Ah.a getMCompDisposable() {
            r0 = this;
            ai.k<Ah.a> r0 = r0.mCompDisposableDelegate
            java.lang.Object r0 = r0.getValue()
            Ah.a r0 = (Ah.a) r0
            return r0
    }

    private static java.lang.Object getMCompDisposable$delegate(com.apple.android.music.radio2.RadioViewModel r0) {
            ai.k<Ah.a> r0 = r0.mCompDisposableDelegate
            return r0
    }

    private final android.os.Bundle getMEpoxyBundle() {
            r0 = this;
            ai.k r0 = r0.mEpoxyBundle$delegate
            java.lang.Object r0 = r0.getValue()
            android.os.Bundle r0 = (android.os.Bundle) r0
            return r0
    }

    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<R7.a<com.apple.android.music.common.w0>>> getMInternalBannerResult() {
            r0 = this;
            ai.k r0 = r0.mInternalBannerResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.util.List<com.apple.android.music.mediaapi.models.EditorialElement>>> getMInternalGroupingsLiveResult() {
            r0 = this;
            ai.k r0 = r0.mInternalGroupingsLiveResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity[]>> getMInternalRecentsLiveResult() {
            r0 = this;
            ai.k r0 = r0.mInternalRecentsLiveResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    private final p455w9.InterfaceC6589a getMMediaApi() {
            r0 = this;
            ai.k r0 = r0.mMediaApi$delegate
            java.lang.Object r0 = r0.getValue()
            w9.a r0 = (p455w9.InterfaceC6589a) r0
            return r0
    }

    private final com.apple.android.music.common.Q0 getMStateInterpreter() {
            r0 = this;
            ai.k r0 = r0.mStateInterpreter$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.Q0 r0 = (com.apple.android.music.common.Q0) r0
            return r0
    }

    public static /* synthetic */ com.apple.android.music.common.Q0 h() {
            com.apple.android.music.common.Q0 r0 = mStateInterpreter_delegate$lambda$0()
            return r0
    }

    public static /* synthetic */ kotlin.Unit i(com.apple.android.music.radio2.RadioViewModel r0, androidx.lifecycle.C r1, java.lang.String r2) {
            kotlin.Unit r0 = refreshForBanner$lambda$26(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ android.os.Bundle j() {
            android.os.Bundle r0 = mEpoxyBundle_delegate$lambda$3()
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData k(com.apple.android.music.radio2.RadioViewModel r0) {
            androidx.lifecycle.MutableLiveData r0 = mInternalRecentsLiveResult_delegate$lambda$8(r0)
            return r0
    }

    private static final androidx.lifecycle.H mCipEligibleLiveData_delegate$lambda$2() {
            ja.a1 r0 = p202ja.a1.f60659a
            r0.getClass()
            Qj.g r0 = p202ja.a1.a()
            r1 = 3
            r2 = 0
            androidx.lifecycle.CoroutineLiveData r0 = androidx.lifecycle.C2916n.b(r0, r2, r1)
            return r0
    }

    private static final Ah.a mCompDisposableDelegate$lambda$10() {
            Ah.a r0 = new Ah.a
            r0.<init>()
            return r0
    }

    private static final android.os.Bundle mEpoxyBundle_delegate$lambda$3() {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            return r0
    }

    private static final androidx.lifecycle.MutableLiveData mInternalBannerResult_delegate$lambda$9() {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return r0
    }

    private static final androidx.lifecycle.MutableLiveData mInternalGroupingsLiveResult_delegate$lambda$6(com.apple.android.music.radio2.RadioViewModel r1) {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            androidx.lifecycle.K<com.apple.android.music.common.T0<java.util.List<com.apple.android.music.mediaapi.models.EditorialElement>>> r1 = r1.mInternalGroupingsObs
            r0.observeForever(r1)
            return r0
    }

    private static final void mInternalGroupingsObs$lambda$4(com.apple.android.music.radio2.RadioViewModel r2, com.apple.android.music.common.T0 r3) {
            java.lang.String r0 = "groupingsResult"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.SUCCESS
            com.apple.android.music.common.U0 r1 = r3.f40702a
            if (r1 != r0) goto L12
            T r3 = r3.f40704c
            java.util.List r3 = (java.util.List) r3
            r2.buildMultiplyRadioShowsMap(r3)
        L12:
            return
    }

    private static final androidx.lifecycle.MutableLiveData mInternalRecentsLiveResult_delegate$lambda$8(com.apple.android.music.radio2.RadioViewModel r1) {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.fetchRadioRecentlyPlayed()
            return r0
    }

    private static final p455w9.InterfaceC6589a mMediaApi_delegate$lambda$1() {
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r0 = r0.getMediaApiWithHTTPCache()
            return r0
    }

    private static final com.apple.android.music.common.Q0 mStateInterpreter_delegate$lambda$0() {
            com.apple.android.music.common.Q0 r0 = new com.apple.android.music.common.Q0
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.a()
            r0.<init>()
            return r0
    }

    private final void populateShowsForStation(com.apple.android.music.mediaapi.models.MediaEntity r11, com.apple.android.music.mediaapi.models.MediaEntity[] r12, java.util.Map<java.lang.String, com.apple.android.music.utils.C4187z0<java.lang.Long, com.apple.android.music.mediaapi.models.StationEvent>> r13) {
            r10 = this;
            int r10 = r12.length
            if (r10 != 0) goto L5
            goto L192
        L5:
            int r10 = r12.length
            r0 = 1
            if (r10 <= r0) goto L11
            com.apple.android.music.radio2.RadioViewModel$j r10 = new com.apple.android.music.radio2.RadioViewModel$j
            r10.<init>()
            p242la.C5335f0.H(r12, r10)
        L11:
            int r10 = r12.length
            r0 = 0
            r1 = r0
        L14:
            r2 = -1
            if (r1 >= r10) goto L21
            r3 = r12[r1]
            boolean r3 = r3 instanceof com.apple.android.music.mediaapi.models.StationEvent
            if (r3 == 0) goto L1e
            goto L22
        L1e:
            int r1 = r1 + 1
            goto L14
        L21:
            r1 = r2
        L22:
            int r10 = r12.length
            int r10 = r10 + r2
            if (r10 < 0) goto L34
        L26:
            int r3 = r10 + (-1)
            r4 = r12[r10]
            boolean r4 = r4 instanceof com.apple.android.music.mediaapi.models.StationEvent
            if (r4 == 0) goto L2f
            goto L35
        L2f:
            if (r3 >= 0) goto L32
            goto L34
        L32:
            r10 = r3
            goto L26
        L34:
            r10 = r2
        L35:
            if (r1 == r2) goto L193
            if (r10 == r2) goto L193
            r2 = r12[r1]
            boolean r3 = r2 instanceof com.apple.android.music.mediaapi.models.StationEvent
            r4 = 0
            if (r3 == 0) goto L43
            com.apple.android.music.mediaapi.models.StationEvent r2 = (com.apple.android.music.mediaapi.models.StationEvent) r2
            goto L44
        L43:
            r2 = r4
        L44:
            if (r2 == 0) goto L55
            java.util.Date r2 = r2.getStartTime()
            if (r2 == 0) goto L55
            long r2 = r2.getTime()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            goto L56
        L55:
            r2 = r4
        L56:
            r1 = r12[r1]
            boolean r3 = r1 instanceof com.apple.android.music.mediaapi.models.StationEvent
            if (r3 == 0) goto L5f
            com.apple.android.music.mediaapi.models.StationEvent r1 = (com.apple.android.music.mediaapi.models.StationEvent) r1
            goto L60
        L5f:
            r1 = r4
        L60:
            if (r1 == 0) goto L71
            java.util.Date r1 = r1.getEndTime()
            if (r1 == 0) goto L71
            long r5 = r1.getTime()
            java.lang.Long r1 = java.lang.Long.valueOf(r5)
            goto L72
        L71:
            r1 = r4
        L72:
            r3 = r12[r10]
            boolean r5 = r3 instanceof com.apple.android.music.mediaapi.models.StationEvent
            if (r5 == 0) goto L7b
            com.apple.android.music.mediaapi.models.StationEvent r3 = (com.apple.android.music.mediaapi.models.StationEvent) r3
            goto L7c
        L7b:
            r3 = r4
        L7c:
            if (r3 == 0) goto L8d
            java.util.Date r3 = r3.getStartTime()
            if (r3 == 0) goto L8d
            long r5 = r3.getTime()
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            goto L8e
        L8d:
            r3 = r4
        L8e:
            r10 = r12[r10]
            boolean r5 = r10 instanceof com.apple.android.music.mediaapi.models.StationEvent
            if (r5 == 0) goto L97
            com.apple.android.music.mediaapi.models.StationEvent r10 = (com.apple.android.music.mediaapi.models.StationEvent) r10
            goto L98
        L97:
            r10 = r4
        L98:
            if (r10 == 0) goto La9
            java.util.Date r10 = r10.getEndTime()
            if (r10 == 0) goto La9
            long r5 = r10.getTime()
            java.lang.Long r10 = java.lang.Long.valueOf(r5)
            goto Laa
        La9:
            r10 = r4
        Laa:
            if (r2 == 0) goto L187
            if (r1 == 0) goto L187
            if (r3 == 0) goto L187
            if (r10 == 0) goto L187
            java.lang.String r5 = r11.getId()
            java.lang.Object r5 = r13.get(r5)
            com.apple.android.music.utils.z0 r5 = (com.apple.android.music.utils.C4187z0) r5
            if (r5 == 0) goto L112
            java.util.TreeMap<B extends java.lang.Comparable<? super B>, com.apple.android.music.utils.z0$b<B extends java.lang.Comparable<? super B>, V>> r5 = r5.f51493a
            java.util.Map$Entry r5 = r5.firstEntry()
            if (r5 == 0) goto Lcd
            java.lang.Object r6 = r5.getKey()
            java.lang.Comparable r6 = (java.lang.Comparable) r6
            goto Lce
        Lcd:
            r6 = r4
        Lce:
            boolean r6 = kotlin.jvm.internal.l.c(r6, r2)
            if (r6 == 0) goto L112
            java.lang.Object r5 = r5.getValue()
            com.apple.android.music.utils.z0$b r5 = (com.apple.android.music.utils.C4187z0.b) r5
            java.lang.Comparable r5 = r5.f51494a
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L112
            java.lang.String r5 = r11.getId()
            java.lang.Object r5 = r13.get(r5)
            com.apple.android.music.utils.z0 r5 = (com.apple.android.music.utils.C4187z0) r5
            if (r5 == 0) goto L112
            java.util.TreeMap<B extends java.lang.Comparable<? super B>, com.apple.android.music.utils.z0$b<B extends java.lang.Comparable<? super B>, V>> r5 = r5.f51493a
            java.util.Map$Entry r5 = r5.lastEntry()
            if (r5 == 0) goto Lfc
            java.lang.Object r4 = r5.getKey()
            java.lang.Comparable r4 = (java.lang.Comparable) r4
        Lfc:
            boolean r4 = kotlin.jvm.internal.l.c(r4, r3)
            if (r4 == 0) goto L112
            java.lang.Object r4 = r5.getValue()
            com.apple.android.music.utils.z0$b r4 = (com.apple.android.music.utils.C4187z0.b) r4
            java.lang.Comparable r4 = r4.f51494a
            boolean r4 = r4.equals(r10)
            if (r4 == 0) goto L112
            goto L187
        L112:
            r11.getTitle()
            com.apple.android.music.utils.z0 r10 = new com.apple.android.music.utils.z0
            r10.<init>()
            java.lang.String r1 = r11.getId()
            kotlin.jvm.internal.l.d(r1)
            r13.put(r1, r10)
            int r13 = r12.length
        L125:
            if (r0 >= r13) goto L192
            r1 = r12[r0]
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.models.StationEvent
            if (r2 == 0) goto L184
            r2 = r1
            com.apple.android.music.mediaapi.models.StationEvent r2 = (com.apple.android.music.mediaapi.models.StationEvent) r2
            java.util.Date r3 = r2.getStartTime()
            java.util.Date r4 = r2.getEndTime()
            java.text.SimpleDateFormat r5 = new java.text.SimpleDateFormat
            java.util.Locale r6 = java.util.Locale.getDefault()
            java.lang.String r7 = "h:mm a"
            java.lang.String r6 = android.text.format.DateFormat.getBestDateTimePattern(r6, r7)
            r5.<init>(r6)
            if (r3 == 0) goto L178
            if (r4 == 0) goto L178
            long r6 = r3.getTime()
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            long r7 = r4.getTime()
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            java.util.TreeMap<B extends java.lang.Comparable<? super B>, com.apple.android.music.utils.z0$b<B extends java.lang.Comparable<? super B>, V>> r8 = r10.f51493a
            com.apple.android.music.utils.z0$b r9 = new com.apple.android.music.utils.z0$b
            r9.<init>(r7, r1)
            java.lang.Object r1 = r8.put(r6, r9)
            com.apple.android.music.utils.z0$b r1 = (com.apple.android.music.utils.C4187z0.b) r1
            r11.getId()
            r11.getTitle()
            r5.format(r3)
            r5.format(r4)
            r2.getTitle()
            goto L184
        L178:
            r11.getTitle()
            r2.getTitle()
            r5.format(r3)
            r5.format(r4)
        L184:
            int r0 = r0 + 1
            goto L125
        L187:
            if (r2 == 0) goto L192
            if (r1 == 0) goto L192
            if (r3 == 0) goto L192
            if (r10 == 0) goto L192
            r11.getTitle()
        L192:
            return
        L193:
            java.lang.Object r10 = p042bi.n.S(r12)
            java.util.Objects.toString(r10)
            return
    }

    private final void purgeSubscriptionUpsell() {
            r2 = this;
            androidx.lifecycle.MutableLiveData r0 = r2.getMInternalBannerResult()
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            if (r0 == 0) goto L29
            T r0 = r0.f40704c
            R7.a r0 = (R7.a) r0
            if (r0 == 0) goto L29
            int r1 = r0.getItemCount()
            if (r1 <= 0) goto L29
            r1 = 0
            int r0 = r0.f(r1)
            r1 = 1112(0x458, float:1.558E-42)
            if (r0 != r1) goto L29
            androidx.lifecycle.MutableLiveData r2 = r2.getMInternalBannerResult()
            r0 = 0
            r2.setValue(r0)
        L29:
            return
    }

    private static final kotlin.Unit refreshForBanner$lambda$26(com.apple.android.music.radio2.RadioViewModel r1, androidx.lifecycle.C r2, java.lang.String r3) {
            com.apple.android.music.utils.x r3 = com.apple.android.music.utils.C4153i.s()
            com.apple.android.music.utils.x r0 = com.apple.android.music.utils.EnumC4182x.CIP_CHECK_IN_PROGRESS
            if (r3 == r0) goto L12
            androidx.lifecycle.H r3 = r1.getMCipEligibleLiveData()
            r3.removeObservers(r2)
            r1.refreshForBanner(r2)
        L12:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final Ah.b refreshForBanner$lambda$30(com.apple.android.music.radio2.RadioViewModel r3) {
            Q7.n$a r0 = Q7.n.f15730a
            androidx.lifecycle.MutableLiveData r1 = r3.getMInternalBannerResult()
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.common.T0 r1 = (com.apple.android.music.common.T0) r1
            if (r1 == 0) goto L13
            T r1 = r1.f40704c
            R7.a r1 = (R7.a) r1
            goto L14
        L13:
            r1 = 0
        L14:
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            r0.getClass()
            Q7.n.a.a(r1, r2)
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = com.apple.android.music.radio2.w.f48228U
            androidx.lifecycle.MutableLiveData r1 = r3.getMInternalBannerResult()
            Ah.e r0 = Q7.n.a.d(r0, r1)
            Ah.a r3 = r3.getMCompDisposable()
            r3.c(r0)
            return r0
    }

    public final void fetchRadioRecentlyPlayed() {
            r4 = this;
            com.apple.android.music.common.Q0 r0 = r4.getMStateInterpreter()
            r0.getClass()
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L2e
            com.apple.android.music.radio2.RadioViewModel$b r0 = new com.apple.android.music.radio2.RadioViewModel$b
            r0.<init>(r4)
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r0 = r2.plus(r0)
            com.apple.android.music.radio2.RadioViewModel$c r2 = new com.apple.android.music.radio2.RadioViewModel$c
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r1, r0, r3, r2, r4)
            return
        L2e:
            com.apple.android.music.common.Q0 r4 = r4.getMStateInterpreter()
            r4.getClass()
            Qb.a.h()
            return
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<R7.a<com.apple.android.music.common.w0>>> getBannerLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData r0 = r0.getMInternalBannerResult()
            return r0
    }

    public final com.apple.android.music.mediaapi.models.StationEvent getCurrentlyPlayingShow(java.lang.String r4) {
            r3 = this;
            if (r4 == 0) goto L32
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r2 = "h:mm a"
            java.lang.String r1 = android.text.format.DateFormat.getBestDateTimePattern(r1, r2)
            r0.<init>(r1)
            java.util.Date r1 = new java.util.Date
            r1.<init>()
            r0.format(r1)
            java.util.Map<java.lang.String, com.apple.android.music.utils.z0<java.lang.Long, com.apple.android.music.mediaapi.models.StationEvent>> r3 = r3.mMultiplyStationIdToShowsMap
            java.lang.Object r3 = r3.get(r4)
            com.apple.android.music.utils.z0 r3 = (com.apple.android.music.utils.C4187z0) r3
            if (r3 == 0) goto L32
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            java.lang.Object r3 = r3.a(r4)
            com.apple.android.music.mediaapi.models.StationEvent r3 = (com.apple.android.music.mediaapi.models.StationEvent) r3
            return r3
        L32:
            r3 = 0
            return r3
    }

    public final void getGenreStationId(java.lang.String r5) {
            r4 = this;
            com.apple.android.music.radio2.RadioViewModel$d r0 = new com.apple.android.music.radio2.RadioViewModel$d
            r0.<init>(r4)
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r0 = r2.plus(r0)
            com.apple.android.music.radio2.RadioViewModel$e r2 = new com.apple.android.music.radio2.RadioViewModel$e
            r3 = 0
            r2.<init>(r5, r4, r3)
            r4 = 2
            Nj.C1699g.c(r1, r0, r3, r2, r4)
            return
    }

    public final java.lang.String getMediaApiDefaultDomain() {
            r0 = this;
            w9.a r0 = r0.getMMediaApi()
            java.lang.String r0 = r0.Z()
            return r0
    }

    public final java.util.Date getNextLiveRadioUpdateTime() {
            r0 = this;
            java.util.Date r0 = r0.nextLiveRadioUpdateTime
            return r0
    }

    public final androidx.lifecycle.H<X8.o0> getPageIdResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<X8.o0> r0 = r0.mInternalPageIdResult
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity>> getPersonalGenreStationItemResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r0.mInternalGenreStationItemResult
            return r0
    }

    public final void getPersonalStationItem(java.lang.String r5) {
            r4 = this;
            com.apple.android.music.radio2.RadioViewModel$f r0 = new com.apple.android.music.radio2.RadioViewModel$f
            r0.<init>(r4)
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r0 = r2.plus(r0)
            com.apple.android.music.radio2.RadioViewModel$g r2 = new com.apple.android.music.radio2.RadioViewModel$g
            r3 = 0
            r2.<init>(r5, r4, r3)
            r4 = 2
            Nj.C1699g.c(r1, r0, r3, r2, r4)
            return
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<java.util.List<com.apple.android.music.mediaapi.models.EditorialElement>>> getRadioGroupingsLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData r0 = r0.getMInternalGroupingsLiveResult()
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity[]>> getRadioRecentsLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData r0 = r0.getMInternalRecentsLiveResult()
            return r0
    }

    public final java.util.ArrayList<? extends com.apple.android.music.model.RadioShow> getUpcomingShows(java.lang.String r8) {
            r7 = this;
            r0 = 0
            if (r8 == 0) goto L7e
            java.util.Map<java.lang.String, com.apple.android.music.utils.z0<java.lang.Long, com.apple.android.music.mediaapi.models.StationEvent>> r7 = r7.mMultiplyStationIdToShowsMap
            java.lang.Object r7 = r7.get(r8)
            com.apple.android.music.utils.z0 r7 = (com.apple.android.music.utils.C4187z0) r7
            if (r7 == 0) goto L7e
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.TreeMap<B extends java.lang.Comparable<? super B>, com.apple.android.music.utils.z0$b<B extends java.lang.Comparable<? super B>, V>> r7 = r7.f51493a
            int r2 = r7.size()
            r1.<init>(r2)
            long r2 = java.lang.System.currentTimeMillis()
            java.util.Set r7 = r7.entrySet()
            java.lang.String r4 = "<get-entries>(...)"
            kotlin.jvm.internal.l.f(r7, r4)
            java.util.Iterator r7 = r7.iterator()
        L29:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L7d
            java.lang.Object r4 = r7.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            int r5 = r1.size()
            r6 = 12
            if (r5 >= r6) goto L7d
            java.lang.Object r5 = r4.getKey()
            java.lang.Number r5 = (java.lang.Number) r5
            long r5 = r5.longValue()
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 > 0) goto L5d
            java.lang.Object r5 = r4.getValue()
            com.apple.android.music.utils.z0$b r5 = (com.apple.android.music.utils.C4187z0.b) r5
            java.lang.Comparable r5 = r5.f51494a
            java.lang.Number r5 = (java.lang.Number) r5
            long r5 = r5.longValue()
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 < 0) goto L29
        L5d:
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.utils.z0$b r4 = (com.apple.android.music.utils.C4187z0.b) r4
            java.io.Serializable r4 = r4.f51495b
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            r5 = 1
            com.apple.android.music.model.CollectionItemView r4 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r4, r0, r5, r0)
            boolean r5 = r4 instanceof com.apple.android.music.model.RadioShow
            if (r5 == 0) goto L73
            com.apple.android.music.model.RadioShow r4 = (com.apple.android.music.model.RadioShow) r4
            goto L74
        L73:
            r4 = r0
        L74:
            if (r4 == 0) goto L29
            r1.add(r4)
            r4.setId(r8)
            goto L29
        L7d:
            return r1
        L7e:
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<java.util.List<com.apple.android.music.mediaapi.models.EditorialElement>>> loadRadioGroupings() {
            r5 = this;
            com.apple.android.music.radio2.RadioViewModel$h r0 = new com.apple.android.music.radio2.RadioViewModel$h
            r0.<init>(r5)
            u3.a r1 = androidx.lifecycle.c0.a(r5)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r0 = r2.plus(r0)
            com.apple.android.music.radio2.RadioViewModel$i r2 = new com.apple.android.music.radio2.RadioViewModel$i
            r3 = 0
            r2.<init>(r5, r3)
            r4 = 2
            Nj.C1699g.c(r1, r0, r3, r2, r4)
            androidx.lifecycle.H r5 = r5.getRadioGroupingsLiveResult()
            return r5
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r2 = this;
            super.onCleared()
            androidx.lifecycle.H r0 = r2.getRadioGroupingsLiveResult()
            androidx.lifecycle.K<com.apple.android.music.common.T0<java.util.List<com.apple.android.music.mediaapi.models.EditorialElement>>> r1 = r2.mInternalGroupingsObs
            r0.removeObserver(r1)
            ai.k<Ah.a> r0 = r2.mCompDisposableDelegate
            boolean r0 = r0.isInitialized()
            if (r0 == 0) goto L1b
            Ah.a r2 = r2.getMCompDisposable()
            r2.d()
        L1b:
            return
    }

    public final void onRestoreInstanceState(com.apple.android.music.radio2.RadioEpoxyController r3) {
            r2 = this;
            android.os.Bundle r0 = r2.getMEpoxyBundle()
            java.lang.String r1 = "saved_state_view_holders"
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L15
            if (r3 == 0) goto L15
            android.os.Bundle r2 = r2.getMEpoxyBundle()
            r3.onRestoreInstanceState(r2)
        L15:
            return
    }

    public final void onSaveInstanceState(com.apple.android.music.radio2.RadioEpoxyController r1) {
            r0 = this;
            if (r1 == 0) goto L9
            android.os.Bundle r0 = r0.getMEpoxyBundle()
            r1.onSaveInstanceState(r0)
        L9:
            return
    }

    public final void refreshForBanner(androidx.lifecycle.C r6) {
            r5 = this;
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.android.music.utils.x r0 = com.apple.android.music.utils.C4153i.s()
            com.apple.android.music.utils.x r1 = com.apple.android.music.utils.EnumC4182x.CIP_CHECK_IN_PROGRESS
            if (r0 != r1) goto L20
            androidx.lifecycle.H r0 = r5.getMCipEligibleLiveData()
            com.apple.android.music.common.e0 r1 = new com.apple.android.music.common.e0
            r2 = 2
            r1.<init>(r5, r2, r6)
            com.apple.android.music.radio2.RadioViewModel$sam$androidx_lifecycle_Observer$0 r5 = new com.apple.android.music.radio2.RadioViewModel$sam$androidx_lifecycle_Observer$0
            r5.<init>(r1)
            r0.observe(r6, r5)
            return
        L20:
            com.apple.android.music.utils.x r0 = com.apple.android.music.utils.C4153i.s()
            com.apple.android.music.utils.x r1 = com.apple.android.music.utils.EnumC4182x.NOT_CIP_ELIGIBLE
            r2 = 1
            r3 = 0
            if (r0 != r1) goto L2c
            r0 = r2
            goto L2d
        L2c:
            r0 = r3
        L2d:
            com.apple.android.music.common.Q0 r1 = r5.getMStateInterpreter()
            boolean r1 = r1.a()
            r4 = 0
            if (r1 == 0) goto L49
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            boolean r1 = Qb.a.i()
            if (r1 == 0) goto L90
            boolean r1 = Qb.a.j()
            if (r1 != 0) goto L90
        L49:
            if (r0 == 0) goto L90
            androidx.lifecycle.MutableLiveData r6 = r5.getMInternalBannerResult()
            java.lang.Object r6 = r6.getValue()
            com.apple.android.music.common.T0 r6 = (com.apple.android.music.common.T0) r6
            if (r6 == 0) goto L71
            T r6 = r6.f40704c
            R7.a r6 = (R7.a) r6
            if (r6 == 0) goto L71
            int r0 = r6.getItemCount()
            if (r0 <= 0) goto L6c
            int r6 = r6.f(r3)
            r0 = 1112(0x458, float:1.558E-42)
            if (r6 != r0) goto L6c
            goto L6d
        L6c:
            r2 = r3
        L6d:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r2)
        L71:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r6 = kotlin.jvm.internal.l.c(r4, r6)
            if (r6 != 0) goto L8f
            Q7.n$a r6 = Q7.n.f15730a
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = com.apple.android.music.radio2.w.f48228U
            androidx.lifecycle.MutableLiveData r1 = r5.getMInternalBannerResult()
            r6.getClass()
            Ah.e r6 = Q7.n.a.d(r0, r1)
            Ah.a r5 = r5.getMCompDisposable()
            r5.c(r6)
        L8f:
            return
        L90:
            r5.purgeSubscriptionUpsell()
            Aa.e r0 = new Aa.e
            r1 = 7
            r0.<init>(r5, r1)
            Q7.n$a r1 = Q7.n.f15730a
            com.apple.android.music.model.notifications.BannerTargetLocation r2 = com.apple.android.music.radio2.w.f48228U
            androidx.lifecycle.MutableLiveData r5 = r5.getMInternalBannerResult()
            java.lang.Object r5 = r5.getValue()
            com.apple.android.music.common.T0 r5 = (com.apple.android.music.common.T0) r5
            if (r5 == 0) goto Lae
            T r5 = r5.f40704c
            r4 = r5
            R7.a r4 = (R7.a) r4
        Lae:
            com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()
            r1.getClass()
            Q7.n.a.c(r2, r4, r0, r6, r5)
            return
    }

    public final void setNextLiveRadioUpdateTime(java.util.Date r1) {
            r0 = this;
            r0.nextLiveRadioUpdateTime = r1
            return
    }
}
