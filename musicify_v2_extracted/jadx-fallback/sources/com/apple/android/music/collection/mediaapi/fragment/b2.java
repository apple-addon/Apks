package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b2 implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39093b;

    public /* synthetic */ b2(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f39092a = r2
            r0.f39093b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r4) {
            r3 = this;
            java.lang.Object r0 = r3.f39093b
            int r3 = r3.f39092a
            switch(r3) {
                case 0: goto L25;
                case 1: goto L1a;
                default: goto L7;
            }
        L7:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            int r3 = com.apple.android.music.common.activity.BaseActivity.f41145R0
            com.apple.android.music.common.activity.BaseActivity r0 = (com.apple.android.music.common.activity.BaseActivity) r0
            r0.getClass()
            boolean r3 = r4.booleanValue()
            if (r3 == 0) goto L19
            r0.P0()
        L19:
            return
        L1a:
            com.apple.android.music.commerce.model.FuseSkuDetails r4 = (com.apple.android.music.commerce.model.FuseSkuDetails) r4
            kotlin.jvm.internal.l.d(r4)
            com.apple.android.music.commerce.fragments.OffersFragment r0 = (com.apple.android.music.commerce.fragments.OffersFragment) r0
            r0.q1(r4)
            return
        L25:
            java.util.List r4 = (java.util.List) r4
            java.util.HashMap<java.lang.String, java.lang.String> r3 = com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.f38999x
            java.lang.String r3 = "suggestedPlaylists"
            kotlin.jvm.internal.l.g(r4, r3)
            r3 = r4
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L5d
            com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment) r0
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r3 = r0.s1()
            androidx.lifecycle.MutableLiveData r3 = r3.getLibraryUserPlaylistResultLiveData()
            java.lang.Object r3 = r3.getValue()
            com.apple.android.medialibrary.results.l r3 = (com.apple.android.medialibrary.results.l) r3
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r1 = r0.s1()
            androidx.lifecycle.H r1 = r1.getLibraryUserPlaylistWithAddToPlaylistItem()
            java.lang.Object r1 = r1.getValue()
            java.util.Set r1 = (java.util.Set) r1
            com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r0 = r0.f39001b
            if (r0 == 0) goto L5d
            r2 = 0
            r0.setData(r4, r3, r2, r1)
        L5d:
            return
    }
}
