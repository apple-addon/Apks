package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class G extends androidx.viewpager2.widget.ViewPager2.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment f48880a;

    public G(com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment r1) {
            r0 = this;
            r0.f48880a = r1
            r0.<init>()
            return
    }

    @Override // androidx.viewpager2.widget.ViewPager2.g
    public final void c(int r12) {
            r11 = this;
            int r0 = com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment.f48977k0
            ja.M0 r1 = p202ja.M0.f60526a
            monitor-enter(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.Throwable -> Lf3
            p202ja.M0.f60532g = r0     // Catch: java.lang.Throwable -> Lf3
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lf3
            monitor-exit(r1)
            ja.E0 r0 = p202ja.M0.c()
            O2.e$a<java.lang.Integer> r1 = p202ja.M0.f60530e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r12)
            r0.h(r1, r2)
            com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment r0 = r11.f48880a
            r0.f48981i0 = r12
            androidx.fragment.app.o r0 = r0.getParentFragment()
            com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment r0 = (com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment) r0
            r1 = 0
            if (r0 == 0) goto L2c
            com.apple.android.music.common.views.CustomSearchView r0 = r0.f48950b
            r2 = r0
            goto L2d
        L2c:
            r2 = r1
        L2d:
            if (r2 == 0) goto L3a
            java.lang.CharSequence r0 = r2.getQuery()
            if (r0 == 0) goto L3a
            java.lang.String r0 = r0.toString()
            goto L3b
        L3a:
            r0 = r1
        L3b:
            com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment r3 = r11.f48880a
            androidx.viewpager2.widget.ViewPager2 r3 = r3.f48978f0
            if (r3 == 0) goto L4b
            int r3 = r3.getCurrentItem()
            if (r3 != 0) goto L4b
            java.lang.String r3 = "AppleMusic"
        L49:
            r7 = r3
            goto L4e
        L4b:
            java.lang.String r3 = "YourLibrary"
            goto L49
        L4e:
            if (r0 == 0) goto Ldd
            int r3 = r0.length()
            if (r3 != 0) goto L58
            goto Ldd
        L58:
            com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment r3 = r11.f48880a
            androidx.viewpager2.widget.ViewPager2 r3 = r3.f48978f0
            r4 = 0
            r5 = 1
            if (r3 == 0) goto La2
            int r3 = r3.getCurrentItem()
            if (r3 != 0) goto La2
            com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment r3 = r11.f48880a
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r3 = r3.J1()
            if (r3 == 0) goto L70
            r3.f48888h0 = r4
        L70:
            com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment r3 = r11.f48880a
            com.apple.android.music.search.fragments.viewpager.b r3 = r3.I1()
            if (r3 == 0) goto Ldd
            r3.f48986g0 = r5
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r4 = r3.f48987h0
            if (r4 == 0) goto L87
            boolean r4 = r4.hasResults()
            if (r4 != r5) goto L87
            r3.onPageContentReady(r1)
        L87:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            android.content.Context r4 = r3.requireContext()
            r9 = 0
            r10 = 0
            r8 = 0
            com.apple.android.music.metrics.b.t(r4, r5, r6, r7, r8, r9, r10)
            r3.K1(r0)     // Catch: java.lang.Exception -> L99
            goto Ldd
        L99:
            r0 = move-exception
            int r1 = com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment.f48977k0
            r0.printStackTrace()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto Ldd
        La2:
            com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment r3 = r11.f48880a
            com.apple.android.music.search.fragments.viewpager.b r3 = r3.I1()
            if (r3 == 0) goto Lac
            r3.f48986g0 = r4
        Lac:
            com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment r3 = r11.f48880a
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r3 = r3.J1()
            if (r3 == 0) goto Ldd
            r3.f48888h0 = r5
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r4 = r3.f48889i0
            if (r4 == 0) goto Lc3
            boolean r4 = r4.hasResults()
            if (r4 != r5) goto Lc3
            r3.onPageContentReady(r1)
        Lc3:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            android.content.Context r4 = r3.requireContext()
            r9 = 0
            r10 = 0
            r8 = 0
            com.apple.android.music.metrics.b.t(r4, r5, r6, r7, r8, r9, r10)
            r3.K1(r0)     // Catch: java.lang.Exception -> Ld5
            goto Ldd
        Ld5:
            r0 = move-exception
            int r1 = com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment.f48977k0
            r0.printStackTrace()
            kotlin.Unit r0 = kotlin.Unit.f62964a
        Ldd:
            if (r2 == 0) goto Lf2
            com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment r11 = r11.f48880a
            if (r12 != 0) goto Leb
            r12 = 2132019407(0x7f1408cf, float:1.9677148E38)
        Le6:
            java.lang.String r11 = r11.getString(r12)
            goto Lef
        Leb:
            r12 = 2132019448(0x7f1408f8, float:1.9677231E38)
            goto Le6
        Lef:
            r2.setQueryHint(r11)
        Lf2:
            return
        Lf3:
            r0 = move-exception
            r11 = r0
            monitor-exit(r1)
            throw r11
    }
}
