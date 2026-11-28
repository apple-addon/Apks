package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3696l implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f44655b;

    public /* synthetic */ C3696l(com.apple.android.music.common.BaseActivityFragment r1, int r2) {
            r0 = this;
            r0.f44654a = r2
            r0.f44655b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r11) {
            r10 = this;
            r0 = 0
            com.apple.android.music.common.BaseActivityFragment r1 = r10.f44655b
            int r10 = r10.f44654a
            switch(r10) {
                case 0: goto Lce;
                case 1: goto L5d;
                default: goto L8;
            }
        L8:
            com.apple.android.music.common.T0 r11 = (com.apple.android.music.common.T0) r11
            int r10 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment.f48906p0
            java.lang.String r10 = "viewModelResult"
            kotlin.jvm.internal.l.g(r11, r10)
            T r10 = r11.f40704c
            com.apple.android.music.search.Search2PageResultsViewModel$c r10 = (com.apple.android.music.search.Search2PageResultsViewModel.c) r10
            if (r10 == 0) goto L1a
            z9.f r2 = r10.f48811b
            goto L1b
        L1a:
            r2 = r0
        L1b:
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r1 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment) r1
            z9.f r3 = r1.f48908g0
            java.util.Objects.toString(r2)
            java.util.Objects.toString(r3)
            if (r10 == 0) goto L2a
            z9.f r2 = r10.f48811b
            goto L2b
        L2a:
            r2 = r0
        L2b:
            z9.f r3 = r1.f48908g0
            if (r2 != r3) goto L5c
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r2 = r1.f48910i0
            if (r2 == 0) goto L3b
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment$c r3 = new com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment$c
            r3.<init>(r1)
            r2.addModelBuildListener(r3)
        L3b:
            z9.f r2 = r1.f48908g0
            if (r10 == 0) goto L4c
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r3 = r10.f48810a
            if (r3 == 0) goto L4c
            java.util.List r3 = r3.getData()
            if (r3 == 0) goto L4c
            r3.size()
        L4c:
            java.util.Objects.toString(r2)
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1 = r1.f48910i0
            if (r1 == 0) goto L5c
            if (r10 == 0) goto L57
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r10.f48810a
        L57:
            com.apple.android.music.common.U0 r10 = r11.f40702a
            r1.setData(r0, r10)
        L5c:
            return
        L5d:
            com.apple.android.music.common.T0 r11 = (com.apple.android.music.common.T0) r11
            com.apple.android.music.model.notifications.BannerTargetLocation r10 = com.apple.android.music.radio2.w.f48228U
            java.lang.String r10 = "recentsResult"
            kotlin.jvm.internal.l.g(r11, r10)
            com.apple.android.music.common.U0 r10 = r11.f40702a
            if (r10 != 0) goto L6c
            r2 = -1
            goto L74
        L6c:
            int[] r2 = com.apple.android.music.radio2.w.a.f48241a
            int r3 = r10.ordinal()
            r2 = r2[r3]
        L74:
            r3 = 1
            if (r2 != r3) goto Lca
            r5 = r1
            com.apple.android.music.radio2.w r5 = (com.apple.android.music.radio2.w) r5
            com.apple.android.music.radio2.RadioViewModel r10 = r5.y1()
            androidx.lifecycle.H r10 = r10.getRadioGroupingsLiveResult()
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.common.T0 r10 = (com.apple.android.music.common.T0) r10
            if (r10 == 0) goto Lcd
            T r10 = r10.f40704c
            r6 = r10
            java.util.List r6 = (java.util.List) r6
            T r10 = r11.f40704c
            r7 = r10
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r7
            com.apple.android.music.viewmodel.SocialBadgingViewModel r10 = r5.x1()
            androidx.lifecycle.H r10 = r10.getSocialBadgingLiveResult()
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.common.T0 r10 = (com.apple.android.music.common.T0) r10
            if (r10 == 0) goto Laa
            T r10 = r10.f40704c
            java.util.Map r10 = (java.util.Map) r10
            r8 = r10
            goto Lab
        Laa:
            r8 = r0
        Lab:
            com.apple.android.music.radio2.RadioViewModel r10 = r5.y1()
            androidx.lifecycle.H r10 = r10.getBannerLiveResult()
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.common.T0 r10 = (com.apple.android.music.common.T0) r10
            if (r10 == 0) goto Lc0
            T r10 = r10.f40704c
            r0 = r10
            R7.a r0 = (R7.a) r0
        Lc0:
            r9 = r0
            Ck.g r4 = new Ck.g
            r4.<init>(r5, r6, r7, r8, r9)
            r5.t1(r4)
            goto Lcd
        Lca:
            java.util.Objects.toString(r10)
        Lcd:
            return
        Lce:
            I7.b r11 = (I7.b) r11
            int r10 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            java.lang.String r10 = "event"
            kotlin.jvm.internal.l.g(r11, r10)
            com.apple.android.music.library3.LibraryComposeContentFragment r1 = (com.apple.android.music.library3.LibraryComposeContentFragment) r1
            r1.onSubscriptionStatusUpdateEvent(r11)
            return
    }
}
