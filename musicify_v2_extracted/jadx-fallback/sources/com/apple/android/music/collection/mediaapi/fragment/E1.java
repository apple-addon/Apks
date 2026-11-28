package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class E1 implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f38722b;

    public /* synthetic */ E1(com.apple.android.music.common.BaseActivityFragment r1, int r2) {
            r0 = this;
            r0.f38721a = r2
            r0.f38722b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r12) {
            r11 = this;
            r0 = 0
            r1 = 0
            com.apple.android.music.common.BaseActivityFragment r2 = r11.f38722b
            r3 = 1
            int r11 = r11.f38721a
            switch(r11) {
                case 0: goto Le1;
                default: goto La;
            }
        La:
            com.apple.android.music.common.T0 r12 = (com.apple.android.music.common.T0) r12
            com.apple.android.music.model.notifications.BannerTargetLocation r11 = com.apple.android.music.listennow.ListenNowFragment.f45070d0
            java.lang.String r11 = "refreshResult"
            kotlin.jvm.internal.l.g(r12, r11)
            com.apple.android.music.common.U0 r11 = r12.f40702a
            if (r11 != 0) goto L19
            r4 = -1
            goto L21
        L19:
            int[] r4 = com.apple.android.music.listennow.ListenNowFragment.b.f45093a
            int r5 = r11.ordinal()
            r4 = r4[r5]
        L21:
            if (r4 != r3) goto Ldd
            T r11 = r12.f40704c
            com.apple.android.music.mediaapi.models.Recommendation r11 = (com.apple.android.music.mediaapi.models.Recommendation) r11
            if (r11 == 0) goto Le0
            r4 = r2
            com.apple.android.music.listennow.ListenNowFragment r4 = (com.apple.android.music.listennow.ListenNowFragment) r4
            com.apple.android.music.listennow.ListenNowViewModel r12 = r4.D1()
            androidx.lifecycle.H r12 = r12.getRecommendationsLiveResult()
            java.lang.Object r12 = r12.getValue()
            com.apple.android.music.common.T0 r12 = (com.apple.android.music.common.T0) r12
            if (r12 == 0) goto Le0
            T r12 = r12.f40704c
            r5 = r12
            java.util.List r5 = (java.util.List) r5
            if (r5 == 0) goto Le0
            r12 = r5
            java.util.Collection r12 = (java.util.Collection) r12
            int r12 = r12.size()
        L4a:
            if (r1 >= r12) goto Le0
            java.lang.Object r2 = r5.get(r1)
            com.apple.android.music.mediaapi.models.Recommendation r2 = (com.apple.android.music.mediaapi.models.Recommendation) r2
            java.lang.String r2 = r2.getId()
            if (r2 == 0) goto Lda
            java.lang.String r6 = r11.getId()
            boolean r2 = r2.equals(r6)
            if (r2 != r3) goto Lda
            java.lang.Object r12 = r5.get(r1)
            java.util.Objects.toString(r12)
            r11.toString()
            r5.set(r1, r11)
            com.apple.android.music.listennow.ListenNowViewModel r11 = r4.D1()
            androidx.lifecycle.H r11 = r11.getUserSocialProfileLiveResult()
            java.lang.Object r11 = r11.getValue()
            com.apple.android.music.common.T0 r11 = (com.apple.android.music.common.T0) r11
            if (r11 == 0) goto L85
            T r11 = r11.f40704c
            com.apple.android.music.mediaapi.models.SocialProfile r11 = (com.apple.android.music.mediaapi.models.SocialProfile) r11
            r6 = r11
            goto L86
        L85:
            r6 = r0
        L86:
            com.apple.android.music.viewmodel.SocialBadgingViewModel r11 = r4.B1()
            androidx.lifecycle.H r11 = r11.getSocialBadgingLiveResult()
            java.lang.Object r11 = r11.getValue()
            com.apple.android.music.common.T0 r11 = (com.apple.android.music.common.T0) r11
            if (r11 == 0) goto L9c
            T r11 = r11.f40704c
            java.util.Map r11 = (java.util.Map) r11
            r7 = r11
            goto L9d
        L9c:
            r7 = r0
        L9d:
            com.apple.android.music.listennow.ListenNowViewModel r11 = r4.D1()
            androidx.lifecycle.H r11 = r11.getLiveEventInflectionPointsLiveResult()
            java.lang.Object r11 = r11.getValue()
            com.apple.android.music.common.T0 r11 = (com.apple.android.music.common.T0) r11
            if (r11 == 0) goto Lb3
            T r11 = r11.f40704c
            java.util.Map r11 = (java.util.Map) r11
            r8 = r11
            goto Lb4
        Lb3:
            r8 = r0
        Lb4:
            Q7.n$a r11 = Q7.n.f15730a
            com.apple.android.music.listennow.ListenNowViewModel r12 = r4.D1()
            androidx.lifecycle.H r12 = r12.getUpsellBannerLiveResult()
            java.lang.Object r12 = r12.getValue()
            com.apple.android.music.common.T0 r12 = (com.apple.android.music.common.T0) r12
            if (r12 == 0) goto Lcb
            T r12 = r12.f40704c
            r0 = r12
            R7.a r0 = (R7.a) r0
        Lcb:
            r11.getClass()
            com.apple.android.music.model.BaseCollectionItemView r9 = Q7.n.a.e(r0)
            com.apple.android.music.listennow.b r10 = r4.A1()
            r4.F1(r5, r6, r7, r8, r9, r10)
            goto Le0
        Lda:
            int r1 = r1 + r3
            goto L4a
        Ldd:
            java.util.Objects.toString(r11)
        Le0:
            return
        Le1:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            r12.getClass()
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r2
            boolean r11 = r2.f38943k
            if (r11 != 0) goto Led
            goto L104
        Led:
            m7.f r11 = r2.z1()
            r2.v1(r11, r1)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r11 = r2.f38940g
            java.lang.String r12 = "playlistPageController"
            if (r11 == 0) goto L109
            r11.clearCachedHeader()
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r11 = r2.f38940g
            if (r11 == 0) goto L105
            r11.requestForcedModelBuild()
        L104:
            return
        L105:
            kotlin.jvm.internal.l.m(r12)
            throw r0
        L109:
            kotlin.jvm.internal.l.m(r12)
            throw r0
    }
}
