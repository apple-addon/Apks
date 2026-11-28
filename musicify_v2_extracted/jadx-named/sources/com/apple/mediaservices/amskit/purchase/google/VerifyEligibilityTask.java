package com.apple.mediaservices.amskit.purchase.google;

import ai.C8537n;
import ai.C8541r;
import android.content.Context;
import bi.C10075n;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder;
import com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask;
import com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import com.apple.mediaservices.amskit.purchase.commerceapi.C15897x3f4a16ec;
import com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse;
import com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponseKt;
import com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError;
import com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p170I.C2084W;
import p195J3.C2448C;
import p660gk.AbstractC18808c;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Landroid/content/Context;", "context", "Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;", "options", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;", "", "configureHandler", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;", "perform", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Landroid/content/Context;Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "BagKeys", "Options", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class VerifyEligibilityTask {
    public static final VerifyEligibilityTask INSTANCE = new VerifyEligibilityTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$BagKeys;", "", "<init>", "()V", "VERIFY_ELIGIBILITY_URL", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class BagKeys {
        public static final BagKeys INSTANCE = new BagKeys();
        public static final String VERIFY_ELIGIBILITY_URL = "androidCommerceUrls/verifyEligibilityUrl";

        private BagKeys() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJD\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b%\u0010\u000fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b&\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b'\u0010\u000f¨\u0006("}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;", "", "Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;", "sku", "", "prorationMode", "Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;", "offerTag", "", "localizedPrice", "Lcom/apple/mediaservices/amskit/purchase/google/Marketplace;", "marketplace", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/g;)V", "component1-XDnIXWU", "()Ljava/lang/String;", "component1", "component2", "()I", "component3-T_o1NVU", "component3", "component4", "component5-njc2NuI", "component5", "copy-CV2RlhQ", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;", "copy", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSku-XDnIXWU", "I", "getProrationMode", "getOfferTag-T_o1NVU", "getLocalizedPrice", "getMarketplace-njc2NuI", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class Options {
        private final String localizedPrice;
        private final String marketplace;
        private final String offerTag;
        private final int prorationMode;
        private final String sku;

        public /* synthetic */ Options(String str, int i10, String str2, String str3, String str4, C19976g c19976g) {
            this(str, i10, str2, str3, str4);
        }

        /* JADX INFO: renamed from: copy-CV2RlhQ$default, reason: not valid java name */
        public static /* synthetic */ Options m32662copyCV2RlhQ$default(Options options, String str, int i10, String str2, String str3, String str4, int i11, Object obj) {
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
            return options.m32666copyCV2RlhQ(str, i10, str6, str3, str5);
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
        public final Options m32666copyCV2RlhQ(String sku, int prorationMode, String offerTag, String localizedPrice, String marketplace) {
            C19981l.m26525g(sku, "sku");
            C19981l.m26525g(localizedPrice, "localizedPrice");
            C19981l.m26525g(marketplace, "marketplace");
            return new Options(sku, prorationMode, offerTag, localizedPrice, marketplace, null);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x002a  */
        public boolean equals(Object other) {
            boolean zM32636equalsimpl0;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Options)) {
                return false;
            }
            Options options = (Options) other;
            if (!StoreSKU.m32650equalsimpl0(this.sku, options.sku) || this.prorationMode != options.prorationMode) {
                return false;
            }
            String str = this.offerTag;
            String str2 = options.offerTag;
            if (str == null) {
                if (str2 == null) {
                    zM32636equalsimpl0 = true;
                } else {
                    zM32636equalsimpl0 = false;
                }
            } else if (str2 == null) {
                zM32636equalsimpl0 = false;
            } else {
                zM32636equalsimpl0 = OfferTag.m32636equalsimpl0(str, str2);
            }
            return zM32636equalsimpl0 && C19981l.m26521c(this.localizedPrice, options.localizedPrice) && Marketplace.m32629equalsimpl0(this.marketplace, options.marketplace);
        }

        public final String getLocalizedPrice() {
            return this.localizedPrice;
        }

        /* JADX INFO: renamed from: getMarketplace-njc2NuI, reason: not valid java name */
        public final String m32667getMarketplacenjc2NuI() {
            return this.marketplace;
        }

        /* JADX INFO: renamed from: getOfferTag-T_o1NVU, reason: not valid java name */
        public final String m32668getOfferTagT_o1NVU() {
            return this.offerTag;
        }

        public final int getProrationMode() {
            return this.prorationMode;
        }

        /* JADX INFO: renamed from: getSku-XDnIXWU, reason: not valid java name */
        public final String m32669getSkuXDnIXWU() {
            return this.sku;
        }

        public int hashCode() {
            int iM3470a = C2084W.m3470a(this.prorationMode, StoreSKU.m32651hashCodeimpl(this.sku) * 31, 31);
            String str = this.offerTag;
            return Marketplace.m32630hashCodeimpl(this.marketplace) + C2448C.m3853a((iM3470a + (str == null ? 0 : OfferTag.m32637hashCodeimpl(str))) * 31, 31, this.localizedPrice);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Options(sku=");
            sb2.append((Object) StoreSKU.m32652toStringimpl(this.sku));
            sb2.append(", prorationMode=");
            sb2.append(this.prorationMode);
            sb2.append(", offerTag=");
            String str = this.offerTag;
            sb2.append((Object) (str == null ? "null" : OfferTag.m32638toStringimpl(str)));
            sb2.append(", localizedPrice=");
            sb2.append(this.localizedPrice);
            sb2.append(", marketplace=");
            sb2.append((Object) Marketplace.m32631toStringimpl(this.marketplace));
            sb2.append(')');
            return sb2.toString();
        }

        private Options(String sku, int i10, String str, String localizedPrice, String marketplace) {
            C19981l.m26525g(sku, "sku");
            C19981l.m26525g(localizedPrice, "localizedPrice");
            C19981l.m26525g(marketplace, "marketplace");
            this.sku = sku;
            this.prorationMode = i10;
            this.offerTag = str;
            this.localizedPrice = localizedPrice;
            this.marketplace = marketplace;
        }

        public /* synthetic */ Options(String str, int i10, String str2, String str3, String str4, int i11, C19976g c19976g) {
            this(str, i10, (i11 & 4) != 0 ? null : str2, str3, str4, null);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask$perform$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask", m24904f = "VerifyEligibilityTask.kt", m24905l = {101, 105}, m24906m = "perform")
    public static final class C159061 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C159061(Continuation<? super C159061> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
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
        C19981l.m26525g(optionsBuilder, "<this>");
        return Unit.f64582a;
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
    */
    public final Object perform(AMSKit aMSKit, Bag bag, MediaAccount mediaAccount, Context context, Options options, InterfaceC21233l<? super ExecuteHTTPRequestTask.OptionsBuilder, Unit> interfaceC21233l, Continuation<? super Expected<ExecuteHTTPRequestTask.Result>> continuation) {
        C159061 c159061;
        Throwable th2;
        ?? r10;
        ?? r11;
        AMSKit aMSKit2;
        ?? r12;
        Expected.Companion companion;
        InterfaceC21233l<? super ExecuteHTTPRequestTask.OptionsBuilder, Unit> interfaceC21233l2;
        Expected.Companion companion2;
        Expected.Companion companion3;
        Expected.Companion companion4;
        String strM14368b0;
        Expected expectedFailure;
        Expected expectedFailure2;
        Expected expectedFailure3;
        ?? r13 = bag;
        if (continuation instanceof C159061) {
            c159061 = (C159061) continuation;
            int i10 = c159061.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c159061.label = i10 - Integer.MIN_VALUE;
            } else {
                c159061 = new C159061(continuation);
            }
        } else {
            c159061 = new C159061(continuation);
        }
        Object objPerformForResult = c159061.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c159061.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objPerformForResult);
                Expected.Companion companion5 = Expected.INSTANCE;
                try {
                    URL orThrow = r13.urlForKey(BagKeys.VERIFY_ELIGIBILITY_URL).getOrThrow();
                    String deviceId = aMSKit.getDeviceInfo().getDeviceId();
                    EncodeHTTPRequestTask.Options.Companion companion6 = EncodeHTTPRequestTask.Options.INSTANCE;
                    EncodeHTTPRequestTask.OptionsBuilder optionsBuilder = new EncodeHTTPRequestTask.OptionsBuilder(orThrow, r13, aMSKit.getBundleInfo());
                    optionsBuilder.setAccount(mediaAccount);
                    optionsBuilder.setMethod(EncodeHTTPRequestTask.IHTTPMethod.Post);
                    AMSAnyMapBuilder aMSAnyMapBuilder = new AMSAnyMapBuilder();
                    String packageName = context.getPackageName();
                    C19981l.m26524f(packageName, "getPackageName(...)");
                    aMSAnyMapBuilder.put("packageName", packageName);
                    aMSAnyMapBuilder.put("skuId", options.m32669getSkuXDnIXWU());
                    aMSAnyMapBuilder.put("prorationMode", String.valueOf(options.getProrationMode()));
                    if (options.m32668getOfferTagT_o1NVU() != null) {
                        aMSAnyMapBuilder.put("externalOfferId", options.m32668getOfferTagT_o1NVU());
                    }
                    AMSAnyMapBuilder aMSAnyMapBuilder2 = new AMSAnyMapBuilder();
                    aMSAnyMapBuilder2.put("localizedPrice", options.getLocalizedPrice());
                    aMSAnyMapBuilder.putByMove("skuInfo", aMSAnyMapBuilder2.getData());
                    AMSAnyMapBuilder aMSAnyMapBuilder3 = new AMSAnyMapBuilder();
                    aMSAnyMapBuilder3.put("marketplace", options.m32667getMarketplacenjc2NuI());
                    aMSAnyMapBuilder3.put("deviceId", deviceId);
                    aMSAnyMapBuilder.putByMove("userInfo", aMSAnyMapBuilder3.getData());
                    optionsBuilder.withBody(aMSAnyMapBuilder.getData(), EncodeHTTPRequestTask.Encoding.Json.INSTANCE);
                    EncodeHTTPRequestTask.Options optionsBuild = optionsBuilder.build();
                    EncodeHTTPRequestTask encodeHTTPRequestTask = EncodeHTTPRequestTask.INSTANCE;
                    c159061.L$0 = aMSKit;
                    c159061.L$1 = r13;
                    c159061.L$2 = interfaceC21233l;
                    c159061.L$3 = companion5;
                    c159061.L$4 = companion5;
                    c159061.label = 1;
                    Object objPerform = encodeHTTPRequestTask.perform(aMSKit, optionsBuild, c159061);
                    if (objPerform != enumC18475a) {
                        aMSKit2 = aMSKit;
                        r12 = r13;
                        Expected.Companion companion7 = companion5;
                        companion = companion7;
                        objPerformForResult = objPerform;
                        interfaceC21233l2 = interfaceC21233l;
                        companion2 = companion7;
                    }
                    return enumC18475a;
                } catch (AMSException e10) {
                    e = e10;
                    r11 = companion5;
                    return r11.failure(e);
                } catch (Throwable th3) {
                    th2 = th3;
                    r10 = companion5;
                    return r10.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C19976g) null));
                }
            }
            if (i11 == 1) {
                Expected.Companion companion8 = (Expected.Companion) c159061.L$4;
                Expected.Companion companion9 = (Expected.Companion) c159061.L$3;
                interfaceC21233l2 = (InterfaceC21233l) c159061.L$2;
                Bag bag2 = (Bag) c159061.L$1;
                aMSKit2 = (AMSKit) c159061.L$0;
                C8541r.m11034b(objPerformForResult);
                companion2 = companion8;
                companion = companion9;
                r12 = bag2;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Expected.Companion companion10 = (Expected.Companion) c159061.L$1;
                Expected.Companion companion11 = (Expected.Companion) c159061.L$0;
                C8541r.m11034b(objPerformForResult);
                companion4 = companion10;
                companion3 = companion11;
            }
            Expected.Companion companion12 = companion3;
            Expected.Companion companion13 = companion4;
            try {
                ExecuteHTTPRequestTask.Result result = (ExecuteHTTPRequestTask.Result) ((Expected) objPerformForResult).getOrThrow();
                CommerceBaseResponse.Companion companion14 = CommerceBaseResponse.INSTANCE;
                HTTPResponse httpResponse = result.getHttpResponse();
                C15897x3f4a16ec c15897x3f4a16ec = new C15897x3f4a16ec(httpResponse);
                AMSException aMSExceptionSuccessfulStatusCodeOrError$AMSKit_fullRelease = httpResponse.successfulStatusCodeOrError$AMSKit_fullRelease();
                if (aMSExceptionSuccessfulStatusCodeOrError$AMSKit_fullRelease != null) {
                    Expected.Companion companion15 = Expected.INSTANCE;
                    String str = "Response returned unsuccessful status code " + httpResponse.getStatusCode();
                    try {
                        AMSAnyMap orThrow2 = httpResponse.getDecodedObject().getOrThrow();
                        AbstractC18808c commerceJson = CommerceBaseResponseKt.getCommerceJson();
                        String json$default = AMSAnyMap.toJson$default(orThrow2, null, 1, null);
                        commerceJson.getClass();
                        expectedFailure3 = companion15.success((CommerceBaseResponse) commerceJson.m25051b(CommerceBaseResponse.INSTANCE.serializer(), json$default));
                    } catch (AMSException e11) {
                        expectedFailure3 = companion15.failure(e11);
                    } catch (Throwable th4) {
                        expectedFailure3 = companion15.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th4, (AMSAnyMap) null, 40, (C19976g) null));
                    }
                    expectedFailure2 = companion15.failure(new CommerceException(str, (CommerceBaseResponse) expectedFailure3.getOrNull(), null, null, aMSExceptionSuccessfulStatusCodeOrError$AMSKit_fullRelease, 12, null));
                } else {
                    Expected.Companion companion16 = Expected.INSTANCE;
                    try {
                        AMSAnyMap orThrow3 = httpResponse.getDecodedObject().getOrThrow();
                        AbstractC18808c commerceJson2 = CommerceBaseResponseKt.getCommerceJson();
                        strM14368b0 = null;
                        try {
                            String json$default2 = AMSAnyMap.toJson$default(orThrow3, null, 1, null);
                            commerceJson2.getClass();
                            expectedFailure = companion16.success((CommerceBaseResponse) commerceJson2.m25051b(CommerceBaseResponse.INSTANCE.serializer(), json$default2));
                        } catch (AMSException e12) {
                            e = e12;
                            expectedFailure = companion16.failure(e);
                        } catch (Throwable th5) {
                            th = th5;
                            expectedFailure = companion16.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th, (AMSAnyMap) null, 40, (C19976g) null));
                        }
                    } catch (AMSException e13) {
                        e = e13;
                        strM14368b0 = null;
                    } catch (Throwable th6) {
                        th = th6;
                        strM14368b0 = null;
                    }
                    if (expectedFailure instanceof Expected.Success) {
                        CommerceBaseResponse commerceBaseResponse = (CommerceBaseResponse) ((Expected.Success) expectedFailure).getValue();
                        if (commerceBaseResponse.hasError()) {
                            Expected.Companion companion17 = Expected.INSTANCE;
                            StringBuilder sb2 = new StringBuilder("Eligibility check failed ");
                            sb2.append(commerceBaseResponse.getError());
                            sb2.append("/[");
                            CommerceError[] errors = commerceBaseResponse.getErrors();
                            if (errors != null) {
                                strM14368b0 = C10075n.m14368b0(errors, null, null, null, null, 63);
                            }
                            sb2.append(strM14368b0);
                            sb2.append(']');
                            expectedFailure2 = companion17.failure(new CommerceException(sb2.toString(), commerceBaseResponse, null, c15897x3f4a16ec.invoke(), null, 20, null));
                        } else {
                            expectedFailure2 = Expected.INSTANCE.success(commerceBaseResponse);
                        }
                    } else {
                        if (!(expectedFailure instanceof Expected.Failure)) {
                            throw new C8537n();
                        }
                        ((Expected.Failure) expectedFailure).getException();
                        expectedFailure2 = Expected.INSTANCE.failure(new CommerceException("Eligibility check json parse failed. HTTP status code = " + httpResponse.getStatusCode(), null, null, c15897x3f4a16ec.invoke(), null, 22, null));
                    }
                }
                expectedFailure2.getOrThrow();
                return companion13.success(result);
            } catch (AMSException e14) {
                e = e14;
                r13 = companion12;
                r11 = r13;
                return r11.failure(e);
            } catch (Throwable th7) {
                th = th7;
                r13 = companion12;
                th2 = th;
                r10 = r13;
                return r10.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C19976g) null));
            }
            EncodeHTTPRequestTask.Result result2 = (EncodeHTTPRequestTask.Result) ((Expected) objPerformForResult).getOrThrow();
            ExecuteHTTPRequestTask.Options.Companion companion18 = ExecuteHTTPRequestTask.Options.INSTANCE;
            ExecuteHTTPRequestTask.OptionsBuilder optionsBuilder2 = new ExecuteHTTPRequestTask.OptionsBuilder(r12, aMSKit2.getBundleInfo());
            interfaceC21233l2.invoke(optionsBuilder2);
            ExecuteHTTPRequestTask.Options optionsBuild2 = optionsBuilder2.build();
            ExecuteHTTPRequestTask executeHTTPRequestTask = ExecuteHTTPRequestTask.INSTANCE;
            c159061.L$0 = companion;
            c159061.L$1 = companion2;
            c159061.L$2 = null;
            c159061.L$3 = null;
            c159061.L$4 = null;
            c159061.label = 2;
            objPerformForResult = executeHTTPRequestTask.performForResult(aMSKit2, result2, optionsBuild2, c159061);
            companion4 = companion2;
            companion3 = companion;
        } catch (AMSException e15) {
            e = e15;
        } catch (Throwable th8) {
            th = th8;
        }
    }
}
