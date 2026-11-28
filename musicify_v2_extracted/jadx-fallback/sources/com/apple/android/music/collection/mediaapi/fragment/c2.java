package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c2 implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f39101b;

    public /* synthetic */ c2(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f39100a = r2
            r0.f39101b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r6) {
            r5 = this;
            r0 = 0
            r1 = 1
            androidx.fragment.app.o r2 = r5.f39101b
            int r5 = r5.f39100a
            switch(r5) {
                case 0: goto L70;
                case 1: goto L59;
                default: goto L9;
            }
        L9:
            com.apple.android.music.common.T0 r6 = (com.apple.android.music.common.T0) r6
            int r5 = com.apple.android.music.room.BaseMediaApiRoomFragment.f48552f
            com.apple.android.music.room.BaseMediaApiRoomFragment r2 = (com.apple.android.music.room.BaseMediaApiRoomFragment) r2
            r5 = 0
            r2.showLoader(r5)
            com.apple.android.music.common.U0 r3 = r6.f40702a
            if (r3 != 0) goto L19
            r3 = -1
            goto L21
        L19:
            int[] r4 = com.apple.android.music.room.BaseMediaApiRoomFragment.a.f48558a
            int r3 = r3.ordinal()
            r3 = r4[r3]
        L21:
            if (r3 == r1) goto L3e
            r0 = 2
            if (r3 == r0) goto L3a
            r0 = 3
            if (r3 == r0) goto L36
            r5 = 4
            if (r3 == r5) goto L32
            com.apple.android.music.common.U0 r5 = r6.f40702a
            java.util.Objects.toString(r5)
            goto L58
        L32:
            r2.showResponseErrorPage(r1)
            goto L58
        L36:
            r2.showResponseErrorPage(r5)
            goto L58
        L3a:
            r2.showNetworkErrorPage()
            goto L58
        L3e:
            com.apple.android.music.viewmodel.SocialBadgingViewModel r5 = r2.t1()
            androidx.lifecycle.H r5 = r5.getSocialBadgingLiveResult()
            java.lang.Object r5 = r5.getValue()
            com.apple.android.music.common.T0 r5 = (com.apple.android.music.common.T0) r5
            if (r5 == 0) goto L53
            T r5 = r5.f40704c
            r0 = r5
            java.util.Map r0 = (java.util.Map) r0
        L53:
            T r5 = r6.f40704c
            r2.z1(r5, r0)
        L58:
            return
        L59:
            java.lang.Integer r6 = (java.lang.Integer) r6
            com.apple.android.music.commerce.fragments.OffersFragment r2 = (com.apple.android.music.commerce.fragments.OffersFragment) r2
            java.lang.String r5 = r2.f40102f
            if (r6 != 0) goto L62
            goto L6f
        L62:
            int r5 = r6.intValue()
            if (r5 != 0) goto L6f
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r5 = r2.n1()
            r5.setPurchaseSuccessful(r1)
        L6f:
            return
        L70:
            com.apple.android.medialibrary.results.l r6 = (com.apple.android.medialibrary.results.l) r6
            java.util.HashMap<java.lang.String, java.lang.String> r5 = com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.f38999x
            java.lang.String r5 = "userPlaylists"
            kotlin.jvm.internal.l.g(r6, r5)
            com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment) r2
            com.apple.android.medialibrary.results.l r5 = r2.f39009k
            if (r5 == 0) goto L82
            r5.release()
        L82:
            r2.f39009k = r6
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r5 = r2.s1()
            androidx.lifecycle.MutableLiveData r5 = r5.getSuggestedPlaylistResultLiveData()
            java.lang.Object r5 = r5.getValue()
            java.util.List r5 = (java.util.List) r5
            if (r5 == 0) goto La9
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r1 = r2.s1()
            androidx.lifecycle.H r1 = r1.getLibraryUserPlaylistWithAddToPlaylistItem()
            java.lang.Object r1 = r1.getValue()
            java.util.Set r1 = (java.util.Set) r1
            com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r2 = r2.f39001b
            if (r2 == 0) goto La9
            r2.setData(r5, r6, r0, r1)
        La9:
            return
    }
}
