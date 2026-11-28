package com.apple.android.music.room.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 8*\u0004\b\u0000\u0010\u000120\u0012\u0004\u0012\u00028\u0000\u0012&\u0012$\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005\u0018\u00010\u00030\u00022\u00020\b:\u00019B\u001d\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JA\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00028\u00002(\u0010\u0013\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0015¢\u0006\u0004\b\u001e\u0010\u001dJ\u001b\u0010\"\u001a\u00020\u000f2\n\u0010!\u001a\u00060\u001fj\u0002` H\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0004¢\u0006\u0004\b$\u0010\u0011J\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u0004H\u0004¢\u0006\u0004\b&\u0010'R \u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103RF\u00106\u001a2\u0012\u0004\u0012\u00028\u0000\u0012&\u0012$\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005\u0018\u00010\u0003\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006:"}, d2 = {"Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;", "T", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "Lya/l;", "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "mViewModel", "Lya/k;", "mAccumulatorFactory", "<init>", "(Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;Lya/k;)V", "", "rebuildModels", "()V", "data1", "data2", "setData", "(Ljava/lang/Object;Ljava/util/Map;)V", "Lcom/apple/android/music/player/a;", "state", "setPlaybackState", "(Lcom/apple/android/music/player/a;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "exception", "onExceptionSwallowed", "(Ljava/lang/RuntimeException;)V", "listenToMediaLibraryState", "pageTitle", "buildTitleModel", "(Ljava/lang/String;)V", "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "getMViewModel", "()Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "Lya/k;", "Lcom/airbnb/epoxy/M;", "mVisibilityTracker", "Lcom/airbnb/epoxy/M;", "LAh/a;", "mCompDisposable$delegate", "Lai/k;", "getMCompDisposable", "()LAh/a;", "mCompDisposable", "Lkotlin/Pair;", "mCurrentData", "Lkotlin/Pair;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseMediaApiRoomEpoxyController<T> extends com.airbnb.epoxy.Typed2EpoxyController<T, java.util.Map<java.lang.String, ? extends java.util.List<? extends com.apple.android.music.utils.C4175t0<? extends java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>>> implements ya.l {
    public static final int $stable = 8;
    public static final com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController.a Companion = null;
    private static final java.lang.String TAG = "BaseMediaApiRoomEpoxyController";
    private final ya.k mAccumulatorFactory;
    private final p020ai.k mCompDisposable$delegate;
    private kotlin.Pair<? extends T, ? extends java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>>> mCurrentData;
    private final com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel<T> mViewModel;
    private final com.airbnb.epoxy.M mVisibilityTracker;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.airbnb.epoxy.AbstractC3245w.b {
        @Override // com.airbnb.epoxy.AbstractC3245w.b
        public final int b(int r1, int r2, int r3) {
                r0 = this;
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Sh.a<com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f48626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController<T> f48627c;

        public c(com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController<T> r1) {
                r0 = this;
                r0.f48627c = r1
                r0.<init>()
                return
        }

        @Override // p522zh.k
        public final void b() {
                r0 = this;
                boolean r0 = r0.f48626b
                if (r0 != 0) goto L7
                com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController.access$getTAG$cp()
            L7:
                return
        }

        @Override // p522zh.k
        public final void c(java.lang.Object r2) {
                r1 = this;
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState) r2
                java.lang.String r0 = "state"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
                if (r2 != r0) goto L1d
                r2 = 1
                r1.f48626b = r2
                com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController.access$getTAG$cp()
                com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController<T> r2 = r1.f48627c
                com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel r2 = r2.getMViewModel()
                r2.reload()
                r1.dispose()
            L1d:
                return
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController.access$getTAG$cp()
                r1.getMessage()
                return
        }
    }

    static {
            com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController$a r0 = new com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController$a
            r0.<init>()
            com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController.Companion = r0
            return
    }

    public BaseMediaApiRoomEpoxyController(com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel<T> r2, ya.k r3) {
            r1 = this;
            java.lang.String r0 = "mViewModel"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "mAccumulatorFactory"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.mViewModel = r2
            r1.mAccumulatorFactory = r3
            c8.c r2 = new c8.c
            r2.<init>()
            c8.b r3 = new c8.b
            r3.<init>(r2)
            r1.mVisibilityTracker = r3
            L0.p r2 = new L0.p
            r3 = 7
            r2.<init>(r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.mCompDisposable$delegate = r2
            return
    }

    public static /* synthetic */ void a(java.lang.Boolean r0) {
            listenToMediaLibraryState$lambda$2(r0)
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController.TAG
            return r0
    }

    public static /* synthetic */ Ah.a b() {
            Ah.a r0 = mCompDisposable_delegate$lambda$0()
            return r0
    }

    private final Ah.a getMCompDisposable() {
            r0 = this;
            ai.k r0 = r0.mCompDisposable$delegate
            java.lang.Object r0 = r0.getValue()
            Ah.a r0 = (Ah.a) r0
            return r0
    }

    private static final void listenToMediaLibraryState$lambda$2(java.lang.Boolean r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    private static final Ah.a mCompDisposable_delegate$lambda$0() {
            Ah.a r0 = new Ah.a
            r0.<init>()
            return r0
    }

    private final void rebuildModels() {
            r2 = this;
            kotlin.Pair<? extends T, ? extends java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>>> r0 = r2.mCurrentData
            if (r0 == 0) goto L11
            java.lang.Object r1 = r0.component1()
            java.lang.Object r0 = r0.component2()
            java.util.Map r0 = (java.util.Map) r0
            r2.setData2(r1, r0)
        L11:
            return
    }

    public final void buildTitleModel(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "pageTitle"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.f1 r0 = new com.apple.android.music.f1
            r0.<init>()
            r1 = 1
            java.lang.CharSequence[] r1 = new java.lang.CharSequence[r1]
            r2 = 0
            r1[r2] = r4
            java.lang.String r2 = "pageTitle:"
            r0.q(r2, r1)
            r0.t()
            r0.f43098k = r4
            com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController$b r4 = new com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController$b
            r4.<init>()
            r0.f37599h = r4
            r3.add(r0)
            return
    }

    public final com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel<T> getMViewModel() {
            r0 = this;
            com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel<T> r0 = r0.mViewModel
            return r0
    }

    public final void listenToMediaLibraryState() {
            r4 = this;
            Ah.a r0 = r4.getMCompDisposable()
            r0.d()
            com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController$c r0 = new com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController$c
            r0.<init>(r4)
            r1 = 0
            Kh.o r0 = F9.o.l(r1, r0)
            C3.k r1 = new C3.k
            r1.<init>()
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            java.lang.String r3 = com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController.TAG
            r3.getClass()
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            Hh.i r0 = r0.j(r1, r2)
            Ah.a r4 = r4.getMCompDisposable()
            r4.c(r0)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            ya.k r0 = r1.mAccumulatorFactory
            ya.k$a r0 = r0.f85151e
            r1.removeModelBuildListener(r0)
            r1.addModelBuildListener(r0)
            com.airbnb.epoxy.M r0 = r1.mVisibilityTracker
            r0.c(r2)
            com.airbnb.epoxy.M r1 = r1.mVisibilityTracker
            r1.a(r2)
            androidx.recyclerview.widget.RecyclerView$n r1 = r2.getLayoutManager()
            boolean r2 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r2 == 0) goto L24
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            goto L25
        L24:
            r1 = 0
        L25:
            if (r1 == 0) goto L2a
            r2 = 1
            r1.f33095b0 = r2
        L2a:
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            Ah.a r0 = r1.getMCompDisposable()
            r0.d()
            ya.k r0 = r1.mAccumulatorFactory
            ya.k$a r0 = r0.f85151e
            r1.removeModelBuildListener(r0)
            com.airbnb.epoxy.M r1 = r1.mVisibilityTracker
            r1.c(r2)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onExceptionSwallowed(java.lang.RuntimeException r2) {
            r1 = this;
            java.lang.String r0 = "exception"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onExceptionSwallowed(r2)
            return
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void setData(java.lang.Object r1, java.util.Map<java.lang.String, ? extends java.util.List<? extends com.apple.android.music.utils.C4175t0<? extends java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r2) {
            r0 = this;
            java.util.Map r2 = (java.util.Map) r2
            r0.setData2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: setData, reason: avoid collision after fix types in other method */
    public void setData2(T r2, java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r3) {
            r1 = this;
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r2, r3)
            r1.mCurrentData = r0
            super.setData(r2, r3)
            return
    }

    @Override // ya.l
    public void setPlaybackState(com.apple.android.music.player.C3882a r3) {
            r2 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r3, r0)
            ya.k r0 = r2.mAccumulatorFactory
            r0.getClass()
            com.apple.android.music.player.a r1 = r0.f85152f
            r0.f85152f = r3
            boolean r3 = r3.e(r1)
            if (r3 == 0) goto L17
            r2.rebuildModels()
        L17:
            return
    }
}
