package com.apple.mediaservices.amskit.marketing;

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
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import p020ai.n;
import p020ai.r;
import p042bi.v;
import p129fi.a;
import p150gi.c;
import p150gi.e;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/marketing/MarketingItem;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Options", "OptionsBuilder", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FetchMarketingItemTask {
    public static final FetchMarketingItemTask INSTANCE = new FetchMarketingItemTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 #2\u00020\u0001:\u0001#B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00120\u00118F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b \u0010\u001cR\u0013\u0010!\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001c¨\u0006$"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;", "accountIdentity", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "getAccountIdentity", "()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "getBagService", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "context", "", "Lkotlin/Pair;", "", "getContext", "()Ljava/util/List;", "hydrateRelatedContent", "", "getHydrateRelatedContent", "()Z", "offerHints", "getOfferHints", "()Ljava/lang/String;", "placement", "getPlacement", "serviceType", "getServiceType", "platform", "getPlatform", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final FetchMarketingItemTaskOptions internal;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options$Companion;", "", "<init>", "()V", "", "placement", "serviceType", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$OptionsBuilder;", "", "block", "Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;", "build", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/BagService;Loi/l;)Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }

            public static /* synthetic */ Options build$default(Companion companion, String placement, String serviceType, BagService bagService, l block, int i10, Object obj) {
                if ((i10 & 8) != 0) {
                    block = new l<OptionsBuilder, Unit>() { // from class: com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$Options$Companion$build$1
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(FetchMarketingItemTask.OptionsBuilder optionsBuilder) {
                            kotlin.jvm.internal.l.g(optionsBuilder, "<this>");
                        }

                        @Override // p308oi.l
                        public /* bridge */ /* synthetic */ Unit invoke(FetchMarketingItemTask.OptionsBuilder optionsBuilder) {
                            invoke2(optionsBuilder);
                            return Unit.f62964a;
                        }
                    };
                }
                kotlin.jvm.internal.l.g(placement, "placement");
                kotlin.jvm.internal.l.g(serviceType, "serviceType");
                kotlin.jvm.internal.l.g(bagService, "bagService");
                kotlin.jvm.internal.l.g(block, "block");
                OptionsBuilder optionsBuilder = new OptionsBuilder(placement, serviceType, bagService);
                block.invoke(optionsBuilder);
                return optionsBuilder.build();
            }

            public final Options build(String placement, String serviceType, BagService bagService, l<? super OptionsBuilder, Unit> block) {
                kotlin.jvm.internal.l.g(placement, "placement");
                kotlin.jvm.internal.l.g(serviceType, "serviceType");
                kotlin.jvm.internal.l.g(bagService, "bagService");
                kotlin.jvm.internal.l.g(block, "block");
                OptionsBuilder optionsBuilder = new OptionsBuilder(placement, serviceType, bagService);
                block.invoke(optionsBuilder);
                return optionsBuilder.build();
            }

            private Companion() {
            }
        }

        public Options(FetchMarketingItemTaskOptions internal) {
            kotlin.jvm.internal.l.g(internal, "internal");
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
            kotlin.jvm.internal.l.f(bagService, "getBagService(...)");
            return new BagServiceImpl(bagService);
        }

        public final List<Pair<String, String>> getContext() {
            QueryParams context = this.internal.getContext();
            kotlin.jvm.internal.l.f(context, "getContext(...)");
            return v.M0(context);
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
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0006\u0010*\u001a\u00020+R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR(\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014RH\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00160\u00152\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00160\u00158F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\"\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010'\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&¨\u0006,"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$OptionsBuilder;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptionsBuilder;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptionsBuilder;)V", "placement", "", "serviceType", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/BagService;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptionsBuilder;", "value", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "accountIdentity", "getAccountIdentity", "()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "setAccountIdentity", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;)V", "", "Lkotlin/Pair;", "context", "getContext", "()Ljava/util/List;", "setContext", "(Ljava/util/List;)V", "", "hydrateRelatedContent", "getHydrateRelatedContent", "()Z", "setHydrateRelatedContent", "(Z)V", "offerHints", "getOfferHints", "()Ljava/lang/String;", "setOfferHints", "(Ljava/lang/String;)V", "platform", "getPlatform", "setPlatform", "build", "Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OptionsBuilder {
        private final FetchMarketingItemTaskOptionsBuilder internal;

        public OptionsBuilder(FetchMarketingItemTaskOptionsBuilder internal) {
            kotlin.jvm.internal.l.g(internal, "internal");
            this.internal = internal;
        }

        public final Options build() {
            FetchMarketingItemTaskOptions fetchMarketingItemTaskOptionsBuild = this.internal.build();
            kotlin.jvm.internal.l.f(fetchMarketingItemTaskOptionsBuild, "build(...)");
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
            kotlin.jvm.internal.l.f(context, "getContext(...)");
            return v.M0(context);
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
            kotlin.jvm.internal.l.g(value, "value");
            this.internal.withContext(QueryParams.INSTANCE.fromPairs(value));
        }

        public final void setHydrateRelatedContent(boolean z10) {
            this.internal.withHydrateRelatedContent(z10);
        }

        public final void setOfferHints(String value) {
            kotlin.jvm.internal.l.g(value, "value");
            this.internal.withOfferHints(value);
        }

        public final void setPlatform(String str) {
            this.internal.withPlatform(str);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public OptionsBuilder(String placement, String serviceType, BagService bagService) {
            this(new FetchMarketingItemTaskOptionsBuilder(placement, serviceType, ((BagServiceImpl) bagService).getBag()));
            kotlin.jvm.internal.l.g(placement, "placement");
            kotlin.jvm.internal.l.g(serviceType, "serviceType");
            kotlin.jvm.internal.l.g(bagService, "bagService");
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$perform$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask", f = "FetchMarketingItemTask.kt", l = {23}, m = "perform")
    public static final class AnonymousClass1 extends c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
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
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwait = anonymousClass1.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(objAwait);
            MarketingItemTask marketingItemTaskPerform = FetchMarketingItemTaskBindings.perform(aMSKit.getSessionOrThrow(), options.getInternal());
            anonymousClass1.label = 1;
            objAwait = marketingItemTaskPerform.await(null, anonymousClass1);
            if (objAwait == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objAwait);
        }
        Expected expected = (Expected) objAwait;
        if (expected instanceof Expected.Success) {
            com.apple.mediaservices.amskit.bindings.MarketingItem marketingItem = (com.apple.mediaservices.amskit.bindings.MarketingItem) ((Expected.Success) expected).getValue();
            Expected.Companion companion = Expected.INSTANCE;
            kotlin.jvm.internal.l.d(marketingItem);
            return companion.success(new MarketingItem(marketingItem));
        }
        if (!(expected instanceof Expected.Failure)) {
            throw new n();
        }
        return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
    }
}
