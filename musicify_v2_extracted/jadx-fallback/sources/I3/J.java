package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J implements C3.C1004w.a, J4.C1391e1.c, Dh.e, com.apple.android.music.player.PlayerTransitionImageView.a, com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6988b;

    public /* synthetic */ J(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6987a = r2
            r0.f6988b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            java.lang.Object r0 = r1.f6988b
            int r1 = r1.f6987a
            switch(r1) {
                case 2: goto L16;
                default: goto L7;
            }
        L7:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            com.apple.android.music.library.fragments.LibraryShowsDetailFragment$a r0 = (com.apple.android.music.library.fragments.LibraryShowsDetailFragment.a) r0
            com.apple.android.music.library.fragments.LibraryShowsDetailFragment r1 = r0.f43947a
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1 = r1.f43940Q
            if (r1 == 0) goto L15
            r2 = 0
            r1.setRefreshing(r2)
        L15:
            return
        L16:
            com.apple.android.medialibrary.results.l r2 = (com.apple.android.medialibrary.results.l) r2
            java.lang.String r1 = "svQueryResults"
            kotlin.jvm.internal.l.g(r2, r1)
            r2.getItemCount()
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication$d r0 = (com.apple.android.music.AppleMusicApplication.d) r0
            r0.a(r2)
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r3, int r4) {
            r2 = this;
            java.lang.Object r2 = r2.f6988b
            J4.e1 r2 = (J4.C1391e1) r2
            int r0 = r2.x0()
            r1 = 6
            J4.z1 r2 = r2.f8499c
            if (r0 < r1) goto L11
            r3.s3(r2, r4)
            return
        L11:
            r0 = 0
            r3.y2(r2, r4, r0)
            return
    }

    @Override // com.airbnb.epoxy.i0
    public void g(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.m r1 = (com.apple.android.music.C3774m) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f6988b
            com.apple.android.music.profiles.ArtistEpoxyController r0 = (com.apple.android.music.profiles.ArtistEpoxyController) r0
            com.apple.android.music.profiles.ArtistEpoxyController.G(r0, r1, r2, r3)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f6988b
            I3.s0 r0 = (I3.s0) r0
            I3.k r0 = r0.f7145f
            r1.onPlayerError(r0)
            return
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.a
    public void run() {
            r1 = this;
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
            java.lang.Object r1 = r1.f6988b
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1 = (com.apple.android.music.player.fragment.PlayerLyricsViewFragment) r1
            r1.g1()
            return
    }
}
