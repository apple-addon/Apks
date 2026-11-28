package com.apple.mediaservices.amskit.purchase.google;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Landroid/content/Context;", "context", "Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;", "options", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;", "", "configureHandler", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;", "perform", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Landroid/content/Context;Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "BagKeys", "Options", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VerifyEligibilityTask {
    public static final com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$BagKeys;", "", "<init>", "()V", "VERIFY_ELIGIBILITY_URL", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BagKeys {
        public static final com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask.BagKeys INSTANCE = null;
        public static final java.lang.String VERIFY_ELIGIBILITY_URL = "androidCommerceUrls/verifyEligibilityUrl";

        static {
                com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask$BagKeys r0 = new com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask$BagKeys
                r0.<init>()
                com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask.BagKeys.INSTANCE = r0
                return
        }

        private BagKeys() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJD\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b%\u0010\u000fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b&\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b'\u0010\u000f¨\u0006("}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;", "", "Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;", "sku", "", "prorationMode", "Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;", "offerTag", "", "localizedPrice", "Lcom/apple/mediaservices/amskit/purchase/google/Marketplace;", "marketplace", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/g;)V", "component1-XDnIXWU", "()Ljava/lang/String;", "component1", "component2", "()I", "component3-T_o1NVU", "component3", "component4", "component5-njc2NuI", "component5", "copy-CV2RlhQ", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;", "copy", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSku-XDnIXWU", "I", "getProrationMode", "getOfferTag-T_o1NVU", "getLocalizedPrice", "getMarketplace-njc2NuI", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options {
        private final java.lang.String localizedPrice;
        private final java.lang.String marketplace;
        private final java.lang.String offerTag;
        private final int prorationMode;
        private final java.lang.String sku;

        private Options(java.lang.String r2, int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
                r1 = this;
                java.lang.String r0 = "sku"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "localizedPrice"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.String r0 = "marketplace"
                kotlin.jvm.internal.l.g(r6, r0)
                r1.<init>()
                r1.sku = r2
                r1.prorationMode = r3
                r1.offerTag = r4
                r1.localizedPrice = r5
                r1.marketplace = r6
                return
        }

        public /* synthetic */ Options(java.lang.String r8, int r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, int r13, kotlin.jvm.internal.C5263g r14) {
                r7 = this;
                r13 = r13 & 4
                if (r13 == 0) goto L5
                r10 = 0
            L5:
                r3 = r10
                r6 = 0
                r0 = r7
                r1 = r8
                r2 = r9
                r4 = r11
                r5 = r12
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return
        }

        public /* synthetic */ Options(java.lang.String r1, int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, kotlin.jvm.internal.C5263g r6) {
                r0 = this;
                r0.<init>(r1, r2, r3, r4, r5)
                return
        }

        /* JADX INFO: renamed from: copy-CV2RlhQ$default, reason: not valid java name */
        public static /* synthetic */ com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask.Options m357copyCV2RlhQ$default(com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask.Options r0, java.lang.String r1, int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6, java.lang.Object r7) {
                r7 = r6 & 1
                if (r7 == 0) goto L6
                java.lang.String r1 = r0.sku
            L6:
                r7 = r6 & 2
                if (r7 == 0) goto Lc
                int r2 = r0.prorationMode
            Lc:
                r7 = r6 & 4
                if (r7 == 0) goto L12
                java.lang.String r3 = r0.offerTag
            L12:
                r7 = r6 & 8
                if (r7 == 0) goto L18
                java.lang.String r4 = r0.localizedPrice
            L18:
                r6 = r6 & 16
                if (r6 == 0) goto L1e
                java.lang.String r5 = r0.marketplace
            L1e:
                r6 = r4
                r7 = r5
                r4 = r2
                r5 = r3
                r2 = r0
                r3 = r1
                com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask$Options r0 = r2.m361copyCV2RlhQ(r3, r4, r5, r6, r7)
                return r0
        }

        /* JADX INFO: renamed from: component1-XDnIXWU, reason: not valid java name */
        public final java.lang.String m358component1XDnIXWU() {
                r0 = this;
                java.lang.String r0 = r0.sku
                return r0
        }

        public final int component2() {
                r0 = this;
                int r0 = r0.prorationMode
                return r0
        }

        /* JADX INFO: renamed from: component3-T_o1NVU, reason: not valid java name */
        public final java.lang.String m359component3T_o1NVU() {
                r0 = this;
                java.lang.String r0 = r0.offerTag
                return r0
        }

        public final java.lang.String component4() {
                r0 = this;
                java.lang.String r0 = r0.localizedPrice
                return r0
        }

        /* JADX INFO: renamed from: component5-njc2NuI, reason: not valid java name */
        public final java.lang.String m360component5njc2NuI() {
                r0 = this;
                java.lang.String r0 = r0.marketplace
                return r0
        }

        /* JADX INFO: renamed from: copy-CV2RlhQ, reason: not valid java name */
        public final com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask.Options m361copyCV2RlhQ(java.lang.String r8, int r9, java.lang.String r10, java.lang.String r11, java.lang.String r12) {
                r7 = this;
                java.lang.String r7 = "sku"
                kotlin.jvm.internal.l.g(r8, r7)
                java.lang.String r7 = "localizedPrice"
                kotlin.jvm.internal.l.g(r11, r7)
                java.lang.String r7 = "marketplace"
                kotlin.jvm.internal.l.g(r12, r7)
                com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask$Options r0 = new com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask$Options
                r6 = 0
                r1 = r8
                r2 = r9
                r3 = r10
                r4 = r11
                r5 = r12
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask.Options
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask$Options r5 = (com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask.Options) r5
                java.lang.String r1 = r4.sku
                java.lang.String r3 = r5.sku
                boolean r1 = com.apple.mediaservices.amskit.purchase.google.StoreSKU.m345equalsimpl0(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                int r1 = r4.prorationMode
                int r3 = r5.prorationMode
                if (r1 == r3) goto L1e
                return r2
            L1e:
                java.lang.String r1 = r4.offerTag
                java.lang.String r3 = r5.offerTag
                if (r1 != 0) goto L28
                if (r3 != 0) goto L2a
                r1 = r0
                goto L30
            L28:
                if (r3 != 0) goto L2c
            L2a:
                r1 = r2
                goto L30
            L2c:
                boolean r1 = com.apple.mediaservices.amskit.purchase.google.OfferTag.m331equalsimpl0(r1, r3)
            L30:
                if (r1 != 0) goto L33
                return r2
            L33:
                java.lang.String r1 = r4.localizedPrice
                java.lang.String r3 = r5.localizedPrice
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L3e
                return r2
            L3e:
                java.lang.String r4 = r4.marketplace
                java.lang.String r5 = r5.marketplace
                boolean r4 = com.apple.mediaservices.amskit.purchase.google.Marketplace.m324equalsimpl0(r4, r5)
                if (r4 != 0) goto L49
                return r2
            L49:
                return r0
        }

        public final java.lang.String getLocalizedPrice() {
                r0 = this;
                java.lang.String r0 = r0.localizedPrice
                return r0
        }

        /* JADX INFO: renamed from: getMarketplace-njc2NuI, reason: not valid java name */
        public final java.lang.String m362getMarketplacenjc2NuI() {
                r0 = this;
                java.lang.String r0 = r0.marketplace
                return r0
        }

        /* JADX INFO: renamed from: getOfferTag-T_o1NVU, reason: not valid java name */
        public final java.lang.String m363getOfferTagT_o1NVU() {
                r0 = this;
                java.lang.String r0 = r0.offerTag
                return r0
        }

        public final int getProrationMode() {
                r0 = this;
                int r0 = r0.prorationMode
                return r0
        }

        /* JADX INFO: renamed from: getSku-XDnIXWU, reason: not valid java name */
        public final java.lang.String m364getSkuXDnIXWU() {
                r0 = this;
                java.lang.String r0 = r0.sku
                return r0
        }

        public int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.sku
                int r0 = com.apple.mediaservices.amskit.purchase.google.StoreSKU.m346hashCodeimpl(r0)
                r1 = 31
                int r0 = r0 * r1
                int r2 = r3.prorationMode
                int r0 = I.W.a(r2, r0, r1)
                java.lang.String r2 = r3.offerTag
                if (r2 != 0) goto L15
                r2 = 0
                goto L19
            L15:
                int r2 = com.apple.mediaservices.amskit.purchase.google.OfferTag.m332hashCodeimpl(r2)
            L19:
                int r0 = r0 + r2
                int r0 = r0 * r1
                java.lang.String r2 = r3.localizedPrice
                int r0 = J3.C.a(r0, r1, r2)
                java.lang.String r3 = r3.marketplace
                int r3 = com.apple.mediaservices.amskit.purchase.google.Marketplace.m325hashCodeimpl(r3)
                int r3 = r3 + r0
                return r3
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Options(sku="
                r0.<init>(r1)
                java.lang.String r1 = r2.sku
                java.lang.String r1 = com.apple.mediaservices.amskit.purchase.google.StoreSKU.m347toStringimpl(r1)
                r0.append(r1)
                java.lang.String r1 = ", prorationMode="
                r0.append(r1)
                int r1 = r2.prorationMode
                r0.append(r1)
                java.lang.String r1 = ", offerTag="
                r0.append(r1)
                java.lang.String r1 = r2.offerTag
                if (r1 != 0) goto L26
                java.lang.String r1 = "null"
                goto L2a
            L26:
                java.lang.String r1 = com.apple.mediaservices.amskit.purchase.google.OfferTag.m333toStringimpl(r1)
            L2a:
                r0.append(r1)
                java.lang.String r1 = ", localizedPrice="
                r0.append(r1)
                java.lang.String r1 = r2.localizedPrice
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

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask$perform$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask", f = "VerifyEligibilityTask.kt", l = {101, 105}, m = "perform")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask r0 = r8.this$0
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
            com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask r0 = new com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask
            r0.<init>()
            com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask.INSTANCE = r0
            return
    }

    private VerifyEligibilityTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder r0) {
            kotlin.Unit r0 = perform$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ java.lang.Object perform$default(com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask r10, com.apple.mediaservices.amskit.AMSKit r11, com.apple.mediaservices.amskit.bag.Bag r12, com.apple.mediaservices.amskit.accounts.MediaAccount r13, android.content.Context r14, com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask.Options r15, p308oi.l r16, kotlin.coroutines.Continuation r17, int r18, java.lang.Object r19) {
            r0 = r18 & 32
            if (r0 == 0) goto L14
            Ec.a r0 = new Ec.a
            r1 = 3
            r0.<init>(r1)
            r8 = r0
        Lb:
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r9 = r17
            goto L17
        L14:
            r8 = r16
            goto Lb
        L17:
            java.lang.Object r10 = r2.perform(r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    private static final kotlin.Unit perform$lambda$0(com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public final java.lang.Object perform(com.apple.mediaservices.amskit.AMSKit r28, com.apple.mediaservices.amskit.bag.Bag r29, com.apple.mediaservices.amskit.accounts.MediaAccount r30, android.content.Context r31, com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask.Options r32, p308oi.l<? super com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder, kotlin.Unit> r33, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Result>> r34) {
            r27 = this;
            r0 = r28
            r1 = r29
            r2 = r34
            java.lang.String r3 = "Eligibility check json parse failed. HTTP status code = "
            java.lang.String r4 = "Eligibility check failed "
            java.lang.String r5 = "Response returned unsuccessful status code "
            boolean r6 = r2 instanceof com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask.AnonymousClass1
            if (r6 == 0) goto L1f
            r6 = r2
            com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask$perform$1 r6 = (com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask.AnonymousClass1) r6
            int r7 = r6.label
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r9 = r7 & r8
            if (r9 == 0) goto L1f
            int r7 = r7 - r8
            r6.label = r7
            goto L26
        L1f:
            com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask$perform$1 r6 = new com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask$perform$1
            r7 = r27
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
            r26 = r1
            r1 = r0
            r0 = r2
            r2 = r26
            goto L169
        L47:
            r0 = move-exception
            goto L31c
        L4a:
            r0 = move-exception
            goto L31f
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
            goto L138
        L6e:
            p020ai.r.b(r2)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            java.lang.String r8 = "androidCommerceUrls/verifyEligibilityUrl"
            com.apple.mediaservices.amskit.bindings.Expected r8 = r1.urlForKey(r8)     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            java.lang.Object r8 = r8.getOrThrow()     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            java.net.URL r8 = (java.net.URL) r8     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            com.apple.mediaservices.amskit.device.IDeviceInfo r12 = r0.getDeviceInfo()     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            java.lang.String r12 = r12.getDeviceId()     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion r13 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Options.Companion     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            com.apple.mediaservices.amskit.AndroidBundleInfo r13 = r0.getBundleInfo()     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder r14 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r14.<init>(r8, r1, r13)     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r8 = r30
            r14.setAccount(r8)     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r8 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Post     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r14.setMethod(r8)     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder r8 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r8.<init>()     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            java.lang.String r13 = "packageName"
            java.lang.String r15 = r31.getPackageName()     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            java.lang.String r9 = "getPackageName(...)"
            kotlin.jvm.internal.l.f(r15, r9)     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r8.put(r13, r15)     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            java.lang.String r9 = "skuId"
            java.lang.String r13 = r32.m364getSkuXDnIXWU()     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r8.put(r9, r13)     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            java.lang.String r9 = "prorationMode"
            int r13 = r32.getProrationMode()     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            java.lang.String r13 = java.lang.String.valueOf(r13)     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r8.put(r9, r13)     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            java.lang.String r9 = r32.m363getOfferTagT_o1NVU()     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            if (r9 == 0) goto Ldb
            java.lang.String r9 = "externalOfferId"
            java.lang.String r13 = r32.m363getOfferTagT_o1NVU()     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r8.put(r9, r13)     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            goto Ldb
        Ld5:
            r0 = move-exception
            goto L321
        Ld8:
            r0 = move-exception
            goto L337
        Ldb:
            java.lang.String r9 = "skuInfo"
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder r13 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r13.<init>()     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            java.lang.String r15 = "localizedPrice"
            java.lang.String r11 = r32.getLocalizedPrice()     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r13.put(r15, r11)     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r11 = r13.build()     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r8.putByMove(r9, r11)     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            java.lang.String r9 = "userInfo"
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder r11 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r11.<init>()     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            java.lang.String r13 = "marketplace"
            java.lang.String r15 = r32.m362getMarketplacenjc2NuI()     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r11.put(r13, r15)     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            java.lang.String r13 = "deviceId"
            r11.put(r13, r12)     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r11 = r11.build()     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r8.putByMove(r9, r11)     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r8 = r8.build()     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Json r9 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Json.INSTANCE     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r14.withBody(r8, r9)     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options r8 = r14.build()     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask r9 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.INSTANCE     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r6.L$0 = r0     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r6.L$1 = r1     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r11 = r33
            r6.L$2 = r11     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r6.L$3 = r2     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r6.L$4 = r2     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            r6.label = r10     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            java.lang.Object r8 = r9.perform(r0, r8, r6)     // Catch: java.lang.Throwable -> Ld5 com.apple.mediaservices.amskit.AMSException -> Ld8
            if (r8 != r7) goto L132
            goto L168
        L132:
            r13 = r0
            r12 = r1
            r0 = r2
            r1 = r0
            r2 = r8
            r8 = r11
        L138:
            com.apple.mediaservices.amskit.bindings.Expected r2 = (com.apple.mediaservices.amskit.bindings.Expected) r2     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            java.lang.Object r2 = r2.getOrThrow()     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Result r2 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Result) r2     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options$Companion r9 = com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options.Companion     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            com.apple.mediaservices.amskit.AndroidBundleInfo r9 = r13.getBundleInfo()     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$OptionsBuilder r11 = new com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$OptionsBuilder     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            r11.<init>(r12, r9)     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            r8.invoke(r11)     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options r8 = r11.build()     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask r9 = com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.INSTANCE     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            r6.L$0 = r1     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            r6.L$1 = r0     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            r11 = 0
            r6.L$2 = r11     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            r6.L$3 = r11     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            r6.L$4 = r11     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            r11 = 2
            r6.label = r11     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            java.lang.Object r2 = r9.performForResult(r13, r2, r8, r6)     // Catch: java.lang.Throwable -> L47 com.apple.mediaservices.amskit.AMSException -> L4a
            if (r2 != r7) goto L3f
        L168:
            return r7
        L169:
            com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            java.lang.Object r0 = r0.getOrThrow()     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            r6 = r0
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Result r6 = (com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Result) r6     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$Companion r0 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse.Companion     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.network.HTTPResponse r7 = r6.getHttpResponse()     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1 r8 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.AMSException r16 = r7.successfulStatusCodeOrError$AMSKit_fullRelease()     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            if (r16 == 0) goto L200
            com.apple.mediaservices.amskit.bindings.Expected$Companion r3 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            int r4 = r7.getStatusCode()     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            r0.append(r4)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            java.lang.String r12 = r0.toString()     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.bindings.Expected r0 = r7.getDecodedObject()     // Catch: java.lang.Throwable -> L1bc com.apple.mediaservices.amskit.AMSException -> L1c0
            java.lang.Object r0 = r0.getOrThrow()     // Catch: java.lang.Throwable -> L1bc com.apple.mediaservices.amskit.AMSException -> L1c0
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r0     // Catch: java.lang.Throwable -> L1bc com.apple.mediaservices.amskit.AMSException -> L1c0
            gk.c r4 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponseKt.getCommerceJson()     // Catch: java.lang.Throwable -> L1bc com.apple.mediaservices.amskit.AMSException -> L1c0
            r11 = 0
            java.lang.String r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r0, r11, r10, r11)     // Catch: java.lang.Throwable -> L1bc com.apple.mediaservices.amskit.AMSException -> L1c0
            r4.getClass()     // Catch: java.lang.Throwable -> L1bc com.apple.mediaservices.amskit.AMSException -> L1c0
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$Companion r5 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse.Companion     // Catch: java.lang.Throwable -> L1bc com.apple.mediaservices.amskit.AMSException -> L1c0
            bk.c r5 = r5.serializer()     // Catch: java.lang.Throwable -> L1bc com.apple.mediaservices.amskit.AMSException -> L1c0
            java.lang.Object r0 = r4.b(r5, r0)     // Catch: java.lang.Throwable -> L1bc com.apple.mediaservices.amskit.AMSException -> L1c0
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse r0 = (com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse) r0     // Catch: java.lang.Throwable -> L1bc com.apple.mediaservices.amskit.AMSException -> L1c0
            com.apple.mediaservices.amskit.bindings.Expected r0 = r3.success(r0)     // Catch: java.lang.Throwable -> L1bc com.apple.mediaservices.amskit.AMSException -> L1c0
            goto L1e8
        L1bc:
            r0 = move-exception
            r22 = r0
            goto L1c2
        L1c0:
            r0 = move-exception
            goto L1e4
        L1c2:
            com.apple.mediaservices.amskit.AMSException r17 = new com.apple.mediaservices.amskit.AMSException     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.AMSException$ErrorCode r18 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.AMSException$Category r19 = com.apple.mediaservices.amskit.AMSException.Category.Jni     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            java.lang.String r20 = "unknown jni error"
            r21 = 0
            r23 = 0
            r24 = 40
            r25 = 0
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            r0 = r17
            com.apple.mediaservices.amskit.bindings.Expected r0 = r3.failure(r0)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            goto L1e8
        L1dc:
            r0 = move-exception
            r1 = r2
            goto L31c
        L1e0:
            r0 = move-exception
            r1 = r2
            goto L31f
        L1e4:
            com.apple.mediaservices.amskit.bindings.Expected r0 = r3.failure(r0)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
        L1e8:
            java.lang.Object r0 = r0.getOrNull()     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            r13 = r0
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse r13 = (com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse) r13     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException r11 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            r17 = 12
            r18 = 0
            r14 = 0
            r15 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.bindings.Expected r0 = r3.failure(r11)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            goto L30e
        L200:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.bindings.Expected r0 = r7.getDecodedObject()     // Catch: java.lang.Throwable -> L22f com.apple.mediaservices.amskit.AMSException -> L232
            java.lang.Object r0 = r0.getOrThrow()     // Catch: java.lang.Throwable -> L22f com.apple.mediaservices.amskit.AMSException -> L232
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r0     // Catch: java.lang.Throwable -> L22f com.apple.mediaservices.amskit.AMSException -> L232
            gk.c r9 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponseKt.getCommerceJson()     // Catch: java.lang.Throwable -> L22f com.apple.mediaservices.amskit.AMSException -> L232
            r11 = 0
            java.lang.String r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r0, r11, r10, r11)     // Catch: java.lang.Throwable -> L229 com.apple.mediaservices.amskit.AMSException -> L22d
            r9.getClass()     // Catch: java.lang.Throwable -> L229 com.apple.mediaservices.amskit.AMSException -> L22d
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$Companion r10 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse.Companion     // Catch: java.lang.Throwable -> L229 com.apple.mediaservices.amskit.AMSException -> L22d
            bk.c r10 = r10.serializer()     // Catch: java.lang.Throwable -> L229 com.apple.mediaservices.amskit.AMSException -> L22d
            java.lang.Object r0 = r9.b(r10, r0)     // Catch: java.lang.Throwable -> L229 com.apple.mediaservices.amskit.AMSException -> L22d
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse r0 = (com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse) r0     // Catch: java.lang.Throwable -> L229 com.apple.mediaservices.amskit.AMSException -> L22d
            com.apple.mediaservices.amskit.bindings.Expected r0 = r5.success(r0)     // Catch: java.lang.Throwable -> L229 com.apple.mediaservices.amskit.AMSException -> L22d
            goto L251
        L229:
            r0 = move-exception
        L22a:
            r17 = r0
            goto L235
        L22d:
            r0 = move-exception
            goto L24d
        L22f:
            r0 = move-exception
            r11 = 0
            goto L22a
        L232:
            r0 = move-exception
            r11 = 0
            goto L24d
        L235:
            com.apple.mediaservices.amskit.AMSException r12 = new com.apple.mediaservices.amskit.AMSException     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.AMSException$ErrorCode r13 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.AMSException$Category r14 = com.apple.mediaservices.amskit.AMSException.Category.Jni     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            java.lang.String r15 = "unknown jni error"
            r16 = 0
            r18 = 0
            r19 = 40
            r20 = 0
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.bindings.Expected r0 = r5.failure(r12)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            goto L251
        L24d:
            com.apple.mediaservices.amskit.bindings.Expected r0 = r5.failure(r0)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
        L251:
            boolean r5 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            if (r5 == 0) goto L2cc
            com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse r0 = (com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse) r0     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            boolean r3 = r0.hasError()     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            if (r3 == 0) goto L2c5
            com.apple.mediaservices.amskit.bindings.Expected$Companion r3 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            java.lang.String r4 = r0.getError()     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            r5.append(r4)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            java.lang.String r4 = "/["
            r5.append(r4)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError[] r4 = r0.getErrors()     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            if (r4 == 0) goto L292
            r7 = 63
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r27 = r4
            r32 = r7
            r28 = r9
            r29 = r10
            r30 = r11
            r31 = r12
            java.lang.String r11 = p042bi.n.b0(r27, r28, r29, r30, r31, r32)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
        L292:
            r5.append(r11)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            r4 = 93
            r5.append(r4)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            java.lang.Object r5 = r8.invoke()     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r5 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r5     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException r7 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            r8 = 0
            r9 = 0
            r10 = 20
            r11 = 0
            r29 = r0
            r28 = r4
            r31 = r5
            r27 = r7
            r30 = r8
            r32 = r9
            r33 = r10
            r34 = r11
            r27.<init>(r28, r29, r30, r31, r32, r33, r34)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            r0 = r27
            com.apple.mediaservices.amskit.bindings.Expected r0 = r3.failure(r0)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            goto L30e
        L2c5:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r3 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.bindings.Expected r0 = r3.success(r0)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            goto L30e
        L2cc:
            boolean r4 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            if (r4 == 0) goto L316
            com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            r0.getException()     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            int r3 = r7.getStatusCode()     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            r4.append(r3)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            java.lang.String r3 = r4.toString()     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            java.lang.Object r4 = r8.invoke()     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r4     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException r5 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            r7 = 22
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r28 = r3
            r31 = r4
            r27 = r5
            r33 = r7
            r34 = r8
            r29 = r9
            r30 = r10
            r32 = r11
            r27.<init>(r28, r29, r30, r31, r32, r33, r34)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            r3 = r27
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.failure(r3)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
        L30e:
            r0.getOrThrow()     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            com.apple.mediaservices.amskit.bindings.Expected r0 = r1.success(r6)     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            goto L33b
        L316:
            ai.n r0 = new ai.n     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            r0.<init>()     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
            throw r0     // Catch: java.lang.Throwable -> L1dc com.apple.mediaservices.amskit.AMSException -> L1e0
        L31c:
            r8 = r0
            r2 = r1
            goto L322
        L31f:
            r2 = r1
            goto L337
        L321:
            r8 = r0
        L322:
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
            goto L33b
        L337:
            com.apple.mediaservices.amskit.bindings.Expected r0 = r2.failure(r0)
        L33b:
            return r0
    }
}
