package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f49015b;

    public /* synthetic */ l(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f49014a = r2
            r0.f49015b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r1) {
            r0 = this;
            androidx.fragment.app.o r1 = r0.f49015b
            int r0 = r0.f49014a
            switch(r0) {
                case 0: goto Le;
                default: goto L7;
            }
        L7:
            r0 = 0
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog r1 = (com.apple.android.music.settings.fragment.GiftCardRedeemDialog) r1
            r1.e1(r0)
            return
        Le:
            int r0 = com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment.f48948x
            com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment r1 = (com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment) r1
            r1.popUntilAddMusicFragment()
            return
    }
}
