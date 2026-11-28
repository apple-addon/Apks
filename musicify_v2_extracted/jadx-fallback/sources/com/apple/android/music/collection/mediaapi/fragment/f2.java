package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f2<T, R> implements Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment f39139a;

    public f2(com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f39139a = r1
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final java.lang.Object mo3apply(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            com.apple.android.music.search.f$a r8 = (com.apple.android.music.search.f.a) r8
            java.lang.String r1 = "searchQueryEvent"
            kotlin.jvm.internal.l.g(r8, r1)
            java.util.HashMap<java.lang.String, java.lang.String> r1 = com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.f38999x
            java.lang.String r8 = r8.f48836a
            kotlin.jvm.internal.l.d(r8)
            int r1 = r8.length()
            int r1 = r1 - r0
            r2 = 0
            r3 = r2
            r4 = r3
        L17:
            if (r3 > r1) goto L3b
            if (r4 != 0) goto L1d
            r5 = r3
            goto L1e
        L1d:
            r5 = r1
        L1e:
            char r5 = r8.charAt(r5)
            r6 = 32
            int r5 = kotlin.jvm.internal.l.h(r5, r6)
            if (r5 > 0) goto L2c
            r5 = r0
            goto L2d
        L2c:
            r5 = r2
        L2d:
            if (r4 != 0) goto L35
            if (r5 != 0) goto L33
            r4 = r0
            goto L17
        L33:
            int r3 = r3 + r0
            goto L17
        L35:
            if (r5 != 0) goto L38
            goto L3b
        L38:
            int r1 = r1 + (-1)
            goto L17
        L3b:
            int r1 = r1 + r0
            java.lang.CharSequence r8 = r8.subSequence(r3, r1)
            java.lang.String r8 = r8.toString()
            boolean r1 = android.text.TextUtils.isEmpty(r8)
            com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r7 = r7.f39139a
            if (r1 == 0) goto L6c
            java.lang.String r1 = r7.f39005f
            if (r1 == 0) goto L6c
            int r1 = r1.length()
            if (r1 <= 0) goto L6c
            android.view.View r1 = r7.getView()
            if (r1 == 0) goto L65
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r1 = r7.s1()
            r2 = 0
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.getRecentAndUserPlaylistFromLibrary$default(r1, r2, r0, r2)
            goto L6c
        L65:
            com.apple.android.music.common.views.CustomSearchView r0 = r7.f39003d
            if (r0 == 0) goto L6c
            r0.clearFocus()
        L6c:
            r7.f39005f = r8
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r7 = r7.s1()
            r7.getRecentAndUserPlaylistFromLibrary(r8)
            Kh.i r7 = Kh.i.f11080a
            return r7
    }
}
