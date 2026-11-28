package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00040\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "Lcom/apple/android/music/common/actionsheet/M$a;", "Landroid/content/Context;", "context", "Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;)V", "playlistSortOptions", "", "buildModels", "([Lcom/apple/android/music/common/actionsheet/M$a;)V", "Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;", "getViewModel", "()Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "contextRef", "Ljava/lang/ref/WeakReference;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistSortViewController extends com.airbnb.epoxy.TypedEpoxyController<com.apple.android.music.common.actionsheet.M.a[]> {
    public static final int $stable = 8;
    private final java.lang.ref.WeakReference<android.content.Context> contextRef;
    private final com.apple.android.music.common.actionsheet.PlaylistSortViewModel viewModel;

    public PlaylistSortViewController(android.content.Context r2, com.apple.android.music.common.actionsheet.PlaylistSortViewModel r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.viewModel = r3
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r2)
            r1.contextRef = r3
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.common.actionsheet.M.a r0, com.apple.android.music.common.actionsheet.PlaylistSortViewController r1, com.apple.android.music.C4061s0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            buildModels$lambda$4$lambda$3$lambda$2(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void b(com.apple.android.music.common.actionsheet.M.a r0, com.apple.android.music.common.actionsheet.PlaylistSortViewController r1, android.view.View r2) {
            buildModels$lambda$4$lambda$3$lambda$2$lambda$1(r0, r1, r2)
            return
    }

    private static final void buildModels$lambda$4$lambda$3$lambda$2(com.apple.android.music.common.actionsheet.M.a r0, com.apple.android.music.common.actionsheet.PlaylistSortViewController r1, com.apple.android.music.C4061s0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            androidx.databinding.ViewDataBinding r2 = r3.f37500a
            android.view.View r2 = r2.f30564d
            com.apple.android.music.common.actionsheet.P r3 = new com.apple.android.music.common.actionsheet.P
            r4 = 0
            r3.<init>(r0, r4, r1)
            r2.setOnClickListener(r3)
            return
    }

    private static final void buildModels$lambda$4$lambda$3$lambda$2$lambda$1(com.apple.android.music.common.actionsheet.M.a r0, com.apple.android.music.common.actionsheet.PlaylistSortViewController r1, android.view.View r2) {
            com.apple.android.music.common.actionsheet.PlaylistSortViewModel r1 = r1.viewModel
            r0.getClass()
            java.lang.String r2 = "viewModel"
            kotlin.jvm.internal.l.g(r1, r2)
            int r0 = r0.e()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.setSortSelection(r0)
            r0 = 0
            r1.postEvent(r0)
            return
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public /* bridge */ /* synthetic */ void buildModels(com.apple.android.music.common.actionsheet.M.a[] r1) {
            r0 = this;
            com.apple.android.music.common.actionsheet.M$a[] r1 = (com.apple.android.music.common.actionsheet.M.a[]) r1
            r0.buildModels2(r1)
            return
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(com.apple.android.music.common.actionsheet.M.a[] r10) {
            r9 = this;
            r0 = 0
            r1 = 1
            java.lang.ref.WeakReference<android.content.Context> r2 = r9.contextRef
            java.lang.Object r2 = r2.get()
            android.content.Context r2 = (android.content.Context) r2
            if (r2 != 0) goto L12
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
        L12:
            com.apple.android.music.t0 r3 = new com.apple.android.music.t0
            r3.<init>()
            r4 = 2132019204(0x7f140804, float:1.9676736E38)
            java.lang.String r4 = r2.getString(r4)
            java.lang.String r5 = "getString(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            r3.t()
            r3.f50597k = r4
            java.lang.String r4 = "title"
            r3.p(r4)
            r9.add(r3)
            if (r10 == 0) goto L93
            int r3 = r10.length
            r4 = r0
        L34:
            if (r4 >= r3) goto L93
            r5 = r10[r4]
            com.apple.android.music.s0 r6 = new com.apple.android.music.s0
            r6.<init>()
            int r7 = r5.g()
            java.lang.String r7 = r2.getString(r7)
            r6.t()
            r6.l = r7
            int r7 = r5.ordinal()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Number[] r8 = new java.lang.Number[r1]
            r8[r0] = r7
            r6.r(r8)
            com.apple.android.music.common.actionsheet.PlaylistSortViewModel r7 = r9.viewModel
            java.lang.Integer r7 = r7.getSortDescriptor()
            if (r7 == 0) goto L84
            int r7 = r5.e()
            com.apple.android.music.common.actionsheet.PlaylistSortViewModel r8 = r9.viewModel
            java.lang.Integer r8 = r8.getSortDescriptor()
            if (r8 != 0) goto L6e
            goto L84
        L6e:
            int r8 = r8.intValue()
            if (r7 != r8) goto L84
            r6.t()
            r6.f48701x = r1
            com.apple.android.music.common.actionsheet.PlaylistSortViewModel r7 = r9.viewModel
            java.lang.Integer r7 = r7.getSortOrdering()
            r6.t()
            r6.f48702y = r7
        L84:
            Xg.e r7 = new Xg.e
            r7.<init>(r5, r9)
            r6.t()
            r6.f48700k = r7
            r9.add(r6)
            int r4 = r4 + r1
            goto L34
        L93:
            return
    }

    public final com.apple.android.music.common.actionsheet.PlaylistSortViewModel getViewModel() {
            r0 = this;
            com.apple.android.music.common.actionsheet.PlaylistSortViewModel r0 = r0.viewModel
            return r0
    }
}
