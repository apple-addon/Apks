package com.apple.mediaservices.amskit.authentication.credentials;

import ai.C8538o;
import ai.C8541r;
import ai.InterfaceC8527d;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.authentication.AccountCredential;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.authentication.IInterruptHandler;
import com.apple.mediaservices.amskit.authentication.InterruptHandlerAdaptor;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bag.BagServiceImpl;
import com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions;
import com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amskit.utils.BytePointerUtilsKt;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p128Fj.InterfaceC1460i;
import p279N5.C3874b0;
import p292Nj.C4050F;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p449Vb.C7109N;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0087@¢\u0006\u0002\u0010\u000b¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Options", "OptionsBuilder", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CredentialsAuthenticateTask {
    public static final CredentialsAuthenticateTask INSTANCE = new CredentialsAuthenticateTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 32\u00020\u0001:\u00013B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR#\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010#\u001a\u0004\u0018\u00010 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010&\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0011\u0010(\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b'\u0010%R\u0011\u0010*\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b)\u0010\u001eR\u0011\u0010.\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0013\u00100\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b/\u0010%R\u0013\u00102\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b1\u0010%¨\u00064"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;", "", "Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptions;", "internal", "LNj/G;", "handlerCoroutineScope", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptions;LNj/G;)V", "Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptions;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptions;", "LNj/G;", "getHandlerCoroutineScope$AMSKit_fullRelease", "()LNj/G;", "LFj/i;", "Lkotlin/Pair;", "", "getAdditionalHTTPHeaders", "()LFj/i;", "additionalHTTPHeaders", "Lcom/apple/mediaservices/amskit/bag/BagService;", "getBagService", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "getIdMSBagService", "()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "", "getCanMakeAccountActive", "()Z", "canMakeAccountActive", "Lcom/apple/mediaservices/amskit/authentication/AccountCredential;", "getCredential", "()Lcom/apple/mediaservices/amskit/authentication/AccountCredential;", "credential", "getDebugReason", "()Ljava/lang/String;", "debugReason", "getUsername", "username", "getIgnoreAccountConversion", "ignoreAccountConversion", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "getType", "()Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "type", "getUserAgent", Event.USER_AGENT, "getUserAgentSuffix", "userAgentSuffix", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Options {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final InterfaceC4052G handlerCoroutineScope;
        private final CredentialsAuthenticateTaskOptions internal;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "", "debugReason", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;", "", "block", "Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;", "build", "(Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Loi/l;)Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final Options build(IdMSBagService idMSBagService, BagService bagService, String debugReason, InterfaceC21233l<? super OptionsBuilder, Unit> block) {
                C19981l.m26525g(idMSBagService, "idMSBagService");
                C19981l.m26525g(bagService, "bagService");
                C19981l.m26525g(debugReason, "debugReason");
                C19981l.m26525g(block, "block");
                OptionsBuilder optionsBuilder = new OptionsBuilder(idMSBagService, bagService, debugReason);
                block.invoke(optionsBuilder);
                return optionsBuilder.build();
            }

            private Companion() {
            }
        }

        public Options(CredentialsAuthenticateTaskOptions internal, InterfaceC4052G handlerCoroutineScope) {
            C19981l.m26525g(internal, "internal");
            C19981l.m26525g(handlerCoroutineScope, "handlerCoroutineScope");
            this.internal = internal;
            this.handlerCoroutineScope = handlerCoroutineScope;
        }

        public final InterfaceC1460i<Pair<String, String>> getAdditionalHTTPHeaders() {
            return this.internal.getAdditionalHTTPHeaders().asSequence();
        }

        public final BagService getBagService() {
            com.apple.mediaservices.amskit.bindings.BagService bagService = this.internal.getBagService();
            C19981l.m26524f(bagService, "getBagService(...)");
            return new BagServiceImpl(bagService);
        }

        public final boolean getCanMakeAccountActive() {
            return this.internal.getCanMakeAccountActive();
        }

        public final AccountCredential getCredential() {
            com.apple.mediaservices.amskit.bindings.AccountCredential credential = this.internal.getCredential();
            if (credential != null) {
                return new AccountCredential(credential);
            }
            return null;
        }

        public final String getDebugReason() {
            return BytePointerUtilsKt.stringOrEmpty(this.internal.getDebugReason());
        }

        /* JADX INFO: renamed from: getHandlerCoroutineScope$AMSKit_fullRelease, reason: from getter */
        public final InterfaceC4052G getHandlerCoroutineScope() {
            return this.handlerCoroutineScope;
        }

        public final IdMSBagService getIdMSBagService() {
            com.apple.mediaservices.amskit.bindings.IdMSBagService idMSBagService = this.internal.getIdMSBagService();
            C19981l.m26524f(idMSBagService, "getIdMSBagService(...)");
            return new IdMSBagService(idMSBagService);
        }

        public final boolean getIgnoreAccountConversion() {
            return this.internal.getIgnoreAccountConversion();
        }

        /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
        public final CredentialsAuthenticateTaskOptions getInternal() {
            return this.internal;
        }

        public final AuthenticateRequest.Type getType() {
            return AuthenticateRequest.Type.INSTANCE.fromByte$AMSKit_fullRelease(this.internal.getType());
        }

        public final String getUserAgent() {
            return this.internal.getUserAgent();
        }

        public final String getUserAgentSuffix() {
            return this.internal.getUserAgentSuffix();
        }

        public final String getUsername() {
            return BytePointerUtilsKt.stringOrEmpty(this.internal.getUserName());
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$perform$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask", m24904f = "CredentialsAuthenticateTask.kt", m24905l = {C13449BR.isAddMusicMode}, m24906m = "perform")
    public static final class C157691 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C157691(Continuation<? super C157691> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CredentialsAuthenticateTask.this.perform(null, null, this);
        }
    }

    private CredentialsAuthenticateTask() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AuthenticateResult perform$lambda$3(com.apple.mediaservices.amskit.bindings.AuthenticateResult authenticateResult) {
        C19981l.m26522d(authenticateResult);
        return new AuthenticateResult(authenticateResult);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object perform(AMSKit aMSKit, Options options, Continuation<? super Expected<AuthenticateResult>> continuation) {
        C157691 c157691;
        if (continuation instanceof C157691) {
            c157691 = (C157691) continuation;
            int i10 = c157691.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157691.label = i10 - Integer.MIN_VALUE;
            } else {
                c157691 = new C157691(continuation);
            }
        } else {
            c157691 = new C157691(continuation);
        }
        Object objM6146e = c157691.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157691.label;
        if (i11 == 0) {
            C8541r.m11034b(objM6146e);
            C15768x1603d729 c15768x1603d729 = new C15768x1603d729(null, aMSKit, options, options);
            c157691.label = 1;
            objM6146e = C4054H.m6146e(c15768x1603d729, c157691);
            if (objM6146e == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM6146e);
        }
        return ExpectedKt.map((Expected) objM6146e, new C7109N(2));
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0018\u001a\u00020\u00122\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00160\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010(\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020#8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010.\u001a\u00020)2\u0006\u0010\u0011\u001a\u00020)8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00102\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u0010\u001cR$\u00105\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020#8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u0010%\"\u0004\b4\u0010'R$\u0010;\u001a\u0002062\u0006\u0010\u0011\u001a\u0002068G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010A\u001a\u00020<2\u0006\u0010\u0011\u001a\u00020<8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R(\u0010D\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bB\u00100\"\u0004\bC\u0010\u001cR(\u0010G\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u00100\"\u0004\bF\u0010\u001c¨\u0006H"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;", "", "Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;)V", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "", "debugReason", "(Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;)V", "Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;", "build", "()Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;", "key", "value", "", "withAdditionalHTTPHeader", "(Ljava/lang/String;Ljava/lang/String;)V", "LFj/i;", "Lkotlin/Pair;", "headers", "withAdditionalHTTPHeaders", "(LFj/i;)V", CarrierLinkQueryParameters.ADAM_ID, "withAOverride", "(Ljava/lang/String;)V", "Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;", "LNj/G;", "handlerCoroutineScope", "LNj/G;", "", "getCanMakeAccountActive", "()Z", "setCanMakeAccountActive", "(Z)V", "canMakeAccountActive", "Lcom/apple/mediaservices/amskit/authentication/AccountCredential;", "getCredential", "()Lcom/apple/mediaservices/amskit/authentication/AccountCredential;", "setCredential", "(Lcom/apple/mediaservices/amskit/authentication/AccountCredential;)V", "credential", "getUserName", "()Ljava/lang/String;", "setUserName", "userName", "getIgnoreAccountConversion", "setIgnoreAccountConversion", "ignoreAccountConversion", "Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;", "getHandler", "()Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;", "setHandler", "(Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;)V", "handler", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "getType", "()Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "setType", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)V", "type", "getUserAgent", "setUserAgent", Event.USER_AGENT, "getUserAgentSuffix", "setUserAgentSuffix", "userAgentSuffix", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class OptionsBuilder {
        private final InterfaceC4052G handlerCoroutineScope;
        private final CredentialsAuthenticateTaskOptionsBuilder internal;

        public OptionsBuilder(CredentialsAuthenticateTaskOptionsBuilder internal) {
            C19981l.m26525g(internal, "internal");
            this.internal = internal;
            C7858c c7858c = C4087Y.f13770a;
            this.handlerCoroutineScope = C4054H.m6142a(ExecutorC7857b.f26834b.plus(new C4050F("CredentialsAuthenticateTask")));
        }

        public final Options build() {
            CredentialsAuthenticateTaskOptions credentialsAuthenticateTaskOptionsBuild = this.internal.build();
            C19981l.m26524f(credentialsAuthenticateTaskOptionsBuild, "build(...)");
            return new Options(credentialsAuthenticateTaskOptionsBuild, this.handlerCoroutineScope);
        }

        @InterfaceC8527d
        public final boolean getCanMakeAccountActive() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final AccountCredential getCredential() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final IInterruptHandler getHandler() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final boolean getIgnoreAccountConversion() {
            throw new C8538o();
        }

        /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
        public final CredentialsAuthenticateTaskOptionsBuilder getInternal() {
            return this.internal;
        }

        @InterfaceC8527d
        public final AuthenticateRequest.Type getType() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final String getUserAgent() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final String getUserAgentSuffix() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final String getUserName() {
            throw new C8538o();
        }

        public final void setCanMakeAccountActive(boolean z10) {
            this.internal.withCanMakeAccountActive(z10);
        }

        public final void setCredential(AccountCredential value) {
            C19981l.m26525g(value, "value");
            this.internal.withCredential(value.getInternal());
        }

        public final void setHandler(IInterruptHandler value) {
            C19981l.m26525g(value, "value");
            InterruptHandlerAdaptor interruptHandlerAdaptor = new InterruptHandlerAdaptor(this.handlerCoroutineScope, value);
            try {
                this.internal.withHandler(interruptHandlerAdaptor);
                interruptHandlerAdaptor.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C3874b0.m5957b(interruptHandlerAdaptor, th2);
                    throw th3;
                }
            }
        }

        public final void setIgnoreAccountConversion(boolean z10) {
            this.internal.withIgnoreAccountConversion(z10);
        }

        public final void setType(AuthenticateRequest.Type value) {
            C19981l.m26525g(value, "value");
            this.internal.withType(value.getValue());
        }

        public final void setUserAgent(String str) {
            this.internal.withUserAgent(str);
        }

        public final void setUserAgentSuffix(String str) {
            this.internal.withUserAgentSuffix(str);
        }

        public final void setUserName(String value) {
            C19981l.m26525g(value, "value");
            this.internal.withUserName(value);
        }

        public final void withAOverride(String a10) {
            C19981l.m26525g(a10, "a");
            this.internal.withAOverride(a10);
        }

        public final void withAdditionalHTTPHeader(String key, String value) {
            C19981l.m26525g(key, "key");
            C19981l.m26525g(value, "value");
            this.internal.withAdditionalHTTPHeader(key, value);
        }

        public final void withAdditionalHTTPHeaders(InterfaceC1460i<Pair<String, String>> headers) {
            C19981l.m26525g(headers, "headers");
            this.internal.withAdditionalHTTPHeaders(IHTTPHeaderMap.INSTANCE.fromSequence$AMSKit_fullRelease(headers));
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public OptionsBuilder(IdMSBagService idMSBagService, BagService bagService, String debugReason) {
            this(new CredentialsAuthenticateTaskOptionsBuilder(idMSBagService.getInternal(), ((BagServiceImpl) bagService).getBag(), debugReason));
            C19981l.m26525g(idMSBagService, "idMSBagService");
            C19981l.m26525g(bagService, "bagService");
            C19981l.m26525g(debugReason, "debugReason");
        }
    }
}
