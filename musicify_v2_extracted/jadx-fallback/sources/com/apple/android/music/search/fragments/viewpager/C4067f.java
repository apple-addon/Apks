package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4067f implements com.airbnb.epoxy.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment f49006a;

    public C4067f(com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f49006a = r1
            return
    }

    @Override // com.airbnb.epoxy.c0
    public final void a(com.airbnb.epoxy.C3238o r3) {
            r2 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r3, r0)
            int r3 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment.f48906p0
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r3 = r2.f49006a
            z9.f r0 = r3.f48908g0
            java.util.Objects.toString(r0)
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r0 = r3.f48910i0
            if (r0 == 0) goto L15
            r0.removeModelBuildListener(r2)
        L15:
            androidx.fragment.app.o r2 = r3.getParentFragment()
            boolean r0 = r2 instanceof com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment
            r1 = 0
            if (r0 == 0) goto L21
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r2 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment) r2
            goto L22
        L21:
            r2 = r1
        L22:
            if (r2 == 0) goto L27
            r2.L1()
        L27:
            boolean r2 = r3.f48913l0
            if (r2 == 0) goto L2e
            r3.onPageContentReady(r1)
        L2e:
            return
    }
}
