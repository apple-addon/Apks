package com.apple.android.music.widget.recentlyplayed;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 12\u00020\u0001:\u00012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0094@¢\u0006\u0004\b\t\u0010\nR/\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R/\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R/\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R+\u0010\"\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u001c8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R7\u0010*\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020$0#8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u000e\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R/\u00100\u001a\u0004\u0018\u00010\u001c2\b\u0010\f\u001a\u0004\u0018\u00010\u001c8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010\u000e\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00063"}, d2 = {"Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;", "Lcom/apple/android/music/widget/WidgetConfigViewModel;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "loadPreview", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "<set-?>", "previewHeaderTitle$delegate", "Lz0/t0;", "getPreviewHeaderTitle", "()Ljava/lang/String;", "setPreviewHeaderTitle", "(Ljava/lang/String;)V", "previewHeaderTitle", "previewHeaderSubtitle$delegate", "getPreviewHeaderSubtitle", "setPreviewHeaderSubtitle", "previewHeaderSubtitle", "previewHeaderArtworkUrl$delegate", "getPreviewHeaderArtworkUrl", "setPreviewHeaderArtworkUrl", "previewHeaderArtworkUrl", "", "previewHeaderPlaceholderRes$delegate", "getPreviewHeaderPlaceholderRes", "()I", "setPreviewHeaderPlaceholderRes", "(I)V", "previewHeaderPlaceholderRes", "", "Lsc/k;", "previewListItems$delegate", "getPreviewListItems", "()Ljava/util/List;", "setPreviewListItems", "(Ljava/util/List;)V", "previewListItems", "previewErrorReason$delegate", "getPreviewErrorReason", "()Ljava/lang/Integer;", "setPreviewErrorReason", "(Ljava/lang/Integer;)V", "previewErrorReason", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentlyPlayedWidgetConfigViewModel extends com.apple.android.music.widget.WidgetConfigViewModel {
    public static final int $stable = 0;
    public static final com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel.a Companion = null;
    private static final int PREVIEW_LIST_ITEM_COUNT = 3;
    private final p506z0.InterfaceC7000t0 previewErrorReason$delegate;
    private final p506z0.InterfaceC7000t0 previewHeaderArtworkUrl$delegate;
    private final p506z0.InterfaceC7000t0 previewHeaderPlaceholderRes$delegate;
    private final p506z0.InterfaceC7000t0 previewHeaderSubtitle$delegate;
    private final p506z0.InterfaceC7000t0 previewHeaderTitle$delegate;
    private final p506z0.InterfaceC7000t0 previewListItems$delegate;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel", f = "RecentlyPlayedWidgetConfigViewModel.kt", l = {43}, m = "loadPreview")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel f51659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p421uc.J f51660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f51661c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel f51662d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f51663e;

        public b(com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel.b> r2) {
                r0 = this;
                r0.f51662d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f51661c = r2
                int r2 = r1.f51663e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f51663e = r2
                com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel r2 = r1.f51662d
                java.lang.Object r1 = r2.loadPreview(r1)
                return r1
        }
    }

    static {
            com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel$a r0 = new com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel$a
            r0.<init>()
            com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel.Companion = r0
            return
    }

    public RecentlyPlayedWidgetConfigViewModel(android.app.Application r2, androidx.lifecycle.SavedStateHandle r3) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "savedStateHandle"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            r2 = 0
            z0.C0 r3 = C4.f.h(r2)
            r1.previewHeaderTitle$delegate = r3
            z0.C0 r3 = C4.f.h(r2)
            r1.previewHeaderSubtitle$delegate = r3
            z0.C0 r3 = C4.f.h(r2)
            r1.previewHeaderArtworkUrl$delegate = r3
            r3 = 2131232650(0x7f08078a, float:1.8081415E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            z0.C0 r3 = C4.f.h(r3)
            r1.previewHeaderPlaceholderRes$delegate = r3
            bi.x r3 = p042bi.x.f36258a
            z0.C0 r3 = C4.f.h(r3)
            r1.previewListItems$delegate = r3
            z0.C0 r2 = C4.f.h(r2)
            r1.previewErrorReason$delegate = r2
            return
    }

    private final void setPreviewErrorReason(java.lang.Integer r1) {
            r0 = this;
            z0.t0 r0 = r0.previewErrorReason$delegate
            r0.setValue(r1)
            return
    }

    private final void setPreviewHeaderArtworkUrl(java.lang.String r1) {
            r0 = this;
            z0.t0 r0 = r0.previewHeaderArtworkUrl$delegate
            r0.setValue(r1)
            return
    }

    private final void setPreviewHeaderPlaceholderRes(int r1) {
            r0 = this;
            z0.t0 r0 = r0.previewHeaderPlaceholderRes$delegate
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.setValue(r1)
            return
    }

    private final void setPreviewHeaderSubtitle(java.lang.String r1) {
            r0 = this;
            z0.t0 r0 = r0.previewHeaderSubtitle$delegate
            r0.setValue(r1)
            return
    }

    private final void setPreviewHeaderTitle(java.lang.String r1) {
            r0 = this;
            z0.t0 r0 = r0.previewHeaderTitle$delegate
            r0.setValue(r1)
            return
    }

    private final void setPreviewListItems(java.util.List<p383sc.k> r1) {
            r0 = this;
            z0.t0 r0 = r0.previewListItems$delegate
            r0.setValue(r1)
            return
    }

    public final java.lang.Integer getPreviewErrorReason() {
            r0 = this;
            z0.t0 r0 = r0.previewErrorReason$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            return r0
    }

    public final java.lang.String getPreviewHeaderArtworkUrl() {
            r0 = this;
            z0.t0 r0 = r0.previewHeaderArtworkUrl$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final int getPreviewHeaderPlaceholderRes() {
            r0 = this;
            z0.t0 r0 = r0.previewHeaderPlaceholderRes$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            return r0
    }

    public final java.lang.String getPreviewHeaderSubtitle() {
            r0 = this;
            z0.t0 r0 = r0.previewHeaderSubtitle$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final java.lang.String getPreviewHeaderTitle() {
            r0 = this;
            z0.t0 r0 = r0.previewHeaderTitle$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final java.util.List<p383sc.k> getPreviewListItems() {
            r0 = this;
            z0.t0 r0 = r0.previewListItems$delegate
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    @Override // com.apple.android.music.widget.WidgetConfigViewModel
    public java.lang.Object loadPreview(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel.b
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel$b r0 = (com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel.b) r0
            int r1 = r0.f51663e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51663e = r1
            goto L18
        L13:
            com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel$b r0 = new com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel$b
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f51661c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51663e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            uc.J r5 = r0.f51660b
            com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel r0 = r0.f51659a
            p020ai.r.b(r6)
            goto L68
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            p020ai.r.b(r6)
            mc.O r6 = p263mc.O.f65263a
            r6.getClass()
            Qb.a r6 = Qb.a.f15781a
            r6.getClass()
            boolean r6 = Qb.a.h()
            if (r6 != 0) goto L54
            java.lang.Integer r6 = new java.lang.Integer
            r0 = 2132017671(0x7f140207, float:1.9673627E38)
            r6.<init>(r0)
            r5.setPreviewErrorReason(r6)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L54:
            uc.J r6 = p421uc.J.f76574c
            r0.f51659a = r5
            r0.f51660b = r6
            r0.f51663e = r3
            r2 = 0
            java.io.Serializable r0 = r6.k(r2, r0)
            if (r0 != r1) goto L64
            return r1
        L64:
            r4 = r0
            r0 = r5
            r5 = r6
            r6 = r4
        L68:
            java.util.List r6 = (java.util.List) r6
            java.util.ArrayList r5 = r5.j(r6)
            if (r5 != 0) goto L72
            bi.x r5 = p042bi.x.f36258a
        L72:
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L86
            java.lang.Integer r5 = new java.lang.Integer
            r6 = 2132017670(0x7f140206, float:1.9673625E38)
            r5.<init>(r6)
            r0.setPreviewErrorReason(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L86:
            r6 = 0
            r0.setPreviewErrorReason(r6)
            java.lang.Object r6 = p042bi.v.b0(r5)
            mc.a r6 = (p263mc.InterfaceC5482a) r6
            sc.k r6 = Ei.k0.j(r6)
            java.lang.String r1 = r6.f75616a
            r0.setPreviewHeaderTitle(r1)
            java.lang.String r1 = r6.f75617b
            r0.setPreviewHeaderSubtitle(r1)
            java.lang.String r1 = r6.f75619d
            r0.setPreviewHeaderArtworkUrl(r1)
            int r6 = r6.f75624i
            r0.setPreviewHeaderPlaceholderRes(r6)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.List r5 = p042bi.v.V(r5, r3)
            r6 = 3
            java.util.ArrayList r5 = Ei.k0.k(r6, r5)
            r0.setPreviewListItems(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
