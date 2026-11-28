package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3688h implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f44629b;

    public /* synthetic */ C3688h(com.apple.android.music.common.BaseActivityFragment r1, int r2) {
            r0 = this;
            r0.f44628a = r2
            r0.f44629b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r11) {
            r10 = this;
            com.apple.android.music.common.BaseActivityFragment r0 = r10.f44629b
            int r10 = r10.f44628a
            switch(r10) {
                case 0: goto L97;
                default: goto L7;
            }
        L7:
            com.apple.android.music.common.T0 r11 = (com.apple.android.music.common.T0) r11
            com.apple.android.music.model.notifications.BannerTargetLocation r10 = com.apple.android.music.listennow.ListenNowFragment.f45070d0
            java.lang.String r10 = "badgingResult"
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
            if (r1 != r2) goto L93
            r3 = r0
            com.apple.android.music.listennow.ListenNowFragment r3 = (com.apple.android.music.listennow.ListenNowFragment) r3
            com.apple.android.music.listennow.ListenNowViewModel r10 = r3.D1()
            androidx.lifecycle.H r10 = r10.getRecommendationsLiveResult()
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.common.T0 r10 = (com.apple.android.music.common.T0) r10
            if (r10 == 0) goto L96
            T r10 = r10.f40704c
            r4 = r10
            java.util.List r4 = (java.util.List) r4
            com.apple.android.music.listennow.ListenNowViewModel r10 = r3.D1()
            androidx.lifecycle.H r10 = r10.getUserSocialProfileLiveResult()
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.common.T0 r10 = (com.apple.android.music.common.T0) r10
            r0 = 0
            if (r10 == 0) goto L50
            T r10 = r10.f40704c
            com.apple.android.music.mediaapi.models.SocialProfile r10 = (com.apple.android.music.mediaapi.models.SocialProfile) r10
            r5 = r10
            goto L51
        L50:
            r5 = r0
        L51:
            T r10 = r11.f40704c
            r6 = r10
            java.util.Map r6 = (java.util.Map) r6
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
            r7 = r0
        L6d:
            Q7.n$a r10 = Q7.n.f15730a
            com.apple.android.music.listennow.ListenNowViewModel r11 = r3.D1()
            androidx.lifecycle.H r11 = r11.getUpsellBannerLiveResult()
            java.lang.Object r11 = r11.getValue()
            com.apple.android.music.common.T0 r11 = (com.apple.android.music.common.T0) r11
            if (r11 == 0) goto L84
            T r11 = r11.f40704c
            r0 = r11
            R7.a r0 = (R7.a) r0
        L84:
            r10.getClass()
            com.apple.android.music.model.BaseCollectionItemView r8 = Q7.n.a.e(r0)
            com.apple.android.music.listennow.b r9 = r3.A1()
            r3.F1(r4, r5, r6, r7, r8, r9)
            goto L96
        L93:
            java.util.Objects.toString(r10)
        L96:
            return
        L97:
            com.apple.android.music.library.model.LibraryState r11 = (com.apple.android.music.library.model.LibraryState) r11
            int r10 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            java.lang.String r10 = "newState"
            kotlin.jvm.internal.l.g(r11, r10)
            int[] r10 = com.apple.android.music.library3.LibraryComposeContentFragment.l.f44446a
            int r1 = r11.ordinal()
            r10 = r10[r1]
            com.apple.android.music.library3.LibraryComposeContentFragment r0 = (com.apple.android.music.library3.LibraryComposeContentFragment) r0
            java.lang.String r1 = "Refresh loading spinner is explicitly dismissed; cancel the Library page refresh wait task."
            r2 = 0
            switch(r10) {
                case 1: goto Lde;
                case 2: goto Lde;
                case 3: goto Lde;
                case 4: goto Lb6;
                case 5: goto Lb6;
                case 6: goto Lb6;
                default: goto Lb0;
            }
        Lb0:
            ai.n r10 = new ai.n
            r10.<init>()
            throw r10
        Lb6:
            com.apple.android.music.library2.LibraryViewModel r10 = r0.getLibraryViewModel()
            Qj.x0 r10 = r10.getLibraryRefreshingState()
            java.lang.Object r10 = r10.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L10c
            Nj.J0 r10 = r0.f44398y
            if (r10 == 0) goto Ld6
            java.util.concurrent.CancellationException r11 = new java.util.concurrent.CancellationException
            r11.<init>(r1)
            r10.Q(r11)
        Ld6:
            com.apple.android.music.library2.LibraryViewModel r10 = r0.getLibraryViewModel()
            r10.updatePullToRefreshState(r2)
            goto L10c
        Lde:
            r0.l(r2)
            com.apple.android.music.library2.LibraryViewModel r10 = r0.getLibraryViewModel()
            Qj.x0 r10 = r10.getLibraryRefreshingState()
            java.lang.Object r10 = r10.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L10c
            com.apple.android.music.library.model.LibraryState r10 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r11 != r10) goto L10c
            Nj.J0 r10 = r0.f44398y
            if (r10 == 0) goto L105
            java.util.concurrent.CancellationException r11 = new java.util.concurrent.CancellationException
            r11.<init>(r1)
            r10.Q(r11)
        L105:
            com.apple.android.music.library2.LibraryViewModel r10 = r0.getLibraryViewModel()
            r10.updatePullToRefreshState(r2)
        L10c:
            return
    }
}
