package com.apple.mediaservices.amskit.purchase;

import ai.C8537n;
import ai.C8538o;
import ai.InterfaceC8527d;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.BillingMode;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bag.BagServiceImpl;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap;
import com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions;
import com.apple.mediaservices.amskit.bindings.PurchaseTaskOptionsBuilder;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p034Bc.C0349b;
import p128Fj.InterfaceC1460i;
import p279N5.C3874b0;
import p292Nj.C4050F;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0010\u0011\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0087@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0007¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/PurchaseTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseBuyParams", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "buyParamsString", "", "Type", "OptionsBuilder", "Options", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PurchaseTask {
    public static final PurchaseTask INSTANCE = new PurchaseTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 02\u00020\u0001:\u00010B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00130\u00128F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010!\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b \u0010\u001aR\u0011\u0010%\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010'\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0013\u0010+\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0011\u0010/\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00061"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;", "", "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;", "internal", "LNj/G;", "handlerCoroutineScope", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;LNj/G;)V", "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;", "LNj/G;", "getHandlerCoroutineScope$AMSKit_fullRelease", "()LNj/G;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "LFj/i;", "Lkotlin/Pair;", "", "getAdditionalHTTPHeaders", "()LFj/i;", "additionalHTTPHeaders", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getAdditionalMetricFields", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "additionalMetricFields", "Lcom/apple/mediaservices/amskit/bag/BagService;", "getBagService", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "getBuyParams", "buyParams", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;", "getEncoding", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;", "encoding", "", "isRedownload", "()Z", "getStorefrontOverride", "()Ljava/lang/String;", "storefrontOverride", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;", "getType", "()Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;", "type", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Options {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final InterfaceC4052G handlerCoroutineScope;
        private final PurchaseTaskOptions internal;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0086\nø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012JM\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0086\nø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0015\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "buyParams", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;", "handler", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;", "", "block", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;", "invoke", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;Loi/l;)Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;", "", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final Options invoke(AMSKit amsKit, AMSAnyMap buyParams, BagService bagService, PurchaseHandler handler, InterfaceC21233l<? super OptionsBuilder, Unit> block) throws Exception {
                C19981l.m26525g(amsKit, "amsKit");
                C19981l.m26525g(buyParams, "buyParams");
                C19981l.m26525g(bagService, "bagService");
                C19981l.m26525g(handler, "handler");
                C19981l.m26525g(block, "block");
                OptionsBuilder optionsBuilderInvoke = OptionsBuilder.INSTANCE.invoke(amsKit, buyParams, bagService, handler);
                block.invoke(optionsBuilderInvoke);
                return optionsBuilderInvoke.build();
            }

            private Companion() {
            }

            public final Expected<Options> invoke(AMSKit amsKit, String buyParams, BagService bagService, PurchaseHandler handler, InterfaceC21233l<? super OptionsBuilder, Unit> block) {
                C19981l.m26525g(amsKit, "amsKit");
                C19981l.m26525g(buyParams, "buyParams");
                C19981l.m26525g(bagService, "bagService");
                C19981l.m26525g(handler, "handler");
                C19981l.m26525g(block, "block");
                Expected<OptionsBuilder> expectedInvoke = OptionsBuilder.INSTANCE.invoke(amsKit, buyParams, bagService, handler);
                if (expectedInvoke instanceof Expected.Success) {
                    Object value = ((Expected.Success) expectedInvoke).getValue();
                    block.invoke(value);
                    return Expected.INSTANCE.success(((OptionsBuilder) value).build());
                }
                if (!(expectedInvoke instanceof Expected.Failure)) {
                    throw new C8537n();
                }
                return Expected.INSTANCE.failure(((Expected.Failure) expectedInvoke).getException());
            }
        }

        public Options(PurchaseTaskOptions internal, InterfaceC4052G handlerCoroutineScope) {
            C19981l.m26525g(internal, "internal");
            C19981l.m26525g(handlerCoroutineScope, "handlerCoroutineScope");
            this.internal = internal;
            this.handlerCoroutineScope = handlerCoroutineScope;
        }

        public final MediaAccount getAccount() {
            MediaAccountAdaptor account = this.internal.getAccount();
            if (account == null || account.isNull()) {
                return null;
            }
            return new MediaAccount(account);
        }

        public final InterfaceC1460i<Pair<String, String>> getAdditionalHTTPHeaders() {
            return this.internal.getAdditionalHTTPHeaders().asSequence();
        }

        public final AMSAnyMap getAdditionalMetricFields() {
            return this.internal.getAdditionalMetricFields().wrap();
        }

        public final BagService getBagService() {
            com.apple.mediaservices.amskit.bindings.BagService bagService = this.internal.getBagService();
            C19981l.m26524f(bagService, "getBagService(...)");
            return new BagServiceImpl(bagService);
        }

        public final AMSAnyMap getBuyParams() {
            return this.internal.getBuyParams().wrap();
        }

        public final EncodeHTTPRequestTask.Encoding getEncoding() {
            byte encoding = this.internal.getEncoding();
            if (encoding == 1) {
                return EncodeHTTPRequestTask.Encoding.Json.INSTANCE;
            }
            if (encoding == 3) {
                return EncodeHTTPRequestTask.Encoding.Plist.INSTANCE;
            }
            if (encoding == 2) {
                return EncodeHTTPRequestTask.Encoding.Percent.INSTANCE;
            }
            return encoding == 4 ? EncodeHTTPRequestTask.Encoding.Utf8String.INSTANCE : new EncodeHTTPRequestTask.Encoding.Raw(null);
        }

        /* JADX INFO: renamed from: getHandlerCoroutineScope$AMSKit_fullRelease, reason: from getter */
        public final InterfaceC4052G getHandlerCoroutineScope() {
            return this.handlerCoroutineScope;
        }

        /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
        public final PurchaseTaskOptions getInternal() {
            return this.internal;
        }

        public final String getStorefrontOverride() {
            return this.internal.getStorefrontOverride();
        }

        public final Type getType() {
            return Type.INSTANCE.fromByte$AMSKit_fullRelease(this.internal.getType());
        }

        public final boolean isRedownload() {
            return this.internal.getIsRedownload();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 @2\u00020\u0001:\u0001@B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R(\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\b\u0010\n\u001a\u0004\u0018\u00010\u001a8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eRH\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0!0 2\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0!0 8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010,\u001a\u00020'2\u0006\u0010\n\u001a\u00020'8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010/\u001a\u00020'2\u0006\u0010\n\u001a\u00020'8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R$\u00105\u001a\u0002002\u0006\u0010\n\u001a\u0002008G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R(\u00109\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u0010\u0010R$\u0010?\u001a\u00020:2\u0006\u0010\n\u001a\u00020:8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006A"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;", "", "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;", "internal", "LNj/G;", "handlerCoroutineScope", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;LNj/G;)V", "", "key", "value", "", "withBuyParam", "(Ljava/lang/String;Ljava/lang/String;)V", "buyParamsString", "withBuyParamsString", "(Ljava/lang/String;)V", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;", "build", "()Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;", "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;", "LNj/G;", "getHandlerCoroutineScope$AMSKit_fullRelease", "()LNj/G;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "setAccount", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V", "account", "LFj/i;", "Lkotlin/Pair;", "getAdditionalHTTPHeaders", "()LFj/i;", "setAdditionalHTTPHeaders", "(LFj/i;)V", "additionalHTTPHeaders", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getAdditionalMetricFields", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "setAdditionalMetricFields", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "additionalMetricFields", "getBuyParams", "setBuyParams", "buyParams", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;", "getEncoding", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;", "setEncoding", "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;)V", "encoding", "getStorefrontOverride", "()Ljava/lang/String;", "setStorefrontOverride", "storefrontOverride", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;", "getType", "()Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;", "setType", "(Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;)V", "type", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class OptionsBuilder {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final InterfaceC4052G handlerCoroutineScope;
        private final PurchaseTaskOptionsBuilder internal;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0086\u0002J/\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0087\u0002¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder$Companion;", "", "<init>", "()V", "invoke", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "buyParams", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "handler", "Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final OptionsBuilder invoke(AMSKit amsKit, AMSAnyMap buyParams, BagService bagService, PurchaseHandler handler) throws Exception {
                C19981l.m26525g(amsKit, "amsKit");
                C19981l.m26525g(buyParams, "buyParams");
                C19981l.m26525g(bagService, "bagService");
                C19981l.m26525g(handler, "handler");
                C7858c c7858c = C4087Y.f13770a;
                C6877d c6877dM6142a = C4054H.m6142a(ExecutorC7857b.f26834b.plus(new C4050F("PurchaseTask")));
                PurchaseHandlerImpl purchaseHandlerImpl = new PurchaseHandlerImpl(c6877dM6142a, handler);
                try {
                    PurchaseTaskOptionsBuilder purchaseTaskOptionsBuilder = new PurchaseTaskOptionsBuilder(buyParams.getInternal(), ((BagServiceImpl) bagService).getBag(), purchaseHandlerImpl);
                    purchaseHandlerImpl.close();
                    return new OptionsBuilder(purchaseTaskOptionsBuilder, c6877dM6142a, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C3874b0.m5957b(purchaseHandlerImpl, th2);
                        throw th3;
                    }
                }
            }

            private Companion() {
            }

            public final Expected<OptionsBuilder> invoke(AMSKit amsKit, String buyParams, BagService bagService, PurchaseHandler handler) {
                C19981l.m26525g(amsKit, "amsKit");
                C19981l.m26525g(buyParams, "buyParams");
                C19981l.m26525g(bagService, "bagService");
                C19981l.m26525g(handler, "handler");
                Expected<AMSAnyMap> buyParams2 = PurchaseTask.INSTANCE.parseBuyParams(buyParams);
                if (buyParams2 instanceof Expected.Success) {
                    return Expected.INSTANCE.success(invoke(amsKit, (AMSAnyMap) ((Expected.Success) buyParams2).getValue(), bagService, handler));
                }
                if (buyParams2 instanceof Expected.Failure) {
                    return Expected.INSTANCE.failure(((Expected.Failure) buyParams2).getException());
                }
                throw new C8537n();
            }
        }

        public /* synthetic */ OptionsBuilder(PurchaseTaskOptionsBuilder purchaseTaskOptionsBuilder, InterfaceC4052G interfaceC4052G, C19976g c19976g) {
            this(purchaseTaskOptionsBuilder, interfaceC4052G);
        }

        public final Options build() {
            PurchaseTaskOptions purchaseTaskOptionsBuild = this.internal.build();
            C19981l.m26524f(purchaseTaskOptionsBuild, "build(...)");
            return new Options(purchaseTaskOptionsBuild, this.handlerCoroutineScope);
        }

        @InterfaceC8527d
        public final MediaAccount getAccount() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final InterfaceC1460i<Pair<String, String>> getAdditionalHTTPHeaders() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final AMSAnyMap getAdditionalMetricFields() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final AMSAnyMap getBuyParams() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final EncodeHTTPRequestTask.Encoding getEncoding() {
            throw new C8538o();
        }

        /* JADX INFO: renamed from: getHandlerCoroutineScope$AMSKit_fullRelease, reason: from getter */
        public final InterfaceC4052G getHandlerCoroutineScope() {
            return this.handlerCoroutineScope;
        }

        /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
        public final PurchaseTaskOptionsBuilder getInternal() {
            return this.internal;
        }

        @InterfaceC8527d
        public final String getStorefrontOverride() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final Type getType() {
            throw new C8538o();
        }

        public final void setAccount(MediaAccount mediaAccount) {
            MediaAccountAdaptor internal;
            if (mediaAccount == null || (internal = mediaAccount.getInternal()) == null) {
                return;
            }
            this.internal.withAccount(internal);
        }

        public final void setAdditionalHTTPHeaders(InterfaceC1460i<Pair<String, String>> value) {
            C19981l.m26525g(value, "value");
            IHTTPHeaderMap iHTTPHeaderMapFromSequence$AMSKit_fullRelease = IHTTPHeaderMap.INSTANCE.fromSequence$AMSKit_fullRelease(value);
            try {
                this.internal.withAdditionalHTTPHeaders(iHTTPHeaderMapFromSequence$AMSKit_fullRelease);
                C3874b0.m5957b(iHTTPHeaderMapFromSequence$AMSKit_fullRelease, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C3874b0.m5957b(iHTTPHeaderMapFromSequence$AMSKit_fullRelease, th2);
                    throw th3;
                }
            }
        }

        public final void setAdditionalMetricFields(AMSAnyMap value) {
            C19981l.m26525g(value, "value");
            this.internal.withAdditionalMetricFields(value.getInternal());
        }

        public final void setBuyParams(AMSAnyMap value) {
            C19981l.m26525g(value, "value");
            this.internal.withBuyParams(value.getInternal());
        }

        public final void setEncoding(EncodeHTTPRequestTask.Encoding value) {
            C19981l.m26525g(value, "value");
            this.internal.withEncoding(value.getInternal().getValue());
        }

        public final void setStorefrontOverride(String str) {
            this.internal.withStorefrontOverride(str);
        }

        public final void setType(Type value) {
            C19981l.m26525g(value, "value");
            this.internal.withType(value.getValue());
        }

        public final void withBuyParam(String key, String value) {
            C19981l.m26525g(key, "key");
            this.internal.withBuyParam(key, value);
        }

        public final void withBuyParamsString(String buyParamsString) {
            C19981l.m26525g(buyParamsString, "buyParamsString");
            this.internal.withBuyParams(PurchaseTask.INSTANCE.parseBuyParams(buyParamsString).getOrThrow().getInternal());
        }

        private OptionsBuilder(PurchaseTaskOptionsBuilder purchaseTaskOptionsBuilder, InterfaceC4052G interfaceC4052G) {
            this.internal = purchaseTaskOptionsBuilder;
            this.handlerCoroutineScope = interfaceC4052G;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "BackgroundUpdate", "Buy", "Download", "InApp", "Update", "VolumeStoreDownload", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Type {
        BackgroundUpdate((byte) 0),
        Buy((byte) 1),
        Download((byte) 2),
        InApp((byte) 3),
        Update((byte) 4),
        VolumeStoreDownload((byte) 5);

        private final byte value;
        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type$Companion;", "", "<init>", "()V", "fromByte", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;", "value", "", "fromByte$AMSKit_fullRelease", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final Type fromByte$AMSKit_fullRelease(byte value) {
                for (Type type : Type.getEntries()) {
                    if (type.getValue() == value) {
                        return type;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            private Companion() {
            }
        }

        Type(byte b10) {
            this.value = b10;
        }

        public static InterfaceC18961a<Type> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getValue$AMSKit_fullRelease, reason: from getter */
        public final byte getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BillingMode.values().length];
            try {
                iArr[BillingMode.Apple.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private PurchaseTask() {
    }

    public final Expected<AMSAnyMap> parseBuyParams(String buyParamsString) {
        C19981l.m26525g(buyParamsString, "buyParamsString");
        return ExpectedKt.map(AppleMediaServicesCore.parseBuyParams(buyParamsString).toExpected(), new C0349b(6));
    }

    public final Object perform(AMSKit aMSKit, Options options, Continuation<? super Expected<PurchaseTaskResult>> continuation) {
        BillingMode billingMode = aMSKit.getAndroidOptions().getBillingMode();
        if (WhenMappings.$EnumSwitchMapping$0[billingMode.ordinal()] == 1) {
            return C4054H.m6146e(new PurchaseTask$perform$$inlined$launchWithCancellationListener$1(null, aMSKit, options, options), continuation);
        }
        return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.purchaseFailed, AMSException.Category.Purchase, "Error billing mode didn't match purchase task used. Apple purchases requires Apple billing mode but " + billingMode + " was found ", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
    }
}
