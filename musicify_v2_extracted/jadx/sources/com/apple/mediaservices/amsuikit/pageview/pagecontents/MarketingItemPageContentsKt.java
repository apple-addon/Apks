package com.apple.mediaservices.amsuikit.pageview.pagecontents;

import E1.M;
import Gj.A;
import Nj.C1699g;
import Nj.G;
import android.net.Uri;
import com.apple.applemediaservices.amsuikit.R;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.BillingMode;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask;
import com.apple.mediaservices.amskit.marketing.MarketingItem;
import com.apple.mediaservices.amskit.marketing.MarketingItemAction;
import com.apple.mediaservices.amskit.marketing.MediaArtwork;
import com.apple.mediaservices.amskit.metrics.MetricsEventKeys;
import com.apple.mediaservices.amskit.purchase.ExternalStoreDetail;
import com.apple.mediaservices.amskit.purchase.google.OfferTag;
import com.apple.mediaservices.amskit.purchase.google.StoreSKU;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewContext;
import com.apple.mediaservices.amsuikit.pageview.Platform;
import gk.AbstractC5005c;
import gk.B;
import gk.m;
import gk.y;
import gk.z;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p020ai.n;
import p020ai.r;
import p042bi.o;
import p042bi.v;
import p042bi.x;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a\u001f\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001ak\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u001a\u0010\u000f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000e\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\u0013H\u0001¢\u0006\u0004\b\u000b\u0010\u0016\u001a3\u0010\u001a\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000e\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#\u001a#\u0010$\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001d\u0010'\u001a\u00020!*\u00020!2\b\u0010&\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b'\u0010(\u001a#\u0010+\u001a\u0004\u0018\u00010!2\u0006\u0010*\u001a\u00020)2\b\u0010$\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b+\u0010,\u001a!\u0010.\u001a\u0004\u0018\u00010\u001c2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u0002H\u0002¢\u0006\u0004\b.\u0010/\u001a\u0019\u00101\u001a\u0004\u0018\u0001002\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b1\u00102\u001a)\u00105\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u00104\u001a\u0002032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b5\u00106\u001a\u0017\u00107\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b7\u00108\u001a\u0017\u00109\u001a\u00020!2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b9\u0010:\u001a!\u0010<\u001a\u00020;2\u0006\u0010*\u001a\u00020)2\b\u0010$\u001a\u0004\u0018\u00010!H\u0003¢\u0006\u0004\b<\u0010=\u001a!\u0010>\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b>\u0010?\u001a!\u0010A\u001a\u00020@2\u0006\u0010*\u001a\u00020)2\b\u0010$\u001a\u0004\u0018\u00010!H\u0003¢\u0006\u0004\bA\u0010B\u001a%\u0010C\u001a\u0004\u0018\u00010@2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010$\u001a\u0004\u0018\u00010!H\u0003¢\u0006\u0004\bC\u0010B\u001a1\u0010E\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u00104\u001a\u0002032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010D\u001a\u00020\u001cH\u0003¢\u0006\u0004\bE\u0010F\"\u0014\u0010G\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bG\u0010H\"\u0014\u0010I\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u0010H\"\u0014\u0010J\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bJ\u0010H\"\u0014\u0010K\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bK\u0010H\"\u0014\u0010L\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bL\u0010H\"\u0014\u0010M\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bM\u0010H\"\u0014\u0010N\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bN\u0010H\"\u0014\u0010O\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bO\u0010H\"\u0014\u0010P\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bP\u0010H¨\u0006Q"}, d2 = {"Landroid/net/Uri;", "", "", "getFragmentParameters", "(Landroid/net/Uri;)Ljava/util/Map;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "pageViewContents", "url", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "pageViewContext", "", "handleMarketingItemPage", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V", "", "Lkotlin/Pair;", "context", "offerHints", "placement", "serviceType", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "onDisplayPage", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;)V", "Lcom/apple/mediaservices/amskit/BillingMode;", "billingMode", "packageName", "externalStoreContext", "(Lcom/apple/mediaservices/amskit/BillingMode;Ljava/lang/String;)Ljava/util/List;", "", "isMarketingItemURL", "(Ljava/lang/String;)Z", "Lcom/apple/mediaservices/amskit/marketing/MarketingItem;", "marketingItem", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "extractMetricsOverlay", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItem;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "pageMetricsOverlay", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItem;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "other", "copyMergedWith", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;", "action", "clickMetricsOverlay", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "key", "booleanTemplateParameter", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItem;Ljava/lang/String;)Ljava/lang/Boolean;", "Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "extractExternalStoreDetail", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;)Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "platform", "convertMarketingItemToDisplayPage", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItem;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "requireCallToActionLabel", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;)Ljava/lang/String;", "requireBuyParams", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;", "convertMarketingItemActionToPlan", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;", "convertMarketingItemToServiceMultiPlatter", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItem;Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", "convertMarketingItemActionToServiceProductAction", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", "convertMarketingItemActionToSecondaryAction", "showsSecondaryAction", "convertMarketingItemToServiceProduct", "(Lcom/apple/mediaservices/amskit/marketing/MarketingItem;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Ljava/lang/String;Z)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "BREAKOUT_FULL_SCREEN", "Ljava/lang/String;", "BREAKOUT_TALL", "APP_PACKAGE_KEY", "EXTERNAL_DISTRIBUTOR_KEY", "TAG", "TEMPLATE_SERVICE_MULTI_PLATTER", "TEMPLATE_SERVICE_PRODUCT", "TEMPLATE_SERVICE_PRODUCT_SHEET", "TEMPLATE_PARAMETER_HIDE_DISCLAIMER", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MarketingItemPageContentsKt {
    private static final String APP_PACKAGE_KEY = "appPackage";
    private static final String BREAKOUT_FULL_SCREEN = "breakoutFullScreen";
    private static final String BREAKOUT_TALL = "breakoutTall";
    private static final String EXTERNAL_DISTRIBUTOR_KEY = "externalDistributor";
    private static final String TAG = "MarketingItemPageContents";
    private static final String TEMPLATE_PARAMETER_HIDE_DISCLAIMER = "hideDisclaimer";
    private static final String TEMPLATE_SERVICE_MULTI_PLATTER = "service-multi-platter";
    private static final String TEMPLATE_SERVICE_PRODUCT = "service-product";
    private static final String TEMPLATE_SERVICE_PRODUCT_SHEET = "service-product-sheet";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[BillingMode.values().length];
            try {
                iArr[BillingMode.PlayStore.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BillingMode.Apple.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BillingMode.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[MarketingItemAction.Type.values().length];
            try {
                iArr2[MarketingItemAction.Type.Buy.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[MarketingItemAction.Type.ChannelLink.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[MarketingItemAction.Type.Link.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt$handleMarketingItemPage$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt$handleMarketingItemPage$2", f = "MarketingItemPageContents.kt", l = {134}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Pair<String, String>> $context;
        final /* synthetic */ String $offerHints;
        final /* synthetic */ l<PageViewContents.DisplayPage, Unit> $onDisplayPage;
        final /* synthetic */ PageViewContext $pageViewContext;
        final /* synthetic */ String $placement;
        final /* synthetic */ String $serviceType;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(PageViewContext pageViewContext, String str, String str2, l<? super PageViewContents.DisplayPage, Unit> lVar, String str3, List<Pair<String, String>> list, String str4, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$pageViewContext = pageViewContext;
            this.$placement = str;
            this.$serviceType = str2;
            this.$onDisplayPage = lVar;
            this.$url = str3;
            this.$context = list;
            this.$offerHints = str4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3(l lVar, PageViewContext pageViewContext, List list, String str, String str2, String str3, String str4) {
            lVar.invoke(PageViewContents.DisplayPage.Loading.INSTANCE);
            MarketingItemPageContentsKt.handleMarketingItemPage(pageViewContext, list, str, str2, str3, str4, lVar);
            return Unit.f62964a;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$pageViewContext, this.$placement, this.$serviceType, this.$onDisplayPage, this.$url, this.$context, this.$offerHints, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    FetchMarketingItemTask.Options.Companion companion = FetchMarketingItemTask.Options.INSTANCE;
                    BagService bagService = this.$pageViewContext.getBagService();
                    String str = this.$placement;
                    String str2 = this.$serviceType;
                    PageViewContext pageViewContext = this.$pageViewContext;
                    List<Pair<String, String>> list = this.$context;
                    String str3 = this.$offerHints;
                    FetchMarketingItemTask.OptionsBuilder optionsBuilder = new FetchMarketingItemTask.OptionsBuilder(str, str2, bagService);
                    MediaAccount account = pageViewContext.getAccount();
                    optionsBuilder.setAccountIdentity(account != null ? account.getIdentity() : null);
                    BillingMode billingMode = pageViewContext.getAmsKit().getBillingMode();
                    String packageName = pageViewContext.getContext().getPackageName();
                    kotlin.jvm.internal.l.f(packageName, "getPackageName(...)");
                    List<Pair<String, String>> listExternalStoreContext = MarketingItemPageContentsKt.externalStoreContext(billingMode, packageName);
                    if (list != null || listExternalStoreContext != null) {
                        x xVar = x.f36258a;
                        if (list == null) {
                            list = xVar;
                        }
                        if (listExternalStoreContext == null) {
                            listExternalStoreContext = xVar;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : listExternalStoreContext) {
                            String str4 = (String) ((Pair) obj2).component1();
                            List<Pair<String, String>> list2 = list;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator<T> it = list2.iterator();
                                do {
                                    if (it.hasNext()) {
                                    }
                                } while (!kotlin.jvm.internal.l.c(((Pair) it.next()).getFirst(), str4));
                            }
                            arrayList.add(obj2);
                        }
                        optionsBuilder.setContext(v.u0(list, arrayList));
                    }
                    if (str3 != null) {
                        optionsBuilder.setOfferHints(str3);
                    }
                    optionsBuilder.setPlatform(pageViewContext.getPlatform().toString());
                    FetchMarketingItemTask.Options optionsBuild = optionsBuilder.build();
                    FetchMarketingItemTask fetchMarketingItemTask = FetchMarketingItemTask.INSTANCE;
                    AMSKit amsKit = this.$pageViewContext.getAmsKit();
                    this.label = 1;
                    obj = fetchMarketingItemTask.perform(amsKit, optionsBuild, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                this.$onDisplayPage.invoke(MarketingItemPageContentsKt.convertMarketingItemToDisplayPage((MarketingItem) ((Expected) obj).getOrThrow(), this.$pageViewContext.getPlatform(), this.$url));
            } catch (AMSException e10) {
                final l<PageViewContents.DisplayPage, Unit> lVar = this.$onDisplayPage;
                int i11 = R.string.error_general_error;
                final PageViewContext pageViewContext2 = this.$pageViewContext;
                final List<Pair<String, String>> list3 = this.$context;
                final String str5 = this.$offerHints;
                final String str6 = this.$placement;
                final String str7 = this.$serviceType;
                final String str8 = this.$url;
                lVar.invoke(new PageViewContents.DisplayPage.Error(i11, e10, new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.pagecontents.a
                    @Override // p308oi.a
                    public final Object invoke() {
                        return MarketingItemPageContentsKt.AnonymousClass2.invokeSuspend$lambda$3(lVar, pageViewContext2, list3, str5, str6, str7, str8);
                    }
                }));
            }
            return Unit.f62964a;
        }
    }

    private static final Boolean booleanTemplateParameter(MarketingItem marketingItem, String str) {
        gk.l lVar;
        AMSAnyMap templateParameters = marketingItem.getTemplateParameters();
        if (templateParameters == null) {
            return null;
        }
        try {
            lVar = (gk.l) m.k(AbstractC5005c.f58899d.e(AMSAnyMap.toJson$default(templateParameters, null, 1, null))).get(str);
        } catch (IllegalArgumentException unused) {
            lVar = null;
        }
        if (lVar == null) {
            return null;
        }
        B b10 = lVar instanceof B ? (B) lVar : null;
        if (b10 != null) {
            return m.f(b10);
        }
        return null;
    }

    private static final AMSAnyMap clickMetricsOverlay(MarketingItemAction marketingItemAction, AMSAnyMap aMSAnyMap) {
        AMSAnyMap aMSAnyMapCopyMergedWith;
        AMSAnyMap metricsOverlay = marketingItemAction.getMetricsOverlay();
        return (metricsOverlay == null || (aMSAnyMapCopyMergedWith = copyMergedWith(metricsOverlay, aMSAnyMap)) == null) ? aMSAnyMap : aMSAnyMapCopyMergedWith;
    }

    private static final PageViewContents.DisplayPage.ServiceMultiPlatter.Plan convertMarketingItemActionToPlan(MarketingItemAction marketingItemAction, AMSAnyMap aMSAnyMap) {
        AMSAnyMap aMSAnyMapRequireBuyParams = requireBuyParams(marketingItemAction);
        String strRequireCallToActionLabel = requireCallToActionLabel(marketingItemAction);
        String title = marketingItemAction.getTitle();
        if (title != null) {
            return new PageViewContents.DisplayPage.ServiceMultiPlatter.Plan(aMSAnyMapRequireBuyParams, strRequireCallToActionLabel, clickMetricsOverlay(marketingItemAction, aMSAnyMap), marketingItemAction.getDisclaimerText(), marketingItemAction.getIsDefault(), marketingItemAction.getSubtitle(), title, extractExternalStoreDetail(marketingItemAction));
        }
        throw new AMSException(AMSException.ErrorCode.valueMissing, AMSException.Category.Generic, "Marketing item buy action is missing title", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
    }

    private static final PageViewContents.DisplayPage.ServiceProduct.Action convertMarketingItemActionToSecondaryAction(MarketingItemAction marketingItemAction, AMSAnyMap aMSAnyMap) {
        if (marketingItemAction == null) {
            return null;
        }
        try {
            return convertMarketingItemActionToServiceProductAction(marketingItemAction, aMSAnyMap);
        } catch (AMSException unused) {
            return null;
        }
    }

    private static final PageViewContents.DisplayPage.ServiceProduct.Action convertMarketingItemActionToServiceProductAction(MarketingItemAction marketingItemAction, AMSAnyMap aMSAnyMap) {
        String string;
        String strRequireCallToActionLabel = requireCallToActionLabel(marketingItemAction);
        AMSAnyMap aMSAnyMapClickMetricsOverlay = clickMetricsOverlay(marketingItemAction, aMSAnyMap);
        int i10 = WhenMappings.$EnumSwitchMapping$1[marketingItemAction.getType().ordinal()];
        if (i10 == 1) {
            return new PageViewContents.DisplayPage.ServiceProduct.Action.Buy(strRequireCallToActionLabel, aMSAnyMapClickMetricsOverlay, requireBuyParams(marketingItemAction), extractExternalStoreDetail(marketingItemAction));
        }
        if (i10 != 2) {
            if (i10 != 3) {
                throw new n();
            }
            URL url = marketingItemAction.getURL();
            if (url == null || (string = url.toString()) == null) {
                throw new AMSException(AMSException.ErrorCode.valueMissing, AMSException.Category.Generic, "Marketing item link action is missing url", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
            }
            return new PageViewContents.DisplayPage.ServiceProduct.Action.Link(strRequireCallToActionLabel, aMSAnyMapClickMetricsOverlay, string);
        }
        String linkParams = marketingItemAction.getLinkParams();
        if (linkParams == null) {
            throw new AMSException(AMSException.ErrorCode.valueMissing, AMSException.Category.Generic, "Marketing item channel link action is missing linkParams", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
        }
        String productCode = marketingItemAction.getProductCode();
        if (productCode != null) {
            return new PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink(strRequireCallToActionLabel, aMSAnyMapClickMetricsOverlay, linkParams, productCode);
        }
        throw new AMSException(AMSException.ErrorCode.valueMissing, AMSException.Category.Generic, "Marketing item channel link action is missing product code", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r0.equals(com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt.TEMPLATE_SERVICE_PRODUCT) == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        if (r0.equals(com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt.TEMPLATE_SERVICE_PRODUCT_SHEET) == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        return convertMarketingItemToServiceProduct(r9, r10, r11, r0.equals(com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt.TEMPLATE_SERVICE_PRODUCT_SHEET));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage convertMarketingItemToDisplayPage(com.apple.mediaservices.amskit.marketing.MarketingItem r9, com.apple.mediaservices.amsuikit.pageview.Platform r10, java.lang.String r11) {
        /*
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
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt.convertMarketingItemToDisplayPage(com.apple.mediaservices.amskit.marketing.MarketingItem, com.apple.mediaservices.amsuikit.pageview.Platform, java.lang.String):com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage");
    }

    private static final PageViewContents.DisplayPage convertMarketingItemToServiceMultiPlatter(MarketingItem marketingItem, String str) {
        PageViewContents.DisplayPage.ServiceMultiPlatter.Plan planConvertMarketingItemActionToPlan;
        try {
            String title = marketingItem.getTitle();
            if (title == null) {
                throw new AMSException(AMSException.ErrorCode.valueMissing, AMSException.Category.Generic, "Marketing item is missing title", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
            }
            AMSAnyMap aMSAnyMapPageMetricsOverlay = pageMetricsOverlay(marketingItem, str);
            List<MarketingItemAction> actions = marketingItem.getActions();
            ArrayList arrayList = new ArrayList();
            for (Object obj : actions) {
                if (((MarketingItemAction) obj).getType() == MarketingItemAction.Type.Buy) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    planConvertMarketingItemActionToPlan = convertMarketingItemActionToPlan((MarketingItemAction) it.next(), aMSAnyMapPageMetricsOverlay);
                } catch (AMSException unused) {
                    planConvertMarketingItemActionToPlan = null;
                }
                if (planConvertMarketingItemActionToPlan != null) {
                    arrayList2.add(planConvertMarketingItemActionToPlan);
                }
            }
            if (arrayList2.isEmpty()) {
                throw new AMSException(AMSException.ErrorCode.valueMissing, AMSException.Category.Generic, "Marketing item has no buy offers to choose between", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
            }
            return new PageViewContents.DisplayPage.ServiceMultiPlatter(title, marketingItem.getSubtitle(), arrayList2, aMSAnyMapPageMetricsOverlay);
        } catch (AMSException e10) {
            return new PageViewContents.DisplayPage.Error(R.string.subscription_not_found, e10, null);
        }
    }

    private static final PageViewContents.DisplayPage convertMarketingItemToServiceProduct(MarketingItem marketingItem, Platform platform, String str, boolean z10) {
        try {
            Map<String, MediaArtwork> artwork = marketingItem.getArtwork();
            MediaArtwork mediaArtwork = artwork.get(BREAKOUT_TALL);
            if (mediaArtwork == null) {
                throw new AMSException(AMSException.ErrorCode.valueMissing, AMSException.Category.Generic, "Marketing item is missing artwork breakoutTall", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
            }
            MediaArtwork mediaArtwork2 = artwork.get(BREAKOUT_FULL_SCREEN);
            if (mediaArtwork2 == null && platform == Platform.Tablet) {
                throw new AMSException(AMSException.ErrorCode.valueMissing, AMSException.Category.Generic, "Marketing item is missing artwork breakoutFullScreen", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
            }
            PageViewContents.DisplayPage.ServiceProduct.Artwork artwork2 = new PageViewContents.DisplayPage.ServiceProduct.Artwork(mediaArtwork, mediaArtwork2);
            String title = marketingItem.getTitle();
            if (title == null) {
                throw new AMSException(AMSException.ErrorCode.valueMissing, AMSException.Category.Generic, "Marketing item is missing title", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
            }
            List<MarketingItemAction> actions = marketingItem.getActions();
            MarketingItemAction marketingItemAction = (MarketingItemAction) v.d0(actions);
            if (marketingItemAction == null) {
                throw new AMSException(AMSException.ErrorCode.valueMissing, AMSException.Category.Generic, "Marketing item is missing action", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
            }
            AMSAnyMap aMSAnyMapPageMetricsOverlay = pageMetricsOverlay(marketingItem, str);
            PageViewContents.DisplayPage.ServiceProduct.Action actionConvertMarketingItemActionToSecondaryAction = z10 ? convertMarketingItemActionToSecondaryAction((MarketingItemAction) v.e0(1, actions), aMSAnyMapPageMetricsOverlay) : null;
            Boolean boolBooleanTemplateParameter = booleanTemplateParameter(marketingItem, TEMPLATE_PARAMETER_HIDE_DISCLAIMER);
            return new PageViewContents.DisplayPage.ServiceProduct(convertMarketingItemActionToServiceProductAction(marketingItemAction, aMSAnyMapPageMetricsOverlay), actionConvertMarketingItemActionToSecondaryAction, artwork2, title, marketingItem.getSubtitle(), boolBooleanTemplateParameter != null ? boolBooleanTemplateParameter.booleanValue() : true ? null : marketingItemAction.getDisclaimerText(), aMSAnyMapPageMetricsOverlay);
        } catch (AMSException e10) {
            return new PageViewContents.DisplayPage.Error(R.string.subscription_not_found, e10, null);
        }
    }

    private static final AMSAnyMap copyMergedWith(AMSAnyMap aMSAnyMap, AMSAnyMap aMSAnyMap2) {
        AMSAnyMap aMSAnyMapCopy = aMSAnyMap.copy();
        if (aMSAnyMap2 != null) {
            aMSAnyMapCopy.merge(aMSAnyMap2);
        }
        return aMSAnyMapCopy;
    }

    public static final List<Pair<String, String>> externalStoreContext(BillingMode billingMode, String packageName) {
        kotlin.jvm.internal.l.g(billingMode, "billingMode");
        kotlin.jvm.internal.l.g(packageName, "packageName");
        int i10 = WhenMappings.$EnumSwitchMapping$0[billingMode.ordinal()];
        if (i10 == 1) {
            return o.t(new Pair(EXTERNAL_DISTRIBUTOR_KEY, ExternalStoreDetail.PARTNER_GOOGLE_PLAY), new Pair(APP_PACKAGE_KEY, packageName));
        }
        if (i10 == 2 || i10 == 3) {
            return null;
        }
        throw new n();
    }

    private static final ExternalStoreDetail extractExternalStoreDetail(MarketingItemAction marketingItemAction) {
        y yVar;
        String strG;
        try {
            Object obj = m.k(AbstractC5005c.f58899d.e(AMSAnyMap.toJson$default(marketingItemAction.getMap(), null, 1, null))).get("externalStore");
            yVar = obj instanceof y ? (y) obj : null;
        } catch (IllegalArgumentException unused) {
        }
        if (yVar == null) {
            return null;
        }
        Object obj2 = yVar.get("skuId");
        B b10 = obj2 instanceof B ? (B) obj2 : null;
        String strG2 = b10 != null ? m.g(b10) : null;
        if (strG2 == null || A.Q(strG2)) {
            return null;
        }
        Object obj3 = yVar.get("offerId");
        B b11 = obj3 instanceof B ? (B) obj3 : null;
        if (b11 == null || (strG = m.g(b11)) == null || A.Q(strG)) {
            strG = null;
        }
        String strM343constructorimpl = StoreSKU.m343constructorimpl(strG2);
        String strM329constructorimpl = strG != null ? OfferTag.m329constructorimpl(strG) : null;
        Object obj4 = yVar.get("partner");
        B b12 = obj4 instanceof B ? (B) obj4 : null;
        return new ExternalStoreDetail(strM343constructorimpl, strM329constructorimpl, b12 != null ? m.g(b12) : null, null);
    }

    private static final AMSAnyMap extractMetricsOverlay(MarketingItem marketingItem) {
        gk.l lVar;
        gk.l lVar2 = (gk.l) m.k(AbstractC5005c.f58899d.e(AMSAnyMap.toJson$default(marketingItem.getMap(), null, 1, null))).get("meta");
        if (lVar2 == null || (lVar = (gk.l) m.k(lVar2).get("metrics")) == null) {
            return null;
        }
        return AMSAnyMap.INSTANCE.fromJson(m.k(lVar).toString()).getOrNull();
    }

    private static final Map<String, String> getFragmentParameters(Uri uri) {
        String fragment = uri.getFragment();
        if (fragment == null) {
            return p042bi.y.f36259a;
        }
        Uri uriBuild = new Uri.Builder().encodedQuery(fragment).build();
        Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
        kotlin.jvm.internal.l.f(queryParameterNames, "getQueryParameterNames(...)");
        Set<String> set = queryParameterNames;
        int iN = p042bi.G.n(p042bi.p.A(set, 10));
        if (iN < 16) {
            iN = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
        for (Object obj : set) {
            String queryParameter = uriBuild.getQueryParameter((String) obj);
            if (queryParameter == null) {
                queryParameter = "";
            }
            linkedHashMap.put(obj, queryParameter);
        }
        return linkedHashMap;
    }

    public static final void handleMarketingItemPage(PageViewContext pageViewContext, List<Pair<String, String>> list, String str, String placement, String serviceType, String str2, l<? super PageViewContents.DisplayPage, Unit> onDisplayPage) {
        kotlin.jvm.internal.l.g(pageViewContext, "pageViewContext");
        kotlin.jvm.internal.l.g(placement, "placement");
        kotlin.jvm.internal.l.g(serviceType, "serviceType");
        kotlin.jvm.internal.l.g(onDisplayPage, "onDisplayPage");
        C1699g.c(pageViewContext.getScope(), null, null, new AnonymousClass2(pageViewContext, placement, serviceType, onDisplayPage, str2, list, str, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleMarketingItemPage$lambda$1(PageViewContents pageViewContents, PageViewContents.DisplayPage it) {
        kotlin.jvm.internal.l.g(it, "it");
        pageViewContents.updateDisplayPage(it);
        return Unit.f62964a;
    }

    public static final boolean isMarketingItemURL(String url) {
        kotlin.jvm.internal.l.g(url, "url");
        return kotlin.jvm.internal.l.c(getFragmentParameters(Uri.parse(url)).get("route"), "marketingItem");
    }

    private static final AMSAnyMap pageMetricsOverlay(MarketingItem marketingItem, String str) {
        AMSAnyMap aMSAnyMapExtractMetricsOverlay = extractMetricsOverlay(marketingItem);
        if (aMSAnyMapExtractMetricsOverlay == null) {
            return null;
        }
        if (str != null) {
            AMSAnyMap.Companion companion = AMSAnyMap.INSTANCE;
            z zVar = new z();
            M.q(zVar, MetricsEventKeys.INSTANCE.getPageUrl(), str);
            Unit unit = Unit.f62964a;
            aMSAnyMapExtractMetricsOverlay.merge(companion.fromJson(zVar.a().toString()).getOrThrow());
        }
        return aMSAnyMapExtractMetricsOverlay;
    }

    private static final AMSAnyMap requireBuyParams(MarketingItemAction marketingItemAction) {
        AMSAnyMap aMSAnyMapCopy;
        AMSAnyMap buyParams = marketingItemAction.getBuyParams();
        if (buyParams == null || (aMSAnyMapCopy = buyParams.copy()) == null) {
            throw new AMSException(AMSException.ErrorCode.valueMissing, AMSException.Category.Generic, "Marketing item buy action is missing buyParams", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
        }
        return aMSAnyMapCopy;
    }

    private static final String requireCallToActionLabel(MarketingItemAction marketingItemAction) {
        String callToActionLabel = marketingItemAction.getCallToActionLabel();
        if (callToActionLabel != null) {
            return callToActionLabel;
        }
        throw new AMSException(AMSException.ErrorCode.valueMissing, AMSException.Category.Generic, "Marketing item action is missing call to action label", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
    }

    public static final void handleMarketingItemPage(PageViewContents pageViewContents, String url, PageViewContext pageViewContext) {
        kotlin.jvm.internal.l.g(pageViewContents, "pageViewContents");
        kotlin.jvm.internal.l.g(url, "url");
        kotlin.jvm.internal.l.g(pageViewContext, "pageViewContext");
        try {
            Map<String, String> fragmentParameters = getFragmentParameters(Uri.parse(url));
            String str = fragmentParameters.get("offerHints");
            String str2 = fragmentParameters.get("placement");
            if (str2 == null) {
                throw new AMSException(AMSException.ErrorCode.valueMissing, AMSException.Category.Generic, "placement is missing in url = ".concat(url), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
            }
            String str3 = fragmentParameters.get("serviceType");
            if (str3 == null) {
                throw new AMSException(AMSException.ErrorCode.valueMissing, AMSException.Category.Generic, "serviceType is missing in url = ".concat(url), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
            }
            handleMarketingItemPage(pageViewContext, null, str, str2, str3, url, new Ac.a(pageViewContents, 5));
        } catch (AMSException e10) {
            pageViewContents.updateDisplayPage(new PageViewContents.DisplayPage.Error(R.string.subscription_not_found, e10, null));
        }
    }
}
