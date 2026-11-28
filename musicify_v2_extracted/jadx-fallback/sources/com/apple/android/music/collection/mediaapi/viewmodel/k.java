package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39624c;

    public /* synthetic */ k(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f39622a = r2
            r0.f39623b = r1
            r0.f39624c = r3
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r4) {
            r3 = this;
            java.lang.Object r0 = r3.f39624c
            java.lang.Object r1 = r3.f39623b
            int r3 = r3.f39622a
            switch(r3) {
                case 0: goto L31;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r1
            com.apple.android.music.mediaapi.models.Playlist r0 = (com.apple.android.music.mediaapi.models.Playlist) r0
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.A(r1, r0, r4)
            return
        L11:
            com.apple.android.music.search.d r3 = com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.l
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r1 = (com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment) r1
            ai.t r3 = r1.f48843f
            java.lang.Object r3 = r3.getValue()
            Ga.c r3 = (Ga.c) r3
            com.apple.android.music.mediaapi.models.Curator r4 = new com.apple.android.music.mediaapi.models.Curator
            r4.<init>()
            q8.lc r0 = (p338q8.AbstractC5997lc) r0
            com.apple.android.music.common.views.CustomSearchView r0 = r0.f72911c0
            java.lang.String r1 = "searchview"
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = 0
            r2 = 0
            r3.j(r4, r0, r2, r1)
            return
        L31:
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel) r0
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.d(r1, r0, r4)
            return
    }
}
