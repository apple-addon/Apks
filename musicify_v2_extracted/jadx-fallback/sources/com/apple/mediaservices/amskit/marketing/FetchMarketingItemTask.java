package com.apple.mediaservices.amskit.marketing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/marketing/MarketingItem;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Options", "OptionsBuilder", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FetchMarketingItemTask {
    public static final com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 #2\u00020\u0001:\u0001#B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00120\u00118F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b \u0010\u001cR\u0013\u0010!\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001c¨\u0006$"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;", "accountIdentity", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "getAccountIdentity", "()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "getBagService", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "context", "", "Lkotlin/Pair;", "", "getContext", "()Ljava/util/List;", "hydrateRelatedContent", "", "getHydrateRelatedContent", "()Z", "offerHints", "getOfferHints", "()Ljava/lang/String;", "placement", "getPlacement", "serviceType", "getServiceType", "platform", "getPlatform", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options {
        public static final com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask.Options.Companion Companion = null;
        private final com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions internal;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options$Companion;", "", "<init>", "()V", "", "placement", "serviceType", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$OptionsBuilder;", "", "block", "Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;", "build", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/BagService;Loi/l;)Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public static /* synthetic */ com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask.Options build$default(com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask.Options.Companion r0, java.lang.String r1, java.lang.String r2, com.apple.mediaservices.amskit.bag.BagService r3, p308oi.l r4, int r5, java.lang.Object r6) {
                    r0 = r5 & 8
                    if (r0 == 0) goto L6
                    com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$Options$Companion$build$1 r4 = com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$Options$Companion$build$1.INSTANCE
                L6:
                    java.lang.String r0 = "placement"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "serviceType"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "bagService"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r0 = "block"
                    kotlin.jvm.internal.l.g(r4, r0)
                    com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$OptionsBuilder r0 = new com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$OptionsBuilder
                    r0.<init>(r1, r2, r3)
                    r4.invoke(r0)
                    com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$Options r0 = r0.build()
                    return r0
            }

            public final com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask.Options build(java.lang.String r1, java.lang.String r2, com.apple.mediaservices.amskit.bag.BagService r3, p308oi.l<? super com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask.OptionsBuilder, kotlin.Unit> r4) {
                    r0 = this;
                    java.lang.String r0 = "placement"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "serviceType"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "bagService"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r0 = "block"
                    kotlin.jvm.internal.l.g(r4, r0)
                    com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$OptionsBuilder r0 = new com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$OptionsBuilder
                    r0.<init>(r1, r2, r3)
                    r4.invoke(r0)
                    com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$Options r0 = r0.build()
                    return r0
            }
        }

        static {
                com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$Options$Companion r0 = new com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$Options$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask.Options.Companion = r0
                return
        }

        public Options(com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions r2) {
                r1 = this;
                java.lang.String r0 = "internal"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.internal = r2
                return
        }

        public final com.apple.mediaservices.amskit.accounts.AccountIdentity getAccountIdentity() {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions r1 = r1.internal
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1 = r1.getAccountIdentity()
                if (r1 == 0) goto Le
                com.apple.mediaservices.amskit.accounts.AccountIdentity r0 = new com.apple.mediaservices.amskit.accounts.AccountIdentity
                r0.<init>(r1)
                return r0
            Le:
                r1 = 0
                return r1
        }

        public final com.apple.mediaservices.amskit.bag.BagService getBagService() {
                r2 = this;
                com.apple.mediaservices.amskit.bag.BagServiceImpl r0 = new com.apple.mediaservices.amskit.bag.BagServiceImpl
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions r2 = r2.internal
                com.apple.mediaservices.amskit.bindings.BagService r2 = r2.getBagService()
                java.lang.String r1 = "getBagService(...)"
                kotlin.jvm.internal.l.f(r2, r1)
                r0.<init>(r2)
                return r0
        }

        public final java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> getContext() {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions r1 = r1.internal
                com.apple.mediaservices.amskit.bindings.QueryParams r1 = r1.getContext()
                java.lang.String r0 = "getContext(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                java.util.List r1 = p042bi.v.M0(r1)
                return r1
        }

        public final boolean getHydrateRelatedContent() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions r0 = r0.internal
                boolean r0 = r0.getHydrateRelatedContent()
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions getInternal$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions r0 = r0.internal
                return r0
        }

        public final java.lang.String getOfferHints() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions r0 = r0.internal
                org.bytedeco.javacpp.BytePointer r0 = r0.getOfferHints()
                java.lang.String r0 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
                return r0
        }

        public final java.lang.String getPlacement() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions r0 = r0.internal
                org.bytedeco.javacpp.BytePointer r0 = r0.getPlacement()
                java.lang.String r0 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
                return r0
        }

        public final java.lang.String getPlatform() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions r0 = r0.internal
                java.lang.String r0 = r0.getPlatform()
                return r0
        }

        public final java.lang.String getServiceType() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions r0 = r0.internal
                org.bytedeco.javacpp.BytePointer r0 = r0.getServiceType()
                java.lang.String r0 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0006\u0010*\u001a\u00020+R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR(\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014RH\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00160\u00152\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00160\u00158F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\"\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010'\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&¨\u0006,"}, d2 = {"Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$OptionsBuilder;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptionsBuilder;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptionsBuilder;)V", "placement", "", "serviceType", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/BagService;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptionsBuilder;", "value", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "accountIdentity", "getAccountIdentity", "()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "setAccountIdentity", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;)V", "", "Lkotlin/Pair;", "context", "getContext", "()Ljava/util/List;", "setContext", "(Ljava/util/List;)V", "", "hydrateRelatedContent", "getHydrateRelatedContent", "()Z", "setHydrateRelatedContent", "(Z)V", "offerHints", "getOfferHints", "()Ljava/lang/String;", "setOfferHints", "(Ljava/lang/String;)V", "platform", "getPlatform", "setPlatform", "build", "Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OptionsBuilder {
        private final com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptionsBuilder internal;

        public OptionsBuilder(com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptionsBuilder r2) {
                r1 = this;
                java.lang.String r0 = "internal"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.internal = r2
                return
        }

        public OptionsBuilder(java.lang.String r2, java.lang.String r3, com.apple.mediaservices.amskit.bag.BagService r4) {
                r1 = this;
                java.lang.String r0 = "placement"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "serviceType"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "bagService"
                kotlin.jvm.internal.l.g(r4, r0)
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptionsBuilder r0 = new com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptionsBuilder
                com.apple.mediaservices.amskit.bag.BagServiceImpl r4 = (com.apple.mediaservices.amskit.bag.BagServiceImpl) r4
                com.apple.mediaservices.amskit.bindings.BagService r4 = r4.getBag()
                r0.<init>(r2, r3, r4)
                r1.<init>(r0)
                return
        }

        public final com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask.Options build() {
                r2 = this;
                com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$Options r0 = new com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$Options
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptionsBuilder r2 = r2.internal
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions r2 = r2.build()
                java.lang.String r1 = "build(...)"
                kotlin.jvm.internal.l.f(r2, r1)
                r0.<init>(r2)
                return r0
        }

        public final com.apple.mediaservices.amskit.accounts.AccountIdentity getAccountIdentity() {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptionsBuilder r1 = r1.internal
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions r1 = r1.peek()
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1 = r1.getAccountIdentity()
                if (r1 == 0) goto L12
                com.apple.mediaservices.amskit.accounts.AccountIdentity r0 = new com.apple.mediaservices.amskit.accounts.AccountIdentity
                r0.<init>(r1)
                return r0
            L12:
                r1 = 0
                return r1
        }

        public final java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> getContext() {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptionsBuilder r1 = r1.internal
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions r1 = r1.peek()
                com.apple.mediaservices.amskit.bindings.QueryParams r1 = r1.getContext()
                java.lang.String r0 = "getContext(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                java.util.List r1 = p042bi.v.M0(r1)
                return r1
        }

        public final boolean getHydrateRelatedContent() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptionsBuilder r0 = r0.internal
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions r0 = r0.peek()
                boolean r0 = r0.getHydrateRelatedContent()
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptionsBuilder getInternal$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptionsBuilder r0 = r0.internal
                return r0
        }

        public final java.lang.String getOfferHints() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptionsBuilder r0 = r0.internal
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions r0 = r0.peek()
                org.bytedeco.javacpp.BytePointer r0 = r0.getOfferHints()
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

        public final java.lang.String getPlatform() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptionsBuilder r0 = r0.internal
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions r0 = r0.peek()
                java.lang.String r0 = r0.getPlatform()
                return r0
        }

        public final void setAccountIdentity(com.apple.mediaservices.amskit.accounts.AccountIdentity r2) {
                r1 = this;
                if (r2 == 0) goto L8
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r2 = r2.getNative$AMSKit_fullRelease()
                if (r2 != 0) goto L12
            L8:
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r2 = new com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl
                org.bytedeco.javacpp.Pointer r0 = new org.bytedeco.javacpp.Pointer
                r0.<init>()
                r2.<init>(r0)
            L12:
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptionsBuilder r1 = r1.internal
                r1.withAccountIdentity(r2)
                return
        }

        public final void setContext(java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.QueryParams$Companion r0 = com.apple.mediaservices.amskit.bindings.QueryParams.Companion
                com.apple.mediaservices.amskit.bindings.QueryParams r2 = r0.fromPairs(r2)
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptionsBuilder r1 = r1.internal
                r1.withContext(r2)
                return
        }

        public final void setHydrateRelatedContent(boolean r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptionsBuilder r0 = r0.internal
                r0.withHydrateRelatedContent(r1)
                return
        }

        public final void setOfferHints(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptionsBuilder r1 = r1.internal
                r1.withOfferHints(r2)
                return
        }

        public final void setPlatform(java.lang.String r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptionsBuilder r0 = r0.internal
                r0.withPlatform(r1)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$perform$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask", f = "FetchMarketingItemTask.kt", l = {23}, m = "perform")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.perform(r0, r0, r1)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask r0 = new com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask
            r0.<init>()
            com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask.INSTANCE = r0
            return
    }

    private FetchMarketingItemTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.Object perform(com.apple.mediaservices.amskit.AMSKit r5, com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask.Options r6, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.marketing.MarketingItem>> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$perform$1 r0 = (com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$perform$1 r0 = new com.apple.mediaservices.amskit.marketing.FetchMarketingItemTask$perform$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.result
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L48
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            com.apple.mediaservices.amskit.bindings.Session r4 = r5.getSessionOrThrow()
            com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskOptions r5 = r6.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.MarketingItemTask r4 = com.apple.mediaservices.amskit.bindings.FetchMarketingItemTaskBindings.perform(r4, r5)
            r0.label = r2
            r5 = 0
            java.lang.Object r4 = r4.await(r5, r0)
            if (r4 != r7) goto L48
            return r7
        L48:
            com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
            boolean r5 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r5 == 0) goto L65
            com.apple.mediaservices.amskit.bindings.Expected$Success r4 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r4
            java.lang.Object r4 = r4.getValue()
            com.apple.mediaservices.amskit.bindings.MarketingItem r4 = (com.apple.mediaservices.amskit.bindings.MarketingItem) r4
            com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.marketing.MarketingItem r6 = new com.apple.mediaservices.amskit.marketing.MarketingItem
            kotlin.jvm.internal.l.d(r4)
            r6.<init>(r4)
            com.apple.mediaservices.amskit.bindings.Expected r4 = r5.success(r6)
            return r4
        L65:
            boolean r5 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r5 == 0) goto L76
            com.apple.mediaservices.amskit.bindings.Expected$Failure r4 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r4
            com.apple.mediaservices.amskit.AMSException r4 = r4.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r4 = r5.failure(r4)
            return r4
        L76:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
    }
}
