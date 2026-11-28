package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2915m implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f31577b;

    public /* synthetic */ C2915m(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f31576a = r2
            r0.f31577b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r8) {
            r7 = this;
            java.lang.Object r0 = r7.f31577b
            int r7 = r7.f31576a
            switch(r7) {
                case 0: goto L6e;
                case 1: goto L1c;
                default: goto L7;
            }
        L7:
            com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8
            int r7 = com.apple.android.music.search.fragments.viewpager.C4063b.f48984n0
            if (r8 == 0) goto L10
            r8.getPersistentId()
        L10:
            if (r8 == 0) goto L1b
            com.apple.android.music.search.fragments.viewpager.b r0 = (com.apple.android.music.search.fragments.viewpager.C4063b) r0
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r7 = r0.f48987h0
            if (r7 == 0) goto L1b
            r7.onPersistentIdUpdated(r8)
        L1b:
            return
        L1c:
            r3 = r8
            java.util.List r3 = (java.util.List) r3
            int r7 = com.apple.android.music.library2.LibraryRecyclerContentFragment.f44101d0
            java.lang.String r7 = "headerSectionsList"
            kotlin.jvm.internal.l.g(r3, r7)
            r1 = r0
            com.apple.android.music.library2.LibraryRecyclerContentFragment r1 = (com.apple.android.music.library2.LibraryRecyclerContentFragment) r1
            com.apple.android.music.library2.LibraryViewModel r7 = r1.getLibraryViewModel()
            androidx.lifecycle.H r7 = r7.getTitlesLiveResult()
            java.lang.Object r7 = r7.getValue()
            r2 = r7
            com.apple.android.music.library2.I r2 = (com.apple.android.music.library2.I) r2
            com.apple.android.music.library2.LibraryViewModel r7 = r1.getLibraryViewModel()
            androidx.lifecycle.H r7 = r7.getRecentItemsLiveResult()
            java.lang.Object r7 = r7.getValue()
            r4 = r7
            java.util.List r4 = (java.util.List) r4
            com.apple.android.music.library2.LibraryViewModel r7 = r1.getLibraryViewModel()
            androidx.lifecycle.H r7 = r7.getBannerProgressLiveResult()
            java.lang.Object r7 = r7.getValue()
            r5 = r7
            com.apple.android.music.library2.a r5 = (com.apple.android.music.library2.C3643a) r5
            com.apple.android.music.common.banner.ActionBannerViewModel r7 = r1.y1()
            androidx.lifecycle.H r7 = r7.getActionBannerLiveResult()
            java.lang.Object r7 = r7.getValue()
            r6 = r7
            Q7.e r6 = (Q7.e) r6
            com.apple.android.music.library2.o r0 = new com.apple.android.music.library2.o
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r1.t1(r0)
            return
        L6e:
            Pj.t r0 = (Pj.t) r0
            r0.e(r8)
            return
    }
}
