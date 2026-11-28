package com.apple.mediaservices.amskit.authentication.basic;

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
import com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptions;
import com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptionsBuilder;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap;
import com.apple.mediaservices.amskit.utils.BytePointerUtilsKt;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1466o;
import p128Fj.InterfaceC1460i;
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
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0087@¢\u0006\u0002\u0010\u000b¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Options", "OptionsBuilder", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CommerceAuthenticateTask {
    public static final CommerceAuthenticateTask INSTANCE = new CommerceAuthenticateTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 /2\u00020\u0001:\u0001/B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR#\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\"\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010$\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b#\u0010!R\u0011\u0010&\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b%\u0010\u001aR\u0011\u0010*\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0013\u0010,\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b+\u0010!R\u0013\u0010.\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b-\u0010!¨\u00060"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;", "", "Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;", "internal", "LNj/G;", "handlerCoroutineScope", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;LNj/G;)V", "Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;", "LNj/G;", "getHandlerCoroutineScope$AMSKit_fullRelease", "()LNj/G;", "LFj/i;", "Lkotlin/Pair;", "", "getAdditionalHTTPHeaders", "()LFj/i;", "additionalHTTPHeaders", "Lcom/apple/mediaservices/amskit/bag/BagService;", "getBagService", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "", "getCanMakeAccountActive", "()Z", "canMakeAccountActive", "Lcom/apple/mediaservices/amskit/authentication/AccountCredential;", "getCredential", "()Lcom/apple/mediaservices/amskit/authentication/AccountCredential;", "credential", "getDebugReason", "()Ljava/lang/String;", "debugReason", "getUsername", "username", "getIgnoreAccountConversion", "ignoreAccountConversion", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "getType", "()Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "type", "getUserAgent", Event.USER_AGENT, "getUserAgentSuffix", "userAgentSuffix", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Options {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final InterfaceC4052G handlerCoroutineScope;
        private final CommerceAuthenticateTaskOptions internal;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0086\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "", "debugReason", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$OptionsBuilder;", "", "block", "Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;", "build", "(Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Loi/l;)Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final Options build(BagService bagService, String debugReason, InterfaceC21233l<? super OptionsBuilder, Unit> block) {
                C19981l.m26525g(bagService, "bagService");
                C19981l.m26525g(debugReason, "debugReason");
                C19981l.m26525g(block, "block");
                OptionsBuilder optionsBuilder = new OptionsBuilder(bagService, debugReason);
                block.invoke(optionsBuilder);
                return optionsBuilder.build();
            }

            private Companion() {
            }
        }

        public Options(CommerceAuthenticateTaskOptions internal, InterfaceC4052G handlerCoroutineScope) {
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

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.authentication.basic.CommerceAuthenticateTask$perform$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.authentication.basic.CommerceAuthenticateTask", m24904f = "CommerceAuthenticateTask.kt", m24905l = {C13449BR.icon}, m24906m = "perform")
    public static final class C157661 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C157661(Continuation<? super C157661> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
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
        C19981l.m26522d(authenticateResult);
        return new AuthenticateResult(authenticateResult);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC8527d
    public final Object perform(AMSKit aMSKit, Options options, Continuation<? super Expected<AuthenticateResult>> continuation) {
        C157661 c157661;
        if (continuation instanceof C157661) {
            c157661 = (C157661) continuation;
            int i10 = c157661.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157661.label = i10 - Integer.MIN_VALUE;
            } else {
                c157661 = new C157661(continuation);
            }
        } else {
            c157661 = new C157661(continuation);
        }
        Object objM6146e = c157661.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157661.label;
        if (i11 == 0) {
            C8541r.m11034b(objM6146e);
            C15765x51d05788 c15765x51d05788 = new C15765x51d05788(null, aMSKit, options, options);
            c157661.label = 1;
            objM6146e = C4054H.m6146e(c15765x51d05788, c157661);
            if (objM6146e == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM6146e);
        }
        return ExpectedKt.map((Expected) objM6146e, new C1466o(8));
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\u00102\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010#\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u001e8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010)\u001a\u00020$2\u0006\u0010\u000f\u001a\u00020$8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010.\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00101\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u001e8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u0010 \"\u0004\b0\u0010\"R$\u00107\u001a\u0002022\u0006\u0010\u000f\u001a\u0002028G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010=\u001a\u0002082\u0006\u0010\u000f\u001a\u0002088G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010@\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b>\u0010+\"\u0004\b?\u0010-R(\u0010C\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bA\u0010+\"\u0004\bB\u0010-¨\u0006D"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$OptionsBuilder;", "", "Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptionsBuilder;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptionsBuilder;)V", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "", "debugReason", "(Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;)V", "Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;", "build", "()Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;", "key", "value", "", "withAdditionalHTTPHeader", "(Ljava/lang/String;Ljava/lang/String;)V", "LFj/i;", "Lkotlin/Pair;", "headers", "withAdditionalHTTPHeaders", "(LFj/i;)V", "Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptionsBuilder;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptionsBuilder;", "LNj/G;", "handlerCoroutineScope", "LNj/G;", "", "getCanMakeAccountActive", "()Z", "setCanMakeAccountActive", "(Z)V", "canMakeAccountActive", "Lcom/apple/mediaservices/amskit/authentication/AccountCredential;", "getCredential", "()Lcom/apple/mediaservices/amskit/authentication/AccountCredential;", "setCredential", "(Lcom/apple/mediaservices/amskit/authentication/AccountCredential;)V", "credential", "getUserName", "()Ljava/lang/String;", "setUserName", "(Ljava/lang/String;)V", "userName", "getIgnoreAccountConversion", "setIgnoreAccountConversion", "ignoreAccountConversion", "Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;", "getHandler", "()Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;", "setHandler", "(Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;)V", "handler", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "getType", "()Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "setType", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)V", "type", "getUserAgent", "setUserAgent", Event.USER_AGENT, "getUserAgentSuffix", "setUserAgentSuffix", "userAgentSuffix", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class OptionsBuilder {
        private final InterfaceC4052G handlerCoroutineScope;
        private final CommerceAuthenticateTaskOptionsBuilder internal;

        public OptionsBuilder(CommerceAuthenticateTaskOptionsBuilder internal) {
            C19981l.m26525g(internal, "internal");
            this.internal = internal;
            C7858c c7858c = C4087Y.f13770a;
            this.handlerCoroutineScope = C4054H.m6142a(ExecutorC7857b.f26834b.plus(new C4050F("ExecuteHTTPRequestTask")));
        }

        public final Options build() {
            CommerceAuthenticateTaskOptions commerceAuthenticateTaskOptionsBuild = this.internal.build();
            C19981l.m26524f(commerceAuthenticateTaskOptionsBuild, "build(...)");
            return new Options(commerceAuthenticateTaskOptionsBuild, this.handlerCoroutineScope);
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
        public final CommerceAuthenticateTaskOptionsBuilder getInternal() {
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

        public final void setHandler(IInterruptHandler value) throws Exception {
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
        public OptionsBuilder(BagService bagService, String debugReason) {
            this(new CommerceAuthenticateTaskOptionsBuilder(((BagServiceImpl) bagService).getBag(), debugReason));
            C19981l.m26525g(bagService, "bagService");
            C19981l.m26525g(debugReason, "debugReason");
        }
    }
}
