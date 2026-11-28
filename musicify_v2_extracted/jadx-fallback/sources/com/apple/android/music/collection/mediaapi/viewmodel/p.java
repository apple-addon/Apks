package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39636b;

    public /* synthetic */ p(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f39635a = r2
            r0.f39636b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r9) {
            r8 = this;
            java.lang.Object r0 = r8.f39636b
            int r8 = r8.f39635a
            switch(r8) {
                case 0: goto L59;
                default: goto L7;
            }
        L7:
            r3 = r9
            com.apple.android.music.library2.I r3 = (com.apple.android.music.library2.I) r3
            int r8 = com.apple.android.music.library2.LibraryRecyclerContentFragment.f44101d0
            java.lang.String r8 = "titles"
            kotlin.jvm.internal.l.g(r3, r8)
            r2 = r0
            com.apple.android.music.library2.LibraryRecyclerContentFragment r2 = (com.apple.android.music.library2.LibraryRecyclerContentFragment) r2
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
            com.apple.android.music.common.banner.ActionBannerViewModel r8 = r2.y1()
            androidx.lifecycle.H r8 = r8.getActionBannerLiveResult()
            java.lang.Object r8 = r8.getValue()
            r7 = r8
            Q7.e r7 = (Q7.e) r7
            com.apple.android.music.library2.o r1 = new com.apple.android.music.library2.o
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r2.t1(r1)
            return
        L59:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel) r0
            A9.a r9 = (A9.a) r9
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.e(r0, r9)
            return
    }
}
