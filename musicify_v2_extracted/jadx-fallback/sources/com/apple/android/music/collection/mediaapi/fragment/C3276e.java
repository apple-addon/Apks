package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3276e implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f39123b;

    public /* synthetic */ C3276e(com.apple.android.music.common.BaseActivityFragment r1, int r2) {
            r0 = this;
            r0.f39122a = r2
            r0.f39123b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r5) {
            r4 = this;
            r0 = 0
            r1 = 0
            com.apple.android.music.common.BaseActivityFragment r2 = r4.f39123b
            int r4 = r4.f39122a
            switch(r4) {
                case 0: goto La4;
                case 1: goto L83;
                case 2: goto L5d;
                default: goto L9;
            }
        L9:
            com.apple.android.music.library.model.LibraryState r5 = (com.apple.android.music.library.model.LibraryState) r5
            int r4 = com.apple.android.music.library2.LibraryRecyclerContentFragment.f44101d0
            java.lang.String r4 = "newState"
            kotlin.jvm.internal.l.g(r5, r4)
            int[] r4 = com.apple.android.music.library2.LibraryRecyclerContentFragment.a.f44123a
            int r3 = r5.ordinal()
            r4 = r4[r3]
            com.apple.android.music.library2.LibraryRecyclerContentFragment r2 = (com.apple.android.music.library2.LibraryRecyclerContentFragment) r2
            java.lang.String r3 = "binding"
            switch(r4) {
                case 1: goto L3c;
                case 2: goto L3c;
                case 3: goto L3c;
                case 4: goto L27;
                case 5: goto L27;
                case 6: goto L27;
                default: goto L21;
            }
        L21:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L27:
            q8.F4 r4 = r2.f44121x
            if (r4 == 0) goto L38
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r4 = r4.f69915a0
            boolean r5 = r4.f33862c
            if (r5 == 0) goto L34
            r2.z1()
        L34:
            r4.setEnabled(r0)
            goto L58
        L38:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L3c:
            r2.l(r0)
            q8.F4 r4 = r2.f44121x
            if (r4 == 0) goto L59
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r4 = r4.f69915a0
            boolean r1 = r4.f33862c
            if (r1 == 0) goto L50
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r5 != r1) goto L50
            r2.z1()
        L50:
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.NORMAL
            if (r5 != r1) goto L55
            r0 = 1
        L55:
            r4.setEnabled(r0)
        L58:
            return
        L59:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L5d:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            int r4 = com.apple.android.music.library.fragments.LibraryDetailsPageFragment.f43795w0
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r2 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r2
            r2.getClass()
            boolean r4 = r5.booleanValue()
            if (r4 == 0) goto L82
            com.apple.android.music.library.LibraryDetailsViewModel r4 = r2.f43810e0
            boolean r4 = r4.isArtistDetailPage()
            if (r4 == 0) goto L82
            q8.s8 r4 = r2.f43820o0
            com.apple.android.music.common.views.CustomTextView r4 = r4.f73448i0
            r4.setEnabled(r0)
            q8.s8 r4 = r2.f43820o0
            com.apple.android.music.common.CustomImageView r4 = r4.f73438Y
            r4.setEnabled(r0)
        L82:
            return
        L83:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r4 = r5.booleanValue()
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r2
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r5 = r2.f38940g
            java.lang.String r0 = "playlistPageController"
            if (r5 == 0) goto La0
            r5.setLoadingMoreSearchResults(r4)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r4 = r2.f38940g
            if (r4 == 0) goto L9c
            r4.requestModelBuild()
            return
        L9c:
            kotlin.jvm.internal.l.m(r0)
            throw r1
        La0:
            kotlin.jvm.internal.l.m(r0)
            throw r1
        La4:
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment) r2
            java.util.List r5 = (java.util.List) r5
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.u1(r2, r5)
            return
    }
}
