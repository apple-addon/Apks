package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z implements J4.C1391e1.c, J4.C1373a3.g, p152h.b, Dh.g, Dh.e, com.google.android.exoplayer2.util.Predicate, com.google.android.material.tabs.c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8361b;

    public /* synthetic */ Z(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8360a = r2
            r0.f8361b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f8360a
            switch(r0) {
                case 4: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Object r4 = r4.f8361b
            com.apple.android.music.library.LibraryBaseViewModel r4 = (com.apple.android.music.library.LibraryBaseViewModel) r4
            com.apple.android.medialibrary.results.SVMediaError r5 = (com.apple.android.medialibrary.results.SVMediaError) r5
            com.apple.android.music.library.LibraryBaseViewModel.k(r4, r5)
            return
        Lf:
            com.apple.android.medialibrary.results.l r5 = (com.apple.android.medialibrary.results.l) r5
            int r0 = r5.getItemCount()
            r1 = 0
        L16:
            if (r1 >= r0) goto L2c
            com.apple.android.music.model.CollectionItemView r2 = r5.getItemAtIndex(r1)
            boolean r3 = r2 instanceof com.apple.android.music.model.BaseContentItem
            if (r3 == 0) goto L29
            com.apple.android.music.model.BaseContentItem r2 = (com.apple.android.music.model.BaseContentItem) r2
            java.lang.Object r3 = r4.f8361b
            com.apple.android.music.common.activity.I r3 = (com.apple.android.music.common.activity.I) r3
            r3.accept(r2)
        L29:
            int r1 = r1 + 1
            goto L16
        L2c:
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r1 != 0) goto Ld
            Kh.i r0 = Kh.i.f11080a
            return r0
        Ld:
            java.lang.Object r0 = r0.f8361b
            com.apple.android.medialibrary.library.MediaLibrary$g r0 = (com.apple.android.medialibrary.library.MediaLibrary.g) r0
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            zh.m r0 = r1.v0(r0)
            boolean r1 = r0 instanceof Gh.c
            if (r1 == 0) goto L22
            Gh.c r0 = (Gh.c) r0
            Kh.g r0 = r0.a()
            return r0
        L22:
            Mh.q r1 = new Mh.q
            r1.<init>(r0)
            return r1
    }

    @Override // com.google.android.material.tabs.c.b
    public void b(com.google.android.material.tabs.TabLayout.g r2, int r3) {
            r1 = this;
            int r0 = com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment.f48977k0
            java.lang.Object r1 = r1.f8361b
            com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment r1 = (com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment) r1
            if (r3 != 0) goto L10
            r3 = 2132019408(0x7f1408d0, float:1.967715E38)
            java.lang.String r1 = r1.getString(r3)
            goto L17
        L10:
            r3 = 2132019448(0x7f1408f8, float:1.9677231E38)
            java.lang.String r1 = r1.getString(r3)
        L17:
            r2.b(r1)
            return
    }

    @Override // p152h.b
    public void c(java.lang.Object r3) {
            r2 = this;
            h.a r3 = (p152h.a) r3
            java.lang.String r0 = "activityResult"
            kotlin.jvm.internal.l.g(r3, r0)
            android.content.Intent r3 = r3.f58946b
            if (r3 == 0) goto L28
            java.lang.String r0 = "imageUri"
            boolean r1 = r3.hasExtra(r0)
            if (r1 == 0) goto L28
            java.lang.String r3 = r3.getStringExtra(r0)
            if (r3 == 0) goto L1e
            android.net.Uri r3 = android.net.Uri.parse(r3)
            goto L1f
        L1e:
            r3 = 0
        L1f:
            if (r3 == 0) goto L28
            java.lang.Object r2 = r2.f8361b
            oi.l r2 = (p308oi.l) r2
            r2.invoke(r3)
        L28:
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f8361b
            J4.e1 r0 = (J4.C1391e1) r0
            J4.z1 r0 = r0.f8499c
            r1.M(r0, r2)
            return
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8361b
            com.apple.android.music.playback.player.v r0 = (com.apple.android.music.playback.player.v) r0
            com.google.android.exoplayer2.Format r1 = (com.google.android.exoplayer2.Format) r1
            boolean r0 = com.apple.android.music.playback.player.PlayerTrackSelector.h(r0, r1)
            return r0
    }

    @Override // J4.C1373a3.g
    public void f(J4.C1452q2.e r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8361b
            J4.a3 r0 = (J4.C1373a3) r0
            J4.G2 r0 = r0.f8389f
            J4.n4 r0 = r0.f8095t
            int r1 = C3.d0.f1720a
            if (r0 == 0) goto L16
            r1 = 1
            boolean r1 = r0.h(r1)
            if (r1 == 0) goto L16
            r0.pause()
        L16:
            return
    }
}
