package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x implements android.widget.CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f49038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f49039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.epoxy.r f49040d;

    public /* synthetic */ x(int r2, com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r3, com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r1 = this;
            r0 = 1
            r1.f49037a = r0
            r1.<init>()
            r1.f49040d = r3
            r1.f49038b = r4
            r1.f49039c = r2
            return
    }

    public /* synthetic */ x(int r2, com.apple.android.music.mediaapi.models.MediaEntity r3, com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r4) {
            r1 = this;
            r0 = 0
            r1.f49037a = r0
            r1.<init>()
            r1.f49038b = r3
            r1.f49040d = r4
            r1.f49039c = r2
            return
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(android.widget.CompoundButton r3, boolean r4) {
            r2 = this;
            int r0 = r2.f49037a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            int r0 = r2.f49039c
            com.airbnb.epoxy.r r1 = r2.f49040d
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r1
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f49038b
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.G(r1, r2, r0, r3, r4)
            return
        L11:
            int r0 = r2.f49039c
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f49038b
            com.airbnb.epoxy.r r2 = r2.f49040d
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r2 = (com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController) r2
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.f(r1, r2, r0, r3, r4)
            return
    }
}
