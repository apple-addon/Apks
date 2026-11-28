package I3;

/* JADX INFO: renamed from: I3.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1300v implements J4.C1391e1.c, Zf.g, Dh.e, Ve.InterfaceC2603f, p522zh.e, p152h.b, com.apple.android.music.player.PlayerTransitionImageView.a, Ve.g, com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7167b;

    public /* synthetic */ C1300v(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f7166a = r2
            r0.f7167b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f7166a
            switch(r0) {
                case 3: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f7167b
            com.apple.android.music.library.LibraryPrimaryViewModel r1 = (com.apple.android.music.library.LibraryPrimaryViewModel) r1
            com.apple.android.medialibrary.results.l r2 = (com.apple.android.medialibrary.results.l) r2
            com.apple.android.music.library.LibraryPrimaryViewModel.w(r1, r2)
            return
        Lf:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.Object r1 = r1.f7167b
            Z7.d r1 = (Z7.d) r1
            r1.c()
            return
    }

    @Override // Zf.g
    public Zf.q apply(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f7167b
            J4.R1 r0 = (J4.R1) r0
            J4.u r1 = (J4.C1468u) r1
            Zf.v r0 = J4.R1.m(r0, r1)
            return r0
    }

    @Override // p152h.b
    public void c(java.lang.Object r3) {
            r2 = this;
            h.a r3 = (p152h.a) r3
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
            r0 = 2131362821(0x7f0a0405, float:1.8345433E38)
            int r3 = r3.f58945a
            if (r3 != r0) goto L22
            java.lang.Object r2 = r2.f7167b
            com.apple.android.music.common.fragment.MusicContentFragment r2 = (com.apple.android.music.common.fragment.MusicContentFragment) r2
            androidx.lifecycle.x r3 = E.a.g(r2)
            com.apple.android.music.common.fragment.MusicContentFragment$D r0 = new com.apple.android.music.common.fragment.MusicContentFragment$D
            r1 = 0
            r0.<init>(r2, r1)
            r2 = 3
            Nj.C1699g.c(r3, r1, r1, r0, r2)
        L22:
            return
    }

    @Override // p522zh.e
    public void d(Ih.e.b r1) {
            r0 = this;
            java.lang.Object r0 = r0.f7167b
            com.apple.android.music.common.N r0 = (com.apple.android.music.common.N) r0
            com.apple.android.music.common.N.e(r0, r1)
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f7167b
            J4.e1 r0 = (J4.C1391e1) r0
            J4.z1 r0 = r0.f8499c
            r1.L3(r0, r2)
            return
    }

    @Override // com.airbnb.epoxy.i0
    public void g(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.L r1 = (com.apple.android.music.L) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f7167b
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r0
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.m(r0, r1, r2, r3)
            return
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(java.lang.Exception r2) {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            N0.l r2 = new N0.l
            r0 = 1
            r2.<init>(r0)
            java.lang.Object r1 = r1.f7167b
            com.apple.android.music.AppleMusicApplication r1 = (com.apple.android.music.AppleMusicApplication) r1
            C3.C0984b.j(r1, r2)
            return
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f7167b
            I.y0 r0 = (I.C1275y0) r0
            r0.invoke(r1)
            return
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.a
    public void run() {
            r1 = this;
            java.lang.String r0 = com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.f46482J0
            java.lang.Object r1 = r1.f7167b
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r1 = (com.apple.android.music.player.fragment.NewPlayerQueueViewFragment) r1
            r1.g1()
            return
    }
}
