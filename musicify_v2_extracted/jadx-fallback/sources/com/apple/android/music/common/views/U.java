package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class U implements android.view.View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f42480b;

    public /* synthetic */ U(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f42479a = r2
            r0.f42480b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(android.view.View r4, boolean r5) {
            r3 = this;
            androidx.fragment.app.o r0 = r3.f42480b
            int r3 = r3.f42479a
            switch(r3) {
                case 0: goto L6a;
                default: goto L7;
            }
        L7:
            if (r5 == 0) goto L67
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r0 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment) r0
            com.apple.android.music.common.views.CustomSearchView r3 = r0.f48923h0
            r5 = 0
            if (r3 == 0) goto L15
            java.lang.CharSequence r3 = r3.getQuery()
            goto L16
        L15:
            r3 = r5
        L16:
            java.util.Objects.toString(r4)
            java.util.Objects.toString(r3)
            com.apple.android.music.common.views.CustomSearchView r3 = r0.f48923h0
            if (r3 == 0) goto L25
            java.lang.CharSequence r3 = r3.getQuery()
            goto L26
        L25:
            r3 = r5
        L26:
            if (r3 == 0) goto L2e
            boolean r3 = Gj.A.Q(r3)
            if (r3 == 0) goto L4a
        L2e:
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r3 = r0.J1()
            if (r3 == 0) goto L41
            android.content.Context r3 = r3.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DELETE
            java.lang.String r2 = "clearText"
            com.apple.android.music.metrics.b.v(r3, r4, r1, r2, r5)
        L41:
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r3 = r0.f2844c0
            if (r3 == 0) goto L4a
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r3.setSearchCloseButtonClicked(r4)
        L4a:
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r3 = r0.f2844c0
            if (r3 == 0) goto L53
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r3.setShowSearchKeyboardAutomatically(r4)
        L53:
            androidx.fragment.app.t r3 = r0.getActivity()
            if (r3 == 0) goto L69
            boolean r3 = r3.isFinishing()
            if (r3 != 0) goto L69
            O4.w r3 = E1.M.g(r0)
            r3.f()
            goto L69
        L67:
            int r3 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.f48920u0
        L69:
            return
        L6a:
            com.apple.android.music.common.views.EmojiSearchFragment r0 = (com.apple.android.music.common.views.EmojiSearchFragment) r0
            java.lang.String r3 = r0.f42300c
            if (r5 != 0) goto L73
            com.apple.android.music.utils.ExtensionsKt.w(r0)
        L73:
            return
    }
}
