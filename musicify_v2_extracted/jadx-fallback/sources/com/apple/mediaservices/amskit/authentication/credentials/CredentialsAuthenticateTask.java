package com.apple.mediaservices.amskit.authentication.credentials;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0087@¢\u0006\u0002\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Options", "OptionsBuilder", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CredentialsAuthenticateTask {
    public static final com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 32\u00020\u0001:\u00013B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR#\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010#\u001a\u0004\u0018\u00010 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010&\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0011\u0010(\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b'\u0010%R\u0011\u0010*\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b)\u0010\u001eR\u0011\u0010.\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0013\u00100\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b/\u0010%R\u0013\u00102\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b1\u0010%¨\u00064"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;", "", "Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptions;", "internal", "LNj/G;", "handlerCoroutineScope", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptions;LNj/G;)V", "Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptions;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptions;", "LNj/G;", "getHandlerCoroutineScope$AMSKit_fullRelease", "()LNj/G;", "LFj/i;", "Lkotlin/Pair;", "", "getAdditionalHTTPHeaders", "()LFj/i;", "additionalHTTPHeaders", "Lcom/apple/mediaservices/amskit/bag/BagService;", "getBagService", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "getIdMSBagService", "()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "", "getCanMakeAccountActive", "()Z", "canMakeAccountActive", "Lcom/apple/mediaservices/amskit/authentication/AccountCredential;", "getCredential", "()Lcom/apple/mediaservices/amskit/authentication/AccountCredential;", "credential", "getDebugReason", "()Ljava/lang/String;", "debugReason", "getUsername", "username", "getIgnoreAccountConversion", "ignoreAccountConversion", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "getType", "()Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "type", "getUserAgent", "userAgent", "getUserAgentSuffix", "userAgentSuffix", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options {
        public static final com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask.Options.Companion Companion = null;
        private final Nj.G handlerCoroutineScope;
        private final com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions internal;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "", "debugReason", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;", "", "block", "Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;", "build", "(Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Loi/l;)Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask.Options build(com.apple.mediaservices.amskit.idms.IdMSBagService r1, com.apple.mediaservices.amskit.bag.BagService r2, java.lang.String r3, p308oi.l<? super com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask.OptionsBuilder, kotlin.Unit> r4) {
                    r0 = this;
                    java.lang.String r0 = "idMSBagService"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "bagService"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "debugReason"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r0 = "block"
                    kotlin.jvm.internal.l.g(r4, r0)
                    com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$OptionsBuilder r0 = new com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$OptionsBuilder
                    r0.<init>(r1, r2, r3)
                    r4.invoke(r0)
                    com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$Options r0 = r0.build()
                    return r0
            }
        }

        static {
                com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$Options$Companion r0 = new com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$Options$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask.Options.Companion = r0
                return
        }

        public Options(com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions r2, Nj.G r3) {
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

        public final Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> getAdditionalHTTPHeaders() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions r0 = r0.internal
                com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r0 = r0.getAdditionalHTTPHeaders()
                Fj.i r0 = r0.asSequence()
                return r0
        }

        public final com.apple.mediaservices.amskit.bag.BagService getBagService() {
                r2 = this;
                com.apple.mediaservices.amskit.bag.BagServiceImpl r0 = new com.apple.mediaservices.amskit.bag.BagServiceImpl
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions r2 = r2.internal
                com.apple.mediaservices.amskit.bindings.BagService r2 = r2.getBagService()
                java.lang.String r1 = "getBagService(...)"
                kotlin.jvm.internal.l.f(r2, r1)
                r0.<init>(r2)
                return r0
        }

        public final boolean getCanMakeAccountActive() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions r0 = r0.internal
                boolean r0 = r0.getCanMakeAccountActive()
                return r0
        }

        public final com.apple.mediaservices.amskit.authentication.AccountCredential getCredential() {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions r1 = r1.internal
                com.apple.mediaservices.amskit.bindings.AccountCredential r1 = r1.getCredential()
                if (r1 == 0) goto Le
                com.apple.mediaservices.amskit.authentication.AccountCredential r0 = new com.apple.mediaservices.amskit.authentication.AccountCredential
                r0.<init>(r1)
                return r0
            Le:
                r1 = 0
                return r1
        }

        public final java.lang.String getDebugReason() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions r0 = r0.internal
                org.bytedeco.javacpp.BytePointer r0 = r0.getDebugReason()
                java.lang.String r0 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
                return r0
        }

        public final Nj.G getHandlerCoroutineScope$AMSKit_fullRelease() {
                r0 = this;
                Nj.G r0 = r0.handlerCoroutineScope
                return r0
        }

        public final com.apple.mediaservices.amskit.idms.IdMSBagService getIdMSBagService() {
                r2 = this;
                com.apple.mediaservices.amskit.idms.IdMSBagService r0 = new com.apple.mediaservices.amskit.idms.IdMSBagService
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions r2 = r2.internal
                com.apple.mediaservices.amskit.bindings.IdMSBagService r2 = r2.getIdMSBagService()
                java.lang.String r1 = "getIdMSBagService(...)"
                kotlin.jvm.internal.l.f(r2, r1)
                r0.<init>(r2)
                return r0
        }

        public final boolean getIgnoreAccountConversion() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions r0 = r0.internal
                boolean r0 = r0.getIgnoreAccountConversion()
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions getInternal$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions r0 = r0.internal
                return r0
        }

        public final com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type getType() {
                r1 = this;
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type$Companion r0 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.Companion
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions r1 = r1.internal
                byte r1 = r1.getType()
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r1 = r0.fromByte$AMSKit_fullRelease(r1)
                return r1
        }

        public final java.lang.String getUserAgent() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions r0 = r0.internal
                java.lang.String r0 = r0.getUserAgent()
                return r0
        }

        public final java.lang.String getUserAgentSuffix() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions r0 = r0.internal
                java.lang.String r0 = r0.getUserAgentSuffix()
                return r0
        }

        public final java.lang.String getUsername() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions r0 = r0.internal
                org.bytedeco.javacpp.BytePointer r0 = r0.getUserName()
                java.lang.String r0 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0018\u001a\u00020\u00122\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00160\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010(\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020#8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010.\u001a\u00020)2\u0006\u0010\u0011\u001a\u00020)8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00102\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u0010\u001cR$\u00105\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020#8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u0010%\"\u0004\b4\u0010'R$\u0010;\u001a\u0002062\u0006\u0010\u0011\u001a\u0002068G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010A\u001a\u00020<2\u0006\u0010\u0011\u001a\u00020<8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R(\u0010D\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bB\u00100\"\u0004\bC\u0010\u001cR(\u0010G\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u00100\"\u0004\bF\u0010\u001c¨\u0006H"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;", "", "Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;)V", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "", "debugReason", "(Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;)V", "Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;", "build", "()Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;", "key", "value", "", "withAdditionalHTTPHeader", "(Ljava/lang/String;Ljava/lang/String;)V", "LFj/i;", "Lkotlin/Pair;", "headers", "withAdditionalHTTPHeaders", "(LFj/i;)V", "a", "withAOverride", "(Ljava/lang/String;)V", "Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;", "LNj/G;", "handlerCoroutineScope", "LNj/G;", "", "getCanMakeAccountActive", "()Z", "setCanMakeAccountActive", "(Z)V", "canMakeAccountActive", "Lcom/apple/mediaservices/amskit/authentication/AccountCredential;", "getCredential", "()Lcom/apple/mediaservices/amskit/authentication/AccountCredential;", "setCredential", "(Lcom/apple/mediaservices/amskit/authentication/AccountCredential;)V", "credential", "getUserName", "()Ljava/lang/String;", "setUserName", "userName", "getIgnoreAccountConversion", "setIgnoreAccountConversion", "ignoreAccountConversion", "Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;", "getHandler", "()Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;", "setHandler", "(Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;)V", "handler", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "getType", "()Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "setType", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)V", "type", "getUserAgent", "setUserAgent", "userAgent", "getUserAgentSuffix", "setUserAgentSuffix", "userAgentSuffix", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OptionsBuilder {
        private final Nj.G handlerCoroutineScope;
        private final com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder internal;

        public OptionsBuilder(com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder r3) {
                r2 = this;
                java.lang.String r0 = "internal"
                kotlin.jvm.internal.l.g(r3, r0)
                r2.<init>()
                r2.internal = r3
                Xj.c r3 = Nj.Y.f13596a
                Xj.b r3 = Xj.b.f26480b
                Nj.F r0 = new Nj.F
                java.lang.String r1 = "CredentialsAuthenticateTask"
                r0.<init>(r1)
                ei.e r3 = r3.plus(r0)
                Uj.d r3 = Nj.H.a(r3)
                r2.handlerCoroutineScope = r3
                return
        }

        public OptionsBuilder(com.apple.mediaservices.amskit.idms.IdMSBagService r2, com.apple.mediaservices.amskit.bag.BagService r3, java.lang.String r4) {
                r1 = this;
                java.lang.String r0 = "idMSBagService"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "bagService"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "debugReason"
                kotlin.jvm.internal.l.g(r4, r0)
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder r0 = new com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder
                com.apple.mediaservices.amskit.bindings.IdMSBagService r2 = r2.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bag.BagServiceImpl r3 = (com.apple.mediaservices.amskit.bag.BagServiceImpl) r3
                com.apple.mediaservices.amskit.bindings.BagService r3 = r3.getBag()
                r0.<init>(r2, r3, r4)
                r1.<init>(r0)
                return
        }

        public final com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask.Options build() {
                r3 = this;
                com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$Options r0 = new com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$Options
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder r1 = r3.internal
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions r1 = r1.build()
                java.lang.String r2 = "build(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                Nj.G r3 = r3.handlerCoroutineScope
                r0.<init>(r1, r3)
                return r0
        }

        @p020ai.InterfaceC2824d
        public final boolean getCanMakeAccountActive() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.authentication.AccountCredential getCredential() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.authentication.IInterruptHandler getHandler() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final boolean getIgnoreAccountConversion() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        public final com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder getInternal$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder r0 = r0.internal
                return r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type getType() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getUserAgent() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getUserAgentSuffix() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getUserName() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        public final void setCanMakeAccountActive(boolean r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder r0 = r0.internal
                r0.withCanMakeAccountActive(r1)
                return
        }

        public final void setCredential(com.apple.mediaservices.amskit.authentication.AccountCredential r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder r1 = r1.internal
                com.apple.mediaservices.amskit.bindings.AccountCredential r2 = r2.getInternal$AMSKit_fullRelease()
                r1.withCredential(r2)
                return
        }

        public final void setHandler(com.apple.mediaservices.amskit.authentication.IInterruptHandler r3) {
                r2 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.mediaservices.amskit.authentication.InterruptHandlerAdaptor r0 = new com.apple.mediaservices.amskit.authentication.InterruptHandlerAdaptor
                Nj.G r1 = r2.handlerCoroutineScope
                r0.<init>(r1, r3)
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder r2 = r2.internal     // Catch: java.lang.Throwable -> L15
                r2.withHandler(r0)     // Catch: java.lang.Throwable -> L15
                r0.close()
                return
            L15:
                r2 = move-exception
                throw r2     // Catch: java.lang.Throwable -> L17
            L17:
                r3 = move-exception
                N5.b0.b(r0, r2)
                throw r3
        }

        public final void setIgnoreAccountConversion(boolean r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder r0 = r0.internal
                r0.withIgnoreAccountConversion(r1)
                return
        }

        public final void setType(com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder r1 = r1.internal
                byte r2 = r2.getValue$AMSKit_fullRelease()
                r1.withType(r2)
                return
        }

        public final void setUserAgent(java.lang.String r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder r0 = r0.internal
                r0.withUserAgent(r1)
                return
        }

        public final void setUserAgentSuffix(java.lang.String r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder r0 = r0.internal
                r0.withUserAgentSuffix(r1)
                return
        }

        public final void setUserName(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder r1 = r1.internal
                r1.withUserName(r2)
                return
        }

        public final void withAOverride(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "a"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder r1 = r1.internal
                r1.withAOverride(r2)
                return
        }

        public final void withAdditionalHTTPHeader(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder r1 = r1.internal
                r1.withAdditionalHTTPHeader(r2, r3)
                return
        }

        public final void withAdditionalHTTPHeaders(Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> r2) {
                r1 = this;
                java.lang.String r0 = "headers"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder r1 = r1.internal
                com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion r0 = com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Companion
                com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r2 = r0.fromSequence$AMSKit_fullRelease(r2)
                r1.withAdditionalHTTPHeaders(r2)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$perform$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask", f = "CredentialsAuthenticateTask.kt", l = {205}, m = "perform")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.perform(r0, r0, r1)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask r0 = new com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask
            r0.<init>()
            com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask.INSTANCE = r0
            return
    }

    private CredentialsAuthenticateTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.authentication.AuthenticateResult a(com.apple.mediaservices.amskit.bindings.AuthenticateResult r0) {
            com.apple.mediaservices.amskit.authentication.AuthenticateResult r0 = perform$lambda$3(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.authentication.AuthenticateResult perform$lambda$3(com.apple.mediaservices.amskit.bindings.AuthenticateResult r1) {
            com.apple.mediaservices.amskit.authentication.AuthenticateResult r0 = new com.apple.mediaservices.amskit.authentication.AuthenticateResult
            kotlin.jvm.internal.l.d(r1)
            r0.<init>(r1)
            return r0
    }

    public final java.lang.Object perform(com.apple.mediaservices.amskit.AMSKit r5, com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask.Options r6, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.authentication.AuthenticateResult>> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$perform$1 r0 = (com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$perform$1 r0 = new com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$perform$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.result
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L41
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1 r4 = new com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1
            r1 = 0
            r4.<init>(r1, r5, r6, r6)
            r0.label = r2
            java.lang.Object r4 = Nj.H.e(r4, r0)
            if (r4 != r7) goto L41
            return r7
        L41:
            com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
            Vb.N r5 = new Vb.N
            r6 = 2
            r5.<init>(r6)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r4, r5)
            return r4
    }
}
