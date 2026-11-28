package com.apple.mediaservices.amskit.mediaapi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\n¢\u0006\u0004\b\b\u0010\u000bJ\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService;", "", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "provider", "Lcom/apple/mediaservices/amskit/bindings/MediaTokenProvider;", "bag", "Lcom/apple/mediaservices/amskit/bindings/BagService;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bindings/MediaTokenProvider;Lcom/apple/mediaservices/amskit/bindings/BagService;)V", "Lcom/apple/mediaservices/amskit/bag/BagService;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;)V", "load", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;", "options", "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;", "(Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "OptionsBuilder", "Options", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaTokenService {
    private final com.apple.mediaservices.amskit.AMSKit amsKit;
    private final com.apple.mediaservices.amskit.bindings.BagService bag;
    private final com.apple.mediaservices.amskit.bindings.MediaTokenProvider provider;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR#\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\r8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;", "", "native", "Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptions;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptions;)V", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptions;", "forceRefresh", "", "getForceRefresh", "()Z", "additionalQueryParams", "", "Lkotlin/Pair;", "", "getAdditionalQueryParams", "()Ljava/lang/Iterable;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options {
        public static final com.apple.mediaservices.amskit.mediaapi.MediaTokenService.Options.Companion Companion = null;

        /* JADX INFO: renamed from: native, reason: not valid java name */
        private final com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptions f9native;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;", "invoke", "()Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;", "", "block", "build", "(Loi/l;)Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amskit.mediaapi.MediaTokenService.OptionsBuilder r0) {
                    kotlin.Unit r0 = invoke$lambda$0(r0)
                    return r0
            }

            private static final kotlin.Unit invoke$lambda$0(com.apple.mediaservices.amskit.mediaapi.MediaTokenService.OptionsBuilder r1) {
                    java.lang.String r0 = "$this$build"
                    kotlin.jvm.internal.l.g(r1, r0)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }

            public final com.apple.mediaservices.amskit.mediaapi.MediaTokenService.Options build(p308oi.l<? super com.apple.mediaservices.amskit.mediaapi.MediaTokenService.OptionsBuilder, kotlin.Unit> r1) {
                    r0 = this;
                    java.lang.String r0 = "block"
                    kotlin.jvm.internal.l.g(r1, r0)
                    com.apple.mediaservices.amskit.mediaapi.MediaTokenService$OptionsBuilder r0 = new com.apple.mediaservices.amskit.mediaapi.MediaTokenService$OptionsBuilder
                    r0.<init>()
                    r1.invoke(r0)
                    com.apple.mediaservices.amskit.mediaapi.MediaTokenService$Options r0 = r0.build()
                    return r0
            }

            public final com.apple.mediaservices.amskit.mediaapi.MediaTokenService.Options invoke() {
                    r2 = this;
                    Aa.g r0 = new Aa.g
                    r1 = 5
                    r0.<init>(r1)
                    com.apple.mediaservices.amskit.mediaapi.MediaTokenService$Options r2 = r2.build(r0)
                    return r2
            }
        }

        static {
                com.apple.mediaservices.amskit.mediaapi.MediaTokenService$Options$Companion r0 = new com.apple.mediaservices.amskit.mediaapi.MediaTokenService$Options$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.mediaapi.MediaTokenService.Options.Companion = r0
                return
        }

        public Options(com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptions r2) {
                r1 = this;
                java.lang.String r0 = "native"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f9native = r2
                return
        }

        public final java.lang.Iterable<kotlin.Pair<java.lang.String, java.lang.String>> getAdditionalQueryParams() {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptions r1 = r1.f9native
                com.apple.mediaservices.amskit.bindings.QueryParams r1 = r1.getAdditionalQueryParams()
                java.lang.String r0 = "getAdditionalQueryParams(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final boolean getForceRefresh() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptions r0 = r0.f9native
                boolean r0 = r0.getForceRefresh()
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptions getNative$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptions r0 = r0.f9native
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\b\u0010\u0016\u001a\u00020\u0017H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RH\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b2\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00108G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;", "", "nativeOptionsBuilder", "Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;)V", "()V", "value", "", "Lkotlin/Pair;", "", "additionalQueryParams", "getAdditionalQueryParams", "()Ljava/util/List;", "setAdditionalQueryParams", "(Ljava/util/List;)V", "", "forceRefresh", "getForceRefresh", "()Z", "setForceRefresh", "(Z)V", "build", "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OptionsBuilder {
        private final com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder nativeOptionsBuilder;

        public OptionsBuilder() {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder r0 = new com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder
                r0.<init>()
                r1.<init>(r0)
                return
        }

        private OptionsBuilder(com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder r1) {
                r0 = this;
                r0.<init>()
                r0.nativeOptionsBuilder = r1
                return
        }

        public final com.apple.mediaservices.amskit.mediaapi.MediaTokenService.Options build() {
                r2 = this;
                com.apple.mediaservices.amskit.mediaapi.MediaTokenService$Options r0 = new com.apple.mediaservices.amskit.mediaapi.MediaTokenService$Options
                com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder r2 = r2.nativeOptionsBuilder
                com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptions r2 = r2.build()
                java.lang.String r1 = "build(...)"
                kotlin.jvm.internal.l.f(r2, r1)
                r0.<init>(r2)
                return r0
        }

        @p020ai.InterfaceC2824d
        public final java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> getAdditionalQueryParams() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final boolean getForceRefresh() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        public final void setAdditionalQueryParams(java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder r1 = r1.nativeOptionsBuilder
                com.apple.mediaservices.amskit.bindings.QueryParams$Companion r0 = com.apple.mediaservices.amskit.bindings.QueryParams.Companion
                com.apple.mediaservices.amskit.bindings.QueryParams r2 = r0.fromPairs(r2)
                r1.withAdditionalQueryParams(r2)
                return
        }

        public final void setForceRefresh(boolean r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder r0 = r0.nativeOptionsBuilder
                r0.withForceRefresh(r1)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.mediaapi.MediaTokenService$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.mediaapi.MediaTokenService", f = "MediaTokenService.kt", l = {35, 47, 48}, m = "load")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.mediaapi.MediaTokenService this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.mediaapi.MediaTokenService r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.mediaapi.MediaTokenService.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amskit.mediaapi.MediaTokenService r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.load(r0, r1)
                return r1
        }
    }

    public MediaTokenService(com.apple.mediaservices.amskit.AMSKit r3, com.apple.mediaservices.amskit.bag.BagService r4) {
            r2 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "bag"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.bindings.Session r0 = r3.getSessionOrThrow()
            com.apple.mediaservices.amskit.bag.BagServiceImpl r4 = (com.apple.mediaservices.amskit.bag.BagServiceImpl) r4
            com.apple.mediaservices.amskit.bindings.BagService r1 = r4.getBag()
            com.apple.mediaservices.amskit.bindings.MediaTokenProvider r0 = com.apple.mediaservices.amskit.bindings.CachedTokenProvider.make(r0, r1)
            java.lang.String r1 = "make(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.mediaservices.amskit.bindings.BagService r4 = r4.getBag()
            r2.<init>(r3, r0, r4)
            return
    }

    private MediaTokenService(com.apple.mediaservices.amskit.AMSKit r1, com.apple.mediaservices.amskit.bindings.MediaTokenProvider r2, com.apple.mediaservices.amskit.bindings.BagService r3) {
            r0 = this;
            r0.<init>()
            r0.amsKit = r1
            r0.provider = r2
            r0.bag = r3
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.mediaapi.MediaToken a(com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties r0, com.apple.mediaservices.amskit.bindings.MediaToken r1) {
            com.apple.mediaservices.amskit.mediaapi.MediaToken r0 = load$lambda$0(r0, r1)
            return r0
    }

    public static /* synthetic */ java.lang.Object load$default(com.apple.mediaservices.amskit.mediaapi.MediaTokenService r0, com.apple.mediaservices.amskit.mediaapi.MediaTokenService.Options r1, kotlin.coroutines.Continuation r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto La
            com.apple.mediaservices.amskit.mediaapi.MediaTokenService$Options$Companion r1 = com.apple.mediaservices.amskit.mediaapi.MediaTokenService.Options.Companion
            com.apple.mediaservices.amskit.mediaapi.MediaTokenService$Options r1 = r1.invoke()
        La:
            java.lang.Object r0 = r0.load(r1, r2)
            return r0
    }

    private static final com.apple.mediaservices.amskit.mediaapi.MediaToken load$lambda$0(com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties r1, com.apple.mediaservices.amskit.bindings.MediaToken r2) {
            com.apple.mediaservices.amskit.mediaapi.MediaToken r0 = new com.apple.mediaservices.amskit.mediaapi.MediaToken
            kotlin.jvm.internal.l.d(r2)
            kotlin.jvm.internal.l.d(r1)
            r0.<init>(r2, r1)
            return r0
    }

    public final java.lang.Object load(com.apple.mediaservices.amskit.mediaapi.MediaTokenService.Options r10, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.mediaapi.MediaToken>> r11) {
            r9 = this;
            boolean r0 = r11 instanceof com.apple.mediaservices.amskit.mediaapi.MediaTokenService.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r11
            com.apple.mediaservices.amskit.mediaapi.MediaTokenService$load$1 r0 = (com.apple.mediaservices.amskit.mediaapi.MediaTokenService.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.mediaapi.MediaTokenService$load$1 r0 = new com.apple.mediaservices.amskit.mediaapi.MediaTokenService$load$1
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L47
            if (r2 == r6) goto L3f
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L33
            java.lang.Object r9 = r0.L$0
            com.apple.mediaservices.amskit.bindings.Expected r9 = (com.apple.mediaservices.amskit.bindings.Expected) r9
            p020ai.r.b(r11)
            goto Lbd
        L33:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3b:
            p020ai.r.b(r11)
            goto La8
        L3f:
            java.lang.Object r10 = r0.L$0
            com.apple.mediaservices.amskit.mediaapi.MediaTokenService$Options r10 = (com.apple.mediaservices.amskit.mediaapi.MediaTokenService.Options) r10
            p020ai.r.b(r11)
            goto L6b
        L47:
            p020ai.r.b(r11)
            com.apple.mediaservices.amskit.accounts.AccountProvider r11 = new com.apple.mediaservices.amskit.accounts.AccountProvider
            com.apple.mediaservices.amskit.AMSKit r2 = r9.amsKit
            r11.<init>(r2)
            com.apple.mediaservices.amskit.AMSKit r2 = r9.amsKit
            com.apple.mediaservices.amskit.AndroidBundleInfo r2 = r2.getBundleInfo()
            java.lang.String r2 = r2.getIdentifier()
            java.lang.String r7 = "getIdentifier(...)"
            kotlin.jvm.internal.l.f(r2, r7)
            r0.L$0 = r10
            r0.label = r6
            java.lang.Object r11 = r11.getLocalMediaAccount(r2, r0)
            if (r11 != r1) goto L6b
            goto Lbb
        L6b:
            com.apple.mediaservices.amskit.bindings.Expected r11 = (com.apple.mediaservices.amskit.bindings.Expected) r11
            java.lang.Object r11 = r11.getOrNull()
            com.apple.mediaservices.amskit.accounts.MediaAccount r11 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r11
            if (r11 != 0) goto L8d
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.noAccount
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Accounts
            r5 = 0
            r6 = 0
            java.lang.String r3 = "no account found"
            r4 = 0
            r7 = 56
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r0)
            return r9
        L8d:
            com.apple.mediaservices.amskit.bindings.MediaTokenProvider r2 = r9.provider
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r11 = r11.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptions r10 = r10.getNative$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.MediaTokenTask r10 = r2.load(r11, r10)
            com.apple.mediaservices.amskit.bindings.MediaTokenProvider r11 = r9.provider
            r0.L$0 = r3
            r0.label = r5
            java.lang.Object r11 = r10.await(r11, r0)
            if (r11 != r1) goto La8
            goto Lbb
        La8:
            r10 = r11
            com.apple.mediaservices.amskit.bindings.Expected r10 = (com.apple.mediaservices.amskit.bindings.Expected) r10
            com.apple.mediaservices.amskit.bindings.BagService r9 = r9.bag
            com.apple.mediaservices.amskit.bindings.MediaTokenRefreshPropertiesGuaranteedTask r9 = com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties.make(r9)
            r0.L$0 = r10
            r0.label = r4
            java.lang.Object r11 = r9.await(r3, r0)
            if (r11 != r1) goto Lbc
        Lbb:
            return r1
        Lbc:
            r9 = r10
        Lbd:
            com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties r11 = (com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties) r11
            Sb.j0 r10 = new Sb.j0
            r0 = 6
            r10.<init>(r11, r0)
            com.apple.mediaservices.amskit.bindings.Expected r9 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r9, r10)
            return r9
    }
}
