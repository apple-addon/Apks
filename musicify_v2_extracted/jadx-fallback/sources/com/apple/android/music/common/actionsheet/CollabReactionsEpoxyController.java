package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/apple/android/music/common/actionsheet/CollabReactionsEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "context", "Landroid/content/Context;", "viewModel", "Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;)V", "getContext", "()Landroid/content/Context;", "getViewModel", "()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;", "TAG", "", "buildModels", "", "data", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CollabReactionsEpoxyController extends com.airbnb.epoxy.TypedEpoxyController<java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>> {
    public static final int $stable = 8;
    private final java.lang.String TAG;
    private final android.content.Context context;
    private final com.apple.android.music.common.actionsheet.ReactionsViewModel viewModel;

    public CollabReactionsEpoxyController(android.content.Context r2, com.apple.android.music.common.actionsheet.ReactionsViewModel r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.context = r2
            r1.viewModel = r3
            java.lang.String r2 = "CollabReactionsEpoxyController"
            r1.TAG = r2
            return
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public /* bridge */ /* synthetic */ void buildModels(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1) {
            r0 = this;
            java.util.List r1 = (java.util.List) r1
            r0.buildModels2(r1)
            return
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r7) {
            r6 = this;
            if (r7 == 0) goto L7d
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L8:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r7.next()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            com.apple.android.music.w0 r1 = new com.apple.android.music.w0
            r1.<init>()
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r0.getAttributes()
            r3 = 0
            if (r2 == 0) goto L25
            java.lang.String r2 = r2.getReaction()
            goto L26
        L25:
            r2 = r3
        L26:
            java.lang.String r4 = r0.getTitle()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r2)
            r5.append(r4)
            java.lang.String r2 = r5.toString()
            r1.p(r2)
            r0.getTitle()
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r0.getAttributes()
            if (r2 == 0) goto L48
            r2.getReaction()
        L48:
            java.lang.String r2 = r0.getTitle()
            r1.t()
            r1.f51555k = r2
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r0.getAttributes()
            if (r2 == 0) goto L5c
            java.lang.String r2 = r2.getReaction()
            goto L5d
        L5c:
            r2 = r3
        L5d:
            r1.t()
            r1.l = r2
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.getLibraryAttributes()
            boolean r2 = r0 instanceof com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes
            if (r2 == 0) goto L6d
            com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes) r0
            goto L6e
        L6d:
            r0 = r3
        L6e:
            if (r0 == 0) goto L74
            java.lang.String r3 = r0.getPersonArtworkURL()
        L74:
            r1.t()
            r1.f51556x = r3
            r6.add(r1)
            goto L8
        L7d:
            return
    }

    public final android.content.Context getContext() {
            r0 = this;
            android.content.Context r0 = r0.context
            return r0
    }

    public final com.apple.android.music.common.actionsheet.ReactionsViewModel getViewModel() {
            r0 = this;
            com.apple.android.music.common.actionsheet.ReactionsViewModel r0 = r0.viewModel
            return r0
    }
}
