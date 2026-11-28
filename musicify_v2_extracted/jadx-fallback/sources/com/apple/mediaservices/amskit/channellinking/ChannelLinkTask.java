package com.apple.mediaservices.amskit.channellinking;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0087@¢\u0006\u0002\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "OptionsBuilder", "Options", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChannelLinkTask {
    public static final com.apple.mediaservices.amskit.channellinking.ChannelLinkTask INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 -2\u00020\u0001:\u0001-B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u001a\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001e\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010 \u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0012R\u0011\u0010\"\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b!\u0010\u0019R\u0011\u0010$\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b#\u0010\u0012R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0%8F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0011\u0010,\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;", "", "Lcom/apple/mediaservices/amskit/bindings/ChannelLinkTaskOptions;", "internal", "LNj/G;", "handlerCoroutineScope", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/ChannelLinkTaskOptions;LNj/G;)V", "Lcom/apple/mediaservices/amskit/bindings/ChannelLinkTaskOptions;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/ChannelLinkTaskOptions;", "LNj/G;", "getHandlerCoroutineScope$AMSKit_fullRelease", "()LNj/G;", "", "msisdn", "Ljava/lang/String;", "getMsisdn", "()Ljava/lang/String;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getAdditionalLinkingParameters", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "additionalLinkingParameters", "Lcom/apple/mediaservices/amskit/bag/Bag;", "getBag", "()Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "getLinkParams", "linkParams", "getMetricsOverlay", "metricsOverlay", "getProductCode", "productCode", "", "getSupplementaryFields", "()Ljava/util/Set;", "supplementaryFields", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "getBundleInfo", "()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options {
        public static final com.apple.mediaservices.amskit.channellinking.ChannelLinkTask.Options.Companion Companion = null;
        private final Nj.G handlerCoroutineScope;
        private final com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions internal;
        private final java.lang.String msisdn;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0086\nø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$OptionsBuilder;", "", "block", "Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;", "invoke", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Loi/l;)Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final com.apple.mediaservices.amskit.channellinking.ChannelLinkTask.Options invoke(com.apple.mediaservices.amskit.AMSKit r1, com.apple.mediaservices.amskit.bag.Bag r2, p308oi.l<? super com.apple.mediaservices.amskit.channellinking.ChannelLinkTask.OptionsBuilder, kotlin.Unit> r3) {
                    r0 = this;
                    java.lang.String r0 = "amsKit"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "bag"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "block"
                    kotlin.jvm.internal.l.g(r3, r0)
                    com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$OptionsBuilder r0 = new com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$OptionsBuilder
                    r0.<init>(r1, r2)
                    r3.invoke(r0)
                    com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$Options r0 = r0.build()
                    return r0
            }
        }

        static {
                com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$Options$Companion r0 = new com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$Options$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.channellinking.ChannelLinkTask.Options.Companion = r0
                return
        }

        public Options(com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions r2, Nj.G r3) {
                r1 = this;
                java.lang.String r0 = "internal"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "handlerCoroutineScope"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.internal = r2
                r1.handlerCoroutineScope = r3
                java.lang.String r2 = r2.getMSISDN()
                r1.msisdn = r2
                return
        }

        public final com.apple.mediaservices.amskit.accounts.MediaAccount getAccount() {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions r1 = r1.internal
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1 = r1.getAccount()
                if (r1 == 0) goto L15
                boolean r0 = r1.isNull()
                if (r0 == 0) goto Lf
                goto L15
            Lf:
                com.apple.mediaservices.amskit.accounts.MediaAccount r0 = new com.apple.mediaservices.amskit.accounts.MediaAccount
                r0.<init>(r1)
                return r0
            L15:
                r1 = 0
                return r1
        }

        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getAdditionalLinkingParameters() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions r0 = r0.internal
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getAdditionalLinkingParameters()
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
                return r0
        }

        public final com.apple.mediaservices.amskit.bag.Bag getBag() {
                r2 = this;
                com.apple.mediaservices.amskit.bag.BagImpl r0 = new com.apple.mediaservices.amskit.bag.BagImpl
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions r2 = r2.internal
                com.apple.mediaservices.amskit.bindings.IBag r2 = r2.getBag()
                java.lang.String r1 = "getBag(...)"
                kotlin.jvm.internal.l.f(r2, r1)
                r0.<init>(r2)
                return r0
        }

        public final com.apple.mediaservices.amskit.AndroidBundleInfo getBundleInfo() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions r0 = r0.internal
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r0 = r0.getBundleInfo()
                com.apple.mediaservices.amskit.AndroidBundleInfo r0 = r0.toAndroidBundleInfo()
                return r0
        }

        public final Nj.G getHandlerCoroutineScope$AMSKit_fullRelease() {
                r0 = this;
                Nj.G r0 = r0.handlerCoroutineScope
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions getInternal$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions r0 = r0.internal
                return r0
        }

        public final java.lang.String getLinkParams() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions r0 = r0.internal
                com.apple.mediaservices.amskit.bindings.ChannelLinkParams r0 = r0.getLinkParams()
                org.bytedeco.javacpp.BytePointer r0 = r0.getLinkParamsString()
                if (r0 == 0) goto L14
                java.lang.String r0 = r0.getString()
                if (r0 != 0) goto L13
                goto L14
            L13:
                return r0
            L14:
                java.lang.String r0 = ""
                return r0
        }

        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getMetricsOverlay() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions r0 = r0.internal
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getMetricsOverlay()
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
                return r0
        }

        public final java.lang.String getMsisdn() {
                r0 = this;
                java.lang.String r0 = r0.msisdn
                return r0
        }

        public final java.lang.String getProductCode() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions r0 = r0.internal
                org.bytedeco.javacpp.BytePointer r0 = r0.getProductCode()
                if (r0 == 0) goto L10
                java.lang.String r0 = r0.getString()
                if (r0 != 0) goto Lf
                goto L10
            Lf:
                return r0
            L10:
                java.lang.String r0 = ""
                return r0
        }

        public final java.util.Set<java.lang.String> getSupplementaryFields() {
                r2 = this;
                com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$Options$supplementaryFields$it$1 r0 = new com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$Options$supplementaryFields$it$1
                r1 = 0
                r0.<init>(r2, r1)
                Fj.l r2 = new Fj.l
                r2.<init>(r0)
                java.util.Set r2 = Fj.t.N(r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R(\u0010\u001b\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010!\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u001c8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010'\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010*\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u001c8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010\u001e\"\u0004\b)\u0010 R$\u00100\u001a\u00020+2\u0006\u0010\u0016\u001a\u00020+8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R0\u00106\u001a\b\u0012\u0004\u0012\u00020+012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020+018G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u00109\u001a\u00020+2\u0006\u0010\u0016\u001a\u00020+8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u0010-\"\u0004\b8\u0010/R$\u0010<\u001a\u00020+2\u0006\u0010\u0016\u001a\u00020+8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b:\u0010-\"\u0004\b;\u0010/¨\u0006="}, d2 = {"Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$OptionsBuilder;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bindings/ChannelLinkTaskOptionsBuilder;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bindings/ChannelLinkTaskOptionsBuilder;)V", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;)V", "Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;", "build", "()Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/bindings/ChannelLinkTaskOptionsBuilder;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/ChannelLinkTaskOptionsBuilder;", "LNj/G;", "handlerCoroutineScope", "LNj/G;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "value", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "setAccount", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V", "account", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getAdditionalLinkingParameters", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "setAdditionalLinkingParameters", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "additionalLinkingParameters", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "getHandler", "()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "setHandler", "(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;)V", "handler", "getMetricsOverlay", "setMetricsOverlay", "metricsOverlay", "", "getMsisdn", "()Ljava/lang/String;", "setMsisdn", "(Ljava/lang/String;)V", "msisdn", "", "getSupplementaryFields", "()Ljava/util/Set;", "setSupplementaryFields", "(Ljava/util/Set;)V", "supplementaryFields", "getProductCode", "setProductCode", "productCode", "getLinkParams", "setLinkParams", "linkParams", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OptionsBuilder {
        private final com.apple.mediaservices.amskit.AMSKit amsKit;
        private final Nj.G handlerCoroutineScope;
        private final com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder internal;

        public OptionsBuilder(com.apple.mediaservices.amskit.AMSKit r4, com.apple.mediaservices.amskit.bag.Bag r5) {
                r3 = this;
                java.lang.String r0 = "amsKit"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "bag"
                kotlin.jvm.internal.l.g(r5, r0)
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder r0 = new com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r1 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
                com.apple.mediaservices.amskit.AndroidBundleInfo r2 = r4.getBundleInfo()
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1 = r1.invoke(r2)
                com.apple.mediaservices.amskit.bag.BagImpl r5 = (com.apple.mediaservices.amskit.bag.BagImpl) r5
                com.apple.mediaservices.amskit.bindings.IBag r5 = r5.getBag()
                r0.<init>(r1, r5)
                r3.<init>(r4, r0)
                return
        }

        public OptionsBuilder(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder r3) {
                r1 = this;
                java.lang.String r0 = "amsKit"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "internal"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.amsKit = r2
                r1.internal = r3
                Xj.c r2 = Nj.Y.f13596a
                Xj.b r2 = Xj.b.f26480b
                Nj.F r3 = new Nj.F
                java.lang.String r0 = "ChannelLinkTask"
                r3.<init>(r0)
                ei.e r2 = r2.plus(r3)
                Uj.d r2 = Nj.H.a(r2)
                r1.handlerCoroutineScope = r2
                return
        }

        public final com.apple.mediaservices.amskit.channellinking.ChannelLinkTask.Options build() {
                r3 = this;
                com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$Options r0 = new com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$Options
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder r1 = r3.internal
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions r1 = r1.build()
                java.lang.String r2 = "build(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                Nj.G r3 = r3.handlerCoroutineScope
                r0.<init>(r1, r3)
                return r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.accounts.MediaAccount getAccount() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getAdditionalLinkingParameters() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.network.FinanceRequestHandler getHandler() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        public final com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder getInternal$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder r0 = r0.internal
                return r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getLinkParams() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getMetricsOverlay() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getMsisdn() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getProductCode() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.util.Set<java.lang.String> getSupplementaryFields() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        public final void setAccount(com.apple.mediaservices.amskit.accounts.MediaAccount r1) {
                r0 = this;
                if (r1 == 0) goto Ld
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1 = r1.getInternal$AMSKit_fullRelease()
                if (r1 == 0) goto Ld
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder r0 = r0.internal
                r0.withAccount(r1)
            Ld:
                return
        }

        public final void setAdditionalLinkingParameters(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder r1 = r1.internal
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2 = r2.getInternal$AMSKit_fullRelease()
                r1.withAdditionalLinkingParameters(r2)
                return
        }

        public final void setHandler(com.apple.mediaservices.amskit.network.FinanceRequestHandler r3) {
                r2 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.mediaservices.amskit.AMSKit r0 = r2.amsKit
                Nj.G r1 = r2.handlerCoroutineScope
                com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor r3 = com.apple.mediaservices.amskit.network.IHandlerAdaptorKt.wrap(r3, r0, r1)
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder r2 = r2.internal     // Catch: java.lang.Throwable -> L17
                r2.withHandler(r3)     // Catch: java.lang.Throwable -> L17
                r2 = 0
                N5.b0.b(r3, r2)
                return
            L17:
                r2 = move-exception
                throw r2     // Catch: java.lang.Throwable -> L19
            L19:
                r0 = move-exception
                N5.b0.b(r3, r2)
                throw r0
        }

        public final void setLinkParams(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder r1 = r1.internal
                com.apple.mediaservices.amskit.bindings.ExpectedChannelLinkParams r2 = com.apple.mediaservices.amskit.bindings.ChannelLinkParams.make(r2)
                com.apple.mediaservices.amskit.bindings.Expected r2 = r2.toExpected()
                java.lang.Object r2 = r2.getOrThrow()
                com.apple.mediaservices.amskit.bindings.ChannelLinkParams r2 = (com.apple.mediaservices.amskit.bindings.ChannelLinkParams) r2
                r1.withLinkParams(r2)
                return
        }

        public final void setMetricsOverlay(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder r1 = r1.internal
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2 = r2.getInternal$AMSKit_fullRelease()
                r1.withMetricsOverlay(r2)
                return
        }

        public final void setMsisdn(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder r1 = r1.internal
                r1.withMSISDN(r2)
                return
        }

        public final void setProductCode(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder r1 = r1.internal
                r1.withProductCode(r2)
                return
        }

        public final void setSupplementaryFields(java.util.Set<java.lang.String> r4) {
                r3 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r4, r0)
                com.apple.mediaservices.amskit.bindings.StringSet r0 = new com.apple.mediaservices.amskit.bindings.StringSet
                r0.<init>()
                java.util.Iterator r4 = r4.iterator()
            Le:
                boolean r1 = r4.hasNext()
                if (r1 == 0) goto L23
                java.lang.Object r1 = r4.next()
                java.lang.String r1 = (java.lang.String) r1
                org.bytedeco.javacpp.BytePointer r2 = new org.bytedeco.javacpp.BytePointer
                r2.<init>(r1)
                r0.insert(r2)
                goto Le
            L23:
                com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder r3 = r3.internal     // Catch: java.lang.Throwable -> L2c
                r3.withSupplementaryFields(r0)     // Catch: java.lang.Throwable -> L2c
                r0.close()
                return
            L2c:
                r3 = move-exception
                throw r3     // Catch: java.lang.Throwable -> L2e
            L2e:
                r4 = move-exception
                N5.b0.b(r0, r3)
                throw r4
        }
    }

    static {
            com.apple.mediaservices.amskit.channellinking.ChannelLinkTask r0 = new com.apple.mediaservices.amskit.channellinking.ChannelLinkTask
            r0.<init>()
            com.apple.mediaservices.amskit.channellinking.ChannelLinkTask.INSTANCE = r0
            return
    }

    private ChannelLinkTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.Object perform(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.channellinking.ChannelLinkTask.Options r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.channellinking.ChannelLinkResult>> r4) {
            r1 = this;
            com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$perform$$inlined$launchWithCancellationListener$1 r1 = new com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$perform$$inlined$launchWithCancellationListener$1
            r0 = 0
            r1.<init>(r0, r2, r3, r3)
            java.lang.Object r1 = Nj.H.e(r1, r4)
            return r1
    }
}
