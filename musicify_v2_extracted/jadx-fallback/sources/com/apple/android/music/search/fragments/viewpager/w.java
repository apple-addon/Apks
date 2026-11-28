package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49036a;

    public /* synthetic */ w(int r1) {
            r0 = this;
            r0.f49036a = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r1) {
            r0 = this;
            int r0 = r0.f49036a
            switch(r0) {
                case 0: goto L9;
                default: goto L5;
            }
        L5:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.t(r1)
            return
        L9:
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.b(r1)
            return
    }
}
