package com.apple.mediaservices.amskit.purchase.google;

import ai.C8537n;
import ai.C8541r;
import android.content.Context;
import bi.C10075n;
import com.android.billingclient.api.C10477e;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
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
import com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p195J3.C2448C;
import p660gk.AbstractC18808c;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0016\u0017\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JT\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;", "options", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;", "", "configureHandler", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;", "perform", "(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "BagKeys", "PriceInfo", "Options", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UpdateTokenTask {
    public static final UpdateTokenTask INSTANCE = new UpdateTokenTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$BagKeys;", "", "<init>", "()V", "UPDATE_TOKEN_URL", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class BagKeys {
        public static final BagKeys INSTANCE = new BagKeys();
        public static final String UPDATE_TOKEN_URL = "androidCommerceUrls/updateTokenUrl";

        private BagKeys() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rJ\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b#\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b&\u0010\r¨\u0006'"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;", "", "Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;", "sku", "Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;", "purchaseToken", "Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;", "priceInfo", "Lcom/apple/mediaservices/amskit/purchase/google/Marketplace;", "marketplace", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;Ljava/lang/String;Lkotlin/jvm/internal/g;)V", "component1-XDnIXWU", "()Ljava/lang/String;", "component1", "component2-Ec2khIQ", "component2", "component3", "()Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;", "component4-njc2NuI", "component4", "copy-5xH-mzU", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;", "copy", "", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSku-XDnIXWU", "getPurchaseToken-Ec2khIQ", "Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;", "getPriceInfo", "getMarketplace-njc2NuI", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class Options {
        private final String marketplace;
        private final PriceInfo priceInfo;
        private final String purchaseToken;
        private final String sku;

        public /* synthetic */ Options(String str, String str2, PriceInfo priceInfo, String str3, C19976g c19976g) {
            this(str, str2, priceInfo, str3);
        }

        /* JADX INFO: renamed from: copy-5xH-mzU$default, reason: not valid java name */
        public static /* synthetic */ Options m32654copy5xHmzU$default(Options options, String str, String str2, PriceInfo priceInfo, String str3, int i10, Object obj) {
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
            return options.m32658copy5xHmzU(str, str2, priceInfo, str3);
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
        public final Options m32658copy5xHmzU(String sku, String purchaseToken, PriceInfo priceInfo, String marketplace) {
            C19981l.m26525g(sku, "sku");
            C19981l.m26525g(purchaseToken, "purchaseToken");
            C19981l.m26525g(priceInfo, "priceInfo");
            C19981l.m26525g(marketplace, "marketplace");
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
            return StoreSKU.m32650equalsimpl0(this.sku, options.sku) && PurchaseToken.m32643equalsimpl0(this.purchaseToken, options.purchaseToken) && C19981l.m26521c(this.priceInfo, options.priceInfo) && Marketplace.m32629equalsimpl0(this.marketplace, options.marketplace);
        }

        /* JADX INFO: renamed from: getMarketplace-njc2NuI, reason: not valid java name */
        public final String m32659getMarketplacenjc2NuI() {
            return this.marketplace;
        }

        public final PriceInfo getPriceInfo() {
            return this.priceInfo;
        }

        /* JADX INFO: renamed from: getPurchaseToken-Ec2khIQ, reason: not valid java name */
        public final String m32660getPurchaseTokenEc2khIQ() {
            return this.purchaseToken;
        }

        /* JADX INFO: renamed from: getSku-XDnIXWU, reason: not valid java name */
        public final String m32661getSkuXDnIXWU() {
            return this.sku;
        }

        public int hashCode() {
            return Marketplace.m32630hashCodeimpl(this.marketplace) + ((this.priceInfo.hashCode() + ((PurchaseToken.m32644hashCodeimpl(this.purchaseToken) + (StoreSKU.m32651hashCodeimpl(this.sku) * 31)) * 31)) * 31);
        }

        public String toString() {
            return "Options(sku=" + ((Object) StoreSKU.m32652toStringimpl(this.sku)) + ", purchaseToken=" + ((Object) PurchaseToken.m32645toStringimpl(this.purchaseToken)) + ", priceInfo=" + this.priceInfo + ", marketplace=" + ((Object) Marketplace.m32631toStringimpl(this.marketplace)) + ')';
        }

        private Options(String sku, String purchaseToken, PriceInfo priceInfo, String marketplace) {
            C19981l.m26525g(sku, "sku");
            C19981l.m26525g(purchaseToken, "purchaseToken");
            C19981l.m26525g(priceInfo, "priceInfo");
            C19981l.m26525g(marketplace, "marketplace");
            this.sku = sku;
            this.purchaseToken = purchaseToken;
            this.priceInfo = priceInfo;
            this.marketplace = marketplace;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask$perform$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask", m24904f = "UpdateTokenTask.kt", m24905l = {84, 88}, m24906m = "perform")
    public static final class C159051 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C159051(Continuation<? super C159051> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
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
        C19981l.m26525g(optionsBuilder, "<this>");
        return Unit.f64582a;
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
    */
    public final Object perform(Context context, AMSKit aMSKit, Bag bag, MediaAccount mediaAccount, Options options, InterfaceC21233l<? super ExecuteHTTPRequestTask.OptionsBuilder, Unit> interfaceC21233l, Continuation<? super Expected<ExecuteHTTPRequestTask.Result>> continuation) {
        C159051 c159051;
        Throwable th2;
        ?? r10;
        ?? r11;
        AMSKit aMSKit2;
        ?? r12;
        ?? r13;
        InterfaceC21233l<? super ExecuteHTTPRequestTask.OptionsBuilder, Unit> interfaceC21233l2;
        ?? r14;
        ?? r15;
        ?? r16;
        String str;
        Expected expectedFailure;
        Expected expectedFailure2;
        Expected expectedFailure3;
        ?? r17 = bag;
        if (continuation instanceof C159051) {
            c159051 = (C159051) continuation;
            int i10 = c159051.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c159051.label = i10 - Integer.MIN_VALUE;
            } else {
                c159051 = new C159051(continuation);
            }
        } else {
            c159051 = new C159051(continuation);
        }
        Object objPerformForResult = c159051.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c159051.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objPerformForResult);
                r11 = Expected.INSTANCE;
                try {
                    long jM32503getDsidsVKNKU = mediaAccount.getIdentity().m32503getDsidsVKNKU();
                    URL orThrow = r17.urlForKey(BagKeys.UPDATE_TOKEN_URL).getOrThrow();
                    String deviceId = aMSKit.getDeviceInfo().getDeviceId();
                    EncodeHTTPRequestTask.Options.Companion companion = EncodeHTTPRequestTask.Options.INSTANCE;
                    EncodeHTTPRequestTask.OptionsBuilder optionsBuilder = new EncodeHTTPRequestTask.OptionsBuilder(orThrow, r17, aMSKit.getBundleInfo());
                    optionsBuilder.setAccount(mediaAccount);
                    optionsBuilder.setMethod(EncodeHTTPRequestTask.IHTTPMethod.Post);
                    AMSAnyMapBuilder aMSAnyMapBuilder = new AMSAnyMapBuilder();
                    String packageName = context.getPackageName();
                    C19981l.m26524f(packageName, "getPackageName(...)");
                    aMSAnyMapBuilder.put("packageName", packageName);
                    aMSAnyMapBuilder.m32516put2TYgG_w(AccountProperties.DSID, jM32503getDsidsVKNKU);
                    aMSAnyMapBuilder.put("skuId", options.m32661getSkuXDnIXWU());
                    aMSAnyMapBuilder.put("purchaseToken", options.m32660getPurchaseTokenEc2khIQ());
                    AMSAnyMapBuilder aMSAnyMapBuilder2 = new AMSAnyMapBuilder();
                    aMSAnyMapBuilder2.put("localizedPrice", options.getPriceInfo().getLocalizedPrice());
                    aMSAnyMapBuilder2.put("priceAmountMicros", options.getPriceInfo().getPriceAmountMicros());
                    aMSAnyMapBuilder2.put("priceCurrencyCode", options.getPriceInfo().getPriceCurrencyCode());
                    aMSAnyMapBuilder.putByMove("skuInfo", aMSAnyMapBuilder2.getData());
                    AMSAnyMapBuilder aMSAnyMapBuilder3 = new AMSAnyMapBuilder();
                    aMSAnyMapBuilder3.put("marketplace", options.m32659getMarketplacenjc2NuI());
                    aMSAnyMapBuilder3.put("deviceId", deviceId);
                    aMSAnyMapBuilder.putByMove("userInfo", aMSAnyMapBuilder3.getData());
                    optionsBuilder.withBody(aMSAnyMapBuilder.getData(), EncodeHTTPRequestTask.Encoding.Json.INSTANCE);
                    EncodeHTTPRequestTask.Options optionsBuild = optionsBuilder.build();
                    EncodeHTTPRequestTask encodeHTTPRequestTask = EncodeHTTPRequestTask.INSTANCE;
                    c159051.L$0 = aMSKit;
                    c159051.L$1 = r17;
                    c159051.L$2 = interfaceC21233l;
                    c159051.L$3 = r11;
                    c159051.L$4 = r11;
                    c159051.label = 1;
                    Object objPerform = encodeHTTPRequestTask.perform(aMSKit, optionsBuild, c159051);
                    if (objPerform != enumC18475a) {
                        aMSKit2 = aMSKit;
                        r12 = r17;
                        ?? r18 = r11;
                        r13 = r18;
                        objPerformForResult = objPerform;
                        interfaceC21233l2 = interfaceC21233l;
                        r14 = r18;
                    }
                    return enumC18475a;
                } catch (AMSException e10) {
                    e = e10;
                    return r11.failure(e);
                } catch (Throwable th3) {
                    th2 = th3;
                    r10 = r11;
                    return r10.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C19976g) null));
                }
            }
            if (i11 == 1) {
                Expected.Companion companion2 = (Expected.Companion) c159051.L$4;
                Expected.Companion companion3 = (Expected.Companion) c159051.L$3;
                interfaceC21233l2 = (InterfaceC21233l) c159051.L$2;
                Bag bag2 = (Bag) c159051.L$1;
                aMSKit2 = (AMSKit) c159051.L$0;
                C8541r.m11034b(objPerformForResult);
                r14 = companion2;
                r13 = companion3;
                r12 = bag2;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Expected.Companion companion4 = (Expected.Companion) c159051.L$1;
                Expected.Companion companion5 = (Expected.Companion) c159051.L$0;
                C8541r.m11034b(objPerformForResult);
                r16 = companion4;
                r15 = companion5;
            }
            ?? r25 = r15;
            ?? r19 = r16;
            try {
                ExecuteHTTPRequestTask.Result result = (ExecuteHTTPRequestTask.Result) ((Expected) objPerformForResult).getOrThrow();
                CommerceBaseResponse.Companion companion6 = CommerceBaseResponse.INSTANCE;
                HTTPResponse httpResponse = result.getHttpResponse();
                C15897x3f4a16ec c15897x3f4a16ec = new C15897x3f4a16ec(httpResponse);
                AMSException aMSExceptionSuccessfulStatusCodeOrError$AMSKit_fullRelease = httpResponse.successfulStatusCodeOrError$AMSKit_fullRelease();
                if (aMSExceptionSuccessfulStatusCodeOrError$AMSKit_fullRelease != null) {
                    Expected.Companion companion7 = Expected.INSTANCE;
                    String str2 = "Response returned unsuccessful status code " + httpResponse.getStatusCode();
                    try {
                        AMSAnyMap orThrow2 = httpResponse.getDecodedObject().getOrThrow();
                        AbstractC18808c commerceJson = CommerceBaseResponseKt.getCommerceJson();
                        String json$default = AMSAnyMap.toJson$default(orThrow2, null, 1, null);
                        commerceJson.getClass();
                        expectedFailure3 = companion7.success((CommerceBaseResponse) commerceJson.m25051b(UpdateTokenResponse.INSTANCE.serializer(), json$default));
                    } catch (AMSException e11) {
                        expectedFailure3 = companion7.failure(e11);
                    } catch (Throwable th4) {
                        expectedFailure3 = companion7.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th4, (AMSAnyMap) null, 40, (C19976g) null));
                    }
                    expectedFailure2 = companion7.failure(new CommerceException(str2, (CommerceBaseResponse) expectedFailure3.getOrNull(), null, null, aMSExceptionSuccessfulStatusCodeOrError$AMSKit_fullRelease, 12, null));
                } else {
                    Expected.Companion companion8 = Expected.INSTANCE;
                    try {
                        AMSAnyMap orThrow3 = httpResponse.getDecodedObject().getOrThrow();
                        AbstractC18808c commerceJson2 = CommerceBaseResponseKt.getCommerceJson();
                        str = null;
                        try {
                            String json$default2 = AMSAnyMap.toJson$default(orThrow3, null, 1, null);
                            commerceJson2.getClass();
                            expectedFailure = companion8.success((CommerceBaseResponse) commerceJson2.m25051b(UpdateTokenResponse.INSTANCE.serializer(), json$default2));
                        } catch (AMSException e12) {
                            e = e12;
                            expectedFailure = companion8.failure(e);
                        } catch (Throwable th5) {
                            th = th5;
                            expectedFailure = companion8.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th, (AMSAnyMap) null, 40, (C19976g) null));
                        }
                    } catch (AMSException e13) {
                        e = e13;
                        str = null;
                    } catch (Throwable th6) {
                        th = th6;
                        str = null;
                    }
                    if (expectedFailure instanceof Expected.Success) {
                        CommerceBaseResponse commerceBaseResponse = (CommerceBaseResponse) ((Expected.Success) expectedFailure).getValue();
                        if (commerceBaseResponse.hasError()) {
                            Expected.Companion companion9 = Expected.INSTANCE;
                            StringBuilder sb2 = new StringBuilder("update token failed failed ");
                            sb2.append(commerceBaseResponse.getError());
                            sb2.append("/[");
                            CommerceError[] errors = commerceBaseResponse.getErrors();
                            sb2.append(errors != null ? C10075n.m14368b0(errors, null, null, null, null, 63) : str);
                            sb2.append(']');
                            expectedFailure2 = companion9.failure(new CommerceException(sb2.toString(), commerceBaseResponse, null, c15897x3f4a16ec.invoke(), null, 20, null));
                        } else {
                            expectedFailure2 = Expected.INSTANCE.success(commerceBaseResponse);
                        }
                    } else {
                        if (!(expectedFailure instanceof Expected.Failure)) {
                            throw new C8537n();
                        }
                        ((Expected.Failure) expectedFailure).getException();
                        expectedFailure2 = Expected.INSTANCE.failure(new CommerceException("update token failed json parse failed. HTTP status code = " + httpResponse.getStatusCode(), null, null, c15897x3f4a16ec.invoke(), null, 22, null));
                    }
                }
                expectedFailure2.getOrThrow();
                return r19.success(result);
            } catch (AMSException e14) {
                e = e14;
                r17 = r25;
                r11 = r17;
                return r11.failure(e);
            } catch (Throwable th7) {
                th = th7;
                r17 = r25;
                th2 = th;
                r10 = r17;
                return r10.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C19976g) null));
            }
            EncodeHTTPRequestTask.Result result2 = (EncodeHTTPRequestTask.Result) ((Expected) objPerformForResult).getOrThrow();
            ExecuteHTTPRequestTask.Options.Companion companion10 = ExecuteHTTPRequestTask.Options.INSTANCE;
            ExecuteHTTPRequestTask.OptionsBuilder optionsBuilder2 = new ExecuteHTTPRequestTask.OptionsBuilder(r12, aMSKit2.getBundleInfo());
            interfaceC21233l2.invoke(optionsBuilder2);
            ExecuteHTTPRequestTask.Options optionsBuild2 = optionsBuilder2.build();
            ExecuteHTTPRequestTask executeHTTPRequestTask = ExecuteHTTPRequestTask.INSTANCE;
            c159051.L$0 = r13;
            c159051.L$1 = r14;
            c159051.L$2 = null;
            c159051.L$3 = null;
            c159051.L$4 = null;
            c159051.label = 2;
            objPerformForResult = executeHTTPRequestTask.performForResult(aMSKit2, result2, optionsBuild2, c159051);
            r16 = r14;
            r15 = r13;
        } catch (AMSException e15) {
            e = e15;
        } catch (Throwable th8) {
            th = th8;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ.\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;", "", "", "localizedPrice", "priceAmountMicros", "priceCurrencyCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/android/billingclient/api/e$b;", "pricingPhase", "(Lcom/android/billingclient/api/e$b;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLocalizedPrice", "getPriceAmountMicros", "getPriceCurrencyCode", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class PriceInfo {
        private final String localizedPrice;
        private final String priceAmountMicros;
        private final String priceCurrencyCode;

        public PriceInfo(String localizedPrice, String priceAmountMicros, String priceCurrencyCode) {
            C19981l.m26525g(localizedPrice, "localizedPrice");
            C19981l.m26525g(priceAmountMicros, "priceAmountMicros");
            C19981l.m26525g(priceCurrencyCode, "priceCurrencyCode");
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
            C19981l.m26525g(localizedPrice, "localizedPrice");
            C19981l.m26525g(priceAmountMicros, "priceAmountMicros");
            C19981l.m26525g(priceCurrencyCode, "priceCurrencyCode");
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
            return C19981l.m26521c(this.localizedPrice, priceInfo.localizedPrice) && C19981l.m26521c(this.priceAmountMicros, priceInfo.priceAmountMicros) && C19981l.m26521c(this.priceCurrencyCode, priceInfo.priceCurrencyCode);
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
            return this.priceCurrencyCode.hashCode() + C2448C.m3853a(this.localizedPrice.hashCode() * 31, 31, this.priceAmountMicros);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("PriceInfo(localizedPrice=");
            sb2.append(this.localizedPrice);
            sb2.append(", priceAmountMicros=");
            sb2.append(this.priceAmountMicros);
            sb2.append(", priceCurrencyCode=");
            return C1787a.m3020f(sb2, this.priceCurrencyCode, ')');
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public PriceInfo(C10477e.b pricingPhase) {
            C19981l.m26525g(pricingPhase, "pricingPhase");
            String str = pricingPhase.f38287a;
            C19981l.m26524f(str, "getFormattedPrice(...)");
            String strValueOf = String.valueOf(pricingPhase.f38288b);
            String str2 = pricingPhase.f38289c;
            C19981l.m26524f(str2, "getPriceCurrencyCode(...)");
            this(str, strValueOf, str2);
        }
    }
}
