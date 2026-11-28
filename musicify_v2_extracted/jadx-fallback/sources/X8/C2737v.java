package X8;

/* JADX INFO: renamed from: X8.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2737v implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f26086b;

    public /* synthetic */ C2737v(com.apple.android.music.common.BaseActivityFragment r1, int r2) {
            r0 = this;
            r0.f26085a = r2
            r0.f26086b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r18) {
            r17 = this;
            r0 = r17
            r1 = 1
            r2 = 0
            com.apple.android.music.common.BaseActivityFragment r3 = r0.f26086b
            int r0 = r0.f26085a
            switch(r0) {
                case 0: goto Lfa;
                case 1: goto L15;
                default: goto Lb;
            }
        Lb:
            com.apple.android.music.listennow.ListenNowFragment r3 = (com.apple.android.music.listennow.ListenNowFragment) r3
            r0 = r18
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            com.apple.android.music.listennow.ListenNowFragment.y1(r3, r0)
            return
        L15:
            r0 = r18
            com.apple.android.music.commerce.model.IAPRedeemCodeResponse r0 = (com.apple.android.music.commerce.model.IAPRedeemCodeResponse) r0
            int r4 = com.apple.android.music.amplify.AmplifyRedeemCodeFragment.f38311k
            if (r0 == 0) goto L22
            java.lang.String r4 = r0.getError()
            goto L23
        L22:
            r4 = r2
        L23:
            com.apple.android.music.amplify.AmplifyRedeemCodeFragment r3 = (com.apple.android.music.amplify.AmplifyRedeemCodeFragment) r3
            if (r4 == 0) goto L7e
            com.apple.android.music.commerce.model.ErrorDialog r4 = r0.getDialog()
            if (r4 == 0) goto L7e
            r0.getError()
            com.apple.android.music.commerce.model.ErrorDialog r0 = r0.getDialog()
            if (r0 == 0) goto Lf9
            java.lang.String r4 = r0.getMessage()
            java.lang.String r5 = r0.getExplanation()
            java.lang.String r0 = r0.getOkButtonString()
            q8.l4 r6 = r3.f38312a
            java.lang.String r7 = "mBinding"
            if (r6 == 0) goto L7a
            r6.o0(r1)
            q8.l4 r1 = r3.f38312a
            if (r1 == 0) goto L76
            q8.j4 r1 = r1.f72851Z
            com.apple.android.music.common.views.CustomTextView r1 = r1.f72701Y
            r1.setText(r4)
            q8.l4 r1 = r3.f38312a
            if (r1 == 0) goto L72
            q8.j4 r1 = r1.f72851Z
            com.apple.android.music.common.views.CustomTextView r1 = r1.f72700X
            r1.setText(r5)
            q8.l4 r1 = r3.f38312a
            if (r1 == 0) goto L6e
            q8.j4 r1 = r1.f72851Z
            com.apple.android.music.common.views.CustomTextButton r1 = r1.f72703a0
            r1.setText(r0)
            goto Lf9
        L6e:
            kotlin.jvm.internal.l.m(r7)
            throw r2
        L72:
            kotlin.jvm.internal.l.m(r7)
            throw r2
        L76:
            kotlin.jvm.internal.l.m(r7)
            throw r2
        L7a:
            kotlin.jvm.internal.l.m(r7)
            throw r2
        L7e:
            if (r0 == 0) goto L84
            java.lang.String r2 = r0.getError()
        L84:
            if (r2 == 0) goto L8a
            r0.getError()
            goto Lf9
        L8a:
            if (r0 == 0) goto Lf9
            com.apple.android.music.amplify.AmplifyLoadingViewModel r2 = r3.r1()
            boolean r2 = r2.getHasNavigatedToGoslo()
            if (r2 != 0) goto Lf9
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r4 = r0.getSkuId()
            java.lang.String r5 = "sku_to_buy"
            if (r4 == 0) goto Lae
            java.lang.Object r4 = r2.put(r5, r4)
            java.lang.String r4 = (java.lang.String) r4
        Lae:
            r0.getExternalOfferId()
            java.lang.String r4 = "pageParams"
            r6.putSerializable(r4, r2)
            java.lang.String r2 = r0.getExternalOfferId()
            if (r2 == 0) goto Lc8
            boolean r4 = Gj.A.Q(r2)
            if (r4 == 0) goto Lc3
            goto Lc8
        Lc3:
            java.lang.String r4 = "externa_offer_id"
            r6.putString(r4, r2)
        Lc8:
            java.lang.String r0 = r0.getSkuId()
            r6.putString(r5, r0)
            java.lang.String r0 = "skip_offers_call"
            r6.putBoolean(r0, r1)
            O4.L r7 = new O4.L
            r8 = 0
            r9 = 0
            r10 = 2131361993(0x7f0a00c9, float:1.8343754E38)
            r11 = 0
            r12 = 0
            r13 = -1
            r14 = r13
            r15 = r13
            r16 = r13
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            com.apple.android.music.amplify.AmplifyLoadingViewModel r0 = r3.r1()
            r0.setHasNavigatedToGoslo(r1)
            O4.w r4 = E1.M.g(r3)
            r5 = 2131363341(0x7f0a060d, float:1.8346488E38)
            r8 = 0
            r9 = 8
            M9.p.p(r4, r5, r6, r7, r8, r9)
        Lf9:
            return
        Lfa:
            r0 = r18
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            int r4 = com.apple.android.music.groupings.EditorialGroupingViewFragment.f43256j
            java.lang.String r4 = "badgingResult"
            kotlin.jvm.internal.l.g(r0, r4)
            com.apple.android.music.common.U0 r4 = r0.f40702a
            if (r4 != 0) goto L10b
            r4 = -1
            goto L113
        L10b:
            int[] r5 = com.apple.android.music.groupings.EditorialGroupingViewFragment.a.f43265a
            int r4 = r4.ordinal()
            r4 = r5[r4]
        L113:
            if (r4 != r1) goto L14c
            com.apple.android.music.groupings.EditorialGroupingViewFragment r3 = (com.apple.android.music.groupings.EditorialGroupingViewFragment) r3
            com.apple.android.music.groupings.EditorialGroupingPageViewModel r1 = r3.r1()
            androidx.lifecycle.H r1 = r1.getGroupingsLiveResult()
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.common.T0 r1 = (com.apple.android.music.common.T0) r1
            if (r1 == 0) goto L14c
            com.apple.android.music.groupings.EditorialGroupingPageViewModel r4 = r3.r1()
            androidx.lifecycle.H r4 = r4.getExtrasLiveResult()
            java.lang.Object r4 = r4.getValue()
            X8.o0 r4 = (X8.o0) r4
            T r1 = r1.f40704c
            java.util.List r1 = (java.util.List) r1
            T r0 = r0.f40704c
            java.util.Map r0 = (java.util.Map) r0
            r3.removeErrorPage()
            com.apple.android.music.groupings.EditorialGroupingEpoxyController r5 = r3.f43259c
            if (r5 == 0) goto L147
            r5.setData(r2, r1, r4, r0)
        L147:
            java.lang.String r0 = r3.pageUrl
            r3.onPageContentReady(r0)
        L14c:
            return
    }
}
