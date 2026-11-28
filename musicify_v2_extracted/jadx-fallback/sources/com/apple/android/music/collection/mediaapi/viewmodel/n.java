package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39631b;

    public /* synthetic */ n(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f39630a = r2
            r0.f39631b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r11) {
            r10 = this;
            java.lang.Object r0 = r10.f39631b
            int r10 = r10.f39630a
            switch(r10) {
                case 0: goto L96;
                default: goto L7;
            }
        L7:
            com.apple.android.music.common.T0 r11 = (com.apple.android.music.common.T0) r11
            com.apple.android.music.model.notifications.BannerTargetLocation r10 = com.apple.android.music.listennow.ListenNowFragment.f45070d0
            java.lang.String r10 = "userProfileResult"
            kotlin.jvm.internal.l.g(r11, r10)
            com.apple.android.music.common.U0 r10 = r11.f40702a
            if (r10 != 0) goto L16
            r1 = -1
            goto L1e
        L16:
            int[] r1 = com.apple.android.music.listennow.ListenNowFragment.b.f45093a
            int r2 = r10.ordinal()
            r1 = r1[r2]
        L1e:
            r2 = 1
            if (r1 != r2) goto L92
            r3 = r0
            com.apple.android.music.listennow.ListenNowFragment r3 = (com.apple.android.music.listennow.ListenNowFragment) r3
            com.apple.android.music.listennow.ListenNowViewModel r10 = r3.D1()
            androidx.lifecycle.H r10 = r10.getRecommendationsLiveResult()
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.common.T0 r10 = (com.apple.android.music.common.T0) r10
            if (r10 == 0) goto L95
            T r10 = r10.f40704c
            r4 = r10
            java.util.List r4 = (java.util.List) r4
            T r10 = r11.f40704c
            r5 = r10
            com.apple.android.music.mediaapi.models.SocialProfile r5 = (com.apple.android.music.mediaapi.models.SocialProfile) r5
            com.apple.android.music.viewmodel.SocialBadgingViewModel r10 = r3.B1()
            androidx.lifecycle.H r10 = r10.getSocialBadgingLiveResult()
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.common.T0 r10 = (com.apple.android.music.common.T0) r10
            r11 = 0
            if (r10 == 0) goto L55
            T r10 = r10.f40704c
            java.util.Map r10 = (java.util.Map) r10
            r6 = r10
            goto L56
        L55:
            r6 = r11
        L56:
            com.apple.android.music.listennow.ListenNowViewModel r10 = r3.D1()
            androidx.lifecycle.H r10 = r10.getLiveEventInflectionPointsLiveResult()
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.common.T0 r10 = (com.apple.android.music.common.T0) r10
            if (r10 == 0) goto L6c
            T r10 = r10.f40704c
            java.util.Map r10 = (java.util.Map) r10
            r7 = r10
            goto L6d
        L6c:
            r7 = r11
        L6d:
            Q7.n$a r10 = Q7.n.f15730a
            com.apple.android.music.listennow.ListenNowViewModel r0 = r3.D1()
            androidx.lifecycle.H r0 = r0.getUpsellBannerLiveResult()
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            if (r0 == 0) goto L83
            T r11 = r0.f40704c
            R7.a r11 = (R7.a) r11
        L83:
            r10.getClass()
            com.apple.android.music.model.BaseCollectionItemView r8 = Q7.n.a.e(r11)
            com.apple.android.music.listennow.b r9 = r3.A1()
            r3.F1(r4, r5, r6, r7, r8, r9)
            goto L95
        L92:
            java.util.Objects.toString(r10)
        L95:
            return
        L96:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r0
            com.apple.android.medialibrary.playlist.events.f r11 = (com.apple.android.medialibrary.playlist.events.f) r11
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.e(r0, r11)
            return
    }
}
