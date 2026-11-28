package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f49013b;

    public /* synthetic */ k(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f49012a = r2
            r0.f49013b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r9) {
            r8 = this;
            androidx.fragment.app.o r9 = r8.f49013b
            int r8 = r8.f49012a
            switch(r8) {
                case 0: goto L14;
                default: goto L7;
            }
        L7:
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog r9 = (com.apple.android.music.settings.fragment.GiftCardRedeemDialog) r9
            r9.dismiss()
            r8 = 0
            r9.e1(r8)
            com.apple.android.music.utils.ExtensionsKt.w(r9)
            return
        L14:
            int r8 = com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment.f48948x
            com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment r9 = (com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment) r9
            androidx.viewpager2.widget.ViewPager2 r8 = r9.v1()
            r0 = 0
            if (r8 == 0) goto L53
            int r8 = r8.getCurrentItem()
            if (r8 != 0) goto L3c
            com.apple.android.music.search.fragments.viewpager.b r8 = r9.t1()
            if (r8 == 0) goto L79
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.CANCEL
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            android.content.Context r1 = r8.requireContext()
            r6 = 0
            r7 = 0
            java.lang.String r4 = "cancel"
            r5 = 0
            com.apple.android.music.metrics.b.t(r1, r2, r3, r4, r5, r6, r7)
            goto L79
        L3c:
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r8 = r9.s1()
            if (r8 == 0) goto L79
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.CANCEL
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            android.content.Context r1 = r8.requireContext()
            r6 = 0
            r7 = 0
            java.lang.String r4 = "cancel"
            r5 = 0
            com.apple.android.music.metrics.b.t(r1, r2, r3, r4, r5, r6, r7)
            goto L79
        L53:
            boolean r8 = r9.isAdded()
            if (r8 == 0) goto L64
            androidx.fragment.app.G r8 = r9.getChildFragmentManager()
            java.lang.String r1 = "SEARCH_RECENTLY_SEARCHED_FRAGMENT_TAG"
            androidx.fragment.app.o r8 = r8.E(r1)
            goto L65
        L64:
            r8 = r0
        L65:
            com.apple.android.music.search2.RecentlySearchedFragment r8 = (com.apple.android.music.search2.RecentlySearchedFragment) r8
            if (r8 == 0) goto L79
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.CANCEL
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            android.content.Context r1 = r8.requireContext()
            r6 = 0
            r7 = 0
            java.lang.String r4 = "cancel"
            r5 = 0
            com.apple.android.music.metrics.b.t(r1, r2, r3, r4, r5, r6, r7)
        L79:
            com.apple.android.music.search.SearchViewModel<?> r8 = r9.f48957j
            if (r8 == 0) goto L80
            r8.setCurrentQueryTerm(r0)
        L80:
            r9.dismissKeyboard()
            r9.finish()
            return
    }
}
