package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements android.view.View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f49017b;

    public /* synthetic */ m(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f49016a = r2
            r0.f49017b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(android.view.View r4, boolean r5) {
            r3 = this;
            int r0 = r3.f49016a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r3 = r3.f49017b
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r3 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController) r3
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.e(r3, r4, r5)
            return
        Ld:
            java.lang.Object r3 = r3.f49017b
            com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment r3 = (com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment) r3
            r0 = 0
            if (r5 == 0) goto L29
            boolean r5 = r3.f48956h
            if (r5 != 0) goto L25
            android.content.Context r4 = r4.getContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.section
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ACTIVATE
            java.lang.String r2 = "searchField"
            com.apple.android.music.metrics.b.v(r4, r5, r1, r2, r0)
        L25:
            r4 = 0
            r3.f48956h = r4
            goto L50
        L29:
            com.apple.android.music.common.views.CustomSearchView r4 = r3.f48950b
            if (r4 == 0) goto L32
            java.lang.CharSequence r4 = r4.getQuery()
            goto L33
        L32:
            r4 = r0
        L33:
            if (r4 == 0) goto L47
            com.apple.android.music.common.views.CustomSearchView r4 = r3.f48950b
            if (r4 == 0) goto L3d
            java.lang.CharSequence r0 = r4.getQuery()
        L3d:
            java.lang.String r4 = java.lang.String.valueOf(r0)
            int r4 = r4.length()
            if (r4 != 0) goto L50
        L47:
            boolean r4 = r3.isAddMusicMode()
            if (r4 != 0) goto L50
            r3.w1()
        L50:
            return
    }
}
