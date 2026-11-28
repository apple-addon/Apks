package com.apple.android.music.shows;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends p338q8.W2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.shows.ShowsFragment f50019b;

    public a(com.apple.android.music.shows.ShowsFragment r1) {
            r0 = this;
            r0.f50019b = r1
            r0.<init>()
            return
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void a(int r3, android.view.View r4, com.apple.android.music.model.CollectionItemView r5) {
            r2 = this;
            int r0 = r4.getId()
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            if (r0 != r1) goto L18
            boolean r2 = r5 instanceof com.apple.android.music.model.TvEpisode
            if (r2 == 0) goto L13
            r2 = 8
            r4.setVisibility(r2)
            return
        L13:
            r2 = 0
            r4.setVisibility(r2)
            return
        L18:
            super.a(r3, r4, r5)
            return
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void r(android.view.View r3, com.apple.android.music.model.CollectionItemView r4) {
            r2 = this;
            int r0 = r3.getId()
            r1 = 2131363395(0x7f0a0643, float:1.8346598E38)
            if (r0 != r1) goto L38
            boolean r0 = r4 instanceof com.apple.android.music.model.Movie
            if (r0 != 0) goto L11
            boolean r4 = r4 instanceof com.apple.android.music.model.TvEpisode
            if (r4 == 0) goto L38
        L11:
            android.view.ViewGroup$LayoutParams r4 = r3.getLayoutParams()
            boolean r4 = r4 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r4 == 0) goto L38
            com.apple.android.music.shows.ShowsFragment r2 = r2.f50019b
            android.content.Context r4 = r2.getContext()
            boolean r4 = com.apple.android.music.utils.f1.j(r4)
            if (r4 == 0) goto L38
            android.view.ViewGroup$LayoutParams r4 = r3.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
            android.content.Context r2 = r2.getContext()
            int r2 = com.apple.android.music.utils.f1.d(r2)
            r4.topMargin = r2
            r3.requestLayout()
        L38:
            return
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void u(android.view.View r4, float r5, float r6, com.apple.android.music.model.CollectionItemView r7, int r8) {
            r3 = this;
            com.apple.android.music.shows.ShowsFragment r0 = r3.f50019b
            android.content.Context r1 = r0.getContext()
            boolean r1 = com.apple.android.music.utils.f1.j(r1)
            if (r1 != 0) goto L18
            com.apple.android.music.shows.ShowsViewModel r0 = r0.f50011d
            boolean r0 = r0.hasSeasons()
            if (r0 != 0) goto L35
            super.u(r4, r5, r6, r7, r8)
            goto L35
        L18:
            int r1 = r4.getId()
            r2 = 2131364584(0x7f0a0ae8, float:1.834901E38)
            if (r1 == r2) goto L2a
            int r1 = r4.getId()
            r2 = 2131364412(0x7f0a0a3c, float:1.834866E38)
            if (r1 != r2) goto L35
        L2a:
            com.apple.android.music.shows.ShowsViewModel r0 = r0.f50011d
            boolean r0 = r0.hasSeasons()
            if (r0 != 0) goto L35
            super.u(r4, r5, r6, r7, r8)
        L35:
            int r0 = r4.getId()
            r1 = 2131363406(0x7f0a064e, float:1.834662E38)
            if (r0 != r1) goto L41
            super.u(r4, r5, r6, r7, r8)
        L41:
            return
    }
}
