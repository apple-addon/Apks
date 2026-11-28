package com.apple.mediaservices.amskit.authentication.basic;

import Fj.i;
import Fj.o;
import N5.b0;
import Nj.F;
import Nj.G;
import Nj.H;
import Nj.Y;
import Xj.b;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.authentication.AccountCredential;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.authentication.IInterruptHandler;
import com.apple.mediaservices.amskit.authentication.InterruptHandlerAdaptor;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bag.BagServiceImpl;
import com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptions;
import com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptionsBuilder;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap;
import com.apple.mediaservices.amskit.utils.BytePointerUtilsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p020ai.InterfaceC2824d;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import p150gi.e;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0087@¢\u0006\u0002\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Options", "OptionsBuilder", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommerceAuthenticateTask {
    public static final CommerceAuthenticateTask INSTANCE = new CommerceAuthenticateTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 /2\u00020\u0001:\u0001/B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR#\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\"\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010$\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b#\u0010!R\u0011\u0010&\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b%\u0010\u001aR\u0011\u0010*\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0013\u0010,\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b+\u0010!R\u0013\u0010.\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b-\u0010!¨\u00060"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;", "", "Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;", "internal", "LNj/G;", "handlerCoroutineScope", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;LNj/G;)V", "Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;", "LNj/G;", "getHandlerCoroutineScope$AMSKit_fullRelease", "()LNj/G;", "LFj/i;", "Lkotlin/Pair;", "", "getAdditionalHTTPHeaders", "()LFj/i;", "additionalHTTPHeaders", "Lcom/apple/mediaservices/amskit/bag/BagService;", "getBagService", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "", "getCanMakeAccountActive", "()Z", "canMakeAccountActive", "Lcom/apple/mediaservices/amskit/authentication/AccountCredential;", "getCredential", "()Lcom/apple/mediaservices/amskit/authentication/AccountCredential;", "credential", "getDebugReason", "()Ljava/lang/String;", "debugReason", "getUsername", "username", "getIgnoreAccountConversion", "ignoreAccountConversion", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "getType", "()Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "type", "getUserAgent", Event.USER_AGENT, "getUserAgentSuffix", "userAgentSuffix", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final G handlerCoroutineScope;
        private final CommerceAuthenticateTaskOptions internal;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0086\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "", "debugReason", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$OptionsBuilder;", "", "block", "Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;", "build", "(Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Loi/l;)Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }

            public final Options build(BagService bagService, String debugReason, l<? super OptionsBuilder, Unit> block) {
                kotlin.jvm.internal.l.g(bagService, "bagService");
                kotlin.jvm.internal.l.g(debugReason, "debugReason");
                kotlin.jvm.internal.l.g(block, "block");
                OptionsBuilder optionsBuilder = new OptionsBuilder(bagService, debugReason);
                block.invoke(optionsBuilder);
                return optionsBuilder.build();
            }

            private Companion() {
            }
        }

        public Options(CommerceAuthenticateTaskOptions internal, G handlerCoroutineScope) {
            kotlin.jvm.internal.l.g(internal, "internal");
            kotlin.jvm.internal.l.g(handlerCoroutineScope, "handlerCoroutineScope");
            this.internal = internal;
            this.handlerCoroutineScope = handlerCoroutineScope;
        }

        public final i<Pair<String, String>> getAdditionalHTTPHeaders() {
            return this.internal.getAdditionalHTTPHeaders().asSequence();
        }

        public final BagService getBagService() {
            com.apple.mediaservices.amskit.bindings.BagService bagService = this.internal.getBagService();
            kotlin.jvm.internal.l.f(bagService, "getBagService(...)");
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
        public final G getHandlerCoroutineScope() {
            return this.handlerCoroutineScope;
        }

        public final boolean getIgnoreAccountConversion() {
            return this.internal.getIgnoreAccountConversion();
        }

        /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
        public final CommerceAuthenticateTaskOptions getInternal() {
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

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.authentication.basic.CommerceAuthenticateTask$perform$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.authentication.basic.CommerceAuthenticateTask", f = "CommerceAuthenticateTask.kt", l = {BR.icon}, m = "perform")
    public static final class AnonymousClass1 extends c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommerceAuthenticateTask.this.perform(null, null, this);
        }
    }

    private CommerceAuthenticateTask() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AuthenticateResult perform$lambda$2(com.apple.mediaservices.amskit.bindings.AuthenticateResult authenticateResult) {
        kotlin.jvm.internal.l.d(authenticateResult);
        return new AuthenticateResult(authenticateResult);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC2824d
    public final Object perform(AMSKit aMSKit, Options options, Continuation<? super Expected<AuthenticateResult>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objE = anonymousClass1.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(objE);
            CommerceAuthenticateTask$perform$$inlined$launchWithCancellationListener$1 commerceAuthenticateTask$perform$$inlined$launchWithCancellationListener$1 = new CommerceAuthenticateTask$perform$$inlined$launchWithCancellationListener$1(null, aMSKit, options, options);
            anonymousClass1.label = 1;
            objE = H.e(commerceAuthenticateTask$perform$$inlined$launchWithCancellationListener$1, anonymousClass1);
            if (objE == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objE);
        }
        return ExpectedKt.map((Expected) objE, new o(8));
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\u00102\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010#\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u001e8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010)\u001a\u00020$2\u0006\u0010\u000f\u001a\u00020$8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010.\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00101\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u001e8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u0010 \"\u0004\b0\u0010\"R$\u00107\u001a\u0002022\u0006\u0010\u000f\u001a\u0002028G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010=\u001a\u0002082\u0006\u0010\u000f\u001a\u0002088G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010@\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b>\u0010+\"\u0004\b?\u0010-R(\u0010C\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bA\u0010+\"\u0004\bB\u0010-¨\u0006D"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$OptionsBuilder;", "", "Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptionsBuilder;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptionsBuilder;)V", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "", "debugReason", "(Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;)V", "Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;", "build", "()Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;", "key", "value", "", "withAdditionalHTTPHeader", "(Ljava/lang/String;Ljava/lang/String;)V", "LFj/i;", "Lkotlin/Pair;", "headers", "withAdditionalHTTPHeaders", "(LFj/i;)V", "Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptionsBuilder;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptionsBuilder;", "LNj/G;", "handlerCoroutineScope", "LNj/G;", "", "getCanMakeAccountActive", "()Z", "setCanMakeAccountActive", "(Z)V", "canMakeAccountActive", "Lcom/apple/mediaservices/amskit/authentication/AccountCredential;", "getCredential", "()Lcom/apple/mediaservices/amskit/authentication/AccountCredential;", "setCredential", "(Lcom/apple/mediaservices/amskit/authentication/AccountCredential;)V", "credential", "getUserName", "()Ljava/lang/String;", "setUserName", "(Ljava/lang/String;)V", "userName", "getIgnoreAccountConversion", "setIgnoreAccountConversion", "ignoreAccountConversion", "Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;", "getHandler", "()Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;", "setHandler", "(Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;)V", "handler", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "getType", "()Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "setType", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)V", "type", "getUserAgent", "setUserAgent", Event.USER_AGENT, "getUserAgentSuffix", "setUserAgentSuffix", "userAgentSuffix", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OptionsBuilder {
        private final G handlerCoroutineScope;
        private final CommerceAuthenticateTaskOptionsBuilder internal;

        public OptionsBuilder(CommerceAuthenticateTaskOptionsBuilder internal) {
            kotlin.jvm.internal.l.g(internal, "internal");
            this.internal = internal;
            Xj.c cVar = Y.f13596a;
            this.handlerCoroutineScope = H.a(b.f26480b.plus(new F("ExecuteHTTPRequestTask")));
        }

        public final Options build() {
            CommerceAuthenticateTaskOptions commerceAuthenticateTaskOptionsBuild = this.internal.build();
            kotlin.jvm.internal.l.f(commerceAuthenticateTaskOptionsBuild, "build(...)");
            return new Options(commerceAuthenticateTaskOptionsBuild, this.handlerCoroutineScope);
        }

        @InterfaceC2824d
        public final boolean getCanMakeAccountActive() {
            throw new p020ai.o();
        }

        @InterfaceC2824d
        public final AccountCredential getCredential() {
            throw new p020ai.o();
        }

        @InterfaceC2824d
        public final IInterruptHandler getHandler() {
            throw new p020ai.o();
        }

        @InterfaceC2824d
        public final boolean getIgnoreAccountConversion() {
            throw new p020ai.o();
        }

        /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
        public final CommerceAuthenticateTaskOptionsBuilder getInternal() {
            return this.internal;
        }

        @InterfaceC2824d
        public final AuthenticateRequest.Type getType() {
            throw new p020ai.o();
        }

        @InterfaceC2824d
        public final String getUserAgent() {
            throw new p020ai.o();
        }

        @InterfaceC2824d
        public final String getUserAgentSuffix() {
            throw new p020ai.o();
        }

        @InterfaceC2824d
        public final String getUserName() {
            throw new p020ai.o();
        }

        public final void setCanMakeAccountActive(boolean z10) {
            this.internal.withCanMakeAccountActive(z10);
        }

        public final void setCredential(AccountCredential value) {
            kotlin.jvm.internal.l.g(value, "value");
            this.internal.withCredential(value.getInternal());
        }

        public final void setHandler(IInterruptHandler value) throws Exception {
            kotlin.jvm.internal.l.g(value, "value");
            InterruptHandlerAdaptor interruptHandlerAdaptor = new InterruptHandlerAdaptor(this.handlerCoroutineScope, value);
            try {
                this.internal.withHandler(interruptHandlerAdaptor);
                interruptHandlerAdaptor.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    b0.b(interruptHandlerAdaptor, th2);
                    throw th3;
                }
            }
        }

        public final void setIgnoreAccountConversion(boolean z10) {
            this.internal.withIgnoreAccountConversion(z10);
        }

        public final void setType(AuthenticateRequest.Type value) {
            kotlin.jvm.internal.l.g(value, "value");
            this.internal.withType(value.getValue());
        }

        public final void setUserAgent(String str) {
            this.internal.withUserAgent(str);
        }

        public final void setUserAgentSuffix(String str) {
            this.internal.withUserAgentSuffix(str);
        }

        public final void setUserName(String value) {
            kotlin.jvm.internal.l.g(value, "value");
            this.internal.withUserName(value);
        }

        public final void withAdditionalHTTPHeader(String key, String value) {
            kotlin.jvm.internal.l.g(key, "key");
            kotlin.jvm.internal.l.g(value, "value");
            this.internal.withAdditionalHTTPHeader(key, value);
        }

        public final void withAdditionalHTTPHeaders(i<Pair<String, String>> headers) {
            kotlin.jvm.internal.l.g(headers, "headers");
            this.internal.withAdditionalHTTPHeaders(IHTTPHeaderMap.INSTANCE.fromSequence$AMSKit_fullRelease(headers));
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public OptionsBuilder(BagService bagService, String debugReason) {
            this(new CommerceAuthenticateTaskOptionsBuilder(((BagServiceImpl) bagService).getBag(), debugReason));
            kotlin.jvm.internal.l.g(bagService, "bagService");
            kotlin.jvm.internal.l.g(debugReason, "debugReason");
        }
    }
}
