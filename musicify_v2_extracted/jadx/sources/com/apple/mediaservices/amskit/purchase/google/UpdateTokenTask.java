package com.apple.mediaservices.amskit.purchase.google;

import H.C1151a;
import J3.C;
import com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0016\u0017\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JT\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;", "options", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;", "", "configureHandler", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;", "perform", "(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "BagKeys", "PriceInfo", "Options", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateTokenTask {
    public static final UpdateTokenTask INSTANCE = new UpdateTokenTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$BagKeys;", "", "<init>", "()V", "UPDATE_TOKEN_URL", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BagKeys {
        public static final BagKeys INSTANCE = new BagKeys();
        public static final String UPDATE_TOKEN_URL = "androidCommerceUrls/updateTokenUrl";

        private BagKeys() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rJ\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b#\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b&\u0010\r¨\u0006'"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;", "", "Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;", "sku", "Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;", "purchaseToken", "Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;", "priceInfo", "Lcom/apple/mediaservices/amskit/purchase/google/Marketplace;", "marketplace", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;Ljava/lang/String;Lkotlin/jvm/internal/g;)V", "component1-XDnIXWU", "()Ljava/lang/String;", "component1", "component2-Ec2khIQ", "component2", "component3", "()Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;", "component4-njc2NuI", "component4", "copy-5xH-mzU", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;", "copy", "", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSku-XDnIXWU", "getPurchaseToken-Ec2khIQ", "Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;", "getPriceInfo", "getMarketplace-njc2NuI", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Options {
        private final String marketplace;
        private final PriceInfo priceInfo;
        private final String purchaseToken;
        private final String sku;

        public /* synthetic */ Options(String str, String str2, PriceInfo priceInfo, String str3, C5263g c5263g) {
            this(str, str2, priceInfo, str3);
        }

        /* JADX INFO: renamed from: copy-5xH-mzU$default, reason: not valid java name */
        public static /* synthetic */ Options m349copy5xHmzU$default(Options options, String str, String str2, PriceInfo priceInfo, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = options.sku;
            }
            if ((i10 & 2) != 0) {
                str2 = options.purchaseToken;
            }
            if ((i10 & 4) != 0) {
                priceInfo = options.priceInfo;
            }
            if ((i10 & 8) != 0) {
                str3 = options.marketplace;
            }
            return options.m353copy5xHmzU(str, str2, priceInfo, str3);
        }

        /* JADX INFO: renamed from: component1-XDnIXWU, reason: not valid java name and from getter */
        public final String getSku() {
            return this.sku;
        }

        /* JADX INFO: renamed from: component2-Ec2khIQ, reason: not valid java name and from getter */
        public final String getPurchaseToken() {
            return this.purchaseToken;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final PriceInfo getPriceInfo() {
            return this.priceInfo;
        }

        /* JADX INFO: renamed from: component4-njc2NuI, reason: not valid java name and from getter */
        public final String getMarketplace() {
            return this.marketplace;
        }

        /* JADX INFO: renamed from: copy-5xH-mzU, reason: not valid java name */
        public final Options m353copy5xHmzU(String sku, String purchaseToken, PriceInfo priceInfo, String marketplace) {
            l.g(sku, "sku");
            l.g(purchaseToken, "purchaseToken");
            l.g(priceInfo, "priceInfo");
            l.g(marketplace, "marketplace");
            return new Options(sku, purchaseToken, priceInfo, marketplace, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Options)) {
                return false;
            }
            Options options = (Options) other;
            return StoreSKU.m345equalsimpl0(this.sku, options.sku) && PurchaseToken.m338equalsimpl0(this.purchaseToken, options.purchaseToken) && l.c(this.priceInfo, options.priceInfo) && Marketplace.m324equalsimpl0(this.marketplace, options.marketplace);
        }

        /* JADX INFO: renamed from: getMarketplace-njc2NuI, reason: not valid java name */
        public final String m354getMarketplacenjc2NuI() {
            return this.marketplace;
        }

        public final PriceInfo getPriceInfo() {
            return this.priceInfo;
        }

        /* JADX INFO: renamed from: getPurchaseToken-Ec2khIQ, reason: not valid java name */
        public final String m355getPurchaseTokenEc2khIQ() {
            return this.purchaseToken;
        }

        /* JADX INFO: renamed from: getSku-XDnIXWU, reason: not valid java name */
        public final String m356getSkuXDnIXWU() {
            return this.sku;
        }

        public int hashCode() {
            return Marketplace.m325hashCodeimpl(this.marketplace) + ((this.priceInfo.hashCode() + ((PurchaseToken.m339hashCodeimpl(this.purchaseToken) + (StoreSKU.m346hashCodeimpl(this.sku) * 31)) * 31)) * 31);
        }

        public String toString() {
            return "Options(sku=" + ((Object) StoreSKU.m347toStringimpl(this.sku)) + ", purchaseToken=" + ((Object) PurchaseToken.m340toStringimpl(this.purchaseToken)) + ", priceInfo=" + this.priceInfo + ", marketplace=" + ((Object) Marketplace.m326toStringimpl(this.marketplace)) + ')';
        }

        private Options(String sku, String purchaseToken, PriceInfo priceInfo, String marketplace) {
            l.g(sku, "sku");
            l.g(purchaseToken, "purchaseToken");
            l.g(priceInfo, "priceInfo");
            l.g(marketplace, "marketplace");
            this.sku = sku;
            this.purchaseToken = purchaseToken;
            this.priceInfo = priceInfo;
            this.marketplace = marketplace;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$perform$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask", f = "UpdateTokenTask.kt", l = {84, 88}, m = "perform")
    public static final class AnonymousClass1 extends p150gi.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpdateTokenTask.this.perform(null, null, null, null, null, null, this);
        }
    }

    private UpdateTokenTask() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit perform$lambda$0(ExecuteHTTPRequestTask.OptionsBuilder optionsBuilder) {
        l.g(optionsBuilder, "<this>");
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0178, code lost:
    
        if (r2 == r7) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v68 */
    /* JADX WARN: Type inference failed for: r0v69 */
    /* JADX WARN: Type inference failed for: r0v70 */
    /* JADX WARN: Type inference failed for: r0v71 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [com.apple.mediaservices.amskit.bag.Bag] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.apple.mediaservices.amskit.bag.Bag, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object perform(android.content.Context r27, com.apple.mediaservices.amskit.AMSKit r28, com.apple.mediaservices.amskit.bag.Bag r29, com.apple.mediaservices.amskit.accounts.MediaAccount r30, com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.Options r31, p308oi.l<? super com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder, kotlin.Unit> r32, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Result>> r33) {
        /*
            Method dump skipped, instruction units count: 852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.perform(android.content.Context, com.apple.mediaservices.amskit.AMSKit, com.apple.mediaservices.amskit.bag.Bag, com.apple.mediaservices.amskit.accounts.MediaAccount, com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$Options, oi.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ.\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;", "", "", "localizedPrice", "priceAmountMicros", "priceCurrencyCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/android/billingclient/api/e$b;", "pricingPhase", "(Lcom/android/billingclient/api/e$b;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLocalizedPrice", "getPriceAmountMicros", "getPriceCurrencyCode", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PriceInfo {
        private final String localizedPrice;
        private final String priceAmountMicros;
        private final String priceCurrencyCode;

        public PriceInfo(String localizedPrice, String priceAmountMicros, String priceCurrencyCode) {
            l.g(localizedPrice, "localizedPrice");
            l.g(priceAmountMicros, "priceAmountMicros");
            l.g(priceCurrencyCode, "priceCurrencyCode");
            this.localizedPrice = localizedPrice;
            this.priceAmountMicros = priceAmountMicros;
            this.priceCurrencyCode = priceCurrencyCode;
        }

        public static /* synthetic */ PriceInfo copy$default(PriceInfo priceInfo, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = priceInfo.localizedPrice;
            }
            if ((i10 & 2) != 0) {
                str2 = priceInfo.priceAmountMicros;
            }
            if ((i10 & 4) != 0) {
                str3 = priceInfo.priceCurrencyCode;
            }
            return priceInfo.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLocalizedPrice() {
            return this.localizedPrice;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPriceAmountMicros() {
            return this.priceAmountMicros;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPriceCurrencyCode() {
            return this.priceCurrencyCode;
        }

        public final PriceInfo copy(String localizedPrice, String priceAmountMicros, String priceCurrencyCode) {
            l.g(localizedPrice, "localizedPrice");
            l.g(priceAmountMicros, "priceAmountMicros");
            l.g(priceCurrencyCode, "priceCurrencyCode");
            return new PriceInfo(localizedPrice, priceAmountMicros, priceCurrencyCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceInfo)) {
                return false;
            }
            PriceInfo priceInfo = (PriceInfo) other;
            return l.c(this.localizedPrice, priceInfo.localizedPrice) && l.c(this.priceAmountMicros, priceInfo.priceAmountMicros) && l.c(this.priceCurrencyCode, priceInfo.priceCurrencyCode);
        }

        public final String getLocalizedPrice() {
            return this.localizedPrice;
        }

        public final String getPriceAmountMicros() {
            return this.priceAmountMicros;
        }

        public final String getPriceCurrencyCode() {
            return this.priceCurrencyCode;
        }

        public int hashCode() {
            return this.priceCurrencyCode.hashCode() + C.a(this.localizedPrice.hashCode() * 31, 31, this.priceAmountMicros);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("PriceInfo(localizedPrice=");
            sb2.append(this.localizedPrice);
            sb2.append(", priceAmountMicros=");
            sb2.append(this.priceAmountMicros);
            sb2.append(", priceCurrencyCode=");
            return C1151a.f(sb2, this.priceCurrencyCode, ')');
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public PriceInfo(com.android.billingclient.api.e.b pricingPhase) {
            l.g(pricingPhase, "pricingPhase");
            String str = pricingPhase.f37696a;
            l.f(str, "getFormattedPrice(...)");
            String strValueOf = String.valueOf(pricingPhase.f37697b);
            String str2 = pricingPhase.f37698c;
            l.f(str2, "getPriceCurrencyCode(...)");
            this(str, strValueOf, str2);
        }
    }
}
