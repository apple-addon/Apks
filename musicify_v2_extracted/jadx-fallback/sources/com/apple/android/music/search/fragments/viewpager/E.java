package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class E implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f48876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f48877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.epoxy.r f48878d;

    public /* synthetic */ E(com.airbnb.epoxy.r r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, int r4) {
            r0 = this;
            r0.f48875a = r4
            r0.f48878d = r1
            r0.f48876b = r2
            r0.f48877c = r3
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            int r0 = r2.f48875a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            int r0 = r2.f48877c
            com.airbnb.epoxy.r r1 = r2.f48878d
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r1
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f48876b
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.c(r1, r2, r0, r3)
            return
        L11:
            int r0 = r2.f48877c
            com.airbnb.epoxy.r r1 = r2.f48878d
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1 = (com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController) r1
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f48876b
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.j(r1, r2, r0, r3)
            return
    }
}
