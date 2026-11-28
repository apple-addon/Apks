package com.apple.mediaservices.amskit.channellinking;

import ai.C8538o;
import ai.InterfaceC8527d;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagImpl;
import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import com.apple.mediaservices.amskit.bindings.ChannelLinkParams;
import com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions;
import com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.IBag;
import com.apple.mediaservices.amskit.bindings.StringSet;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.network.FinanceRequestHandler;
import com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor;
import com.apple.mediaservices.amskit.network.IHandlerAdaptorKt;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import p128Fj.C1463l;
import p128Fj.C1471t;
import p279N5.C3874b0;
import p292Nj.C4050F;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0087@¢\u0006\u0002\u0010\u000b¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "OptionsBuilder", "Options", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ChannelLinkTask {
    public static final ChannelLinkTask INSTANCE = new ChannelLinkTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 -2\u00020\u0001:\u0001-B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u001a\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001e\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010 \u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0012R\u0011\u0010\"\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b!\u0010\u0019R\u0011\u0010$\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b#\u0010\u0012R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0%8F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0011\u0010,\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006."}, m26487d2 = {"Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;", "", "Lcom/apple/mediaservices/amskit/bindings/ChannelLinkTaskOptions;", "internal", "LNj/G;", "handlerCoroutineScope", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/ChannelLinkTaskOptions;LNj/G;)V", "Lcom/apple/mediaservices/amskit/bindings/ChannelLinkTaskOptions;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/ChannelLinkTaskOptions;", "LNj/G;", "getHandlerCoroutineScope$AMSKit_fullRelease", "()LNj/G;", "", "msisdn", "Ljava/lang/String;", "getMsisdn", "()Ljava/lang/String;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getAdditionalLinkingParameters", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "additionalLinkingParameters", "Lcom/apple/mediaservices/amskit/bag/Bag;", "getBag", "()Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "getLinkParams", "linkParams", "getMetricsOverlay", "metricsOverlay", "getProductCode", "productCode", "", "getSupplementaryFields", "()Ljava/util/Set;", "supplementaryFields", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "getBundleInfo", "()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Options {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final InterfaceC4052G handlerCoroutineScope;
        private final ChannelLinkTaskOptions internal;
        private final String msisdn;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0086\nø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$OptionsBuilder;", "", "block", "Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;", "invoke", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Loi/l;)Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final Options invoke(AMSKit amsKit, Bag bag, InterfaceC21233l<? super OptionsBuilder, Unit> block) {
                C19981l.m26525g(amsKit, "amsKit");
                C19981l.m26525g(bag, "bag");
                C19981l.m26525g(block, "block");
                OptionsBuilder optionsBuilder = new OptionsBuilder(amsKit, bag);
                block.invoke(optionsBuilder);
                return optionsBuilder.build();
            }

            private Companion() {
            }
        }

        public Options(ChannelLinkTaskOptions internal, InterfaceC4052G handlerCoroutineScope) {
            C19981l.m26525g(internal, "internal");
            C19981l.m26525g(handlerCoroutineScope, "handlerCoroutineScope");
            this.internal = internal;
            this.handlerCoroutineScope = handlerCoroutineScope;
            this.msisdn = internal.getMSISDN();
        }

        public final MediaAccount getAccount() {
            MediaAccountAdaptor account = this.internal.getAccount();
            if (account == null || account.isNull()) {
                return null;
            }
            return new MediaAccount(account);
        }

        public final AMSAnyMap getAdditionalLinkingParameters() {
            return this.internal.getAdditionalLinkingParameters().wrap();
        }

        public final Bag getBag() {
            IBag bag = this.internal.getBag();
            C19981l.m26524f(bag, "getBag(...)");
            return new BagImpl(bag);
        }

        public final AndroidBundleInfo getBundleInfo() {
            return this.internal.getBundleInfo().toAndroidBundleInfo();
        }

        /* JADX INFO: renamed from: getHandlerCoroutineScope$AMSKit_fullRelease, reason: from getter */
        public final InterfaceC4052G getHandlerCoroutineScope() {
            return this.handlerCoroutineScope;
        }

        /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
        public final ChannelLinkTaskOptions getInternal() {
            return this.internal;
        }

        public final String getLinkParams() {
            String string;
            BytePointer linkParamsString = this.internal.getLinkParams().getLinkParamsString();
            return (linkParamsString == null || (string = linkParamsString.getString()) == null) ? "" : string;
        }

        public final AMSAnyMap getMetricsOverlay() {
            return this.internal.getMetricsOverlay().wrap();
        }

        public final String getMsisdn() {
            return this.msisdn;
        }

        public final String getProductCode() {
            String string;
            BytePointer productCode = this.internal.getProductCode();
            return (productCode == null || (string = productCode.getString()) == null) ? "" : string;
        }

        public final Set<String> getSupplementaryFields() {
            return C1471t.m2522N(new C1463l(new ChannelLinkTask$Options$supplementaryFields$it$1(this, null)));
        }
    }

    private ChannelLinkTask() {
    }

    public final Object perform(AMSKit aMSKit, Options options, Continuation<? super Expected<ChannelLinkResult>> continuation) {
        return C4054H.m6146e(new C15860x932711d5(null, aMSKit, options, options), continuation);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R(\u0010\u001b\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010!\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u001c8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010'\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010*\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u001c8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010\u001e\"\u0004\b)\u0010 R$\u00100\u001a\u00020+2\u0006\u0010\u0016\u001a\u00020+8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R0\u00106\u001a\b\u0012\u0004\u0012\u00020+012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020+018G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u00109\u001a\u00020+2\u0006\u0010\u0016\u001a\u00020+8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u0010-\"\u0004\b8\u0010/R$\u0010<\u001a\u00020+2\u0006\u0010\u0016\u001a\u00020+8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b:\u0010-\"\u0004\b;\u0010/¨\u0006="}, m26487d2 = {"Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$OptionsBuilder;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bindings/ChannelLinkTaskOptionsBuilder;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bindings/ChannelLinkTaskOptionsBuilder;)V", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;)V", "Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;", "build", "()Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/bindings/ChannelLinkTaskOptionsBuilder;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/ChannelLinkTaskOptionsBuilder;", "LNj/G;", "handlerCoroutineScope", "LNj/G;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "value", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "setAccount", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V", "account", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getAdditionalLinkingParameters", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "setAdditionalLinkingParameters", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "additionalLinkingParameters", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "getHandler", "()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "setHandler", "(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;)V", "handler", "getMetricsOverlay", "setMetricsOverlay", "metricsOverlay", "", "getMsisdn", "()Ljava/lang/String;", "setMsisdn", "(Ljava/lang/String;)V", "msisdn", "", "getSupplementaryFields", "()Ljava/util/Set;", "setSupplementaryFields", "(Ljava/util/Set;)V", "supplementaryFields", "getProductCode", "setProductCode", "productCode", "getLinkParams", "setLinkParams", "linkParams", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class OptionsBuilder {
        private final AMSKit amsKit;
        private final InterfaceC4052G handlerCoroutineScope;
        private final ChannelLinkTaskOptionsBuilder internal;

        public OptionsBuilder(AMSKit amsKit, ChannelLinkTaskOptionsBuilder internal) {
            C19981l.m26525g(amsKit, "amsKit");
            C19981l.m26525g(internal, "internal");
            this.amsKit = amsKit;
            this.internal = internal;
            C7858c c7858c = C4087Y.f13770a;
            this.handlerCoroutineScope = C4054H.m6142a(ExecutorC7857b.f26834b.plus(new C4050F("ChannelLinkTask")));
        }

        public final Options build() {
            ChannelLinkTaskOptions channelLinkTaskOptionsBuild = this.internal.build();
            C19981l.m26524f(channelLinkTaskOptionsBuild, "build(...)");
            return new Options(channelLinkTaskOptionsBuild, this.handlerCoroutineScope);
        }

        @InterfaceC8527d
        public final MediaAccount getAccount() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final AMSAnyMap getAdditionalLinkingParameters() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final FinanceRequestHandler getHandler() {
            throw new C8538o();
        }

        /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
        public final ChannelLinkTaskOptionsBuilder getInternal() {
            return this.internal;
        }

        @InterfaceC8527d
        public final String getLinkParams() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final AMSAnyMap getMetricsOverlay() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final String getMsisdn() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final String getProductCode() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final Set<String> getSupplementaryFields() {
            throw new C8538o();
        }

        public final void setAccount(MediaAccount mediaAccount) {
            MediaAccountAdaptor internal;
            if (mediaAccount == null || (internal = mediaAccount.getInternal()) == null) {
                return;
            }
            this.internal.withAccount(internal);
        }

        public final void setAdditionalLinkingParameters(AMSAnyMap value) {
            C19981l.m26525g(value, "value");
            this.internal.withAdditionalLinkingParameters(value.getInternal());
        }

        public final void setHandler(FinanceRequestHandler value) {
            C19981l.m26525g(value, "value");
            FinanceRequestHandlerAdaptor financeRequestHandlerAdaptorWrap = IHandlerAdaptorKt.wrap(value, this.amsKit, this.handlerCoroutineScope);
            try {
                this.internal.withHandler(financeRequestHandlerAdaptorWrap);
                C3874b0.m5957b(financeRequestHandlerAdaptorWrap, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C3874b0.m5957b(financeRequestHandlerAdaptorWrap, th2);
                    throw th3;
                }
            }
        }

        public final void setLinkParams(String value) {
            C19981l.m26525g(value, "value");
            this.internal.withLinkParams(ChannelLinkParams.make(value).toExpected().getOrThrow());
        }

        public final void setMetricsOverlay(AMSAnyMap value) {
            C19981l.m26525g(value, "value");
            this.internal.withMetricsOverlay(value.getInternal());
        }

        public final void setMsisdn(String value) {
            C19981l.m26525g(value, "value");
            this.internal.withMSISDN(value);
        }

        public final void setProductCode(String value) {
            C19981l.m26525g(value, "value");
            this.internal.withProductCode(value);
        }

        public final void setSupplementaryFields(Set<String> value) throws Exception {
            C19981l.m26525g(value, "value");
            StringSet stringSet = new StringSet();
            Iterator<String> it = value.iterator();
            while (it.hasNext()) {
                stringSet.insert(new BytePointer(it.next()));
            }
            try {
                this.internal.withSupplementaryFields(stringSet);
                stringSet.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C3874b0.m5957b(stringSet, th2);
                    throw th3;
                }
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public OptionsBuilder(AMSKit amsKit, Bag bag) {
            this(amsKit, new ChannelLinkTaskOptionsBuilder(BundleInfoWrapper.INSTANCE.invoke(amsKit.getBundleInfo()), ((BagImpl) bag).getBag()));
            C19981l.m26525g(amsKit, "amsKit");
            C19981l.m26525g(bag, "bag");
        }
    }
}
