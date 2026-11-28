package com.apple.mediaservices.amskit.purchase;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0010\u0011\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0087@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0007¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/PurchaseTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseBuyParams", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "buyParamsString", "", "Type", "OptionsBuilder", "Options", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PurchaseTask {
    public static final com.apple.mediaservices.amskit.purchase.PurchaseTask INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 02\u00020\u0001:\u00010B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00130\u00128F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010!\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b \u0010\u001aR\u0011\u0010%\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010'\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0013\u0010+\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0011\u0010/\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;", "", "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;", "internal", "LNj/G;", "handlerCoroutineScope", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;LNj/G;)V", "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;", "LNj/G;", "getHandlerCoroutineScope$AMSKit_fullRelease", "()LNj/G;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "LFj/i;", "Lkotlin/Pair;", "", "getAdditionalHTTPHeaders", "()LFj/i;", "additionalHTTPHeaders", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getAdditionalMetricFields", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "additionalMetricFields", "Lcom/apple/mediaservices/amskit/bag/BagService;", "getBagService", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "getBuyParams", "buyParams", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;", "getEncoding", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;", "encoding", "", "isRedownload", "()Z", "getStorefrontOverride", "()Ljava/lang/String;", "storefrontOverride", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;", "getType", "()Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;", "type", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options {
        public static final com.apple.mediaservices.amskit.purchase.PurchaseTask.Options.Companion Companion = null;
        private final Nj.G handlerCoroutineScope;
        private final com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions internal;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0086\nø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012JM\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0086\nø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0015\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "buyParams", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;", "handler", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;", "", "block", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;", "invoke", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;Loi/l;)Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;", "", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.purchase.PurchaseTask.Options> invoke(com.apple.mediaservices.amskit.AMSKit r1, java.lang.String r2, com.apple.mediaservices.amskit.bag.BagService r3, com.apple.mediaservices.amskit.purchase.PurchaseHandler r4, p308oi.l<? super com.apple.mediaservices.amskit.purchase.PurchaseTask.OptionsBuilder, kotlin.Unit> r5) {
                    r0 = this;
                    java.lang.String r0 = "amsKit"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "buyParams"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "bagService"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r0 = "handler"
                    kotlin.jvm.internal.l.g(r4, r0)
                    java.lang.String r0 = "block"
                    kotlin.jvm.internal.l.g(r5, r0)
                    com.apple.mediaservices.amskit.purchase.PurchaseTask$OptionsBuilder$Companion r0 = com.apple.mediaservices.amskit.purchase.PurchaseTask.OptionsBuilder.Companion
                    com.apple.mediaservices.amskit.bindings.Expected r0 = r0.invoke(r1, r2, r3, r4)
                    boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                    if (r1 == 0) goto L39
                    com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0
                    java.lang.Object r0 = r0.getValue()
                    r5.invoke(r0)
                    com.apple.mediaservices.amskit.purchase.PurchaseTask$OptionsBuilder r0 = (com.apple.mediaservices.amskit.purchase.PurchaseTask.OptionsBuilder) r0
                    com.apple.mediaservices.amskit.purchase.PurchaseTask$Options r0 = r0.build()
                    com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                    com.apple.mediaservices.amskit.bindings.Expected r0 = r1.success(r0)
                    return r0
                L39:
                    boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                    if (r1 == 0) goto L4a
                    com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0
                    com.apple.mediaservices.amskit.AMSException r0 = r0.getException()
                    com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                    com.apple.mediaservices.amskit.bindings.Expected r0 = r1.failure(r0)
                    return r0
                L4a:
                    ai.n r0 = new ai.n
                    r0.<init>()
                    throw r0
            }

            public final com.apple.mediaservices.amskit.purchase.PurchaseTask.Options invoke(com.apple.mediaservices.amskit.AMSKit r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, com.apple.mediaservices.amskit.bag.BagService r3, com.apple.mediaservices.amskit.purchase.PurchaseHandler r4, p308oi.l<? super com.apple.mediaservices.amskit.purchase.PurchaseTask.OptionsBuilder, kotlin.Unit> r5) {
                    r0 = this;
                    java.lang.String r0 = "amsKit"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "buyParams"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "bagService"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r0 = "handler"
                    kotlin.jvm.internal.l.g(r4, r0)
                    java.lang.String r0 = "block"
                    kotlin.jvm.internal.l.g(r5, r0)
                    com.apple.mediaservices.amskit.purchase.PurchaseTask$OptionsBuilder$Companion r0 = com.apple.mediaservices.amskit.purchase.PurchaseTask.OptionsBuilder.Companion
                    com.apple.mediaservices.amskit.purchase.PurchaseTask$OptionsBuilder r0 = r0.invoke(r1, r2, r3, r4)
                    r5.invoke(r0)
                    com.apple.mediaservices.amskit.purchase.PurchaseTask$Options r0 = r0.build()
                    return r0
            }
        }

        static {
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Options$Companion r0 = new com.apple.mediaservices.amskit.purchase.PurchaseTask$Options$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.purchase.PurchaseTask.Options.Companion = r0
                return
        }

        public Options(com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r2, Nj.G r3) {
                r1 = this;
                java.lang.String r0 = "internal"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "handlerCoroutineScope"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.internal = r2
                r1.handlerCoroutineScope = r3
                return
        }

        public final com.apple.mediaservices.amskit.accounts.MediaAccount getAccount() {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r1 = r1.internal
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

        public final Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> getAdditionalHTTPHeaders() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r0 = r0.internal
                com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r0 = r0.getAdditionalHTTPHeaders()
                Fj.i r0 = r0.asSequence()
                return r0
        }

        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getAdditionalMetricFields() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r0 = r0.internal
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getAdditionalMetricFields()
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
                return r0
        }

        public final com.apple.mediaservices.amskit.bag.BagService getBagService() {
                r2 = this;
                com.apple.mediaservices.amskit.bag.BagServiceImpl r0 = new com.apple.mediaservices.amskit.bag.BagServiceImpl
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r2 = r2.internal
                com.apple.mediaservices.amskit.bindings.BagService r2 = r2.getBagService()
                java.lang.String r1 = "getBagService(...)"
                kotlin.jvm.internal.l.f(r2, r1)
                r0.<init>(r2)
                return r0
        }

        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getBuyParams() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r0 = r0.internal
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getBuyParams()
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
                return r0
        }

        public final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding getEncoding() {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r1 = r1.internal
                byte r1 = r1.getEncoding()
                r0 = 1
                if (r1 != r0) goto Lc
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Json r1 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Json.INSTANCE
                return r1
            Lc:
                r0 = 3
                if (r1 != r0) goto L12
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Plist r1 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Plist.INSTANCE
                return r1
            L12:
                r0 = 2
                if (r1 != r0) goto L18
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Percent r1 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Percent.INSTANCE
                return r1
            L18:
                r0 = 4
                if (r1 != r0) goto L1e
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Utf8String r1 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Utf8String.INSTANCE
                return r1
            L1e:
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Raw r1 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Raw
                r0 = 0
                r1.<init>(r0)
                return r1
        }

        public final Nj.G getHandlerCoroutineScope$AMSKit_fullRelease() {
                r0 = this;
                Nj.G r0 = r0.handlerCoroutineScope
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions getInternal$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r0 = r0.internal
                return r0
        }

        public final java.lang.String getStorefrontOverride() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r0 = r0.internal
                java.lang.String r0 = r0.getStorefrontOverride()
                return r0
        }

        public final com.apple.mediaservices.amskit.purchase.PurchaseTask.Type getType() {
                r1 = this;
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type$Companion r0 = com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.Companion
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r1 = r1.internal
                byte r1 = r1.getType()
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type r1 = r0.fromByte$AMSKit_fullRelease(r1)
                return r1
        }

        public final boolean isRedownload() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r0 = r0.internal
                boolean r0 = r0.getIsRedownload()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 @2\u00020\u0001:\u0001@B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R(\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\b\u0010\n\u001a\u0004\u0018\u00010\u001a8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eRH\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0!0 2\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0!0 8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010,\u001a\u00020'2\u0006\u0010\n\u001a\u00020'8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010/\u001a\u00020'2\u0006\u0010\n\u001a\u00020'8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R$\u00105\u001a\u0002002\u0006\u0010\n\u001a\u0002008G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R(\u00109\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u0010\u0010R$\u0010?\u001a\u00020:2\u0006\u0010\n\u001a\u00020:8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;", "", "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;", "internal", "LNj/G;", "handlerCoroutineScope", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;LNj/G;)V", "", "key", "value", "", "withBuyParam", "(Ljava/lang/String;Ljava/lang/String;)V", "buyParamsString", "withBuyParamsString", "(Ljava/lang/String;)V", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;", "build", "()Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;", "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;", "LNj/G;", "getHandlerCoroutineScope$AMSKit_fullRelease", "()LNj/G;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "setAccount", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V", "account", "LFj/i;", "Lkotlin/Pair;", "getAdditionalHTTPHeaders", "()LFj/i;", "setAdditionalHTTPHeaders", "(LFj/i;)V", "additionalHTTPHeaders", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getAdditionalMetricFields", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "setAdditionalMetricFields", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "additionalMetricFields", "getBuyParams", "setBuyParams", "buyParams", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;", "getEncoding", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;", "setEncoding", "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;)V", "encoding", "getStorefrontOverride", "()Ljava/lang/String;", "setStorefrontOverride", "storefrontOverride", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;", "getType", "()Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;", "setType", "(Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;)V", "type", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OptionsBuilder {
        public static final com.apple.mediaservices.amskit.purchase.PurchaseTask.OptionsBuilder.Companion Companion = null;
        private final Nj.G handlerCoroutineScope;
        private final com.apple.mediaservices.amskit.bindings.PurchaseTaskOptionsBuilder internal;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0086\u0002J/\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0087\u0002¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder$Companion;", "", "<init>", "()V", "invoke", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "buyParams", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "handler", "Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.purchase.PurchaseTask.OptionsBuilder> invoke(com.apple.mediaservices.amskit.AMSKit r2, java.lang.String r3, com.apple.mediaservices.amskit.bag.BagService r4, com.apple.mediaservices.amskit.purchase.PurchaseHandler r5) {
                    r1 = this;
                    java.lang.String r0 = "amsKit"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "buyParams"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r0 = "bagService"
                    kotlin.jvm.internal.l.g(r4, r0)
                    java.lang.String r0 = "handler"
                    kotlin.jvm.internal.l.g(r5, r0)
                    com.apple.mediaservices.amskit.purchase.PurchaseTask r0 = com.apple.mediaservices.amskit.purchase.PurchaseTask.INSTANCE
                    com.apple.mediaservices.amskit.bindings.Expected r3 = r0.parseBuyParams(r3)
                    boolean r0 = r3 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                    if (r0 == 0) goto L31
                    com.apple.mediaservices.amskit.bindings.Expected$Success r3 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r3
                    java.lang.Object r3 = r3.getValue()
                    com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r3
                    com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                    com.apple.mediaservices.amskit.purchase.PurchaseTask$OptionsBuilder r1 = r1.invoke(r2, r3, r4, r5)
                    com.apple.mediaservices.amskit.bindings.Expected r1 = r0.success(r1)
                    return r1
                L31:
                    boolean r1 = r3 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                    if (r1 == 0) goto L42
                    com.apple.mediaservices.amskit.bindings.Expected$Failure r3 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r3
                    com.apple.mediaservices.amskit.AMSException r1 = r3.getException()
                    com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                    com.apple.mediaservices.amskit.bindings.Expected r1 = r2.failure(r1)
                    return r1
                L42:
                    ai.n r1 = new ai.n
                    r1.<init>()
                    throw r1
            }

            public final com.apple.mediaservices.amskit.purchase.PurchaseTask.OptionsBuilder invoke(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3, com.apple.mediaservices.amskit.bag.BagService r4, com.apple.mediaservices.amskit.purchase.PurchaseHandler r5) {
                    r1 = this;
                    java.lang.String r1 = "amsKit"
                    kotlin.jvm.internal.l.g(r2, r1)
                    java.lang.String r1 = "buyParams"
                    kotlin.jvm.internal.l.g(r3, r1)
                    java.lang.String r1 = "bagService"
                    kotlin.jvm.internal.l.g(r4, r1)
                    java.lang.String r1 = "handler"
                    kotlin.jvm.internal.l.g(r5, r1)
                    Xj.c r1 = Nj.Y.f13596a
                    Xj.b r1 = Xj.b.f26480b
                    Nj.F r2 = new Nj.F
                    java.lang.String r0 = "PurchaseTask"
                    r2.<init>(r0)
                    ei.e r1 = r1.plus(r2)
                    Uj.d r1 = Nj.H.a(r1)
                    com.apple.mediaservices.amskit.purchase.PurchaseHandlerImpl r2 = new com.apple.mediaservices.amskit.purchase.PurchaseHandlerImpl
                    r2.<init>(r1, r5)
                    com.apple.mediaservices.amskit.bindings.PurchaseTaskOptionsBuilder r5 = new com.apple.mediaservices.amskit.bindings.PurchaseTaskOptionsBuilder     // Catch: java.lang.Throwable -> L45
                    com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r3 = r3.getInternal$AMSKit_fullRelease()     // Catch: java.lang.Throwable -> L45
                    com.apple.mediaservices.amskit.bag.BagServiceImpl r4 = (com.apple.mediaservices.amskit.bag.BagServiceImpl) r4     // Catch: java.lang.Throwable -> L45
                    com.apple.mediaservices.amskit.bindings.BagService r4 = r4.getBag()     // Catch: java.lang.Throwable -> L45
                    r5.<init>(r3, r4, r2)     // Catch: java.lang.Throwable -> L45
                    r2.close()
                    com.apple.mediaservices.amskit.purchase.PurchaseTask$OptionsBuilder r2 = new com.apple.mediaservices.amskit.purchase.PurchaseTask$OptionsBuilder
                    r3 = 0
                    r2.<init>(r5, r1, r3)
                    return r2
                L45:
                    r1 = move-exception
                    throw r1     // Catch: java.lang.Throwable -> L47
                L47:
                    r3 = move-exception
                    N5.b0.b(r2, r1)
                    throw r3
            }
        }

        static {
                com.apple.mediaservices.amskit.purchase.PurchaseTask$OptionsBuilder$Companion r0 = new com.apple.mediaservices.amskit.purchase.PurchaseTask$OptionsBuilder$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.purchase.PurchaseTask.OptionsBuilder.Companion = r0
                return
        }

        private OptionsBuilder(com.apple.mediaservices.amskit.bindings.PurchaseTaskOptionsBuilder r1, Nj.G r2) {
                r0 = this;
                r0.<init>()
                r0.internal = r1
                r0.handlerCoroutineScope = r2
                return
        }

        public /* synthetic */ OptionsBuilder(com.apple.mediaservices.amskit.bindings.PurchaseTaskOptionsBuilder r1, Nj.G r2, kotlin.jvm.internal.C5263g r3) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public final com.apple.mediaservices.amskit.purchase.PurchaseTask.Options build() {
                r3 = this;
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Options r0 = new com.apple.mediaservices.amskit.purchase.PurchaseTask$Options
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptionsBuilder r1 = r3.internal
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r1 = r1.build()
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
        public final Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> getAdditionalHTTPHeaders() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getAdditionalMetricFields() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getBuyParams() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding getEncoding() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        public final Nj.G getHandlerCoroutineScope$AMSKit_fullRelease() {
                r0 = this;
                Nj.G r0 = r0.handlerCoroutineScope
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.PurchaseTaskOptionsBuilder getInternal$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptionsBuilder r0 = r0.internal
                return r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getStorefrontOverride() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.purchase.PurchaseTask.Type getType() {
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
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptionsBuilder r0 = r0.internal
                r0.withAccount(r1)
            Ld:
                return
        }

        public final void setAdditionalHTTPHeaders(Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion r0 = com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Companion
                com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r2 = r0.fromSequence$AMSKit_fullRelease(r2)
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptionsBuilder r1 = r1.internal     // Catch: java.lang.Throwable -> L15
                r1.withAdditionalHTTPHeaders(r2)     // Catch: java.lang.Throwable -> L15
                r1 = 0
                N5.b0.b(r2, r1)
                return
            L15:
                r1 = move-exception
                throw r1     // Catch: java.lang.Throwable -> L17
            L17:
                r0 = move-exception
                N5.b0.b(r2, r1)
                throw r0
        }

        public final void setAdditionalMetricFields(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptionsBuilder r1 = r1.internal
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2 = r2.getInternal$AMSKit_fullRelease()
                r1.withAdditionalMetricFields(r2)
                return
        }

        public final void setBuyParams(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptionsBuilder r1 = r1.internal
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2 = r2.getInternal$AMSKit_fullRelease()
                r1.withBuyParams(r2)
                return
        }

        public final void setEncoding(com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptionsBuilder r1 = r1.internal
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r2 = r2.getInternal$AMSKit_fullRelease()
                byte r2 = r2.getValue()
                r1.withEncoding(r2)
                return
        }

        public final void setStorefrontOverride(java.lang.String r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptionsBuilder r0 = r0.internal
                r0.withStorefrontOverride(r1)
                return
        }

        public final void setType(com.apple.mediaservices.amskit.purchase.PurchaseTask.Type r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptionsBuilder r1 = r1.internal
                byte r2 = r2.getValue$AMSKit_fullRelease()
                r1.withType(r2)
                return
        }

        public final void withBuyParam(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptionsBuilder r1 = r1.internal
                r1.withBuyParam(r2, r3)
                return
        }

        public final void withBuyParamsString(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "buyParamsString"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.PurchaseTaskOptionsBuilder r1 = r1.internal
                com.apple.mediaservices.amskit.purchase.PurchaseTask r0 = com.apple.mediaservices.amskit.purchase.PurchaseTask.INSTANCE
                com.apple.mediaservices.amskit.bindings.Expected r2 = r0.parseBuyParams(r2)
                java.lang.Object r2 = r2.getOrThrow()
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r2
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2 = r2.getInternal$AMSKit_fullRelease()
                r1.withBuyParams(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "BackgroundUpdate", "Buy", "Download", "InApp", "Update", "VolumeStoreDownload", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Type extends java.lang.Enum<com.apple.mediaservices.amskit.purchase.PurchaseTask.Type> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.purchase.PurchaseTask.Type[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.purchase.PurchaseTask.Type BackgroundUpdate = null;
        public static final com.apple.mediaservices.amskit.purchase.PurchaseTask.Type Buy = null;
        public static final com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.Companion Companion = null;
        public static final com.apple.mediaservices.amskit.purchase.PurchaseTask.Type Download = null;
        public static final com.apple.mediaservices.amskit.purchase.PurchaseTask.Type InApp = null;
        public static final com.apple.mediaservices.amskit.purchase.PurchaseTask.Type Update = null;
        public static final com.apple.mediaservices.amskit.purchase.PurchaseTask.Type VolumeStoreDownload = null;
        private final byte value;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type$Companion;", "", "<init>", "()V", "fromByte", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;", "value", "", "fromByte$AMSKit_fullRelease", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final com.apple.mediaservices.amskit.purchase.PurchaseTask.Type fromByte$AMSKit_fullRelease(byte r3) {
                    r2 = this;
                    hi.a r2 = com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.getEntries()
                    java.util.Iterator r2 = r2.iterator()
                L8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L1b
                    java.lang.Object r0 = r2.next()
                    com.apple.mediaservices.amskit.purchase.PurchaseTask$Type r0 = (com.apple.mediaservices.amskit.purchase.PurchaseTask.Type) r0
                    byte r1 = r0.getValue$AMSKit_fullRelease()
                    if (r1 != r3) goto L8
                    return r0
                L1b:
                    java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                    java.lang.String r3 = "Collection contains no element matching the predicate."
                    r2.<init>(r3)
                    throw r2
            }
        }

        private static final /* synthetic */ com.apple.mediaservices.amskit.purchase.PurchaseTask.Type[] $values() {
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type r0 = com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.BackgroundUpdate
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type r1 = com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.Buy
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type r2 = com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.Download
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type r3 = com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.InApp
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type r4 = com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.Update
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type r5 = com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.VolumeStoreDownload
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type[] r0 = new com.apple.mediaservices.amskit.purchase.PurchaseTask.Type[]{r0, r1, r2, r3, r4, r5}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type r0 = new com.apple.mediaservices.amskit.purchase.PurchaseTask$Type
                java.lang.String r1 = "BackgroundUpdate"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.BackgroundUpdate = r0
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type r0 = new com.apple.mediaservices.amskit.purchase.PurchaseTask$Type
                java.lang.String r1 = "Buy"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.Buy = r0
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type r0 = new com.apple.mediaservices.amskit.purchase.PurchaseTask$Type
                java.lang.String r1 = "Download"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.Download = r0
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type r0 = new com.apple.mediaservices.amskit.purchase.PurchaseTask$Type
                java.lang.String r1 = "InApp"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.InApp = r0
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type r0 = new com.apple.mediaservices.amskit.purchase.PurchaseTask$Type
                java.lang.String r1 = "Update"
                r2 = 4
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.Update = r0
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type r0 = new com.apple.mediaservices.amskit.purchase.PurchaseTask$Type
                java.lang.String r1 = "VolumeStoreDownload"
                r2 = 5
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.VolumeStoreDownload = r0
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type[] r0 = $values()
                com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.$ENTRIES = r0
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type$Companion r0 = new com.apple.mediaservices.amskit.purchase.PurchaseTask$Type$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.Companion = r0
                return
        }

        private Type(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static final com.apple.mediaservices.amskit.purchase.PurchaseTask.Type fromByte$AMSKit_fullRelease(byte r1) {
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type$Companion r0 = com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.Companion
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type r1 = r0.fromByte$AMSKit_fullRelease(r1)
                return r1
        }

        public static p169hi.a<com.apple.mediaservices.amskit.purchase.PurchaseTask.Type> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.purchase.PurchaseTask.Type valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.purchase.PurchaseTask$Type> r0 = com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type r1 = (com.apple.mediaservices.amskit.purchase.PurchaseTask.Type) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.purchase.PurchaseTask.Type[] values() {
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type[] r0 = com.apple.mediaservices.amskit.purchase.PurchaseTask.Type.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.purchase.PurchaseTask$Type[] r0 = (com.apple.mediaservices.amskit.purchase.PurchaseTask.Type[]) r0
                return r0
        }

        public final byte getValue$AMSKit_fullRelease() {
                r0 = this;
                byte r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amskit.BillingMode[] r0 = com.apple.mediaservices.amskit.BillingMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.BillingMode r1 = com.apple.mediaservices.amskit.BillingMode.Apple     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.purchase.PurchaseTask.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            com.apple.mediaservices.amskit.purchase.PurchaseTask r0 = new com.apple.mediaservices.amskit.purchase.PurchaseTask
            r0.<init>()
            com.apple.mediaservices.amskit.purchase.PurchaseTask.INSTANCE = r0
            return
    }

    private PurchaseTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyMap a(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0) {
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = parseBuyParams$lambda$2(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.datastorage.AMSAnyMap parseBuyParams$lambda$2(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0) {
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> parseBuyParams(java.lang.String r2) {
            r1 = this;
            java.lang.String r1 = "buyParamsString"
            kotlin.jvm.internal.l.g(r2, r1)
            com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.parseBuyParams(r2)
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
            Bc.b r2 = new Bc.b
            r0 = 6
            r2.<init>(r0)
            com.apple.mediaservices.amskit.bindings.Expected r1 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r1, r2)
            return r1
    }

    public final java.lang.Object perform(com.apple.mediaservices.amskit.AMSKit r10, com.apple.mediaservices.amskit.purchase.PurchaseTask.Options r11, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.purchase.PurchaseTaskResult>> r12) {
            r9 = this;
            com.apple.mediaservices.amskit.AndroidOptions r9 = r10.getAndroidOptions$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.BillingMode r9 = r9.getBillingMode()
            int[] r0 = com.apple.mediaservices.amskit.purchase.PurchaseTask.WhenMappings.$EnumSwitchMapping$0
            int r1 = r9.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L3c
            com.apple.mediaservices.amskit.bindings.Expected$Companion r10 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.purchaseFailed
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Purchase
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Error billing mode didn't match purchase task used. Apple purchases requires Apple billing mode but "
            r11.<init>(r12)
            r11.append(r9)
            java.lang.String r9 = " was found "
            r11.append(r9)
            java.lang.String r3 = r11.toString()
            r7 = 56
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r9 = r10.failure(r0)
            return r9
        L3c:
            com.apple.mediaservices.amskit.purchase.PurchaseTask$perform$$inlined$launchWithCancellationListener$1 r9 = new com.apple.mediaservices.amskit.purchase.PurchaseTask$perform$$inlined$launchWithCancellationListener$1
            r0 = 0
            r9.<init>(r0, r10, r11, r11)
            java.lang.Object r9 = Nj.H.e(r9, r12)
            return r9
    }
}
