package com.apple.android.music.commerce.billing.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 X2\u00020\u0001:\u0001XB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001f\u0010\u0013J\u000f\u0010 \u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b \u0010\u001bJ\u000f\u0010!\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b!\u0010\u001bJ\u000f\u0010\"\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\"\u0010\u0013J\u0017\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u0004\u0018\u00010\u00112\b\u0010'\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b*\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00100R$\u00101\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0013\"\u0004\b4\u00105R$\u00106\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00102\u001a\u0004\b7\u0010\u0013\"\u0004\b8\u00105R$\u00109\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00102\u001a\u0004\b:\u0010\u0013\"\u0004\b;\u00105RB\u0010>\u001a\"\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010<j\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u0001`=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0018\u0010D\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010,R\"\u0010E\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0014\u0010K\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u00102R\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001f\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110S8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W¨\u0006Y"}, d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "", "parseArguments", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/MutableLiveData;", "", "getUIActionLiveData", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "skuDetailResponse", "setData", "(Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V", "", "getMainTitle", "()Ljava/lang/String;", "getMainDescription", "getFootNotes", "getCaption", "getButtonText", "getSecondaryButtonText", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "getStudentOffer", "()Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "skuId", "getFuseSkuDetailById", "(Ljava/lang/String;)Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "getStudentVerificationUrl", "getSkuDetailToBuy", "getIndividualOffer", "getItemId", "", "isFreeTrial", "getBaseDescriptionString", "(Z)Ljava/lang/String;", "fuseSku", "getPriceStringForDisplay", "(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Ljava/lang/String;", "getStudentPriceStringForDisplay", "contentType", "Ljava/lang/Integer;", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "uiActionLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "pageType", "Ljava/lang/String;", "getPageType", "setPageType", "(Ljava/lang/String;)V", "artworkUrl", "getArtworkUrl", "setArtworkUrl", "itemAdamId", "getItemAdamId", "setItemAdamId", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "params", "Ljava/util/HashMap;", "getParams", "()Ljava/util/HashMap;", "setParams", "(Ljava/util/HashMap;)V", "daysUntilReverification", "noLongerStudentFlow", "Z", "getNoLongerStudentFlow", "()Z", "setNoLongerStudentFlow", "(Z)V", "TAG", "Landroid/content/Context;", "appContext", "Landroid/content/Context;", "getAppContext", "()Landroid/content/Context;", "setAppContext", "(Landroid/content/Context;)V", "Landroidx/lifecycle/H;", "cipEligibleLiveResult", "Landroidx/lifecycle/H;", "getCipEligibleLiveResult", "()Landroidx/lifecycle/H;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WelcomeUpsellViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 0;
    public static final com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel.Companion Companion = null;
    public static final int WELCOMEPAGE_UI_ACTION_REFRESH = 2;
    public static final int WELCOMEPAGE_UI_CLOSE = 3;
    public static final int WELCOMEPAGE_UI_HIDE_LOADER = 0;
    public static final int WELCOMEPAGE_UI_SHOW_LOADER = 1;
    private final java.lang.String TAG;
    private android.content.Context appContext;
    private java.lang.String artworkUrl;
    private final androidx.lifecycle.H<java.lang.String> cipEligibleLiveResult;
    private java.lang.Integer contentType;
    private java.lang.Integer daysUntilReverification;
    private java.lang.String itemAdamId;
    private boolean noLongerStudentFlow;
    private java.lang.String pageType;
    private java.util.HashMap<java.lang.String, java.lang.String> params;
    private com.apple.android.music.commerce.model.FuseSkuDetailsResponse skuDetailResponse;
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Integer> uiActionLiveData;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel$Companion;", "", "<init>", "()V", "WELCOMEPAGE_UI_HIDE_LOADER", "", "WELCOMEPAGE_UI_SHOW_LOADER", "WELCOMEPAGE_UI_ACTION_REFRESH", "WELCOMEPAGE_UI_CLOSE", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel$Companion r0 = new com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel.Companion = r0
            r0 = 8
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel.$stable = r0
            return
    }

    public WelcomeUpsellViewModel() {
            r3 = this;
            r3.<init>()
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.contentType = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r1 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r1.<init>()
            r3.uiActionLiveData = r1
            java.lang.String r1 = ""
            r3.pageType = r1
            r3.artworkUrl = r1
            r3.itemAdamId = r1
            r3.daysUntilReverification = r0
            java.lang.String r0 = "WelcomeUpsellViewModel"
            r3.TAG = r0
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r3.appContext = r0
            ja.a1 r0 = p202ja.a1.f60659a
            r0.getClass()
            Qj.g r0 = p202ja.a1.a()
            ja.c1 r1 = new ja.c1
            r1.<init>(r0)
            r0 = 3
            r2 = 0
            androidx.lifecycle.CoroutineLiveData r0 = androidx.lifecycle.C2916n.b(r1, r2, r0)
            r3.cipEligibleLiveResult = r0
            return
    }

    private final java.lang.String getBaseDescriptionString(boolean r8) {
            r7 = this;
            java.lang.String r0 = "upsell"
            java.lang.String r1 = "contextualUpsell"
            java.lang.String r2 = "subscribe"
            java.lang.String r3 = "sonosauth"
            r4 = 2132020193(0x7f140be1, float:1.9678742E38)
            java.lang.String r5 = "getString(...)"
            if (r8 == 0) goto L67
            java.lang.String r8 = r7.pageType
            if (r8 == 0) goto L5d
            int r6 = r8.hashCode()
            switch(r6) {
                case -838395795: goto L4a;
                case -538018018: goto L36;
                case 514841930: goto L2f;
                case 607789470: goto L1b;
                default: goto L1a;
            }
        L1a:
            goto L5d
        L1b:
            boolean r8 = r8.equals(r3)
            if (r8 != 0) goto L22
            goto L5d
        L22:
            android.content.Context r7 = r7.appContext
            r8 = 2132019900(0x7f140abc, float:1.9678148E38)
            java.lang.String r7 = r7.getString(r8)
            kotlin.jvm.internal.l.f(r7, r5)
            return r7
        L2f:
            boolean r8 = r8.equals(r2)
            if (r8 != 0) goto L50
            goto L5d
        L36:
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L3d
            goto L5d
        L3d:
            android.content.Context r7 = r7.appContext
            r8 = 2132018068(0x7f140394, float:1.9674432E38)
            java.lang.String r7 = r7.getString(r8)
            kotlin.jvm.internal.l.f(r7, r5)
            return r7
        L4a:
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L5d
        L50:
            android.content.Context r7 = r7.appContext
            r8 = 2132020194(0x7f140be2, float:1.9678744E38)
            java.lang.String r7 = r7.getString(r8)
            kotlin.jvm.internal.l.f(r7, r5)
            return r7
        L5d:
            android.content.Context r7 = r7.appContext
            java.lang.String r7 = r7.getString(r4)
            kotlin.jvm.internal.l.f(r7, r5)
            return r7
        L67:
            java.lang.String r8 = r7.pageType
            if (r8 == 0) goto Lb2
            int r6 = r8.hashCode()
            switch(r6) {
                case -838395795: goto La2;
                case -538018018: goto L8e;
                case 514841930: goto L87;
                case 607789470: goto L73;
                default: goto L72;
            }
        L72:
            goto Lb2
        L73:
            boolean r8 = r8.equals(r3)
            if (r8 != 0) goto L7a
            goto Lb2
        L7a:
            android.content.Context r7 = r7.appContext
            r8 = 2132019899(0x7f140abb, float:1.9678146E38)
            java.lang.String r7 = r7.getString(r8)
            kotlin.jvm.internal.l.f(r7, r5)
            return r7
        L87:
            boolean r8 = r8.equals(r2)
            if (r8 != 0) goto La8
            goto Lb2
        L8e:
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L95
            goto Lb2
        L95:
            android.content.Context r7 = r7.appContext
            r8 = 2132018067(0x7f140393, float:1.967443E38)
            java.lang.String r7 = r7.getString(r8)
            kotlin.jvm.internal.l.f(r7, r5)
            return r7
        La2:
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto Lb2
        La8:
            android.content.Context r7 = r7.appContext
            java.lang.String r7 = r7.getString(r4)
            kotlin.jvm.internal.l.f(r7, r5)
            return r7
        Lb2:
            android.content.Context r7 = r7.appContext
            java.lang.String r7 = r7.getString(r4)
            kotlin.jvm.internal.l.f(r7, r5)
            return r7
    }

    private final java.lang.String getPriceStringForDisplay(com.apple.android.music.commerce.model.FuseSkuDetails r6) {
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L8
            java.lang.String r1 = r6.getPriceFormatTemplate()
            goto L9
        L8:
            r1 = r0
        L9:
            com.apple.android.music.commerce.model.FuseSkuDetails r2 = r5.getSkuDetailToBuy()
            if (r2 == 0) goto L14
            com.apple.android.music.commerce.model.OfferType r2 = r2.getOfferType()
            goto L15
        L14:
            r2 = r0
        L15:
            com.apple.android.music.commerce.model.OfferType r3 = com.apple.android.music.commerce.model.OfferType.FREE_TRIAL
            r4 = 1
            if (r2 != r3) goto L1c
            r2 = r4
            goto L1d
        L1c:
            r2 = 0
        L1d:
            if (r1 == 0) goto L2d
            java.lang.String r6 = r6.getOriginalPrice()
            if (r6 != 0) goto L27
            java.lang.String r6 = ""
        L27:
            java.lang.String r0 = "@@price@@"
            java.lang.String r0 = Gj.w.B(r1, r0, r6)
        L2d:
            if (r2 == 0) goto L4a
            android.content.Context r5 = r5.appContext
            r6 = 2132019230(0x7f14081e, float:1.967679E38)
            java.lang.String r5 = r5.getString(r6)
            java.lang.String r6 = "getString(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r0}
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r4)
            java.lang.String r5 = java.lang.String.format(r5, r6)
            return r5
        L4a:
            return r0
    }

    private final java.lang.String getStudentPriceStringForDisplay(com.apple.android.music.commerce.model.FuseSkuDetails r5) {
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L8
            java.lang.String r1 = r5.getPriceFormatTemplate()
            goto L9
        L8:
            r1 = r0
        L9:
            if (r1 == 0) goto L19
            java.lang.String r5 = r5.getOriginalPrice()
            if (r5 != 0) goto L13
            java.lang.String r5 = ""
        L13:
            java.lang.String r0 = "@@price@@"
            java.lang.String r0 = Gj.w.B(r1, r0, r5)
        L19:
            com.apple.android.music.storeapi.model.BagConfig r5 = H.C1151a.b()
            r1 = 1
            if (r5 == 0) goto L25
            boolean r5 = r5.isAppleTVAvailable()
            goto L26
        L25:
            r5 = r1
        L26:
            com.apple.android.music.commerce.model.FuseSkuDetails r2 = r4.getSkuDetailToBuy()
            if (r2 == 0) goto L2f
            r2.getOfferType()
        L2f:
            com.apple.android.music.commerce.model.OfferType$Companion r2 = com.apple.android.music.commerce.model.OfferType.Companion
            java.lang.String r2 = "getString(...)"
            if (r5 == 0) goto L4e
            android.content.Context r4 = r4.appContext
            r5 = 2132019952(0x7f140af0, float:1.9678253E38)
            java.lang.String r4 = r4.getString(r5)
            kotlin.jvm.internal.l.f(r4, r2)
            java.lang.Object[] r5 = new java.lang.Object[]{r0}
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r1)
            java.lang.String r4 = java.lang.String.format(r4, r5)
            return r4
        L4e:
            lb.b r5 = D1.v.e()
            java.lang.String r5 = r5.k()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r3 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_CHINA
            java.lang.String r3 = r3.getStoreFrontId()
            boolean r5 = kotlin.jvm.internal.l.c(r5, r3)
            if (r5 == 0) goto L7b
            android.content.Context r4 = r4.appContext
            r5 = 2132019953(0x7f140af1, float:1.9678255E38)
            java.lang.String r4 = r4.getString(r5)
            kotlin.jvm.internal.l.f(r4, r2)
            java.lang.Object[] r5 = new java.lang.Object[]{r0}
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r1)
            java.lang.String r4 = java.lang.String.format(r4, r5)
            return r4
        L7b:
            android.content.Context r4 = r4.appContext
            r5 = 2132019955(0x7f140af3, float:1.967826E38)
            java.lang.String r4 = r4.getString(r5)
            kotlin.jvm.internal.l.f(r4, r2)
            java.lang.Object[] r5 = new java.lang.Object[]{r0}
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r1)
            java.lang.String r4 = java.lang.String.format(r4, r5)
            return r4
    }

    public final android.content.Context getAppContext() {
            r0 = this;
            android.content.Context r0 = r0.appContext
            return r0
    }

    public final java.lang.String getArtworkUrl() {
            r0 = this;
            java.lang.String r0 = r0.artworkUrl
            return r0
    }

    public final java.lang.String getButtonText() {
            r4 = this;
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r0 = r4.skuDetailResponse
            r1 = 0
            if (r0 == 0) goto La
            java.lang.String r0 = r0.getDefaultSkuId()
            goto Lb
        La:
            r0 = r1
        Lb:
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = r4.getFuseSkuDetailById(r0)
            if (r0 == 0) goto L15
            com.apple.android.music.commerce.model.OfferType r1 = r0.getOfferType()
        L15:
            com.apple.android.music.commerce.model.OfferType r0 = com.apple.android.music.commerce.model.OfferType.FREE_TRIAL
            if (r1 != r0) goto L1b
            r0 = 1
            goto L1c
        L1b:
            r0 = 0
        L1c:
            java.lang.String r1 = r4.pageType
            java.lang.String r2 = "subscribe"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            r2 = 2132020131(0x7f140ba3, float:1.9678616E38)
            if (r1 != 0) goto L8c
            java.lang.String r1 = r4.pageType
            java.lang.String r3 = "upsell"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L8c
            java.lang.String r1 = r4.pageType
            java.lang.String r3 = "sonosauth"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L3e
            goto L8c
        L3e:
            java.lang.String r0 = r4.pageType
            java.lang.String r1 = "student"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L82
            java.lang.String r0 = r4.pageType
            java.lang.String r1 = "studentreverification"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L53
            goto L82
        L53:
            java.lang.String r0 = r4.pageType
            java.lang.String r1 = "studentsubscriptionoffers"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L67
            android.content.Context r4 = r4.appContext
            r0 = 2132019941(0x7f140ae5, float:1.9678231E38)
            java.lang.String r4 = r4.getString(r0)
            return r4
        L67:
            java.lang.String r0 = r4.pageType
            java.lang.String r1 = com.apple.android.music.utils.J0.f51139a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L7b
            android.content.Context r4 = r4.appContext
            r0 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r4 = r4.getString(r0)
            return r4
        L7b:
            android.content.Context r4 = r4.appContext
            java.lang.String r4 = r4.getString(r2)
            return r4
        L82:
            android.content.Context r4 = r4.appContext
            r0 = 2132019951(0x7f140aef, float:1.9678251E38)
            java.lang.String r4 = r4.getString(r0)
            return r4
        L8c:
            if (r0 == 0) goto L95
            android.content.Context r4 = r4.appContext
            java.lang.String r4 = r4.getString(r2)
            return r4
        L95:
            android.content.Context r4 = r4.appContext
            r0 = 2132020132(0x7f140ba4, float:1.9678618E38)
            java.lang.String r4 = r4.getString(r0)
            return r4
    }

    public final java.lang.String getCaption() {
            r2 = this;
            java.lang.String r0 = r2.pageType
            java.lang.String r1 = "subscribe"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L28
            java.lang.String r0 = r2.pageType
            java.lang.String r1 = "contextualUpsell"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L28
            java.lang.String r0 = r2.pageType
            java.lang.String r1 = "upsell"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L1f
            goto L28
        L1f:
            java.lang.String r2 = r2.pageType
            java.lang.String r0 = "student"
            kotlin.jvm.internal.l.c(r2, r0)
            r2 = 0
            return r2
        L28:
            android.content.Context r2 = r2.appContext
            r0 = 2132019460(0x7f140904, float:1.9677256E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
    }

    public final androidx.lifecycle.H<java.lang.String> getCipEligibleLiveResult() {
            r0 = this;
            androidx.lifecycle.H<java.lang.String> r0 = r0.cipEligibleLiveResult
            return r0
    }

    public final java.lang.String getFootNotes() {
            r2 = this;
            java.lang.String r0 = r2.pageType
            java.lang.String r1 = "student"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L14
            android.content.Context r2 = r2.appContext
            r0 = 2132019954(0x7f140af2, float:1.9678257E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L14:
            java.lang.String r0 = r2.pageType
            java.lang.String r1 = "studentreverification"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L28
            android.content.Context r2 = r2.appContext
            r0 = 2132019944(0x7f140ae8, float:1.9678237E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L28:
            r2 = 0
            return r2
    }

    public final com.apple.android.music.commerce.model.FuseSkuDetails getFuseSkuDetailById(java.lang.String r4) {
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r3 = r3.skuDetailResponse
            if (r3 == 0) goto L2e
            java.util.List r3 = r3.getSkuList()
            if (r3 == 0) goto L2e
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2e
            java.lang.Object r1 = r3.next()
            com.apple.android.music.commerce.model.FuseSkuDetails r1 = (com.apple.android.music.commerce.model.FuseSkuDetails) r1
            r1.getSku()
            java.lang.String r2 = r1.getSku()
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L14
            return r1
        L2e:
            return r0
    }

    public final com.apple.android.music.commerce.model.FuseSkuDetails getIndividualOffer() {
            r2 = this;
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r2 = r2.skuDetailResponse
            if (r2 == 0) goto L2c
            java.util.List r2 = r2.getSkuList()
            if (r2 == 0) goto L2c
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L10:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r2.next()
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = (com.apple.android.music.commerce.model.FuseSkuDetails) r0
            boolean r1 = r0.isStudent()
            if (r1 != 0) goto L10
            boolean r1 = r0.isFamily()
            if (r1 != 0) goto L10
            r0.getSku()
            return r0
        L2c:
            r2 = 0
            return r2
    }

    public final java.lang.String getItemAdamId() {
            r0 = this;
            java.lang.String r0 = r0.itemAdamId
            return r0
    }

    public final java.lang.String getItemId() {
            r0 = this;
            java.lang.String r0 = r0.itemAdamId
            return r0
    }

    public final java.lang.String getMainDescription() {
            r8 = this;
            java.lang.String r0 = r8.pageType
            java.lang.String r1 = "subscribe"
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            java.lang.String r2 = "@@price@@"
            r3 = 2
            r4 = 1
            r5 = 0
            java.lang.String r6 = ""
            if (r1 != 0) goto Lf5
            java.lang.String r1 = "contextualUpsell"
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 != 0) goto Lf5
            java.lang.String r1 = "sonosauth"
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 != 0) goto Lf5
            java.lang.String r1 = "upsell"
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L2b
            goto Lf5
        L2b:
            java.lang.String r1 = "student"
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L3c
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = r8.getStudentOffer()
            java.lang.String r8 = r8.getStudentPriceStringForDisplay(r0)
            return r8
        L3c:
            java.lang.String r1 = "studentsubscriptionoffers"
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            java.lang.String r7 = "getString(...)"
            if (r1 == 0) goto L7d
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = r8.getStudentOffer()
            if (r0 == 0) goto L51
            java.lang.String r1 = r0.getPriceFormatTemplate()
            goto L52
        L51:
            r1 = r5
        L52:
            if (r1 == 0) goto L60
            java.lang.String r4 = r0.getOriginalPrice()
            if (r4 != 0) goto L5b
            goto L5c
        L5b:
            r6 = r4
        L5c:
            java.lang.String r5 = Gj.w.B(r1, r2, r6)
        L60:
            android.content.Context r1 = r8.appContext
            r2 = 2132019942(0x7f140ae6, float:1.9678233E38)
            java.lang.String r1 = r1.getString(r2)
            kotlin.jvm.internal.l.f(r1, r7)
            java.lang.String r8 = r8.getPriceStringForDisplay(r0)
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r5}
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r8, r3)
            java.lang.String r8 = java.lang.String.format(r1, r8)
            return r8
        L7d:
            java.lang.String r1 = "sdk_upsell"
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto Lbe
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r0 = r8.skuDetailResponse
            if (r0 == 0) goto L8d
            java.lang.String r5 = r0.getDefaultSkuId()
        L8d:
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = r8.getFuseSkuDetailById(r5)
            if (r0 == 0) goto La5
            java.lang.String r1 = r0.getPriceFormatTemplate()
            if (r1 == 0) goto La5
            java.lang.String r0 = r0.getOriginalPrice()
            if (r0 != 0) goto La0
            goto La1
        La0:
            r6 = r0
        La1:
            java.lang.String r6 = Gj.w.B(r1, r2, r6)
        La5:
            android.content.Context r8 = r8.appContext
            r0 = 2132019404(0x7f1408cc, float:1.9677142E38)
            java.lang.String r8 = r8.getString(r0)
            kotlin.jvm.internal.l.f(r8, r7)
            java.lang.Object[] r0 = new java.lang.Object[]{r6}
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r4)
            java.lang.String r8 = java.lang.String.format(r8, r0)
            return r8
        Lbe:
            java.lang.String r1 = "studentreverification"
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto Ld3
            android.content.Context r8 = r8.appContext
            r0 = 2132019945(0x7f140ae9, float:1.967824E38)
            java.lang.String r8 = r8.getString(r0)
            kotlin.jvm.internal.l.f(r8, r7)
            return r8
        Ld3:
            java.lang.String r1 = com.apple.android.music.utils.J0.f51139a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto Le8
            android.content.Context r8 = r8.appContext
            r0 = 2132019947(0x7f140aeb, float:1.9678243E38)
            java.lang.String r8 = r8.getString(r0)
            kotlin.jvm.internal.l.f(r8, r7)
            return r8
        Le8:
            android.content.Context r8 = r8.appContext
            r0 = 2132020193(0x7f140be1, float:1.9678742E38)
            java.lang.String r8 = r8.getString(r0)
            kotlin.jvm.internal.l.f(r8, r7)
            return r8
        Lf5:
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r0 = r8.skuDetailResponse
            if (r0 == 0) goto Lfd
            java.lang.String r5 = r0.getDefaultSkuId()
        Lfd:
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = r8.getFuseSkuDetailById(r5)
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r1 = r8.skuDetailResponse
            if (r1 == 0) goto L108
            r1.getDefaultSkuId()
        L108:
            java.util.Objects.toString(r0)
            if (r0 == 0) goto L110
            r0.getFreeTrialPeriod()
        L110:
            if (r0 == 0) goto L115
            r0.getOriginalPriceFormatted()
        L115:
            if (r0 == 0) goto L146
            com.apple.android.music.commerce.model.OfferType r1 = r0.getOfferType()
            com.apple.android.music.commerce.model.OfferType r5 = com.apple.android.music.commerce.model.OfferType.FREE_TRIAL
            if (r1 != r5) goto L146
            java.lang.String r1 = r0.getPriceFormatTemplate()
            if (r1 == 0) goto L131
            java.lang.String r5 = r0.getOriginalPrice()
            if (r5 != 0) goto L12c
            goto L12d
        L12c:
            r6 = r5
        L12d:
            java.lang.String r6 = Gj.w.B(r1, r2, r6)
        L131:
            java.lang.String r8 = r8.getBaseDescriptionString(r4)
            java.lang.String r0 = r0.getFreeTrialPeriod()
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r6}
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r3)
            java.lang.String r8 = java.lang.String.format(r8, r0)
            return r8
        L146:
            r1 = 0
            java.lang.String r1 = r8.getBaseDescriptionString(r1)
            java.lang.String r8 = r8.getPriceStringForDisplay(r0)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r8, r4)
            java.lang.String r8 = java.lang.String.format(r1, r8)
            return r8
    }

    public final java.lang.String getMainTitle() {
            r9 = this;
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = r9.getSkuDetailToBuy()
            r1 = 0
            if (r0 == 0) goto Lc
            com.apple.android.music.commerce.model.OfferType r0 = r0.getOfferType()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            com.apple.android.music.commerce.model.OfferType r2 = com.apple.android.music.commerce.model.OfferType.FREE_TRIAL
            r3 = 0
            r4 = 1
            if (r0 != r2) goto L15
            r0 = r4
            goto L16
        L15:
            r0 = r3
        L16:
            java.lang.String r2 = r9.pageType
            java.lang.String r5 = "subscribe"
            boolean r5 = kotlin.jvm.internal.l.c(r2, r5)
            r6 = 2132020196(0x7f140be4, float:1.9678748E38)
            r7 = 2132020195(0x7f140be3, float:1.9678746E38)
            java.lang.String r8 = "getString(...)"
            if (r5 != 0) goto L167
            java.lang.String r5 = "upsell"
            boolean r5 = kotlin.jvm.internal.l.c(r2, r5)
            if (r5 != 0) goto L167
            java.lang.String r5 = "sonosauth"
            boolean r5 = kotlin.jvm.internal.l.c(r2, r5)
            if (r5 == 0) goto L3a
            goto L167
        L3a:
            java.lang.String r5 = "contextualUpsell"
            boolean r5 = kotlin.jvm.internal.l.c(r2, r5)
            if (r5 == 0) goto Laf
            java.lang.Integer r2 = r9.contentType
            if (r2 != 0) goto L47
            goto L4d
        L47:
            int r2 = r2.intValue()
            if (r2 == r4) goto L83
        L4d:
            java.lang.Integer r2 = r9.contentType
            if (r2 != 0) goto L52
            goto L5a
        L52:
            int r2 = r2.intValue()
            r3 = 3
            if (r2 != r3) goto L5a
            goto L83
        L5a:
            java.lang.Integer r1 = r9.contentType
            if (r1 != 0) goto L5f
            goto L7c
        L5f:
            int r1 = r1.intValue()
            r2 = 4
            if (r1 != r2) goto L7c
            if (r0 == 0) goto L72
            android.content.Context r9 = r9.appContext
            r0 = 2132018072(0x7f140398, float:1.967444E38)
            java.lang.String r9 = r9.getString(r0)
            return r9
        L72:
            android.content.Context r9 = r9.appContext
            r0 = 2132018071(0x7f140397, float:1.9674438E38)
            java.lang.String r9 = r9.getString(r0)
            return r9
        L7c:
            android.content.Context r9 = r9.appContext
            java.lang.String r9 = r9.getString(r7)
            return r9
        L83:
            if (r0 == 0) goto La5
            android.content.Context r0 = r9.appContext
            java.lang.String r0 = r0.getString(r6)
            kotlin.jvm.internal.l.f(r0, r8)
            com.apple.android.music.commerce.model.FuseSkuDetails r9 = r9.getSkuDetailToBuy()
            if (r9 == 0) goto L98
            java.lang.String r1 = r9.getFreeTrialPeriod()
        L98:
            java.lang.Object[] r9 = new java.lang.Object[]{r1}
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r4)
            java.lang.String r9 = java.lang.String.format(r0, r9)
            return r9
        La5:
            android.content.Context r9 = r9.appContext
            r0 = 2132018070(0x7f140396, float:1.9674436E38)
            java.lang.String r9 = r9.getString(r0)
            return r9
        Laf:
            java.lang.String r0 = "student"
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 == 0) goto Ld0
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r0.d()
            com.apple.android.music.storeapi.model.BagConfig r0 = r0.lastBagConfig()
            java.util.Objects.toString(r0)
            android.content.Context r9 = r9.appContext
            r0 = 2132019956(0x7f140af4, float:1.9678262E38)
            java.lang.String r9 = r9.getString(r0)
            return r9
        Ld0:
            java.lang.String r0 = "studentsubscriptionoffers"
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 == 0) goto Le2
            android.content.Context r9 = r9.appContext
            r0 = 2132019943(0x7f140ae7, float:1.9678235E38)
            java.lang.String r9 = r9.getString(r0)
            return r9
        Le2:
            java.lang.String r0 = "sdk_upsell"
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 == 0) goto Lf4
            android.content.Context r9 = r9.appContext
            r0 = 2132019405(0x7f1408cd, float:1.9677144E38)
            java.lang.String r9 = r9.getString(r0)
            return r9
        Lf4:
            java.lang.String r0 = "studentreverification"
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 == 0) goto L14a
            java.lang.Integer r0 = r9.daysUntilReverification
            if (r0 != 0) goto L101
            goto L114
        L101:
            int r1 = r0.intValue()
            if (r1 != r4) goto L114
            android.content.Context r9 = r9.appContext
            r0 = 2132019949(0x7f140aed, float:1.9678247E38)
            java.lang.String r9 = r9.getString(r0)
            kotlin.jvm.internal.l.f(r9, r8)
            return r9
        L114:
            if (r0 != 0) goto L117
            goto L12b
        L117:
            int r0 = r0.intValue()
            r1 = 2
            if (r0 != r1) goto L12b
            android.content.Context r9 = r9.appContext
            r0 = 2132019950(0x7f140aee, float:1.967825E38)
            java.lang.String r9 = r9.getString(r0)
            kotlin.jvm.internal.l.f(r9, r8)
            return r9
        L12b:
            android.content.Context r0 = r9.appContext
            android.content.res.Resources r0 = r0.getResources()
            java.lang.Integer r1 = r9.daysUntilReverification
            if (r1 == 0) goto L139
            int r3 = r1.intValue()
        L139:
            java.lang.Integer r9 = r9.daysUntilReverification
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            r1 = 2131886131(0x7f120033, float:1.9406832E38)
            java.lang.String r9 = r0.getQuantityString(r1, r3, r9)
            kotlin.jvm.internal.l.d(r9)
            return r9
        L14a:
            java.lang.String r0 = com.apple.android.music.utils.J0.f51139a
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 == 0) goto L160
            android.content.Context r9 = r9.appContext
            android.content.res.Resources r9 = r9.getResources()
            r0 = 2132019948(0x7f140aec, float:1.9678245E38)
            java.lang.String r9 = r9.getString(r0)
            return r9
        L160:
            android.content.Context r9 = r9.appContext
            java.lang.String r9 = r9.getString(r7)
            return r9
        L167:
            if (r0 == 0) goto L189
            android.content.Context r0 = r9.appContext
            java.lang.String r0 = r0.getString(r6)
            kotlin.jvm.internal.l.f(r0, r8)
            com.apple.android.music.commerce.model.FuseSkuDetails r9 = r9.getSkuDetailToBuy()
            if (r9 == 0) goto L17c
            java.lang.String r1 = r9.getFreeTrialPeriod()
        L17c:
            java.lang.Object[] r9 = new java.lang.Object[]{r1}
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r4)
            java.lang.String r9 = java.lang.String.format(r0, r9)
            return r9
        L189:
            android.content.Context r9 = r9.appContext
            java.lang.String r9 = r9.getString(r7)
            return r9
    }

    public final boolean getNoLongerStudentFlow() {
            r0 = this;
            boolean r0 = r0.noLongerStudentFlow
            return r0
    }

    public final java.lang.String getPageType() {
            r0 = this;
            java.lang.String r0 = r0.pageType
            return r0
    }

    public final java.util.HashMap<java.lang.String, java.lang.String> getParams() {
            r0 = this;
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r0.params
            return r0
    }

    public final java.lang.String getSecondaryButtonText() {
            r2 = this;
            java.lang.String r0 = r2.pageType
            java.lang.String r1 = "studentreverification"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L14
            android.content.Context r2 = r2.appContext
            r0 = 2132019946(0x7f140aea, float:1.9678241E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L14:
            r2 = 0
            return r2
    }

    public final com.apple.android.music.commerce.model.FuseSkuDetails getSkuDetailToBuy() {
            r3 = this;
            java.lang.String r0 = r3.pageType
            java.lang.String r1 = "subscribe"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            r1 = 0
            if (r0 != 0) goto L57
            java.lang.String r0 = r3.pageType
            java.lang.String r2 = "contextualUpsell"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L57
            java.lang.String r0 = r3.pageType
            java.lang.String r2 = "upsell"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L57
            java.lang.String r0 = r3.pageType
            java.lang.String r2 = "sdk_upsell"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L57
            java.lang.String r0 = r3.pageType
            java.lang.String r2 = "sonosauth"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L34
            goto L57
        L34:
            java.lang.String r0 = r3.pageType
            java.lang.String r2 = "studentsubscriptionoffers"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L43
            com.apple.android.music.commerce.model.FuseSkuDetails r3 = r3.getStudentOffer()
            return r3
        L43:
            java.lang.String r0 = r3.pageType
            java.lang.String r2 = "studentreverification"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L56
            boolean r0 = r3.noLongerStudentFlow
            if (r0 == 0) goto L56
            com.apple.android.music.commerce.model.FuseSkuDetails r3 = r3.getIndividualOffer()
            return r3
        L56:
            return r1
        L57:
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r0 = r3.skuDetailResponse
            if (r0 == 0) goto L5f
            java.lang.String r1 = r0.getDefaultSkuId()
        L5f:
            com.apple.android.music.commerce.model.FuseSkuDetails r3 = r3.getFuseSkuDetailById(r1)
            return r3
    }

    public final com.apple.android.music.commerce.model.FuseSkuDetails getStudentOffer() {
            r2 = this;
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r2 = r2.skuDetailResponse
            if (r2 == 0) goto L23
            java.util.List r2 = r2.getSkuList()
            if (r2 == 0) goto L23
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L10:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L23
            java.lang.Object r0 = r2.next()
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = (com.apple.android.music.commerce.model.FuseSkuDetails) r0
            boolean r1 = r0.isStudent()
            if (r1 == 0) goto L10
            return r0
        L23:
            r2 = 0
            return r2
    }

    public final java.lang.String getStudentVerificationUrl() {
            r0 = this;
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r0 = r0.skuDetailResponse
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getStudentVerificationUrl()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Integer> getUIActionLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Integer> r0 = r0.uiActionLiveData
            return r0
    }

    public final void parseArguments(android.os.Bundle r5) {
            r4 = this;
            java.lang.String r0 = ""
            r1 = 0
            if (r5 == 0) goto Lc
            java.lang.String r2 = "pageType"
            java.lang.String r2 = r5.getString(r2, r0)
            goto Ld
        Lc:
            r2 = r1
        Ld:
            r4.pageType = r2
            if (r5 == 0) goto L18
            java.lang.String r2 = "pageParams"
            java.io.Serializable r2 = r5.getSerializable(r2)
            goto L19
        L18:
            r2 = r1
        L19:
            java.util.HashMap r2 = (java.util.HashMap) r2
            r4.params = r2
            if (r5 == 0) goto L26
            java.lang.String r2 = "artwork_url"
            java.lang.String r2 = r5.getString(r2, r0)
            goto L27
        L26:
            r2 = r1
        L27:
            r4.artworkUrl = r2
            if (r5 == 0) goto L37
            java.lang.String r2 = "intent_key_content_type"
            r3 = 0
            int r2 = r5.getInt(r2, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L38
        L37:
            r2 = r1
        L38:
            r4.contentType = r2
            if (r5 == 0) goto L43
            java.lang.String r2 = "adamId"
            java.lang.String r5 = r5.getString(r2, r0)
            goto L44
        L43:
            r5 = r1
        L44:
            r4.itemAdamId = r5
            java.util.HashMap<java.lang.String, java.lang.String> r5 = r4.params
            if (r5 == 0) goto L6c
            kotlin.jvm.internal.l.d(r5)
            java.lang.String r0 = "days_pending_reverification"
            boolean r5 = r5.containsKey(r0)
            if (r5 == 0) goto L6c
            java.util.HashMap<java.lang.String, java.lang.String> r5 = r4.params
            kotlin.jvm.internal.l.d(r5)
            java.lang.Object r5 = r5.get(r0)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L6a
            int r5 = java.lang.Integer.parseInt(r5)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
        L6a:
            r4.daysUntilReverification = r1
        L6c:
            return
    }

    public final void setAppContext(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.appContext = r2
            return
    }

    public final void setArtworkUrl(java.lang.String r1) {
            r0 = this;
            r0.artworkUrl = r1
            return
    }

    public final void setData(com.apple.android.music.commerce.model.FuseSkuDetailsResponse r2) {
            r1 = this;
            java.lang.String r0 = "skuDetailResponse"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.skuDetailResponse = r2
            return
    }

    public final void setItemAdamId(java.lang.String r1) {
            r0 = this;
            r0.itemAdamId = r1
            return
    }

    public final void setNoLongerStudentFlow(boolean r1) {
            r0 = this;
            r0.noLongerStudentFlow = r1
            return
    }

    public final void setPageType(java.lang.String r1) {
            r0 = this;
            r0.pageType = r1
            return
    }

    public final void setParams(java.util.HashMap<java.lang.String, java.lang.String> r1) {
            r0 = this;
            r0.params = r1
            return
    }
}
