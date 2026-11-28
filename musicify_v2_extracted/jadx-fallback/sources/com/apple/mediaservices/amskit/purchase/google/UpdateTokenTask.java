package com.apple.mediaservices.amskit.purchase.google;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0016\u0017\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JT\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;", "options", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;", "", "configureHandler", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;", "perform", "(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "BagKeys", "PriceInfo", "Options", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateTokenTask {
    public static final com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$BagKeys;", "", "<init>", "()V", "UPDATE_TOKEN_URL", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BagKeys {
        public static final com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.BagKeys INSTANCE = null;
        public static final java.lang.String UPDATE_TOKEN_URL = "androidCommerceUrls/updateTokenUrl";

        static {
                com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$BagKeys r0 = new com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$BagKeys
                r0.<init>()
                com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.BagKeys.INSTANCE = r0
                return
        }

        private BagKeys() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rJ\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b#\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b&\u0010\r¨\u0006'"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;", "", "Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;", "sku", "Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;", "purchaseToken", "Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;", "priceInfo", "Lcom/apple/mediaservices/amskit/purchase/google/Marketplace;", "marketplace", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;Ljava/lang/String;Lkotlin/jvm/internal/g;)V", "component1-XDnIXWU", "()Ljava/lang/String;", "component1", "component2-Ec2khIQ", "component2", "component3", "()Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;", "component4-njc2NuI", "component4", "copy-5xH-mzU", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;", "copy", "", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSku-XDnIXWU", "getPurchaseToken-Ec2khIQ", "Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;", "getPriceInfo", "getMarketplace-njc2NuI", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options {
        private final java.lang.String marketplace;
        private final com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.PriceInfo priceInfo;
        private final java.lang.String purchaseToken;
        private final java.lang.String sku;

        private Options(java.lang.String r2, java.lang.String r3, com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.PriceInfo r4, java.lang.String r5) {
                r1 = this;
                java.lang.String r0 = "sku"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "purchaseToken"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "priceInfo"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "marketplace"
                kotlin.jvm.internal.l.g(r5, r0)
                r1.<init>()
                r1.sku = r2
                r1.purchaseToken = r3
                r1.priceInfo = r4
                r1.marketplace = r5
                return
        }

        public /* synthetic */ Options(java.lang.String r1, java.lang.String r2, com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.PriceInfo r3, java.lang.String r4, kotlin.jvm.internal.C5263g r5) {
                r0 = this;
                r0.<init>(r1, r2, r3, r4)
                return
        }

        /* JADX INFO: renamed from: copy-5xH-mzU$default, reason: not valid java name */
        public static /* synthetic */ com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.Options m349copy5xHmzU$default(com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.Options r0, java.lang.String r1, java.lang.String r2, com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.PriceInfo r3, java.lang.String r4, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                java.lang.String r1 = r0.sku
            L6:
                r6 = r5 & 2
                if (r6 == 0) goto Lc
                java.lang.String r2 = r0.purchaseToken
            Lc:
                r6 = r5 & 4
                if (r6 == 0) goto L12
                com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$PriceInfo r3 = r0.priceInfo
            L12:
                r5 = r5 & 8
                if (r5 == 0) goto L18
                java.lang.String r4 = r0.marketplace
            L18:
                com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$Options r0 = r0.m353copy5xHmzU(r1, r2, r3, r4)
                return r0
        }

        /* JADX INFO: renamed from: component1-XDnIXWU, reason: not valid java name */
        public final java.lang.String m350component1XDnIXWU() {
                r0 = this;
                java.lang.String r0 = r0.sku
                return r0
        }

        /* JADX INFO: renamed from: component2-Ec2khIQ, reason: not valid java name */
        public final java.lang.String m351component2Ec2khIQ() {
                r0 = this;
                java.lang.String r0 = r0.purchaseToken
                return r0
        }

        public final com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.PriceInfo component3() {
                r0 = this;
                com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$PriceInfo r0 = r0.priceInfo
                return r0
        }

        /* JADX INFO: renamed from: component4-njc2NuI, reason: not valid java name */
        public final java.lang.String m352component4njc2NuI() {
                r0 = this;
                java.lang.String r0 = r0.marketplace
                return r0
        }

        /* JADX INFO: renamed from: copy-5xH-mzU, reason: not valid java name */
        public final com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.Options m353copy5xHmzU(java.lang.String r7, java.lang.String r8, com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.PriceInfo r9, java.lang.String r10) {
                r6 = this;
                java.lang.String r6 = "sku"
                kotlin.jvm.internal.l.g(r7, r6)
                java.lang.String r6 = "purchaseToken"
                kotlin.jvm.internal.l.g(r8, r6)
                java.lang.String r6 = "priceInfo"
                kotlin.jvm.internal.l.g(r9, r6)
                java.lang.String r6 = "marketplace"
                kotlin.jvm.internal.l.g(r10, r6)
                com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$Options r0 = new com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$Options
                r5 = 0
                r1 = r7
                r2 = r8
                r3 = r9
                r4 = r10
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.Options
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$Options r5 = (com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.Options) r5
                java.lang.String r1 = r4.sku
                java.lang.String r3 = r5.sku
                boolean r1 = com.apple.mediaservices.amskit.purchase.google.StoreSKU.m345equalsimpl0(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.purchaseToken
                java.lang.String r3 = r5.purchaseToken
                boolean r1 = com.apple.mediaservices.amskit.purchase.google.PurchaseToken.m338equalsimpl0(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$PriceInfo r1 = r4.priceInfo
                com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$PriceInfo r3 = r5.priceInfo
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.lang.String r4 = r4.marketplace
                java.lang.String r5 = r5.marketplace
                boolean r4 = com.apple.mediaservices.amskit.purchase.google.Marketplace.m324equalsimpl0(r4, r5)
                if (r4 != 0) goto L38
                return r2
            L38:
                return r0
        }

        /* JADX INFO: renamed from: getMarketplace-njc2NuI, reason: not valid java name */
        public final java.lang.String m354getMarketplacenjc2NuI() {
                r0 = this;
                java.lang.String r0 = r0.marketplace
                return r0
        }

        public final com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.PriceInfo getPriceInfo() {
                r0 = this;
                com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$PriceInfo r0 = r0.priceInfo
                return r0
        }

        /* JADX INFO: renamed from: getPurchaseToken-Ec2khIQ, reason: not valid java name */
        public final java.lang.String m355getPurchaseTokenEc2khIQ() {
                r0 = this;
                java.lang.String r0 = r0.purchaseToken
                return r0
        }

        /* JADX INFO: renamed from: getSku-XDnIXWU, reason: not valid java name */
        public final java.lang.String m356getSkuXDnIXWU() {
                r0 = this;
                java.lang.String r0 = r0.sku
                return r0
        }

        public int hashCode() {
                r2 = this;
                java.lang.String r0 = r2.sku
                int r0 = com.apple.mediaservices.amskit.purchase.google.StoreSKU.m346hashCodeimpl(r0)
                int r0 = r0 * 31
                java.lang.String r1 = r2.purchaseToken
                int r1 = com.apple.mediaservices.amskit.purchase.google.PurchaseToken.m339hashCodeimpl(r1)
                int r1 = r1 + r0
                int r1 = r1 * 31
                com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$PriceInfo r0 = r2.priceInfo
                int r0 = r0.hashCode()
                int r0 = r0 + r1
                int r0 = r0 * 31
                java.lang.String r2 = r2.marketplace
                int r2 = com.apple.mediaservices.amskit.purchase.google.Marketplace.m325hashCodeimpl(r2)
                int r2 = r2 + r0
                return r2
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Options(sku="
                r0.<init>(r1)
                java.lang.String r1 = r2.sku
                java.lang.String r1 = com.apple.mediaservices.amskit.purchase.google.StoreSKU.m347toStringimpl(r1)
                r0.append(r1)
                java.lang.String r1 = ", purchaseToken="
                r0.append(r1)
                java.lang.String r1 = r2.purchaseToken
                java.lang.String r1 = com.apple.mediaservices.amskit.purchase.google.PurchaseToken.m340toStringimpl(r1)
                r0.append(r1)
                java.lang.String r1 = ", priceInfo="
                r0.append(r1)
                com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$PriceInfo r1 = r2.priceInfo
                r0.append(r1)
                java.lang.String r1 = ", marketplace="
                r0.append(r1)
                java.lang.String r2 = r2.marketplace
                java.lang.String r2 = com.apple.mediaservices.amskit.purchase.google.Marketplace.m326toStringimpl(r2)
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ.\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;", "", "", "localizedPrice", "priceAmountMicros", "priceCurrencyCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/android/billingclient/api/e$b;", "pricingPhase", "(Lcom/android/billingclient/api/e$b;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLocalizedPrice", "getPriceAmountMicros", "getPriceCurrencyCode", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PriceInfo {
        private final java.lang.String localizedPrice;
        private final java.lang.String priceAmountMicros;
        private final java.lang.String priceCurrencyCode;

        public PriceInfo(com.android.billingclient.api.e.b r5) {
                r4 = this;
                java.lang.String r0 = "pricingPhase"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.String r0 = "getFormattedPrice(...)"
                java.lang.String r1 = r5.f37696a
                kotlin.jvm.internal.l.f(r1, r0)
                long r2 = r5.f37697b
                java.lang.String r0 = java.lang.String.valueOf(r2)
                java.lang.String r2 = "getPriceCurrencyCode(...)"
                java.lang.String r5 = r5.f37698c
                kotlin.jvm.internal.l.f(r5, r2)
                r4.<init>(r1, r0, r5)
                return
        }

        public PriceInfo(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
                r1 = this;
                java.lang.String r0 = "localizedPrice"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "priceAmountMicros"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "priceCurrencyCode"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.localizedPrice = r2
                r1.priceAmountMicros = r3
                r1.priceCurrencyCode = r4
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.PriceInfo copy$default(com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.PriceInfo r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, int r4, java.lang.Object r5) {
                r5 = r4 & 1
                if (r5 == 0) goto L6
                java.lang.String r1 = r0.localizedPrice
            L6:
                r5 = r4 & 2
                if (r5 == 0) goto Lc
                java.lang.String r2 = r0.priceAmountMicros
            Lc:
                r4 = r4 & 4
                if (r4 == 0) goto L12
                java.lang.String r3 = r0.priceCurrencyCode
            L12:
                com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$PriceInfo r0 = r0.copy(r1, r2, r3)
                return r0
        }

        public final java.lang.String component1() {
                r0 = this;
                java.lang.String r0 = r0.localizedPrice
                return r0
        }

        public final java.lang.String component2() {
                r0 = this;
                java.lang.String r0 = r0.priceAmountMicros
                return r0
        }

        public final java.lang.String component3() {
                r0 = this;
                java.lang.String r0 = r0.priceCurrencyCode
                return r0
        }

        public final com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.PriceInfo copy(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
                r0 = this;
                java.lang.String r0 = "localizedPrice"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "priceAmountMicros"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "priceCurrencyCode"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$PriceInfo r0 = new com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$PriceInfo
                r0.<init>(r1, r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.PriceInfo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$PriceInfo r5 = (com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.PriceInfo) r5
                java.lang.String r1 = r4.localizedPrice
                java.lang.String r3 = r5.localizedPrice
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.priceAmountMicros
                java.lang.String r3 = r5.priceAmountMicros
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.lang.String r4 = r4.priceCurrencyCode
                java.lang.String r5 = r5.priceCurrencyCode
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L2d
                return r2
            L2d:
                return r0
        }

        public final java.lang.String getLocalizedPrice() {
                r0 = this;
                java.lang.String r0 = r0.localizedPrice
                return r0
        }

        public final java.lang.String getPriceAmountMicros() {
                r0 = this;
                java.lang.String r0 = r0.priceAmountMicros
                return r0
        }

        public final java.lang.String getPriceCurrencyCode() {
                r0 = this;
                java.lang.String r0 = r0.priceCurrencyCode
                return r0
        }

        public int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.localizedPrice
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r3.priceAmountMicros
                int r0 = J3.C.a(r0, r1, r2)
                java.lang.String r3 = r3.priceCurrencyCode
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PriceInfo(localizedPrice="
                r0.<init>(r1)
                java.lang.String r1 = r2.localizedPrice
                r0.append(r1)
                java.lang.String r1 = ", priceAmountMicros="
                r0.append(r1)
                java.lang.String r1 = r2.priceAmountMicros
                r0.append(r1)
                java.lang.String r1 = ", priceCurrencyCode="
                r0.append(r1)
                java.lang.String r2 = r2.priceCurrencyCode
                r1 = 41
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$perform$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask", f = "UpdateTokenTask.kt", l = {84, 88}, m = "perform")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                r8.result = r9
                int r9 = r8.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r9 = r9 | r0
                r8.label = r9
                com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask r0 = r8.this$0
                r5 = 0
                r6 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r7 = r8
                java.lang.Object r8 = r0.perform(r1, r2, r3, r4, r5, r6, r7)
                return r8
        }
    }

    static {
            com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask r0 = new com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask
            r0.<init>()
            com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.INSTANCE = r0
            return
    }

    private UpdateTokenTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder r0) {
            kotlin.Unit r0 = perform$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ java.lang.Object perform$default(com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask r10, android.content.Context r11, com.apple.mediaservices.amskit.AMSKit r12, com.apple.mediaservices.amskit.bag.Bag r13, com.apple.mediaservices.amskit.accounts.MediaAccount r14, com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.Options r15, p308oi.l r16, kotlin.coroutines.Continuation r17, int r18, java.lang.Object r19) {
            r0 = r18 & 32
            if (r0 == 0) goto L15
            K.a0 r0 = new K.a0
            r1 = 9
            r0.<init>(r1)
            r8 = r0
        Lc:
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r9 = r17
            goto L18
        L15:
            r8 = r16
            goto Lc
        L18:
            java.lang.Object r10 = r2.perform(r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    private static final kotlin.Unit perform$lambda$0(com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public final java.lang.Object perform(android.content.Context r27, com.apple.mediaservices.amskit.AMSKit r28, com.apple.mediaservices.amskit.bag.Bag r29, com.apple.mediaservices.amskit.accounts.MediaAccount r30, com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.Options r31, p308oi.l<? super com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder, kotlin.Unit> r32, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Result>> r33) {
            r26 = this;
            r0 = r28
            r1 = r29
            r2 = r33
            java.lang.String r3 = "update token failed json parse failed. HTTP status code = "
            java.lang.String r4 = "update token failed failed "
            java.lang.String r5 = "Response returned unsuccessful status code "
            boolean r6 = r2 instanceof com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.AnonymousClass1
            if (r6 == 0) goto L1f
            r6 = r2
            com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$perform$1 r6 = (com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask.AnonymousClass1) r6
            int r7 = r6.label
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r9 = r7 & r8
            if (r9 == 0) goto L1f
            int r7 = r7 - r8
            r6.label = r7
            goto L26
        L1f:
            com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$perform$1 r6 = new com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$perform$1
            r7 = r26
            r6.<init>(r7, r2)
        L26:
            java.lang.Object r2 = r6.result
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r8 = r6.label
            r9 = 2
            r10 = 1
            if (r8 == 0) goto L6e
            if (r8 == r10) goto L55
            if (r8 != r9) goto L4d
            java.lang.Object r0 = r6.L$1
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r0
            java.lang.Object r1 = r6.L$0
            com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r1
            p020ai.r.b(r2)     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
        L3f:
            r25 = r1
            r1 = r0
            r0 = r2
            r2 = r25
            goto L17b
        L47:
            r0 = move-exception
            goto L330
        L4a:
            r0 = move-exception
            goto L333
        L4d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L55:
            java.lang.Object r0 = r6.L$4
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r0
            java.lang.Object r1 = r6.L$3
            com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r1
            java.lang.Object r8 = r6.L$2
            oi.l r8 = (p308oi.l) r8
            java.lang.Object r12 = r6.L$1
            com.apple.mediaservices.amskit.bag.Bag r12 = (com.apple.mediaservices.amskit.bag.Bag) r12
            java.lang.Object r13 = r6.L$0
            com.apple.mediaservices.amskit.AMSKit r13 = (com.apple.mediaservices.amskit.AMSKit) r13
            p020ai.r.b(r2)     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            goto L14a
        L6e:
            p020ai.r.b(r2)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.accounts.AccountIdentity r8 = r30.getIdentity()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            long r12 = r8.m198getDsidsVKNKU()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.String r8 = "androidCommerceUrls/updateTokenUrl"
            com.apple.mediaservices.amskit.bindings.Expected r8 = r1.urlForKey(r8)     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.Object r8 = r8.getOrThrow()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.net.URL r8 = (java.net.URL) r8     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            com.apple.mediaservices.amskit.device.IDeviceInfo r14 = r0.getDeviceInfo()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.String r14 = r14.getDeviceId()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion r15 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Options.Companion     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            com.apple.mediaservices.amskit.AndroidBundleInfo r15 = r0.getBundleInfo()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder r9 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r9.<init>(r8, r1, r15)     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r8 = r30
            r9.setAccount(r8)     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r8 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Post     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r9.setMethod(r8)     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder r8 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r8.<init>()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.String r15 = "packageName"
            java.lang.String r11 = r27.getPackageName()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.String r10 = "getPackageName(...)"
            kotlin.jvm.internal.l.f(r11, r10)     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r8.put(r15, r11)     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.String r10 = "dsid"
            r8.m211put2TYgG_w(r10, r12)     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.String r10 = "skuId"
            java.lang.String r11 = r31.m356getSkuXDnIXWU()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r8.put(r10, r11)     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.String r10 = "purchaseToken"
            java.lang.String r11 = r31.m355getPurchaseTokenEc2khIQ()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r8.put(r10, r11)     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.String r10 = "skuInfo"
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder r11 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r11.<init>()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.String r12 = "localizedPrice"
            com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$PriceInfo r13 = r31.getPriceInfo()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.String r13 = r13.getLocalizedPrice()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r11.put(r12, r13)     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.String r12 = "priceAmountMicros"
            com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$PriceInfo r13 = r31.getPriceInfo()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.String r13 = r13.getPriceAmountMicros()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r11.put(r12, r13)     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.String r12 = "priceCurrencyCode"
            com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$PriceInfo r13 = r31.getPriceInfo()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.String r13 = r13.getPriceCurrencyCode()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r11.put(r12, r13)     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r11 = r11.build()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r8.putByMove(r10, r11)     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.String r10 = "userInfo"
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder r11 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r11.<init>()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.String r12 = "marketplace"
            java.lang.String r13 = r31.m354getMarketplacenjc2NuI()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r11.put(r12, r13)     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.String r12 = "deviceId"
            r11.put(r12, r14)     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r11 = r11.build()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r8.putByMove(r10, r11)     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r8 = r8.build()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Json r10 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Json.INSTANCE     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r9.withBody(r8, r10)     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options r8 = r9.build()     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask r9 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.INSTANCE     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r6.L$0 = r0     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r6.L$1 = r1     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r10 = r32
            r6.L$2 = r10     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r6.L$3 = r2     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r6.L$4 = r2     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            r11 = 1
            r6.label = r11     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            java.lang.Object r8 = r9.perform(r0, r8, r6)     // Catch: java.lang.Throwable -> L335 com.apple.mediaservices.amskit.AMSException -> L337
            if (r8 != r7) goto L144
            goto L17a
        L144:
            r13 = r0
            r12 = r1
            r0 = r2
            r1 = r0
            r2 = r8
            r8 = r10
        L14a:
            com.apple.mediaservices.amskit.bindings.Expected r2 = (com.apple.mediaservices.amskit.bindings.Expected) r2     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            java.lang.Object r2 = r2.getOrThrow()     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Result r2 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Result) r2     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options$Companion r9 = com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options.Companion     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            com.apple.mediaservices.amskit.AndroidBundleInfo r9 = r13.getBundleInfo()     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$OptionsBuilder r10 = new com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$OptionsBuilder     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            r10.<init>(r12, r9)     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            r8.invoke(r10)     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options r8 = r10.build()     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask r9 = com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.INSTANCE     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            r6.L$0 = r1     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            r6.L$1 = r0     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            r10 = 0
            r6.L$2 = r10     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            r6.L$3 = r10     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            r6.L$4 = r10     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            r10 = 2
            r6.label = r10     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            java.lang.Object r2 = r9.performForResult(r13, r2, r8, r6)     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            if (r2 != r7) goto L3f
        L17a:
            return r7
        L17b:
            com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            java.lang.Object r0 = r0.getOrThrow()     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            r6 = r0
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Result r6 = (com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Result) r6     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$Companion r0 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse.Companion     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.network.HTTPResponse r7 = r6.getHttpResponse()     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1 r8 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.AMSException r22 = r7.successfulStatusCodeOrError$AMSKit_fullRelease()     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            if (r22 == 0) goto L212
            com.apple.mediaservices.amskit.bindings.Expected$Companion r3 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            int r4 = r7.getStatusCode()     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            r0.append(r4)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            java.lang.String r18 = r0.toString()     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.bindings.Expected r0 = r7.getDecodedObject()     // Catch: java.lang.Throwable -> L1cf com.apple.mediaservices.amskit.AMSException -> L1d2
            java.lang.Object r0 = r0.getOrThrow()     // Catch: java.lang.Throwable -> L1cf com.apple.mediaservices.amskit.AMSException -> L1d2
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r0     // Catch: java.lang.Throwable -> L1cf com.apple.mediaservices.amskit.AMSException -> L1d2
            gk.c r4 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponseKt.getCommerceJson()     // Catch: java.lang.Throwable -> L1cf com.apple.mediaservices.amskit.AMSException -> L1d2
            r10 = 0
            r11 = 1
            java.lang.String r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r0, r10, r11, r10)     // Catch: java.lang.Throwable -> L1cf com.apple.mediaservices.amskit.AMSException -> L1d2
            r4.getClass()     // Catch: java.lang.Throwable -> L1cf com.apple.mediaservices.amskit.AMSException -> L1d2
            com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse$Companion r5 = com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse.Companion     // Catch: java.lang.Throwable -> L1cf com.apple.mediaservices.amskit.AMSException -> L1d2
            bk.c r5 = r5.serializer()     // Catch: java.lang.Throwable -> L1cf com.apple.mediaservices.amskit.AMSException -> L1d2
            java.lang.Object r0 = r4.b(r5, r0)     // Catch: java.lang.Throwable -> L1cf com.apple.mediaservices.amskit.AMSException -> L1d2
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse r0 = (com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse) r0     // Catch: java.lang.Throwable -> L1cf com.apple.mediaservices.amskit.AMSException -> L1d2
            com.apple.mediaservices.amskit.bindings.Expected r0 = r3.success(r0)     // Catch: java.lang.Throwable -> L1cf com.apple.mediaservices.amskit.AMSException -> L1d2
            goto L1f5
        L1cf:
            r0 = move-exception
            r12 = r0
            goto L1d4
        L1d2:
            r0 = move-exception
            goto L1f1
        L1d4:
            com.apple.mediaservices.amskit.AMSException r7 = new com.apple.mediaservices.amskit.AMSException     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.AMSException$ErrorCode r8 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.AMSException$Category r9 = com.apple.mediaservices.amskit.AMSException.Category.Jni     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            java.lang.String r10 = "unknown jni error"
            r11 = 0
            r13 = 0
            r14 = 40
            r15 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.bindings.Expected r0 = r3.failure(r7)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            goto L1f5
        L1e9:
            r0 = move-exception
            r1 = r2
            goto L330
        L1ed:
            r0 = move-exception
            r1 = r2
            goto L333
        L1f1:
            com.apple.mediaservices.amskit.bindings.Expected r0 = r3.failure(r0)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
        L1f5:
            java.lang.Object r0 = r0.getOrNull()     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            r19 = r0
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse r19 = (com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse) r19     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException r17 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            r23 = 12
            r24 = 0
            r20 = 0
            r21 = 0
            r17.<init>(r18, r19, r20, r21, r22, r23, r24)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            r0 = r17
            com.apple.mediaservices.amskit.bindings.Expected r0 = r3.failure(r0)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            goto L322
        L212:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.bindings.Expected r0 = r7.getDecodedObject()     // Catch: java.lang.Throwable -> L242 com.apple.mediaservices.amskit.AMSException -> L245
            java.lang.Object r0 = r0.getOrThrow()     // Catch: java.lang.Throwable -> L242 com.apple.mediaservices.amskit.AMSException -> L245
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r0     // Catch: java.lang.Throwable -> L242 com.apple.mediaservices.amskit.AMSException -> L245
            gk.c r9 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponseKt.getCommerceJson()     // Catch: java.lang.Throwable -> L242 com.apple.mediaservices.amskit.AMSException -> L245
            r10 = 0
            r11 = 1
            java.lang.String r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r0, r10, r11, r10)     // Catch: java.lang.Throwable -> L23c com.apple.mediaservices.amskit.AMSException -> L240
            r9.getClass()     // Catch: java.lang.Throwable -> L23c com.apple.mediaservices.amskit.AMSException -> L240
            com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse$Companion r11 = com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse.Companion     // Catch: java.lang.Throwable -> L23c com.apple.mediaservices.amskit.AMSException -> L240
            bk.c r11 = r11.serializer()     // Catch: java.lang.Throwable -> L23c com.apple.mediaservices.amskit.AMSException -> L240
            java.lang.Object r0 = r9.b(r11, r0)     // Catch: java.lang.Throwable -> L23c com.apple.mediaservices.amskit.AMSException -> L240
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse r0 = (com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse) r0     // Catch: java.lang.Throwable -> L23c com.apple.mediaservices.amskit.AMSException -> L240
            com.apple.mediaservices.amskit.bindings.Expected r0 = r5.success(r0)     // Catch: java.lang.Throwable -> L23c com.apple.mediaservices.amskit.AMSException -> L240
            goto L263
        L23c:
            r0 = move-exception
        L23d:
            r16 = r0
            goto L248
        L240:
            r0 = move-exception
            goto L25f
        L242:
            r0 = move-exception
            r10 = 0
            goto L23d
        L245:
            r0 = move-exception
            r10 = 0
            goto L25f
        L248:
            com.apple.mediaservices.amskit.AMSException r11 = new com.apple.mediaservices.amskit.AMSException     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.AMSException$ErrorCode r12 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.AMSException$Category r13 = com.apple.mediaservices.amskit.AMSException.Category.Jni     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            java.lang.String r14 = "unknown jni error"
            r15 = 0
            r17 = 0
            r18 = 40
            r19 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.bindings.Expected r0 = r5.failure(r11)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            goto L263
        L25f:
            com.apple.mediaservices.amskit.bindings.Expected r0 = r5.failure(r0)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
        L263:
            boolean r5 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            if (r5 == 0) goto L2e0
            com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse r0 = (com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse) r0     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            boolean r3 = r0.hasError()     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            if (r3 == 0) goto L2d9
            com.apple.mediaservices.amskit.bindings.Expected$Companion r3 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            java.lang.String r4 = r0.getError()     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            r5.append(r4)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            java.lang.String r4 = "/["
            r5.append(r4)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError[] r4 = r0.getErrors()     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            if (r4 == 0) goto L2a5
            r7 = 63
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r26 = r4
            r31 = r7
            r27 = r9
            r28 = r10
            r29 = r11
            r30 = r12
            java.lang.String r11 = p042bi.n.b0(r26, r27, r28, r29, r30, r31)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            goto L2a6
        L2a5:
            r11 = r10
        L2a6:
            r5.append(r11)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            r4 = 93
            r5.append(r4)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            java.lang.Object r5 = r8.invoke()     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r5 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r5     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException r7 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            r8 = 0
            r9 = 0
            r10 = 20
            r11 = 0
            r28 = r0
            r27 = r4
            r30 = r5
            r26 = r7
            r29 = r8
            r31 = r9
            r32 = r10
            r33 = r11
            r26.<init>(r27, r28, r29, r30, r31, r32, r33)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            r0 = r26
            com.apple.mediaservices.amskit.bindings.Expected r0 = r3.failure(r0)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            goto L322
        L2d9:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r3 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.bindings.Expected r0 = r3.success(r0)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            goto L322
        L2e0:
            boolean r4 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            if (r4 == 0) goto L32a
            com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            r0.getException()     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            int r3 = r7.getStatusCode()     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            r4.append(r3)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            java.lang.String r3 = r4.toString()     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            java.lang.Object r4 = r8.invoke()     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r4     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException r5 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            r7 = 22
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r27 = r3
            r30 = r4
            r26 = r5
            r32 = r7
            r33 = r8
            r28 = r9
            r29 = r10
            r31 = r11
            r26.<init>(r27, r28, r29, r30, r31, r32, r33)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            r3 = r26
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.failure(r3)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
        L322:
            r0.getOrThrow()     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            com.apple.mediaservices.amskit.bindings.Expected r0 = r1.success(r6)     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            goto L353
        L32a:
            ai.n r0 = new ai.n     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            r0.<init>()     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
            throw r0     // Catch: java.lang.Throwable -> L1e9 com.apple.mediaservices.amskit.AMSException -> L1ed
        L330:
            r8 = r0
            r2 = r1
            goto L33a
        L333:
            r2 = r1
            goto L34f
        L335:
            r0 = move-exception
            goto L339
        L337:
            r0 = move-exception
            goto L34f
        L339:
            r8 = r0
        L33a:
            com.apple.mediaservices.amskit.AMSException r3 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r4 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
            com.apple.mediaservices.amskit.AMSException$Category r5 = com.apple.mediaservices.amskit.AMSException.Category.Jni
            r7 = 0
            r9 = 0
            java.lang.String r6 = "unknown jni error"
            r10 = 40
            r11 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r2.failure(r3)
            goto L353
        L34f:
            com.apple.mediaservices.amskit.bindings.Expected r0 = r2.failure(r0)
        L353:
            return r0
    }
}
