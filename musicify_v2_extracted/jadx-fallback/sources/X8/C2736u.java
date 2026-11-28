package X8;

/* JADX INFO: renamed from: X8.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2736u implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f26084b;

    public /* synthetic */ C2736u(com.apple.android.music.common.BaseActivityFragment r1, int r2) {
            r0 = this;
            r0.f26083a = r2
            r0.f26084b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            com.apple.android.music.common.BaseActivityFragment r1 = r4.f26084b
            int r4 = r4.f26083a
            switch(r4) {
                case 0: goto L3b;
                case 1: goto L2a;
                case 2: goto L22;
                default: goto L8;
            }
        L8:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r5.getClass()
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r4 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r1
            android.view.View r4 = r1.getView()
            if (r4 == 0) goto L21
            Sb.h5 r5 = new Sb.h5
            r5.<init>(r1, r0)
            r0 = 700(0x2bc, double:3.46E-321)
            r4.postDelayed(r5, r0)
        L21:
            return
        L22:
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment) r1
            java.util.List r5 = (java.util.List) r5
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.t1(r1, r5)
            return
        L2a:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            int r4 = com.apple.android.music.amplify.AmplifyRedeemCodeFragment.f38311k
            kotlin.jvm.internal.l.d(r5)
            boolean r4 = r5.booleanValue()
            com.apple.android.music.amplify.AmplifyRedeemCodeFragment r1 = (com.apple.android.music.amplify.AmplifyRedeemCodeFragment) r1
            r1.showLoader(r4)
            return
        L3b:
            com.apple.android.music.common.T0 r5 = (com.apple.android.music.common.T0) r5
            int r4 = com.apple.android.music.groupings.EditorialGroupingViewFragment.f43256j
            java.lang.String r4 = "groupingsResult"
            kotlin.jvm.internal.l.g(r5, r4)
            com.apple.android.music.groupings.EditorialGroupingViewFragment r1 = (com.apple.android.music.groupings.EditorialGroupingViewFragment) r1
            r4 = 0
            r1.showLoader(r4)
            com.apple.android.music.common.U0 r2 = r5.f40702a
            if (r2 != 0) goto L50
            r2 = -1
            goto L58
        L50:
            int[] r3 = com.apple.android.music.groupings.EditorialGroupingViewFragment.a.f43265a
            int r2 = r2.ordinal()
            r2 = r3[r2]
        L58:
            if (r2 == r0) goto L86
            r5 = 2
            if (r2 == r5) goto L7c
            r5 = 3
            if (r2 == r5) goto L72
            r4 = 4
            if (r2 == r4) goto L64
            goto Lc2
        L64:
            boolean r4 = r1.s1()
            if (r4 != 0) goto L6e
            r1.showResponseErrorPage(r0)
            goto Lc2
        L6e:
            C3.C0993k.e()
            goto Lc2
        L72:
            boolean r5 = r1.s1()
            if (r5 != 0) goto L6e
            r1.showResponseErrorPage(r4)
            goto Lc2
        L7c:
            boolean r4 = r1.s1()
            if (r4 != 0) goto L6e
            r1.showNetworkErrorPage()
            goto Lc2
        L86:
            com.apple.android.music.groupings.EditorialGroupingPageViewModel r4 = r1.r1()
            androidx.lifecycle.H r4 = r4.getExtrasLiveResult()
            java.lang.Object r4 = r4.getValue()
            X8.o0 r4 = (X8.o0) r4
            T r5 = r5.f40704c
            java.util.List r5 = (java.util.List) r5
            androidx.lifecycle.d0 r0 = r1.f43261e
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.viewmodel.SocialBadgingViewModel r0 = (com.apple.android.music.viewmodel.SocialBadgingViewModel) r0
            androidx.lifecycle.H r0 = r0.getSocialBadgingLiveResult()
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            r2 = 0
            if (r0 == 0) goto Lb2
            T r0 = r0.f40704c
            java.util.Map r0 = (java.util.Map) r0
            goto Lb3
        Lb2:
            r0 = r2
        Lb3:
            r1.removeErrorPage()
            com.apple.android.music.groupings.EditorialGroupingEpoxyController r3 = r1.f43259c
            if (r3 == 0) goto Lbd
            r3.setData(r2, r5, r4, r0)
        Lbd:
            java.lang.String r4 = r1.pageUrl
            r1.onPageContentReady(r4)
        Lc2:
            return
    }
}
