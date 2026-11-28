package com.apple.android.music.listennow;

/* JADX INFO: renamed from: com.apple.android.music.listennow.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3763m implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45246b;

    public /* synthetic */ ViewOnClickListenerC3763m(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f45245a = r2
            r0.f45246b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r4) {
            r3 = this;
            java.lang.Object r4 = r3.f45246b
            int r3 = r3.f45245a
            switch(r3) {
                case 0: goto Lf;
                default: goto L7;
            }
        L7:
            int r3 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.f48920u0
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r4 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment) r4
            r4.popUntilAddMusicFragment()
            return
        Lf:
            com.apple.android.music.listennow.ListenNowEpoxyController r4 = (com.apple.android.music.listennow.ListenNowEpoxyController) r4
            com.apple.android.music.listennow.ListenNowEpoxyController.access$handleTooltipDismiss(r4)
            android.content.Context r3 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMCtx$p(r4)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.CLOSE
            java.lang.String r1 = "Close"
            r2 = 0
            com.apple.android.music.metrics.b.v(r3, r4, r0, r1, r2)
            return
    }
}
