package com.apple.android.music.room.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002@AB)\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0013\u0010\u0012J\u001b\u0010\u0017\u001a\u00020\u00102\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\u00102\u0010\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a0\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010!\u001a\u0006\u0012\u0002\b\u00030\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0010¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105RD\u00109\u001a$\u0012\u0004\u0012\u00020\n\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u000108070\u0019\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006B"}, d2 = {"Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;", "Lcom/airbnb/epoxy/paging/PagedListEpoxyController;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lya/l;", "Landroid/content/Context;", "ctx", "Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;", "viewModel", "Lya/t;", "mAccumulatorFactory", "", "pageTitle", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;Lya/t;Ljava/lang/String;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "exception", "onExceptionSwallowed", "(Ljava/lang/RuntimeException;)V", "", "Lcom/airbnb/epoxy/w;", "models", "addModels", "(Ljava/util/List;)V", "", "currentPosition", "item", "buildItemModel", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/airbnb/epoxy/w;", "LZ6/f;", "dataSource", "updateViewController", "(LZ6/f;)V", "Lcom/apple/android/music/player/a;", "state", "setPlaybackState", "(Lcom/apple/android/music/player/a;)V", "requestModelsVisibilityCheck", "()V", "Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;", "Lya/t;", "Ljava/lang/String;", "Lcom/airbnb/epoxy/M;", "mVisibilityTracker", "Lcom/airbnb/epoxy/M;", "Lcom/apple/android/music/common/t0;", "mViewCtrl", "Lcom/apple/android/music/common/t0;", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "badgingMap", "Ljava/util/Map;", "getBadgingMap", "()Ljava/util/Map;", "setBadgingMap", "(Ljava/util/Map;)V", "Companion", "a", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaginatedPathRoomEpoxyController extends com.airbnb.epoxy.paging.PagedListEpoxyController<com.apple.android.music.mediaapi.models.MediaEntity> implements ya.l {
    public static final int $stable = 8;
    public static final com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController.a Companion = null;
    private static final java.lang.String TAG = "PaginatedPathRoomEpoxyController";
    private java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> badgingMap;
    private final ya.t mAccumulatorFactory;
    private final com.apple.android.music.common.C3492t0 mViewCtrl;
    private final com.airbnb.epoxy.M mVisibilityTracker;
    private final java.lang.String pageTitle;
    private final com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel viewModel;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.airbnb.epoxy.X {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.airbnb.epoxy.AbstractC3235l f48628a;

        @Override // com.airbnb.epoxy.X
        public final void add(com.airbnb.epoxy.AbstractC3245w<?> r1) {
                r0 = this;
                com.airbnb.epoxy.l r1 = (com.airbnb.epoxy.AbstractC3235l) r1
                r0.f48628a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements com.airbnb.epoxy.AbstractC3245w.b {
        @Override // com.airbnb.epoxy.AbstractC3245w.b
        public final int b(int r1, int r2, int r3) {
                r0 = this;
                return r1
        }
    }

    static {
            com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController$a r0 = new com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController$a
            r0.<init>()
            com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController.Companion = r0
            return
    }

    public PaginatedPathRoomEpoxyController(android.content.Context r8, com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r9, ya.t r10, java.lang.String r11) {
            r7 = this;
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "mAccumulatorFactory"
            kotlin.jvm.internal.l.g(r10, r0)
            r3 = 0
            r4 = 0
            r2 = 0
            r5 = 7
            r6 = 0
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            r1.viewModel = r9
            r1.mAccumulatorFactory = r10
            r1.pageTitle = r11
            c8.c r7 = new c8.c
            r7.<init>()
            c8.b r9 = new c8.b
            r9.<init>(r7)
            r1.mVisibilityTracker = r9
            com.apple.android.music.common.t0 r7 = new com.apple.android.music.common.t0
            r9 = 0
            r7.<init>(r8, r9)
            r1.mViewCtrl = r7
            return
    }

    @Override // com.airbnb.epoxy.paging.PagedListEpoxyController
    public void addModels(java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> r5) {
            r4 = this;
            java.lang.String r0 = "models"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = r4.pageTitle
            if (r0 == 0) goto L33
            boolean r0 = Gj.A.Q(r0)
            if (r0 == 0) goto L10
            goto L33
        L10:
            com.apple.android.music.f1 r0 = new com.apple.android.music.f1
            r0.<init>()
            java.lang.String r1 = r4.pageTitle
            r2 = 1
            java.lang.CharSequence[] r2 = new java.lang.CharSequence[r2]
            r3 = 0
            r2[r3] = r1
            java.lang.String r1 = "pageTitle:"
            r0.q(r1, r2)
            java.lang.String r1 = r4.pageTitle
            r0.t()
            r0.f43098k = r1
            com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController$c r1 = new com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController$c
            r1.<init>()
            r0.f37599h = r1
            r4.add(r0)
        L33:
            ya.t r0 = r4.mAccumulatorFactory
            int r1 = r4.getModelCountBuiltSoFar()
            r0.f85155i = r1
            super.addModels(r5)
            return
    }

    /* JADX INFO: renamed from: buildItemModel, reason: avoid collision after fix types in other method */
    public com.airbnb.epoxy.AbstractC3245w<?> buildItemModel2(int r12, com.apple.android.music.mediaapi.models.MediaEntity r13) {
            r11 = this;
            if (r13 == 0) goto L92
            com.airbnb.epoxy.s r0 = r11.getAdapter()
            int r0 = r0.l
            r11.getSpanCount()
            r13.getTitle()
            com.airbnb.epoxy.s r0 = r11.getAdapter()
            int r0 = r0.l
            r1 = 1
            if (r0 <= r12) goto L19
            r0 = r1
            goto L1a
        L19:
            r0 = 0
        L1a:
            com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController$b r2 = new com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController$b
            r2.<init>()
            ya.t r4 = r11.mAccumulatorFactory
            int r3 = r11.getSpanCount()
            if (r3 == r1) goto L36
            if (r0 != 0) goto L2a
            goto L36
        L2a:
            androidx.recyclerview.widget.GridLayoutManager$c r0 = r11.getSpanSizeLookup()
            int r1 = r11.getSpanCount()
            int r12 = r0.d(r12, r1)
        L36:
            r9 = r12
            com.apple.android.music.common.t0 r6 = r11.mViewCtrl
            java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r7 = r11.badgingMap
            com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r12 = r11.viewModel
            boolean r10 = r12.isAddMusicMode()
            r4.getClass()
            java.lang.String r12 = "viewCtrl"
            kotlin.jvm.internal.l.g(r6, r12)
            J9.a r12 = r4.f85185m
            if (r12 == 0) goto L4f
            r6.f41695b = r12
        L4f:
            ya.m r3 = new ya.m
            r8 = 0
            r5 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r12 = r3.invoke(r2)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != 0) goto L6d
            r5.getType()
            r5.getId()
            java.lang.UnsupportedOperationException r13 = new java.lang.UnsupportedOperationException
            r13.<init>()
        L6d:
            com.airbnb.epoxy.l r13 = r2.f48628a
            if (r13 != 0) goto L91
            if (r12 == 0) goto L82
            r5.getTitle()
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r5.getAttributes()
            java.util.Objects.toString(r12)
            java.lang.Throwable r12 = new java.lang.Throwable
            r12.<init>()
        L82:
            q7.i r12 = new q7.i
            r12.<init>()
            ya.t r11 = r11.mAccumulatorFactory
            java.lang.String r11 = r11.a(r5)
            r12.p(r11)
            return r12
        L91:
            return r13
        L92:
            r5 = r13
            java.lang.Throwable r12 = new java.lang.Throwable
            r12.<init>()
            q7.i r12 = new q7.i
            r12.<init>()
            ya.t r11 = r11.mAccumulatorFactory
            java.lang.String r11 = r11.a(r5)
            r12.p(r11)
            return r12
    }

    @Override // com.airbnb.epoxy.paging.PagedListEpoxyController
    public /* bridge */ /* synthetic */ com.airbnb.epoxy.AbstractC3245w buildItemModel(int r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            com.airbnb.epoxy.w r0 = r0.buildItemModel2(r1, r2)
            return r0
    }

    public final java.util.Map<java.lang.String, java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> getBadgingMap() {
            r0 = this;
            java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r0 = r0.badgingMap
            return r0
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            ya.t r0 = r1.mAccumulatorFactory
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
            ya.t r0 = r1.mAccumulatorFactory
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

    public final void requestModelsVisibilityCheck() {
            r1 = this;
            com.airbnb.epoxy.M r0 = r1.mVisibilityTracker
            r0.b()
            com.airbnb.epoxy.M r1 = r1.mVisibilityTracker
            r0 = 1
            r1.d(r0)
            return
    }

    public final void setBadgingMap(java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r1) {
            r0 = this;
            r0.badgingMap = r1
            return
    }

    @Override // ya.l
    public void setPlaybackState(com.apple.android.music.player.C3882a r3) {
            r2 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r3, r0)
            ya.t r0 = r2.mAccumulatorFactory
            r0.getClass()
            com.apple.android.music.player.a r1 = r0.f85152f
            r0.f85152f = r3
            boolean r3 = r3.e(r1)
            if (r3 == 0) goto L17
            r2.requestForcedModelBuild()
        L17:
            return
    }

    public final void updateViewController(Z6.f r2) {
            r1 = this;
            java.lang.String r0 = "dataSource"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.common.t0 r1 = r1.mViewCtrl
            r1.f41694a = r2
            return
    }
}
