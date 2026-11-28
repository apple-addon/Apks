package Gf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5427b;

    public /* synthetic */ m(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5426a = r2
            r0.f5427b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r12) {
            r11 = this;
            r12 = 1
            java.lang.Object r0 = r11.f5427b
            int r11 = r11.f5426a
            switch(r11) {
                case 0: goto La2;
                case 1: goto L9c;
                case 2: goto L87;
                default: goto L8;
            }
        L8:
            int r11 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.f48920u0
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r0 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment) r0
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r11 = r0.f2844c0
            if (r11 == 0) goto L86
            com.apple.android.music.mediaapi.models.internals.Citation[] r11 = r11.citations
            if (r11 == 0) goto L86
            int r1 = r11.length
            if (r1 <= r12) goto L38
            androidx.fragment.app.t r11 = r0.getActivity()
            if (r11 == 0) goto L86
            com.apple.android.music.common.actionsheet.T r12 = new com.apple.android.music.common.actionsheet.T
            r12.<init>()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r12.setArguments(r0)
            androidx.fragment.app.H r11 = r11.M()
            java.lang.Class<com.apple.android.music.common.actionsheet.T> r0 = com.apple.android.music.common.actionsheet.T.class
            java.lang.String r0 = r0.getSimpleName()
            r12.show(r11, r0)
            goto L86
        L38:
            boolean r12 = r0.isFragmentFinishing()
            if (r12 != 0) goto L86
            android.content.Context r12 = r0.getContext()
            if (r12 == 0) goto L86
            android.content.Context r1 = r0.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.link
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.Object r12 = p042bi.n.S(r11)
            com.apple.android.music.mediaapi.models.internals.Citation r12 = (com.apple.android.music.mediaapi.models.internals.Citation) r12
            r10 = 0
            if (r12 == 0) goto L5b
            java.lang.String r12 = r12.getUrl()
            r5 = r12
            goto L5c
        L5b:
            r5 = r10
        L5c:
            r6 = 0
            r7 = 0
            java.lang.String r4 = "Source"
            r8 = 0
            java.lang.String r9 = "searchQueryContext"
            com.apple.android.music.metrics.b.u(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            u.a$d r12 = new u.a$d
            r12.<init>()
            u.a r12 = r12.a()
            android.content.Context r0 = r0.requireContext()
            java.lang.Object r11 = p042bi.n.S(r11)
            com.apple.android.music.mediaapi.models.internals.Citation r11 = (com.apple.android.music.mediaapi.models.internals.Citation) r11
            if (r11 == 0) goto L7f
            java.lang.String r10 = r11.getUrl()
        L7f:
            android.net.Uri r11 = android.net.Uri.parse(r10)
            r12.a(r0, r11)
        L86:
            return
        L87:
            int r11 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
            com.apple.android.music.player2.FullScreenVideoActivity r0 = (com.apple.android.music.player2.FullScreenVideoActivity) r0
            com.apple.android.music.player2.FullScreenVideoViewModel r11 = r0.U()
            com.apple.android.music.player2.FullScreenVideoViewModel r0 = r0.U()
            boolean r0 = r0.getArePlayerControlsVisible()
            r12 = r12 ^ r0
            r11.setArePlayerControlsVisible(r12)
            return
        L9c:
            com.apple.android.music.common.fragment.MusicContentFragment r0 = (com.apple.android.music.common.fragment.MusicContentFragment) r0
            r0.p1()
            return
        La2:
            Gf.q r0 = (Gf.q) r0
            r0.u()
            return
    }
}
