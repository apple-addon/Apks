package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends androidx.viewpager2.widget.ViewPager2.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment f49011a;

    public j(com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r1) {
            r0 = this;
            r0.f49011a = r1
            r0.<init>()
            return
    }

    @Override // androidx.viewpager2.widget.ViewPager2.g
    public final void c(int r5) {
            r4 = this;
            r0 = 0
            int r1 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.f48920u0
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r4 = r4.f49011a
            int r1 = r4.f48924i0
            if (r1 != r5) goto La
            goto L2c
        La:
            boolean r1 = r4.f48925j0
            if (r1 == 0) goto L11
            r4.f48925j0 = r0
            return
        L11:
            r4.f48924i0 = r5
            com.apple.android.music.search.Search2PageResultsViewModel r1 = r4.K1()
            if (r1 == 0) goto L1c
            r1.setSelectedFilterIndex(r5)
        L1c:
            android.view.View r5 = r4.getView()
            if (r5 == 0) goto L2c
            com.apple.android.music.search.fragments.viewpager.g r1 = new com.apple.android.music.search.fragments.viewpager.g
            r1.<init>(r4, r0)
            r2 = 200(0xc8, double:9.9E-322)
            r5.postDelayed(r1, r2)
        L2c:
            return
    }
}
