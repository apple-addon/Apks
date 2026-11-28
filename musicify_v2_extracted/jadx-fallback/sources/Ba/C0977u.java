package Ba;

/* JADX INFO: renamed from: Ba.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0977u implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1195c;

    public /* synthetic */ C0977u(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f1193a = r2
            r0.f1194b = r1
            r0.f1195c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r13 = this;
            r0 = 1
            java.lang.Object r1 = r13.f1194b
            java.lang.Object r2 = r13.f1195c
            int r13 = r13.f1193a
            switch(r13) {
                case 0: goto Le8;
                case 1: goto Lc1;
                case 2: goto L24;
                case 3: goto L18;
                default: goto La;
            }
        La:
            com.apple.android.music.mediaapi.models.MusicSummaries r2 = (com.apple.android.music.mediaapi.models.MusicSummaries) r2
            com.apple.android.music.mediaapi.models.MediaEntity r13 = r2.unwrapEntity()
            oi.l r1 = (p308oi.l) r1
            r1.invoke(r13)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L18:
            la.d r1 = (p242la.C5328d) r1
            Ba.X r13 = r1.f63895d
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            r13.invoke(r2)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L24:
            int r13 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r13 = r2.getValue()
            r2 = r13
            N8.q r2 = (N8.q) r2
            com.apple.android.music.collection2.fragment.AlbumPageFragment r1 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r1
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r13 = r1.y1()
            com.apple.android.music.mediaapi.models.MediaEntity r13 = r13.getData()
            com.apple.android.music.mediaapi.models.Album r13 = (com.apple.android.music.mediaapi.models.Album) r13
            if (r13 != 0) goto L3f
            goto Lbe
        L3f:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r3 = r1.y1()
            Qj.x0 r3 = r3.isAddMusicMode()
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L54
            goto Lbe
        L54:
            android.content.Context r3 = r1.getContext()
            if (r3 != 0) goto L5b
            goto Lbe
        L5b:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r4 = r1.y1()
            F9.a r4 = r4.buildPlayFilter()
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r5 = r1.y1()
            java.lang.String r5 = r5.getRecommendationId()
            E7.i r6 = r1.f39674c
            r6.getClass()
            java.lang.String r6 = "filter"
            kotlin.jvm.internal.l.g(r4, r6)
            r13.getTitle()
            r6 = 0
            if (r5 == 0) goto L89
            int r7 = r5.length()
            if (r7 != 0) goto L82
            goto L89
        L82:
            java.lang.String r7 = "KEY_RECOMMENDATION_ID"
            android.os.Bundle r5 = F9.g.d(r7, r5)
            goto L8a
        L89:
            r5 = r6
        L8a:
            com.apple.android.music.model.CollectionItemView r13 = r13.toCollectionItemView(r5)
            com.apple.android.music.player.L0.K(r13, r4, r3, r0, r6)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.albumDetail
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
            java.lang.String r5 = r1.getMetricPageId()
            kotlin.Pair r13 = new kotlin.Pair
            java.lang.String r0 = "kind"
            java.lang.String r1 = "album"
            r13.<init>(r0, r1)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "playType"
            java.lang.String r6 = "shuffleAll"
            r0.<init>(r1, r6)
            kotlin.Pair[] r13 = new kotlin.Pair[]{r13, r0}
            java.util.Map r8 = p042bi.H.s(r13)
            r9 = 0
            r12 = 688(0x2b0, float:9.64E-43)
            r6 = 0
            r7 = 0
            java.lang.String r10 = "button"
            r11 = 0
            com.apple.android.music.metrics.c.h(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
        Lbe:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Lc1:
            java.util.HashMap<java.lang.String, java.lang.String> r13 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r1
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r13 = r1.A1()
            J9.a r13 = r13.getPlaylistSession()
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            if (r13 == 0) goto Ldd
            boolean r13 = r13.B()
            if (r13 != r0) goto Ldd
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            r2.setValue(r13)
            goto Le5
        Ldd:
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            r2.setValue(r13)
            r1.onBackPressed()
        Le5:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Le8:
            oi.a r1 = (p308oi.a) r1
            if (r1 == 0) goto Lf0
            r1.invoke()
            goto Lf9
        Lf0:
            android.view.View r2 = (android.view.View) r2
            O4.w r13 = Hj.d.b(r2)
            r13.f()
        Lf9:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
