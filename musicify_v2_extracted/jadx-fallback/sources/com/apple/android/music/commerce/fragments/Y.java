package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Y implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f40206b;

    public /* synthetic */ Y(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f40205a = r2
            r0.f40206b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r10) {
            r9 = this;
            r0 = 0
            androidx.fragment.app.o r1 = r9.f40206b
            int r9 = r9.f40205a
            switch(r9) {
                case 0: goto L78;
                case 1: goto L5d;
                default: goto L8;
            }
        L8:
            r6 = r10
            java.util.List r6 = (java.util.List) r6
            int r9 = com.apple.android.music.library2.LibraryRecyclerContentFragment.f44101d0
            java.lang.String r9 = "recents"
            kotlin.jvm.internal.l.g(r6, r9)
            r3 = r1
            com.apple.android.music.library2.LibraryRecyclerContentFragment r3 = (com.apple.android.music.library2.LibraryRecyclerContentFragment) r3
            r3.showLoader(r0)
            com.apple.android.music.library2.LibraryViewModel r9 = r3.getLibraryViewModel()
            androidx.lifecycle.H r9 = r9.getTitlesLiveResult()
            java.lang.Object r9 = r9.getValue()
            r4 = r9
            com.apple.android.music.library2.I r4 = (com.apple.android.music.library2.I) r4
            com.apple.android.music.library2.LibraryViewModel r9 = r3.getLibraryViewModel()
            androidx.lifecycle.H r9 = r9.getHeadersLiveResult()
            java.lang.Object r9 = r9.getValue()
            r5 = r9
            java.util.List r5 = (java.util.List) r5
            com.apple.android.music.library2.LibraryViewModel r9 = r3.getLibraryViewModel()
            androidx.lifecycle.H r9 = r9.getBannerProgressLiveResult()
            java.lang.Object r9 = r9.getValue()
            r7 = r9
            com.apple.android.music.library2.a r7 = (com.apple.android.music.library2.C3643a) r7
            com.apple.android.music.common.banner.ActionBannerViewModel r9 = r3.y1()
            androidx.lifecycle.H r9 = r9.getActionBannerLiveResult()
            java.lang.Object r9 = r9.getValue()
            r8 = r9
            Q7.e r8 = (Q7.e) r8
            com.apple.android.music.library2.o r2 = new com.apple.android.music.library2.o
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r3.t1(r2)
            return
        L5d:
            com.apple.android.music.library.model.LibraryState r10 = (com.apple.android.music.library.model.LibraryState) r10
            int r9 = com.apple.android.music.library.fragments.LibraryPinsFragment.f43875Q
            com.apple.android.music.library.fragments.LibraryPinsFragment r1 = (com.apple.android.music.library.fragments.LibraryPinsFragment) r1
            com.apple.android.music.library.LibraryPinsViewModel r9 = r1.z1()
            com.apple.android.music.library.model.LibraryState r9 = r9.getCurrentLibraryState()
            if (r9 == r10) goto L77
            com.apple.android.music.library.LibraryPinsViewModel r9 = r1.z1()
            r9.setCurrentLibraryState(r10)
            r1.loadData()
        L77:
            return
        L78:
            java.lang.Integer r10 = (java.lang.Integer) r10
            com.apple.android.music.commerce.fragments.WelcomeUpsellFragment r1 = (com.apple.android.music.commerce.fragments.WelcomeUpsellFragment) r1
            if (r10 != 0) goto L7f
            goto L88
        L7f:
            int r9 = r10.intValue()
            if (r9 != 0) goto L88
            r1.showLoader(r0, r0)
        L88:
            if (r10 != 0) goto L8b
            goto L95
        L8b:
            int r9 = r10.intValue()
            r10 = 1
            if (r9 != r10) goto L95
            r1.showLoader(r10, r0)
        L95:
            return
    }
}
