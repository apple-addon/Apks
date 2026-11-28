package com.apple.mediaservices.amsuikit.pageview.pagecontents;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a\u001f\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001ak\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u001a\u0010\u000f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000e\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\u0013H\u0001¢\u0006\u0004\b\u000b\u0010\u0016\u001a3\u0010\u001a\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000e\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#\u001a#\u0010$\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001d\u0010'\u001a\u00020!*\u00020!2\b\u0010&\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b'\u0010(\u001a#\u0010+\u001a\u0004\u0018\u00010!2\u0006\u0010*\u001a\u00020)2\b\u0010$\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b+\u0010,\u001a!\u0010.\u001a\u0004\u0018\u00010\u001c2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u0002H\u0002¢\u0006\u0004\b.\u0010/\u001a\u0019\u00101\u001a\u0004\u0018\u0001002\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b1\u00102\u001a)\u00105\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u00104\u001a\u0002032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b5\u00106\u001a\u0017\u00107\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b7\u00108\u001a\u0017\u00109\u001a\u00020!2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b9\u0010:\u001a!\u0010<\u001a\u00020;2\u0006\u0010*\u001a\u00020)2\b\u0010$\u001a\u0004\u0018\u00010!H\u0003¢\u0006\u0004\b<\u0010=\u001a!\u0010>\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b>\u0010?\u001a!\u0010A\u001a\u00020@2\u0006\u0010*\u001a\u00020)2\b\u0010$\u001a\u0004\u0018\u00010!H\u0003¢\u0006\u0004\bA\u0010B\u001a%\u0010C\u001a\u0004\u0018\u00010@2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010$\u001a\u0004\u0018\u00010!H\u0003¢\u0006\u0004\bC\u0010B\u001a1\u0010E\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u00104\u001a\u0002032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010D\u001a\u00020\u001cH\u0003¢\u0006\u0004\bE\u0010F\"\u0014\u0010G\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bG\u0010H\"\u0014\u0010I\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u0010H\"\u0014\u0010J\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bJ\u0010H\"\u0014\u0010K\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bK\u0010H\"\u0014\u0010L\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bL\u0010H\"\u0014\u0010M\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bM\u0010H\"\u0014\u0010N\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bN\u0010H\"\u0014\u0010O\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bO\u0010H\"\u0014\u0010P\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bP\u0010H¨\u0006Q"}, d2 = {"Landroid/net/Uri;", "", "", "getFragmentParameters", "(Landroid/net/Uri;)Ljava/util/Map;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "pageViewContents", "url", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "pageViewContext", "", "handleMarketingItemPage", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V", "", "Lkotlin/Pair;", "context", "offerHints", "placement", "serviceType", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "onDisplayPage", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;)V", "Lcom/apple/mediaservices/amskit/BillingMode;", "billingMode", "packageName", "externalStoreContext", "(Lcom/apple/mediaservices/amskit/BillingMode;Ljava/lang/String;)Ljava/util/List;", "", "isMarketingItemURL", "(Ljava/lang/String;)Z", "Lcom/apple/mediaservices/amskit/marketing/MarketingItem;", "marketingItem", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "extractMetricsOverlay", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItem;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "pageMetricsOverlay", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItem;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "other", "copyMergedWith", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;", "action", "clickMetricsOverlay", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "key", "booleanTemplateParameter", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItem;Ljava/lang/String;)Ljava/lang/Boolean;", "Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "extractExternalStoreDetail", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;)Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "platform", "convertMarketingItemToDisplayPage", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItem;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "requireCallToActionLabel", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;)Ljava/lang/String;", "requireBuyParams", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;", "convertMarketingItemActionToPlan", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;", "convertMarketingItemToServiceMultiPlatter", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItem;Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", "convertMarketingItemActionToServiceProductAction", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", "convertMarketingItemActionToSecondaryAction", "showsSecondaryAction", "convertMarketingItemToServiceProduct", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItem;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Ljava/lang/String;Z)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "BREAKOUT_FULL_SCREEN", "Ljava/lang/String;", "BREAKOUT_TALL", "APP_PACKAGE_KEY", "EXTERNAL_DISTRIBUTOR_KEY", "TAG", "TEMPLATE_SERVICE_MULTI_PLATTER", "TEMPLATE_SERVICE_PRODUCT", "TEMPLATE_SERVICE_PRODUCT_SHEET", "TEMPLATE_PARAMETER_HIDE_DISCLAIMER", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MarketingItemPageContentsKt {
    private static final java.lang.String APP_PACKAGE_KEY = "appPackage";
    private static final java.lang.String BREAKOUT_FULL_SCREEN = "breakoutFullScreen";
    private static final java.lang.String BREAKOUT_TALL = "breakoutTall";
    private static final java.lang.String EXTERNAL_DISTRIBUTOR_KEY = "externalDistributor";
    private static final java.lang.String TAG = "MarketingItemPageContents";
    private static final java.lang.String TEMPLATE_PARAMETER_HIDE_DISCLAIMER = "hideDisclaimer";
    private static final java.lang.String TEMPLATE_SERVICE_MULTI_PLATTER = "service-multi-platter";
    private static final java.lang.String TEMPLATE_SERVICE_PRODUCT = "service-product";
    private static final java.lang.String TEMPLATE_SERVICE_PRODUCT_SHEET = "service-product-sheet";

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = null;

        static {
                com.apple.mediaservices.amskit.BillingMode[] r0 = com.apple.mediaservices.amskit.BillingMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.apple.mediaservices.amskit.BillingMode r2 = com.apple.mediaservices.amskit.BillingMode.PlayStore     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                com.apple.mediaservices.amskit.BillingMode r3 = com.apple.mediaservices.amskit.BillingMode.Apple     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                com.apple.mediaservices.amskit.BillingMode r4 = com.apple.mediaservices.amskit.BillingMode.None     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt.WhenMappings.$EnumSwitchMapping$0 = r0
                com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type[] r0 = com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type r4 = com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type.Buy     // Catch: java.lang.NoSuchFieldError -> L33
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r0[r4] = r1     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type r1 = com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type.ChannelLink     // Catch: java.lang.NoSuchFieldError -> L3b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3b
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3b
            L3b:
                com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type r1 = com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type.Link     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt.WhenMappings.$EnumSwitchMapping$1 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt$handleMarketingItemPage$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt$handleMarketingItemPage$2", f = "MarketingItemPageContents.kt", l = {134}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> $context;
        final /* synthetic */ java.lang.String $offerHints;
        final /* synthetic */ p308oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage, kotlin.Unit> $onDisplayPage;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContext $pageViewContext;
        final /* synthetic */ java.lang.String $placement;
        final /* synthetic */ java.lang.String $serviceType;
        final /* synthetic */ java.lang.String $url;
        int label;

        public AnonymousClass2(com.apple.mediaservices.amsuikit.pageview.PageViewContext r1, java.lang.String r2, java.lang.String r3, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage, kotlin.Unit> r4, java.lang.String r5, java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r6, java.lang.String r7, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt.AnonymousClass2> r8) {
                r0 = this;
                r0.$pageViewContext = r1
                r0.$placement = r2
                r0.$serviceType = r3
                r0.$onDisplayPage = r4
                r0.$url = r5
                r0.$context = r6
                r0.$offerHints = r7
                r1 = 2
                r0.<init>(r1, r8)
                return
        }

        public static /* synthetic */ kotlin.Unit c(p308oi.l r0, com.apple.mediaservices.amsuikit.pageview.PageViewContext r1, java.util.List r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
                kotlin.Unit r0 = invokeSuspend$lambda$3(r0, r1, r2, r3, r4, r5, r6)
                return r0
        }

        private static final kotlin.Unit invokeSuspend$lambda$3(p308oi.l r2, com.apple.mediaservices.amsuikit.pageview.PageViewContext r3, java.util.List r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Loading r0 = com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.Loading.INSTANCE
                r2.invoke(r0)
                r1 = r8
                r8 = r2
                r2 = r3
                r3 = r4
                r4 = r5
                r5 = r6
                r6 = r7
                r7 = r1
                com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt.handleMarketingItemPage(r2, r3, r4, r5, r6, r7, r8)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
                r9 = this;
                com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt$handleMarketingItemPage$2 r0 = new com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt$handleMarketingItemPage$2
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r9.$pageViewContext
                java.lang.String r2 = r9.$placement
                java.lang.String r3 = r9.$serviceType
                oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage, kotlin.Unit> r4 = r9.$onDisplayPage
                java.lang.String r5 = r9.$url
                java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r6 = r9.$context
                java.lang.String r7 = r9.$offerHints
                r8 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt$handleMarketingItemPage$2 r0 = (com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.label
                r2 = 1
                if (r1 == 0) goto L1a
                if (r1 != r2) goto L12
                p020ai.r.b(r12)     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                goto Le4
            Le:
                r0 = move-exception
                r12 = r0
                goto Lfe
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                p020ai.r.b(r12)
                com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$Options$Companion r12 = com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask.Options.Companion     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r12 = r11.$pageViewContext     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                com.apple.mediaservices.amskit.bag.BagService r12 = r12.getBagService()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                java.lang.String r1 = r11.$placement     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                java.lang.String r3 = r11.$serviceType     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r4 = r11.$pageViewContext     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r5 = r11.$context     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                java.lang.String r6 = r11.$offerHints     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$OptionsBuilder r7 = new com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$OptionsBuilder     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                r7.<init>(r1, r3, r12)     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                com.apple.mediaservices.amskit.accounts.MediaAccount r12 = r4.getAccount()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                if (r12 == 0) goto L3f
                com.apple.mediaservices.amskit.accounts.AccountIdentity r12 = r12.getIdentity()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                goto L40
            L3f:
                r12 = 0
            L40:
                r7.setAccountIdentity(r12)     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                com.apple.mediaservices.amskit.AMSKit r12 = r4.getAmsKit()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                com.apple.mediaservices.amskit.BillingMode r12 = r12.getBillingMode()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                android.content.Context r1 = r4.getContext()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                java.lang.String r1 = r1.getPackageName()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                java.lang.String r3 = "getPackageName(...)"
                kotlin.jvm.internal.l.f(r1, r3)     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                java.util.List r12 = com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt.externalStoreContext(r12, r1)     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                if (r5 != 0) goto L60
                if (r12 == 0) goto Lbf
            L60:
                bi.x r1 = p042bi.x.f36258a
                if (r5 != 0) goto L65
                r5 = r1
            L65:
                if (r12 != 0) goto L68
                r12 = r1
            L68:
                java.lang.Iterable r12 = (java.lang.Iterable) r12     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                java.util.ArrayList r1 = new java.util.ArrayList     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                r1.<init>()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                java.util.Iterator r12 = r12.iterator()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
            L73:
                boolean r3 = r12.hasNext()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                if (r3 == 0) goto Lb6
                java.lang.Object r3 = r12.next()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                r8 = r3
                kotlin.Pair r8 = (kotlin.Pair) r8     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                java.lang.Object r8 = r8.component1()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                java.lang.String r8 = (java.lang.String) r8     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                r9 = r5
                java.lang.Iterable r9 = (java.lang.Iterable) r9     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                boolean r10 = r9 instanceof java.util.Collection     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                if (r10 == 0) goto L97
                r10 = r9
                java.util.Collection r10 = (java.util.Collection) r10     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                boolean r10 = r10.isEmpty()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                if (r10 == 0) goto L97
                goto Lb2
            L97:
                java.util.Iterator r9 = r9.iterator()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
            L9b:
                boolean r10 = r9.hasNext()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                if (r10 == 0) goto Lb2
                java.lang.Object r10 = r9.next()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                kotlin.Pair r10 = (kotlin.Pair) r10     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                java.lang.Object r10 = r10.getFirst()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                boolean r10 = kotlin.jvm.internal.l.c(r10, r8)     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                if (r10 == 0) goto L9b
                goto L73
            Lb2:
                r1.add(r3)     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                goto L73
            Lb6:
                java.lang.Iterable r5 = (java.lang.Iterable) r5     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                java.util.ArrayList r12 = p042bi.v.u0(r5, r1)     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                r7.setContext(r12)     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
            Lbf:
                if (r6 == 0) goto Lc4
                r7.setOfferHints(r6)     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
            Lc4:
                com.apple.mediaservices.amsuikit.pageview.Platform r12 = r4.getPlatform()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                java.lang.String r12 = r12.toString()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                r7.setPlatform(r12)     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$Options r12 = r7.build()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask r1 = com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask.INSTANCE     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r3 = r11.$pageViewContext     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                com.apple.mediaservices.amskit.AMSKit r3 = r3.getAmsKit()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                r11.label = r2     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                java.lang.Object r12 = r1.perform(r3, r12, r11)     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                if (r12 != r0) goto Le4
                return r0
            Le4:
                com.apple.mediaservices.amskit.bindings.Expected r12 = (com.apple.mediaservices.amskit.bindings.Expected) r12     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                java.lang.Object r12 = r12.getOrThrow()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                com.apple.mediaservices.amskit.marketing.MarketingItem r12 = (com.apple.mediaservices.amskit.marketing.MarketingItem) r12     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage, kotlin.Unit> r0 = r11.$onDisplayPage     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r11.$pageViewContext     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                com.apple.mediaservices.amsuikit.pageview.Platform r1 = r1.getPlatform()     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                java.lang.String r2 = r11.$url     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage r12 = com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt.convertMarketingItemToDisplayPage(r12, r1, r2)     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                r0.invoke(r12)     // Catch: com.apple.mediaservices.amskit.AMSException -> Le
                goto L11b
            Lfe:
                oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage, kotlin.Unit> r1 = r11.$onDisplayPage
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error r8 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error
                int r9 = com.apple.applemediaservices.amsuikit.R.string.error_general_error
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r2 = r11.$pageViewContext
                java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r3 = r11.$context
                java.lang.String r4 = r11.$offerHints
                java.lang.String r5 = r11.$placement
                java.lang.String r6 = r11.$serviceType
                java.lang.String r7 = r11.$url
                com.apple.mediaservices.amsuikit.pageview.pagecontents.a r0 = new com.apple.mediaservices.amsuikit.pageview.pagecontents.a
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                r8.<init>(r9, r12, r0)
                r1.invoke(r8)
            L11b:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.pageview.PageViewContents r0, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage r1) {
            kotlin.Unit r0 = handleMarketingItemPage$lambda$1(r0, r1)
            return r0
    }

    private static final java.lang.Boolean booleanTemplateParameter(com.apple.mediaservices.amskit.marketing.MarketingItem r3, java.lang.String r4) {
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r3.getTemplateParameters()
            r0 = 0
            if (r3 != 0) goto L8
            return r0
        L8:
            gk.c$a r1 = gk.AbstractC5005c.f58899d     // Catch: java.lang.IllegalArgumentException -> L1e
            r2 = 1
            java.lang.String r3 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r3, r0, r2, r0)     // Catch: java.lang.IllegalArgumentException -> L1e
            gk.l r3 = r1.e(r3)     // Catch: java.lang.IllegalArgumentException -> L1e
            gk.y r3 = gk.m.k(r3)     // Catch: java.lang.IllegalArgumentException -> L1e
            java.lang.Object r3 = r3.get(r4)     // Catch: java.lang.IllegalArgumentException -> L1e
            gk.l r3 = (gk.l) r3     // Catch: java.lang.IllegalArgumentException -> L1e
            goto L1f
        L1e:
            r3 = r0
        L1f:
            if (r3 != 0) goto L22
            return r0
        L22:
            boolean r4 = r3 instanceof gk.B
            if (r4 == 0) goto L29
            gk.B r3 = (gk.B) r3
            goto L2a
        L29:
            r3 = r0
        L2a:
            if (r3 == 0) goto L30
            java.lang.Boolean r0 = gk.m.f(r3)
        L30:
            return r0
    }

    private static final com.apple.mediaservices.amskit.datastorage.AMSAnyMap clickMetricsOverlay(com.apple.mediaservices.amskit.marketing.MarketingItemAction r0, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1) {
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.getMetricsOverlay()
            if (r0 == 0) goto Le
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = copyMergedWith(r0, r1)
            if (r0 != 0) goto Ld
            goto Le
        Ld:
            return r0
        Le:
            return r1
    }

    private static final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan convertMarketingItemActionToPlan(com.apple.mediaservices.amskit.marketing.MarketingItemAction r10, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r11) {
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = requireBuyParams(r10)
            java.lang.String r2 = requireCallToActionLabel(r10)
            java.lang.String r7 = r10.getTitle()
            if (r7 == 0) goto L28
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = clickMetricsOverlay(r10, r11)
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan
            java.lang.String r4 = r10.getDisclaimerText()
            boolean r5 = r10.getIsDefault()
            java.lang.String r6 = r10.getSubtitle()
            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r8 = extractExternalStoreDetail(r10)
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
        L28:
            com.apple.mediaservices.amskit.AMSException r1 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r2 = com.apple.mediaservices.amskit.AMSException.ErrorCode.valueMissing
            com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            r8 = 56
            r9 = 0
            java.lang.String r4 = "Marketing item buy action is missing title"
            r5 = 0
            r6 = 0
            r7 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            throw r1
    }

    private static final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action convertMarketingItemActionToSecondaryAction(com.apple.mediaservices.amskit.marketing.MarketingItemAction r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
            r0 = 0
            if (r1 != 0) goto L4
            return r0
        L4:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r1 = convertMarketingItemActionToServiceProductAction(r1, r2)     // Catch: com.apple.mediaservices.amskit.AMSException -> L9
            return r1
        L9:
            return r0
    }

    private static final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action convertMarketingItemActionToServiceProductAction(com.apple.mediaservices.amskit.marketing.MarketingItemAction r13, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r14) {
            java.lang.String r0 = requireCallToActionLabel(r13)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r14 = clickMetricsOverlay(r13, r14)
            com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type r1 = r13.getType()
            int[] r2 = com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt.WhenMappings.$EnumSwitchMapping$1
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 == r2) goto L7d
            r2 = 2
            if (r1 == r2) goto L47
            r2 = 3
            if (r1 != r2) goto L41
            java.net.URL r13 = r13.getURL()
            if (r13 == 0) goto L2f
            java.lang.String r13 = r13.toString()
            if (r13 == 0) goto L2f
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$Link r1 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$Link
            r1.<init>(r0, r14, r13)
            return r1
        L2f:
            com.apple.mediaservices.amskit.AMSException r2 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r3 = com.apple.mediaservices.amskit.AMSException.ErrorCode.valueMissing
            com.apple.mediaservices.amskit.AMSException$Category r4 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            r9 = 56
            r10 = 0
            java.lang.String r5 = "Marketing item link action is missing url"
            r6 = 0
            r7 = 0
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            throw r2
        L41:
            ai.n r13 = new ai.n
            r13.<init>()
            throw r13
        L47:
            java.lang.String r1 = r13.getLinkParams()
            if (r1 == 0) goto L6b
            java.lang.String r13 = r13.getProductCode()
            if (r13 == 0) goto L59
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$ChannelLink r2 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$ChannelLink
            r2.<init>(r0, r14, r1, r13)
            return r2
        L59:
            com.apple.mediaservices.amskit.AMSException r3 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r4 = com.apple.mediaservices.amskit.AMSException.ErrorCode.valueMissing
            com.apple.mediaservices.amskit.AMSException$Category r5 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            r10 = 56
            r11 = 0
            java.lang.String r6 = "Marketing item channel link action is missing product code"
            r7 = 0
            r8 = 0
            r9 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            throw r3
        L6b:
            com.apple.mediaservices.amskit.AMSException r4 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r5 = com.apple.mediaservices.amskit.AMSException.ErrorCode.valueMissing
            com.apple.mediaservices.amskit.AMSException$Category r6 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            r11 = 56
            r12 = 0
            java.lang.String r7 = "Marketing item channel link action is missing linkParams"
            r8 = 0
            r9 = 0
            r10 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            throw r4
        L7d:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$Buy r1 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$Buy
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = requireBuyParams(r13)
            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r13 = extractExternalStoreDetail(r13)
            r1.<init>(r0, r14, r2, r13)
            return r1
    }

    public static final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage convertMarketingItemToDisplayPage(com.apple.mediaservices.amskit.marketing.MarketingItem r9, com.apple.mediaservices.amsuikit.pageview.Platform r10, java.lang.String r11) {
            java.lang.String r0 = "marketingItem"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "platform"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = r9.getTemplateID()
            if (r0 == 0) goto L25
            int r1 = r0.hashCode()
            r2 = -1298831895(0xffffffffb29565e9, float:-1.7392226E-8)
            java.lang.String r3 = "service-product-sheet"
            if (r1 == r2) goto L3e
            r2 = 1044773094(0x3e45f8e6, float:0.19333228)
            if (r1 == r2) goto L30
            r2 = 1973613015(0x75a2f1d7, float:4.1311386E32)
            if (r1 == r2) goto L27
        L25:
            r9 = r0
            goto L4e
        L27:
            java.lang.String r1 = "service-product"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L45
            goto L25
        L30:
            java.lang.String r10 = "service-multi-platter"
            boolean r10 = r0.equals(r10)
            if (r10 != 0) goto L39
            goto L25
        L39:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage r9 = convertMarketingItemToServiceMultiPlatter(r9, r11)
            return r9
        L3e:
            boolean r1 = r0.equals(r3)
            if (r1 != 0) goto L45
            goto L25
        L45:
            boolean r0 = r0.equals(r3)
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage r9 = convertMarketingItemToServiceProduct(r9, r10, r11, r0)
            return r9
        L4e:
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.notSupported
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            java.lang.String r10 = "Unsupported marketing item template: "
            java.lang.String r3 = A.b.e(r10, r9)
            r7 = 56
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error r9 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error
            int r10 = com.apple.applemediaservices.amsuikit.R.string.subscription_not_found
            r11 = 0
            r9.<init>(r10, r0, r11)
            return r9
    }

    private static final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage convertMarketingItemToServiceMultiPlatter(com.apple.mediaservices.amskit.marketing.MarketingItem r11, java.lang.String r12) {
            r1 = 0
            java.lang.String r0 = r11.getTitle()     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            if (r0 == 0) goto L79
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r12 = pageMetricsOverlay(r11, r12)     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            java.util.List r2 = r11.getActions()     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            r3.<init>()     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            java.util.Iterator r2 = r2.iterator()     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
        L1a:
            boolean r4 = r2.hasNext()     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            if (r4 == 0) goto L36
            java.lang.Object r4 = r2.next()     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            r5 = r4
            com.apple.mediaservices.amskit.marketing.MarketingItemAction r5 = (com.apple.mediaservices.amskit.marketing.MarketingItemAction) r5     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type r5 = r5.getType()     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            com.apple.mediaservices.amskit.marketing.MarketingItemAction$Type r6 = com.apple.mediaservices.amskit.marketing.MarketingItemAction.Type.Buy     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            if (r5 != r6) goto L1a
            r3.add(r4)     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            goto L1a
        L33:
            r0 = move-exception
            r11 = r0
            goto L8b
        L36:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            r2.<init>()     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            java.util.Iterator r3 = r3.iterator()     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
        L3f:
            boolean r4 = r3.hasNext()     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            if (r4 == 0) goto L57
            java.lang.Object r4 = r3.next()     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            com.apple.mediaservices.amskit.marketing.MarketingItemAction r4 = (com.apple.mediaservices.amskit.marketing.MarketingItemAction) r4     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan r4 = convertMarketingItemActionToPlan(r4, r12)     // Catch: com.apple.mediaservices.amskit.AMSException -> L50
            goto L51
        L50:
            r4 = r1
        L51:
            if (r4 == 0) goto L3f
            r2.add(r4)     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            goto L3f
        L57:
            boolean r3 = r2.isEmpty()     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            if (r3 != 0) goto L67
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter r3 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            java.lang.String r11 = r11.getSubtitle()     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            r3.<init>(r0, r11, r2, r12)     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            return r3
        L67:
            com.apple.mediaservices.amskit.AMSException r2 = new com.apple.mediaservices.amskit.AMSException     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            com.apple.mediaservices.amskit.AMSException$ErrorCode r3 = com.apple.mediaservices.amskit.AMSException.ErrorCode.valueMissing     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            com.apple.mediaservices.amskit.AMSException$Category r4 = com.apple.mediaservices.amskit.AMSException.Category.Generic     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            java.lang.String r5 = "Marketing item has no buy offers to choose between"
            r9 = 56
            r10 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            throw r2     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
        L79:
            com.apple.mediaservices.amskit.AMSException r2 = new com.apple.mediaservices.amskit.AMSException     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            com.apple.mediaservices.amskit.AMSException$ErrorCode r3 = com.apple.mediaservices.amskit.AMSException.ErrorCode.valueMissing     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            com.apple.mediaservices.amskit.AMSException$Category r4 = com.apple.mediaservices.amskit.AMSException.Category.Generic     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            java.lang.String r5 = "Marketing item is missing title"
            r9 = 56
            r10 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
            throw r2     // Catch: com.apple.mediaservices.amskit.AMSException -> L33
        L8b:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error r12 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error
            int r0 = com.apple.applemediaservices.amsuikit.R.string.subscription_not_found
            r12.<init>(r0, r11, r1)
            return r12
    }

    private static final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage convertMarketingItemToServiceProduct(com.apple.mediaservices.amskit.marketing.MarketingItem r13, com.apple.mediaservices.amsuikit.pageview.Platform r14, java.lang.String r15, boolean r16) {
            r1 = 0
            java.util.Map r0 = r13.getArtwork()     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            java.lang.String r2 = "breakoutTall"
            java.lang.Object r2 = r0.get(r2)     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            com.apple.mediaservices.amskit.marketing.MediaArtwork r2 = (com.apple.mediaservices.amskit.marketing.MediaArtwork) r2     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            if (r2 == 0) goto La8
            java.lang.String r3 = "breakoutFullScreen"
            java.lang.Object r0 = r0.get(r3)     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            com.apple.mediaservices.amskit.marketing.MediaArtwork r0 = (com.apple.mediaservices.amskit.marketing.MediaArtwork) r0     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            if (r0 != 0) goto L34
            com.apple.mediaservices.amsuikit.pageview.Platform r3 = com.apple.mediaservices.amsuikit.pageview.Platform.Tablet     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            if (r14 == r3) goto L1e
            goto L34
        L1e:
            com.apple.mediaservices.amskit.AMSException r4 = new com.apple.mediaservices.amskit.AMSException     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            com.apple.mediaservices.amskit.AMSException$ErrorCode r5 = com.apple.mediaservices.amskit.AMSException.ErrorCode.valueMissing     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            com.apple.mediaservices.amskit.AMSException$Category r6 = com.apple.mediaservices.amskit.AMSException.Category.Generic     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            java.lang.String r7 = "Marketing item is missing artwork breakoutFullScreen"
            r11 = 56
            r12 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            throw r4     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
        L30:
            r0 = move-exception
            r13 = r0
            goto Lba
        L34:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Artwork r5 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Artwork     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            r5.<init>(r2, r0)     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            java.lang.String r6 = r13.getTitle()     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            if (r6 == 0) goto L96
            java.util.List r14 = r13.getActions()     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            java.lang.Object r0 = p042bi.v.d0(r14)     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            com.apple.mediaservices.amskit.marketing.MarketingItemAction r0 = (com.apple.mediaservices.amskit.marketing.MarketingItemAction) r0     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            if (r0 == 0) goto L84
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r9 = pageMetricsOverlay(r13, r15)     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            r2 = 1
            if (r16 == 0) goto L5e
            java.lang.Object r14 = p042bi.v.e0(r2, r14)     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            com.apple.mediaservices.amskit.marketing.MarketingItemAction r14 = (com.apple.mediaservices.amskit.marketing.MarketingItemAction) r14     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r14 = convertMarketingItemActionToSecondaryAction(r14, r9)     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            r4 = r14
            goto L5f
        L5e:
            r4 = r1
        L5f:
            java.lang.String r14 = "hideDisclaimer"
            java.lang.Boolean r14 = booleanTemplateParameter(r13, r14)     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            if (r14 == 0) goto L6b
            boolean r2 = r14.booleanValue()     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
        L6b:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct r14 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r3 = convertMarketingItemActionToServiceProductAction(r0, r9)     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            java.lang.String r7 = r13.getSubtitle()     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            if (r2 == 0) goto L7a
            r8 = r1
        L78:
            r2 = r14
            goto L80
        L7a:
            java.lang.String r13 = r0.getDisclaimerText()     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            r8 = r13
            goto L78
        L80:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            return r2
        L84:
            com.apple.mediaservices.amskit.AMSException r2 = new com.apple.mediaservices.amskit.AMSException     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            com.apple.mediaservices.amskit.AMSException$ErrorCode r3 = com.apple.mediaservices.amskit.AMSException.ErrorCode.valueMissing     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            com.apple.mediaservices.amskit.AMSException$Category r4 = com.apple.mediaservices.amskit.AMSException.Category.Generic     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            java.lang.String r5 = "Marketing item is missing action"
            r9 = 56
            r10 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            throw r2     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
        L96:
            com.apple.mediaservices.amskit.AMSException r2 = new com.apple.mediaservices.amskit.AMSException     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            com.apple.mediaservices.amskit.AMSException$ErrorCode r3 = com.apple.mediaservices.amskit.AMSException.ErrorCode.valueMissing     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            com.apple.mediaservices.amskit.AMSException$Category r4 = com.apple.mediaservices.amskit.AMSException.Category.Generic     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            java.lang.String r5 = "Marketing item is missing title"
            r9 = 56
            r10 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            throw r2     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
        La8:
            com.apple.mediaservices.amskit.AMSException r2 = new com.apple.mediaservices.amskit.AMSException     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            com.apple.mediaservices.amskit.AMSException$ErrorCode r3 = com.apple.mediaservices.amskit.AMSException.ErrorCode.valueMissing     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            com.apple.mediaservices.amskit.AMSException$Category r4 = com.apple.mediaservices.amskit.AMSException.Category.Generic     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            java.lang.String r5 = "Marketing item is missing artwork breakoutTall"
            r9 = 56
            r10 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
            throw r2     // Catch: com.apple.mediaservices.amskit.AMSException -> L30
        Lba:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error r14 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error
            int r0 = com.apple.applemediaservices.amsuikit.R.string.subscription_not_found
            r14.<init>(r0, r13, r1)
            return r14
    }

    private static final com.apple.mediaservices.amskit.datastorage.AMSAnyMap copyMergedWith(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1) {
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.copy()
            if (r1 == 0) goto L9
            r0.merge(r1)
        L9:
            return r0
    }

    public static final java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> externalStoreContext(com.apple.mediaservices.amskit.BillingMode r2, java.lang.String r3) {
            java.lang.String r0 = "billingMode"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "packageName"
            kotlin.jvm.internal.l.g(r3, r0)
            int[] r0 = com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L24
            r3 = 2
            if (r2 == r3) goto L22
            r3 = 3
            if (r2 != r3) goto L1c
            goto L22
        L1c:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L22:
            r2 = 0
            return r2
        L24:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r0 = "externalDistributor"
            java.lang.String r1 = "EXTERNAL_STORE_PARTNER_GOOGLE_PLAY"
            r2.<init>(r0, r1)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "appPackage"
            r0.<init>(r1, r3)
            kotlin.Pair[] r2 = new kotlin.Pair[]{r2, r0}
            java.util.List r2 = p042bi.o.t(r2)
            return r2
    }

    private static final com.apple.mediaservices.amskit.purchase.ExternalStoreDetail extractExternalStoreDetail(com.apple.mediaservices.amskit.marketing.MarketingItemAction r4) {
            r0 = 0
            gk.c$a r1 = gk.AbstractC5005c.f58899d     // Catch: java.lang.IllegalArgumentException -> L21
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4 = r4.getMap()     // Catch: java.lang.IllegalArgumentException -> L21
            r2 = 1
            java.lang.String r4 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r4, r0, r2, r0)     // Catch: java.lang.IllegalArgumentException -> L21
            gk.l r4 = r1.e(r4)     // Catch: java.lang.IllegalArgumentException -> L21
            gk.y r4 = gk.m.k(r4)     // Catch: java.lang.IllegalArgumentException -> L21
            java.lang.String r1 = "externalStore"
            java.lang.Object r4 = r4.get(r1)     // Catch: java.lang.IllegalArgumentException -> L21
            boolean r1 = r4 instanceof gk.y     // Catch: java.lang.IllegalArgumentException -> L21
            if (r1 == 0) goto L21
            gk.y r4 = (gk.y) r4     // Catch: java.lang.IllegalArgumentException -> L21
            goto L22
        L21:
            r4 = r0
        L22:
            if (r4 != 0) goto L25
            return r0
        L25:
            java.lang.String r1 = "skuId"
            java.lang.Object r1 = r4.get(r1)
            boolean r2 = r1 instanceof gk.B
            if (r2 == 0) goto L32
            gk.B r1 = (gk.B) r1
            goto L33
        L32:
            r1 = r0
        L33:
            if (r1 == 0) goto L3a
            java.lang.String r1 = gk.m.g(r1)
            goto L3b
        L3a:
            r1 = r0
        L3b:
            if (r1 == 0) goto L8a
            boolean r2 = Gj.A.Q(r1)
            if (r2 == 0) goto L44
            goto L8a
        L44:
            java.lang.String r2 = "offerId"
            java.lang.Object r2 = r4.get(r2)
            boolean r3 = r2 instanceof gk.B
            if (r3 == 0) goto L51
            gk.B r2 = (gk.B) r2
            goto L52
        L51:
            r2 = r0
        L52:
            if (r2 == 0) goto L61
            java.lang.String r2 = gk.m.g(r2)
            if (r2 == 0) goto L61
            boolean r3 = Gj.A.Q(r2)
            if (r3 != 0) goto L61
            goto L62
        L61:
            r2 = r0
        L62:
            java.lang.String r1 = com.apple.mediaservices.amskit.purchase.google.StoreSKU.m343constructorimpl(r1)
            if (r2 == 0) goto L6d
            java.lang.String r2 = com.apple.mediaservices.amskit.purchase.google.OfferTag.m329constructorimpl(r2)
            goto L6e
        L6d:
            r2 = r0
        L6e:
            java.lang.String r3 = "partner"
            java.lang.Object r4 = r4.get(r3)
            boolean r3 = r4 instanceof gk.B
            if (r3 == 0) goto L7b
            gk.B r4 = (gk.B) r4
            goto L7c
        L7b:
            r4 = r0
        L7c:
            if (r4 == 0) goto L83
            java.lang.String r4 = gk.m.g(r4)
            goto L84
        L83:
            r4 = r0
        L84:
            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r3 = new com.apple.mediaservices.amskit.purchase.ExternalStoreDetail
            r3.<init>(r1, r2, r4, r0)
            return r3
        L8a:
            return r0
    }

    private static final com.apple.mediaservices.amskit.datastorage.AMSAnyMap extractMetricsOverlay(com.apple.mediaservices.amskit.marketing.MarketingItem r3) {
            gk.c$a r0 = gk.AbstractC5005c.f58899d
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r3.getMap()
            r1 = 1
            r2 = 0
            java.lang.String r3 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r3, r2, r1, r2)
            gk.l r3 = r0.e(r3)
            gk.y r3 = gk.m.k(r3)
            java.lang.String r0 = "meta"
            java.lang.Object r3 = r3.get(r0)
            gk.l r3 = (gk.l) r3
            if (r3 == 0) goto L41
            gk.y r3 = gk.m.k(r3)
            java.lang.String r0 = "metrics"
            java.lang.Object r3 = r3.get(r0)
            gk.l r3 = (gk.l) r3
            if (r3 == 0) goto L41
            gk.y r3 = gk.m.k(r3)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap$Companion r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.Companion
            java.lang.String r3 = r3.toString()
            com.apple.mediaservices.amskit.bindings.Expected r3 = r0.fromJson(r3)
            java.lang.Object r3 = r3.getOrNull()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r3
            return r3
        L41:
            return r2
    }

    private static final java.util.Map<java.lang.String, java.lang.String> getFragmentParameters(android.net.Uri r4) {
            java.lang.String r4 = r4.getFragment()
            if (r4 != 0) goto L9
            bi.y r4 = p042bi.y.f36259a
            return r4
        L9:
            android.net.Uri$Builder r0 = new android.net.Uri$Builder
            r0.<init>()
            android.net.Uri$Builder r4 = r0.encodedQuery(r4)
            android.net.Uri r4 = r4.build()
            java.util.Set r0 = r4.getQueryParameterNames()
            java.lang.String r1 = "getQueryParameterNames(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            int r2 = p042bi.G.n(r2)
            r3 = 16
            if (r2 >= r3) goto L32
            r2 = r3
        L32:
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L39:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L52
            java.lang.Object r2 = r0.next()
            r3 = r2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r3 = r4.getQueryParameter(r3)
            if (r3 != 0) goto L4e
            java.lang.String r3 = ""
        L4e:
            r1.put(r2, r3)
            goto L39
        L52:
            return r1
    }

    public static final void handleMarketingItemPage(com.apple.mediaservices.amsuikit.pageview.PageViewContents r11, java.lang.String r12, com.apple.mediaservices.amsuikit.pageview.PageViewContext r13) {
            java.lang.String r0 = "serviceType is missing in url = "
            java.lang.String r1 = "placement is missing in url = "
            java.lang.String r2 = "pageViewContents"
            kotlin.jvm.internal.l.g(r11, r2)
            java.lang.String r2 = "url"
            kotlin.jvm.internal.l.g(r12, r2)
            java.lang.String r2 = "pageViewContext"
            kotlin.jvm.internal.l.g(r13, r2)
            android.net.Uri r2 = android.net.Uri.parse(r12)     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            java.util.Map r2 = getFragmentParameters(r2)     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            java.lang.String r3 = "offerHints"
            java.lang.Object r3 = r2.get(r3)     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            r6 = r3
            java.lang.String r6 = (java.lang.String) r6     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            java.lang.String r3 = "placement"
            java.lang.Object r3 = r2.get(r3)     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            r7 = r3
            java.lang.String r7 = (java.lang.String) r7     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            if (r7 == 0) goto L5f
            java.lang.String r1 = "serviceType"
            java.lang.Object r1 = r2.get(r1)     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            r8 = r1
            java.lang.String r8 = (java.lang.String) r8     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            if (r8 == 0) goto L4a
            Ac.a r10 = new Ac.a     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            r0 = 5
            r10.<init>(r11, r0)     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            r5 = 0
            r9 = r12
            r4 = r13
            handleMarketingItemPage(r4, r5, r6, r7, r8, r9, r10)     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            return
        L47:
            r0 = move-exception
            r12 = r0
            goto L75
        L4a:
            r9 = r12
            com.apple.mediaservices.amskit.AMSException r1 = new com.apple.mediaservices.amskit.AMSException     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            com.apple.mediaservices.amskit.AMSException$ErrorCode r2 = com.apple.mediaservices.amskit.AMSException.ErrorCode.valueMissing     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Generic     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            java.lang.String r4 = r0.concat(r9)     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            r6 = 0
            r7 = 0
            r8 = 56
            r9 = 0
            r5 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            throw r1     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
        L5f:
            r9 = r12
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            r12 = r1
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.valueMissing     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            java.lang.String r3 = r12.concat(r9)     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            r5 = 0
            r6 = 0
            r7 = 56
            r8 = 0
            r4 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
            throw r0     // Catch: com.apple.mediaservices.amskit.AMSException -> L47
        L75:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error r13 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error
            int r0 = com.apple.applemediaservices.amsuikit.R.string.subscription_not_found
            r1 = 0
            r13.<init>(r0, r12, r1)
            r11.updateDisplayPage(r13)
            return
    }

    public static final void handleMarketingItemPage(com.apple.mediaservices.amsuikit.pageview.PageViewContext r10, java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage, kotlin.Unit> r16) {
            java.lang.String r0 = "pageViewContext"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "placement"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "serviceType"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "onDisplayPage"
            r5 = r16
            kotlin.jvm.internal.l.g(r5, r0)
            Nj.G r0 = r10.getScope()
            com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt$handleMarketingItemPage$2 r1 = new com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt$handleMarketingItemPage$2
            r9 = 0
            r2 = r10
            r7 = r11
            r8 = r12
            r3 = r13
            r4 = r14
            r6 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r10 = 3
            r11 = 0
            Nj.C1699g.c(r0, r11, r11, r1, r10)
            return
    }

    private static final kotlin.Unit handleMarketingItemPage$lambda$1(com.apple.mediaservices.amsuikit.pageview.PageViewContents r1, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.updateDisplayPage(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static final boolean isMarketingItemURL(java.lang.String r1) {
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r1, r0)
            android.net.Uri r1 = android.net.Uri.parse(r1)
            java.util.Map r1 = getFragmentParameters(r1)
            java.lang.String r0 = "route"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r0 = "marketingItem"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            return r1
    }

    private static final com.apple.mediaservices.amskit.datastorage.AMSAnyMap pageMetricsOverlay(com.apple.mediaservices.amskit.marketing.MarketingItem r3, java.lang.String r4) {
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = extractMetricsOverlay(r3)
            if (r3 != 0) goto L8
            r3 = 0
            return r3
        L8:
            if (r4 == 0) goto L31
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap$Companion r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.Companion
            gk.z r1 = new gk.z
            r1.<init>()
            com.apple.mediaservices.amskit.metrics.MetricsEventKeys r2 = com.apple.mediaservices.amskit.metrics.MetricsEventKeys.INSTANCE
            java.lang.String r2 = r2.getPageUrl()
            E1.M.q(r1, r2, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            gk.y r4 = r1.a()
            java.lang.String r4 = r4.toString()
            com.apple.mediaservices.amskit.bindings.Expected r4 = r0.fromJson(r4)
            java.lang.Object r4 = r4.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r4
            r3.merge(r4)
        L31:
            return r3
    }

    private static final com.apple.mediaservices.amskit.datastorage.AMSAnyMap requireBuyParams(com.apple.mediaservices.amskit.marketing.MarketingItemAction r9) {
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r9 = r9.getBuyParams()
            if (r9 == 0) goto Ld
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r9 = r9.copy()
            if (r9 == 0) goto Ld
            return r9
        Ld:
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.valueMissing
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            r7 = 56
            r8 = 0
            java.lang.String r3 = "Marketing item buy action is missing buyParams"
            r4 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            throw r0
    }

    private static final java.lang.String requireCallToActionLabel(com.apple.mediaservices.amskit.marketing.MarketingItemAction r9) {
            java.lang.String r9 = r9.getCallToActionLabel()
            if (r9 == 0) goto L7
            return r9
        L7:
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.valueMissing
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            r7 = 56
            r8 = 0
            java.lang.String r3 = "Marketing item action is missing call to action label"
            r4 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            throw r0
    }
}
