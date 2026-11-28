package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f46911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f46912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.databinding.ViewDataBinding f46913d;

    public /* synthetic */ z0(java.lang.Object r1, java.lang.Object r2, androidx.databinding.ViewDataBinding r3, int r4) {
            r0 = this;
            r0.f46910a = r4
            r0.f46911b = r1
            r0.f46912c = r2
            r0.f46913d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            androidx.databinding.ViewDataBinding r0 = r7.f46913d
            java.lang.Object r1 = r7.f46912c
            java.lang.Object r2 = r7.f46911b
            int r7 = r7.f46910a
            switch(r7) {
                case 0: goto La3;
                default: goto Lb;
            }
        Lb:
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r2 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController) r2
            J9.a r7 = r2.getSession()
            long r3 = r7.playlistPersistentID()
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r7 != 0) goto L1f
            r7 = r4
            goto L20
        L1f:
            r7 = r3
        L20:
            boolean r5 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$isEditTextFocused$p(r2)
            if (r5 == 0) goto L28
            if (r7 == 0) goto La0
        L28:
            kotlin.jvm.internal.D r5 = new kotlin.jvm.internal.D
            r5.<init>()
            n7.a$d r6 = n7.a.d.FOUR_UP
            n7.a$d r1 = (n7.a.d) r1
            if (r1 != r6) goto L39
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getTAG$cp()
            r5.f62967a = r4
            goto L80
        L39:
            if (r7 == 0) goto L4d
            int r7 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCurrentGeneratedArt$p(r2)
            r1 = -1
            if (r7 != r1) goto L43
            goto L47
        L43:
            int r4 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCurrentGeneratedArt$p(r2)
        L47:
            r5.f62967a = r4
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getTAG$cp()
            goto L80
        L4d:
            n7.a$d r7 = n7.a.d.GENERATED_ARTWORK
            if (r1 != r7) goto L77
            int r7 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCurrentGeneratedArt$p(r2)
            if (r7 == 0) goto L77
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getTAG$cp()
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCurrentGeneratedArt$p(r2)
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r7 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getViewModel$p(r2)
            java.util.List r7 = r7.getCoversList()
            if (r7 == 0) goto L74
            n7.a r1 = p277n7.a.f65763a
            int r3 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCurrentGeneratedArt$p(r2)
            r1.getClass()
            int r3 = p277n7.a.c(r3, r7)
        L74:
            r5.f62967a = r3
            goto L80
        L77:
            n7.a$d r7 = n7.a.d.CUSTOM_ARTWORK
            if (r1 != r7) goto L80
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getTAG$cp()
            r5.f62967a = r3
        L80:
            androidx.viewpager2.widget.ViewPager2 r7 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCoverViewPager$p(r2)
            r1 = 0
            if (r7 == 0) goto L8c
            androidx.recyclerview.widget.RecyclerView$f r7 = r7.getAdapter()
            goto L8d
        L8c:
            r7 = r1
        L8d:
            boolean r3 = r7 instanceof com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.c
            if (r3 == 0) goto L94
            r1 = r7
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$c r1 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.c) r1
        L94:
            if (r1 == 0) goto La0
            com.apple.android.music.collection.mediaapi.controller.e r7 = new com.apple.android.music.collection.mediaapi.controller.e
            q8.l3 r0 = (p338q8.AbstractC5988l3) r0
            r7.<init>(r1, r5, r2, r0)
            r1.t(r7)
        La0:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        La3:
            java.lang.String r7 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            kotlin.jvm.internal.B r2 = (kotlin.jvm.internal.B) r2
            boolean r7 = r2.f62965a
            if (r7 != 0) goto Lc1
            j7.a r7 = p199j7.a.BOUNDED_BOX
            r2 = 300(0x12c, float:4.2E-43)
            r3 = 400(0x190, float:5.6E-43)
            java.lang.String r1 = (java.lang.String) r1
            p179i7.e.k(r1, r7, r2, r3)
            q8.Xf r0 = (p338q8.Xf) r0
            if (r0 == 0) goto Lc1
            com.apple.android.music.player.PlayerTransitionImageView r7 = r0.f71591a0
            if (r7 == 0) goto Lc1
            r7.k()
        Lc1:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
