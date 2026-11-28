package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39638b;

    public /* synthetic */ q(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f39637a = r2
            r0.f39638b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r9) {
            r8 = this;
            java.lang.Object r0 = r8.f39638b
            int r8 = r8.f39637a
            switch(r8) {
                case 0: goto L62;
                default: goto L7;
            }
        L7:
            r7 = r9
            Q7.e r7 = (Q7.e) r7
            int r8 = com.apple.android.music.library2.LibraryRecyclerContentFragment.f44101d0
            r2 = r0
            com.apple.android.music.library2.LibraryRecyclerContentFragment r2 = (com.apple.android.music.library2.LibraryRecyclerContentFragment) r2
            com.apple.android.music.library2.LibraryViewModel r8 = r2.getLibraryViewModel()
            androidx.lifecycle.H r8 = r8.getTitlesLiveResult()
            java.lang.Object r8 = r8.getValue()
            r3 = r8
            com.apple.android.music.library2.I r3 = (com.apple.android.music.library2.I) r3
            com.apple.android.music.library2.LibraryViewModel r8 = r2.getLibraryViewModel()
            androidx.lifecycle.H r8 = r8.getHeadersLiveResult()
            java.lang.Object r8 = r8.getValue()
            r4 = r8
            java.util.List r4 = (java.util.List) r4
            com.apple.android.music.library2.LibraryViewModel r8 = r2.getLibraryViewModel()
            androidx.lifecycle.H r8 = r8.getRecentItemsLiveResult()
            java.lang.Object r8 = r8.getValue()
            r5 = r8
            java.util.List r5 = (java.util.List) r5
            com.apple.android.music.library2.LibraryViewModel r8 = r2.getLibraryViewModel()
            androidx.lifecycle.H r8 = r8.getBannerProgressLiveResult()
            java.lang.Object r8 = r8.getValue()
            r6 = r8
            com.apple.android.music.library2.a r6 = (com.apple.android.music.library2.C3643a) r6
            com.apple.android.music.library2.o r1 = new com.apple.android.music.library2.o
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r2.t1(r1)
            if (r7 == 0) goto L61
            com.apple.android.music.library2.LibraryMainContentEpoxyController r8 = r2.f44122y
            if (r8 == 0) goto L61
            com.apple.android.music.library2.LibraryRecyclerContentFragment$b r9 = new com.apple.android.music.library2.LibraryRecyclerContentFragment$b
            r9.<init>(r2)
            r8.addModelBuildListener(r9)
        L61:
            return
        L62:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel) r0
            androidx.paging.T r9 = (androidx.paging.T) r9
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.f(r0, r9)
            return
    }
}
