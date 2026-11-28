package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E implements D3.j.b, C3.C1004w.a, Dh.e, uf.j.a, com.airbnb.epoxy.e0, p468x2.InterfaceC6773q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4659b;

    public /* synthetic */ E(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f4658a = r2
            r0.f4659b = r1
            r0.<init>()
            return
    }

    @Override // uf.j.a
    public void a(android.view.MenuItem r2) {
            r1 = this;
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.f4659b
            F7.p r1 = (F7.p) r1
            r1.invoke()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            java.lang.Object r0 = r1.f4659b
            int r1 = r1.f4658a
            switch(r1) {
                case 3: goto L16;
                default: goto L7;
            }
        L7:
            com.apple.android.medialibrary.results.SVMediaError r2 = (com.apple.android.medialibrary.results.SVMediaError) r2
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
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            r2.getItemCount()
            com.apple.android.music.AppleMusicApplication$d r0 = (com.apple.android.music.AppleMusicApplication.d) r0
            r0.a(r2)
            return
    }

    @Override // D3.j.b
    public void b(long r1, C3.K r3) {
            r0 = this;
            java.lang.Object r0 = r0.f4659b
            G4.F r0 = (G4.F) r0
            Z3.M[] r0 = r0.f4661b
            Z3.C2798f.a(r1, r3, r0)
            return
    }

    @Override // p468x2.InterfaceC6773q
    public p468x2.V f(android.view.View r1, p468x2.V r2) {
            r0 = this;
            java.lang.Object r0 = r0.f4659b
            com.google.android.material.search.SearchView r0 = (com.google.android.material.search.SearchView) r0
            com.google.android.material.search.SearchView.e(r0, r2)
            return r2
    }

    @Override // com.airbnb.epoxy.e0
    public void i(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, android.view.View r3, int r4) {
            r0 = this;
            com.apple.android.music.m r1 = (com.apple.android.music.C3774m) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f4659b
            com.apple.android.music.profiles.ArtistEpoxyController r0 = (com.apple.android.music.profiles.ArtistEpoxyController) r0
            com.apple.android.music.profiles.ArtistEpoxyController.D(r0, r1, r2, r3, r4)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f4658a
            z3.F$c r2 = (z3.F.c) r2
            switch(r0) {
                case 1: goto L13;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r1.f4659b
            J4.o1$c r1 = (J4.C1441o1.c) r1
            J4.m4 r1 = r1.f8863a
            z3.y r1 = r1.f8808m
            r2.onPlaylistMetadataChanged(r1)
            return
        L13:
            java.lang.Object r1 = r1.f4659b
            I3.s0 r1 = (I3.s0) r1
            I3.k r1 = r1.f7145f
            r2.onPlayerErrorChanged(r1)
            return
    }
}
