package com.apple.mediaservices.amskit.purchase.google;

import I.W;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Landroid/content/Context;", "context", "Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;", "options", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;", "", "configureHandler", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;", "perform", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Landroid/content/Context;Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "BagKeys", "Options", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VerifyEligibilityTask {
    public static final VerifyEligibilityTask INSTANCE = new VerifyEligibilityTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$BagKeys;", "", "<init>", "()V", "VERIFY_ELIGIBILITY_URL", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BagKeys {
        public static final BagKeys INSTANCE = new BagKeys();
        public static final String VERIFY_ELIGIBILITY_URL = "androidCommerceUrls/verifyEligibilityUrl";

        private BagKeys() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJD\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b%\u0010\u000fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b&\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b'\u0010\u000f¨\u0006("}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;", "", "Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;", "sku", "", "prorationMode", "Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;", "offerTag", "", "localizedPrice", "Lcom/apple/mediaservices/amskit/purchase/google/Marketplace;", "marketplace", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/g;)V", "component1-XDnIXWU", "()Ljava/lang/String;", "component1", "component2", "()I", "component3-T_o1NVU", "component3", "component4", "component5-njc2NuI", "component5", "copy-CV2RlhQ", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;", "copy", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSku-XDnIXWU", "I", "getProrationMode", "getOfferTag-T_o1NVU", "getLocalizedPrice", "getMarketplace-njc2NuI", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Options {
        private final String localizedPrice;
        private final String marketplace;
        private final String offerTag;
        private final int prorationMode;
        private final String sku;

        public /* synthetic */ Options(String str, int i10, String str2, String str3, String str4, C5263g c5263g) {
            this(str, i10, str2, str3, str4);
        }

        /* JADX INFO: renamed from: copy-CV2RlhQ$default, reason: not valid java name */
        public static /* synthetic */ Options m357copyCV2RlhQ$default(Options options, String str, int i10, String str2, String str3, String str4, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = options.sku;
            }
            if ((i11 & 2) != 0) {
                i10 = options.prorationMode;
            }
            if ((i11 & 4) != 0) {
                str2 = options.offerTag;
            }
            if ((i11 & 8) != 0) {
                str3 = options.localizedPrice;
            }
            if ((i11 & 16) != 0) {
                str4 = options.marketplace;
            }
            String str5 = str4;
            String str6 = str2;
            return options.m361copyCV2RlhQ(str, i10, str6, str3, str5);
        }

        /* JADX INFO: renamed from: component1-XDnIXWU, reason: not valid java name and from getter */
        public final String getSku() {
            return this.sku;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getProrationMode() {
            return this.prorationMode;
        }

        /* JADX INFO: renamed from: component3-T_o1NVU, reason: not valid java name and from getter */
        public final String getOfferTag() {
            return this.offerTag;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getLocalizedPrice() {
            return this.localizedPrice;
        }

        /* JADX INFO: renamed from: component5-njc2NuI, reason: not valid java name and from getter */
        public final String getMarketplace() {
            return this.marketplace;
        }

        /* JADX INFO: renamed from: copy-CV2RlhQ, reason: not valid java name */
        public final Options m361copyCV2RlhQ(String sku, int prorationMode, String offerTag, String localizedPrice, String marketplace) {
            l.g(sku, "sku");
            l.g(localizedPrice, "localizedPrice");
            l.g(marketplace, "marketplace");
            return new Options(sku, prorationMode, offerTag, localizedPrice, marketplace, null);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x002a  */
        public boolean equals(Object other) {
            boolean zM331equalsimpl0;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Options)) {
                return false;
            }
            Options options = (Options) other;
            if (!StoreSKU.m345equalsimpl0(this.sku, options.sku) || this.prorationMode != options.prorationMode) {
                return false;
            }
            String str = this.offerTag;
            String str2 = options.offerTag;
            if (str == null) {
                if (str2 == null) {
                    zM331equalsimpl0 = true;
                } else {
                    zM331equalsimpl0 = false;
                }
            } else if (str2 == null) {
                zM331equalsimpl0 = false;
            } else {
                zM331equalsimpl0 = OfferTag.m331equalsimpl0(str, str2);
            }
            return zM331equalsimpl0 && l.c(this.localizedPrice, options.localizedPrice) && Marketplace.m324equalsimpl0(this.marketplace, options.marketplace);
        }

        public final String getLocalizedPrice() {
            return this.localizedPrice;
        }

        /* JADX INFO: renamed from: getMarketplace-njc2NuI, reason: not valid java name */
        public final String m362getMarketplacenjc2NuI() {
            return this.marketplace;
        }

        /* JADX INFO: renamed from: getOfferTag-T_o1NVU, reason: not valid java name */
        public final String m363getOfferTagT_o1NVU() {
            return this.offerTag;
        }

        public final int getProrationMode() {
            return this.prorationMode;
        }

        /* JADX INFO: renamed from: getSku-XDnIXWU, reason: not valid java name */
        public final String m364getSkuXDnIXWU() {
            return this.sku;
        }

        public int hashCode() {
            int iA = W.a(this.prorationMode, StoreSKU.m346hashCodeimpl(this.sku) * 31, 31);
            String str = this.offerTag;
            return Marketplace.m325hashCodeimpl(this.marketplace) + C.a((iA + (str == null ? 0 : OfferTag.m332hashCodeimpl(str))) * 31, 31, this.localizedPrice);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Options(sku=");
            sb2.append((Object) StoreSKU.m347toStringimpl(this.sku));
            sb2.append(", prorationMode=");
            sb2.append(this.prorationMode);
            sb2.append(", offerTag=");
            String str = this.offerTag;
            sb2.append((Object) (str == null ? "null" : OfferTag.m333toStringimpl(str)));
            sb2.append(", localizedPrice=");
            sb2.append(this.localizedPrice);
            sb2.append(", marketplace=");
            sb2.append((Object) Marketplace.m326toStringimpl(this.marketplace));
            sb2.append(')');
            return sb2.toString();
        }

        private Options(String sku, int i10, String str, String localizedPrice, String marketplace) {
            l.g(sku, "sku");
            l.g(localizedPrice, "localizedPrice");
            l.g(marketplace, "marketplace");
            this.sku = sku;
            this.prorationMode = i10;
            this.offerTag = str;
            this.localizedPrice = localizedPrice;
            this.marketplace = marketplace;
        }

        public /* synthetic */ Options(String str, int i10, String str2, String str3, String str4, int i11, C5263g c5263g) {
            this(str, i10, (i11 & 4) != 0 ? null : str2, str3, str4, null);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask$perform$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask", f = "VerifyEligibilityTask.kt", l = {101, 105}, m = "perform")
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
            return VerifyEligibilityTask.this.perform(null, null, null, null, null, null, this);
        }
    }

    private VerifyEligibilityTask() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit perform$lambda$0(ExecuteHTTPRequestTask.OptionsBuilder optionsBuilder) {
        l.g(optionsBuilder, "<this>");
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0166, code lost:
    
        if (r2 == r7) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [com.apple.mediaservices.amskit.bag.Bag] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.apple.mediaservices.amskit.bag.Bag, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object perform(com.apple.mediaservices.amskit.AMSKit r28, com.apple.mediaservices.amskit.bag.Bag r29, com.apple.mediaservices.amskit.accounts.MediaAccount r30, android.content.Context r31, com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask.Options r32, p308oi.l<? super com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder, kotlin.Unit> r33, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Result>> r34) {
        /*
            Method dump skipped, instruction units count: 828
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask.perform(com.apple.mediaservices.amskit.AMSKit, com.apple.mediaservices.amskit.bag.Bag, com.apple.mediaservices.amskit.accounts.MediaAccount, android.content.Context, com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask$Options, oi.l, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
