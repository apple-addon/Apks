package com.apple.mediaservices.amskit.marketing;

import ai.C8537n;
import ai.C8541r;
import bi.C10083v;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.AccountIdentity;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bag.BagServiceImpl;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskBindings;
import com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions;
import com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptionsBuilder;
import com.apple.mediaservices.amskit.bindings.MarketingItemTask;
import com.apple.mediaservices.amskit.bindings.QueryParams;
import com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl;
import com.apple.mediaservices.amskit.utils.BytePointerUtilsKt;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000b¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/marketing/MarketingItem;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Options", "OptionsBuilder", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FetchMarketingItemTask {
    public static final FetchMarketingItemTask INSTANCE = new FetchMarketingItemTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 #2\u00020\u0001:\u0001#B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00120\u00118F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b \u0010\u001cR\u0013\u0010!\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001c¨\u0006$"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;", "accountIdentity", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "getAccountIdentity", "()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "getBagService", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "context", "", "Lkotlin/Pair;", "", "getContext", "()Ljava/util/List;", "hydrateRelatedContent", "", "getHydrateRelatedContent", "()Z", "offerHints", "getOfferHints", "()Ljava/lang/String;", "placement", "getPlacement", "serviceType", "getServiceType", "platform", "getPlatform", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Options {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final FetchMarketingItemTaskOptions internal;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options$Companion;", "", "<init>", "()V", "", "placement", "serviceType", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$OptionsBuilder;", "", "block", "Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;", "build", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/BagService;Loi/l;)Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public static /* synthetic */ Options build$default(Companion companion, String placement, String serviceType, BagService bagService, InterfaceC21233l block, int i10, Object obj) {
                if ((i10 & 8) != 0) {
                    block = new InterfaceC21233l<OptionsBuilder, Unit>() { // from class: com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$Options$Companion$build$1
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(FetchMarketingItemTask.OptionsBuilder optionsBuilder) {
                            C19981l.m26525g(optionsBuilder, "<this>");
                        }

                        @Override // p803oi.InterfaceC21233l
                        public /* bridge */ /* synthetic */ Unit invoke(FetchMarketingItemTask.OptionsBuilder optionsBuilder) {
                            invoke2(optionsBuilder);
                            return Unit.f64582a;
                        }
                    };
                }
                C19981l.m26525g(placement, "placement");
                C19981l.m26525g(serviceType, "serviceType");
                C19981l.m26525g(bagService, "bagService");
                C19981l.m26525g(block, "block");
                OptionsBuilder optionsBuilder = new OptionsBuilder(placement, serviceType, bagService);
                block.invoke(optionsBuilder);
                return optionsBuilder.build();
            }

            public final Options build(String placement, String serviceType, BagService bagService, InterfaceC21233l<? super OptionsBuilder, Unit> block) {
                C19981l.m26525g(placement, "placement");
                C19981l.m26525g(serviceType, "serviceType");
                C19981l.m26525g(bagService, "bagService");
                C19981l.m26525g(block, "block");
                OptionsBuilder optionsBuilder = new OptionsBuilder(placement, serviceType, bagService);
                block.invoke(optionsBuilder);
                return optionsBuilder.build();
            }

            private Companion() {
            }
        }

        public Options(FetchMarketingItemTaskOptions internal) {
            C19981l.m26525g(internal, "internal");
            this.internal = internal;
        }

        public final AccountIdentity getAccountIdentity() {
            AccountIdentityImpl accountIdentity = this.internal.getAccountIdentity();
            if (accountIdentity != null) {
                return new AccountIdentity(accountIdentity);
            }
            return null;
        }

        public final BagService getBagService() {
            com.apple.mediaservices.amskit.bindings.BagService bagService = this.internal.getBagService();
            C19981l.m26524f(bagService, "getBagService(...)");
            return new BagServiceImpl(bagService);
        }

        public final List<Pair<String, String>> getContext() {
            QueryParams context = this.internal.getContext();
            C19981l.m26524f(context, "getContext(...)");
            return C10083v.m14426M0(context);
        }

        public final boolean getHydrateRelatedContent() {
            return this.internal.getHydrateRelatedContent();
        }

        /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
        public final FetchMarketingItemTaskOptions getInternal() {
            return this.internal;
        }

        public final String getOfferHints() {
            return BytePointerUtilsKt.stringOrEmpty(this.internal.getOfferHints());
        }

        public final String getPlacement() {
            return BytePointerUtilsKt.stringOrEmpty(this.internal.getPlacement());
        }

        public final String getPlatform() {
            return this.internal.getPlatform();
        }

        public final String getServiceType() {
            return BytePointerUtilsKt.stringOrEmpty(this.internal.getServiceType());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0006\u0010*\u001a\u00020+R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR(\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014RH\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00160\u00152\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00160\u00158F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\"\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010'\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&¨\u0006,"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$OptionsBuilder;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptionsBuilder;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptionsBuilder;)V", "placement", "", "serviceType", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/BagService;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptionsBuilder;", "value", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "accountIdentity", "getAccountIdentity", "()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "setAccountIdentity", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;)V", "", "Lkotlin/Pair;", "context", "getContext", "()Ljava/util/List;", "setContext", "(Ljava/util/List;)V", "", "hydrateRelatedContent", "getHydrateRelatedContent", "()Z", "setHydrateRelatedContent", "(Z)V", "offerHints", "getOfferHints", "()Ljava/lang/String;", "setOfferHints", "(Ljava/lang/String;)V", "platform", "getPlatform", "setPlatform", "build", "Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class OptionsBuilder {
        private final FetchMarketingItemTaskOptionsBuilder internal;

        public OptionsBuilder(FetchMarketingItemTaskOptionsBuilder internal) {
            C19981l.m26525g(internal, "internal");
            this.internal = internal;
        }

        public final Options build() {
            FetchMarketingItemTaskOptions fetchMarketingItemTaskOptionsBuild = this.internal.build();
            C19981l.m26524f(fetchMarketingItemTaskOptionsBuild, "build(...)");
            return new Options(fetchMarketingItemTaskOptionsBuild);
        }

        public final AccountIdentity getAccountIdentity() {
            AccountIdentityImpl accountIdentity = this.internal.peek().getAccountIdentity();
            if (accountIdentity != null) {
                return new AccountIdentity(accountIdentity);
            }
            return null;
        }

        public final List<Pair<String, String>> getContext() {
            QueryParams context = this.internal.peek().getContext();
            C19981l.m26524f(context, "getContext(...)");
            return C10083v.m14426M0(context);
        }

        public final boolean getHydrateRelatedContent() {
            return this.internal.peek().getHydrateRelatedContent();
        }

        /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
        public final FetchMarketingItemTaskOptionsBuilder getInternal() {
            return this.internal;
        }

        public final String getOfferHints() {
            String string;
            BytePointer offerHints = this.internal.peek().getOfferHints();
            return (offerHints == null || (string = offerHints.getString()) == null) ? "" : string;
        }

        public final String getPlatform() {
            return this.internal.peek().getPlatform();
        }

        public final void setAccountIdentity(AccountIdentity accountIdentity) {
            AccountIdentityImpl accountIdentityImpl;
            if (accountIdentity == null || (accountIdentityImpl = accountIdentity.getNative()) == null) {
                accountIdentityImpl = new AccountIdentityImpl(new Pointer());
            }
            this.internal.withAccountIdentity(accountIdentityImpl);
        }

        public final void setContext(List<Pair<String, String>> value) {
            C19981l.m26525g(value, "value");
            this.internal.withContext(QueryParams.INSTANCE.fromPairs(value));
        }

        public final void setHydrateRelatedContent(boolean z10) {
            this.internal.withHydrateRelatedContent(z10);
        }

        public final void setOfferHints(String value) {
            C19981l.m26525g(value, "value");
            this.internal.withOfferHints(value);
        }

        public final void setPlatform(String str) {
            this.internal.withPlatform(str);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public OptionsBuilder(String placement, String serviceType, BagService bagService) {
            this(new FetchMarketingItemTaskOptionsBuilder(placement, serviceType, ((BagServiceImpl) bagService).getBag()));
            C19981l.m26525g(placement, "placement");
            C19981l.m26525g(serviceType, "serviceType");
            C19981l.m26525g(bagService, "bagService");
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$perform$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask", m24904f = "FetchMarketingItemTask.kt", m24905l = {23}, m24906m = "perform")
    public static final class C158721 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C158721(Continuation<? super C158721> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FetchMarketingItemTask.this.perform(null, null, this);
        }
    }

    private FetchMarketingItemTask() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object perform(AMSKit aMSKit, Options options, Continuation<? super Expected<MarketingItem>> continuation) {
        C158721 c158721;
        if (continuation instanceof C158721) {
            c158721 = (C158721) continuation;
            int i10 = c158721.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c158721.label = i10 - Integer.MIN_VALUE;
            } else {
                c158721 = new C158721(continuation);
            }
        } else {
            c158721 = new C158721(continuation);
        }
        Object objAwait = c158721.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c158721.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            MarketingItemTask marketingItemTaskPerform = FetchMarketingItemTaskBindings.perform(aMSKit.getSessionOrThrow(), options.getInternal());
            c158721.label = 1;
            objAwait = marketingItemTaskPerform.await(null, c158721);
            if (objAwait == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwait);
        }
        Expected expected = (Expected) objAwait;
        if (expected instanceof Expected.Success) {
            com.apple.mediaservices.amskit.bindings.MarketingItem marketingItem = (com.apple.mediaservices.amskit.bindings.MarketingItem) ((Expected.Success) expected).getValue();
            Expected.Companion companion = Expected.INSTANCE;
            C19981l.m26522d(marketingItem);
            return companion.success(new MarketingItem(marketingItem));
        }
        if (!(expected instanceof Expected.Failure)) {
            throw new C8537n();
        }
        return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
    }
}
