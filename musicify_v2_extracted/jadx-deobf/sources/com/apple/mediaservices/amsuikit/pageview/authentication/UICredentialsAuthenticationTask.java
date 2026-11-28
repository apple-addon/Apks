package com.apple.mediaservices.amsuikit.pageview.authentication;

import ai.C8537n;
import ai.C8541r;
import android.content.Context;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSExceptionKt;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.authentication.AccountCredential;
import com.apple.mediaservices.amskit.authentication.AuthContext;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.Platform;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0331q;
import p118F9.C1364j;
import p128Fj.C1455d;
import p128Fj.InterfaceC1460i;
import p150H.C1787a;
import p292Nj.InterfaceC4052G;
import p569bk.C10097i;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18808c;
import p660gk.C18818m;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u0083@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JD\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u0083@¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ:\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0087@¢\u0006\u0004\b\u001c\u0010\u000fJ&\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087@¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006 "}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;", "", "<init>", "()V", "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;", "options", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "type", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "", "onNeedPageView", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "performInternal", "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/AMSException;", "rootError", "", "shouldContinueToLoudAuth", "(Lcom/apple/mediaservices/amskit/AMSException;)Z", "", "ckToken", "performCredentialsAuthentication", "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Ljava/lang/String;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "account", "getCkToken", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "perform", "performNonInteractive", "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Options", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UICredentialsAuthenticationTask {
    public static final int $stable = 0;
    public static final UICredentialsAuthenticationTask INSTANCE = new UICredentialsAuthenticationTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AuthenticateRequest.Type.values().length];
            try {
                iArr[AuthenticateRequest.Type.Interactive.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AuthenticateRequest.Type.Silent.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AuthenticateRequest.Type.SilentPreferred.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$performCredentialsAuthentication$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask", m24904f = "UICredentialsAuthenticationTask.kt", m24905l = {C13449BR.hideSeparatorItemAtPosition}, m24906m = "performCredentialsAuthentication")
    public static final class C160051 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C160051(Continuation<? super C160051> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UICredentialsAuthenticationTask.this.performCredentialsAuthentication(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$performInternal$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask", m24904f = "UICredentialsAuthenticationTask.kt", m24905l = {87, 94, 100, 104, 120}, m24906m = "performInternal")
    public static final class C160061 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C160061(Continuation<? super C160061> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UICredentialsAuthenticationTask.this.performInternal(null, null, null, this);
        }
    }

    private UICredentialsAuthenticationTask() {
    }

    private final Expected<String> getCkToken(MediaAccount account) throws Exception {
        if (account == null) {
            return new Expected.Failure(getCkToken$lambda$9("Account is null", null));
        }
        if (account.getIsLocal()) {
            return new Expected.Failure(getCkToken$lambda$9("Account is local", null));
        }
        AMSAny property = account.getProperty(AccountProperties.ContinuationKeyToken);
        if (C19981l.m26521c(property, new AMSAny((Void) null))) {
            return new Expected.Failure(getCkToken$lambda$9("Account is missing continuation key", null));
        }
        try {
            AbstractC18803B abstractC18803BM25070l = C18818m.m25070l(AbstractC18808c.f60459d.m25054e(AMSAny.toJson$default(property, null, 1, null)));
            if (abstractC18803BM25070l.mo25049f()) {
                return new Expected.Success(abstractC18803BM25070l.mo25048d());
            }
            throw new IllegalArgumentException("ckToken is not a string");
        } catch (C10097i e10) {
            return new Expected.Failure(getCkToken$lambda$9("ck token json serialization failed", e10));
        } catch (IllegalArgumentException e11) {
            return new Expected.Failure(getCkToken$lambda$9("ck token json type is invalid", e11));
        }
    }

    private static final AMSException getCkToken$lambda$9(String msg, Throwable th2) {
        C19981l.m26525g(msg, "msg");
        return new AMSException(AMSException.ErrorCode.invalidArgument, AMSException.Category.Generic, msg, (String) null, th2, (AMSAnyMap) null, 40, (C19976g) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object performCredentialsAuthentication(Options options, String str, AuthenticateRequest.Type type, InterfaceC21233l<? super PageViewState, Unit> interfaceC21233l, Continuation<? super Expected<MediaAccount>> continuation) {
        C160051 c160051;
        if (continuation instanceof C160051) {
            c160051 = (C160051) continuation;
            int i10 = c160051.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c160051.label = i10 - Integer.MIN_VALUE;
            } else {
                c160051 = new C160051(continuation);
            }
        } else {
            c160051 = new C160051(continuation);
        }
        Object objPerform = c160051.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c160051.label;
        if (i11 == 0) {
            C8541r.m11034b(objPerform);
            if (options.getAccount() == null) {
                throw new IllegalArgumentException("account should never be null here");
            }
            CredentialsAuthenticateTask.Options.Companion companion = CredentialsAuthenticateTask.Options.INSTANCE;
            CredentialsAuthenticateTask.OptionsBuilder optionsBuilder = new CredentialsAuthenticateTask.OptionsBuilder(options.getIdMSBagService(), options.getBag(), "");
            optionsBuilder.setCanMakeAccountActive(true);
            optionsBuilder.setCredential(new AccountCredential(str, AccountCredential.Type.CKToken));
            optionsBuilder.setUserName(options.getAccount().getIdentity().getUsername());
            optionsBuilder.withAdditionalHTTPHeaders(options.getAdditionalHTTPHeaders());
            optionsBuilder.setUserAgent(options.getUserAgent());
            optionsBuilder.setUserAgentSuffix(options.getUserAgentSuffix());
            String overrideA = options.getOverrideA();
            if (overrideA != null) {
                optionsBuilder.withAOverride(overrideA);
            }
            if (interfaceC21233l != null) {
                optionsBuilder.setHandler(new AuthenticationHandler(options, interfaceC21233l));
            }
            optionsBuilder.setType(type);
            CredentialsAuthenticateTask.Options optionsBuild = optionsBuilder.build();
            CredentialsAuthenticateTask credentialsAuthenticateTask = CredentialsAuthenticateTask.INSTANCE;
            AMSKit amsKit = options.getAmsKit();
            c160051.label = 1;
            objPerform = credentialsAuthenticateTask.perform(amsKit, optionsBuild, c160051);
            if (objPerform == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objPerform);
        }
        return ExpectedKt.map((Expected) objPerform, new C0331q(7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaAccount performCredentialsAuthentication$lambda$8(AuthenticateResult it) {
        C19981l.m26525g(it, "it");
        return it.getAccount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object performInternal(Options options, AuthenticateRequest.Type type, InterfaceC21233l<? super PageViewState, Unit> interfaceC21233l, Continuation<? super Expected<MediaAccount>> continuation) throws Exception {
        C160061 c160061;
        UICredentialsAuthenticationTask uICredentialsAuthenticationTask;
        Options options2;
        InterfaceC21233l<? super PageViewState, Unit> interfaceC21233l2;
        if (continuation instanceof C160061) {
            c160061 = (C160061) continuation;
            int i10 = c160061.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c160061.label = i10 - Integer.MIN_VALUE;
            } else {
                c160061 = new C160061(continuation);
            }
        } else {
            c160061 = new C160061(continuation);
        }
        C160061 c160062 = c160061;
        Object objPerformCredentialsAuthentication = c160062.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c160062.label;
        if (i11 == 0) {
            C8541r.m11034b(objPerformCredentialsAuthentication);
            int i12 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i12 == 1) {
                c160062.label = 1;
                Object objPerformAuthWithUI = LoudAuthenticationKt.performAuthWithUI(options, interfaceC21233l, c160062);
                if (objPerformAuthWithUI != enumC18475a) {
                    return objPerformAuthWithUI;
                }
            } else if (i12 == 2) {
                Expected<String> ckToken = getCkToken(options.getAccount());
                if (!(ckToken instanceof Expected.Success)) {
                    if (ckToken instanceof Expected.Failure) {
                        return Expected.INSTANCE.failure(((Expected.Failure) ckToken).getException());
                    }
                    throw new C8537n();
                }
                String str = (String) ((Expected.Success) ckToken).getValue();
                c160062.label = 2;
                Object objPerformCredentialsAuthentication2 = performCredentialsAuthentication(options, str, type, interfaceC21233l, c160062);
                if (objPerformCredentialsAuthentication2 != enumC18475a) {
                    return objPerformCredentialsAuthentication2;
                }
            } else {
                if (i12 != 3) {
                    throw new C8537n();
                }
                Expected<String> ckToken2 = getCkToken(options.getAccount());
                if (ckToken2 instanceof Expected.Success) {
                    String str2 = (String) ((Expected.Success) ckToken2).getValue();
                    c160062.L$0 = options;
                    c160062.L$1 = interfaceC21233l;
                    c160062.label = 4;
                    uICredentialsAuthenticationTask = this;
                    objPerformCredentialsAuthentication = uICredentialsAuthenticationTask.performCredentialsAuthentication(options, str2, type, interfaceC21233l, c160062);
                    if (objPerformCredentialsAuthentication != enumC18475a) {
                        options2 = options;
                        interfaceC21233l2 = interfaceC21233l;
                    }
                } else {
                    if (!(ckToken2 instanceof Expected.Failure)) {
                        throw new C8537n();
                    }
                    ((Expected.Failure) ckToken2).getException();
                    c160062.label = 3;
                    Object objPerformAuthWithUI2 = LoudAuthenticationKt.performAuthWithUI(options, interfaceC21233l, c160062);
                    if (objPerformAuthWithUI2 != enumC18475a) {
                        return objPerformAuthWithUI2;
                    }
                }
            }
        }
        if (i11 == 1) {
            C8541r.m11034b(objPerformCredentialsAuthentication);
            return objPerformCredentialsAuthentication;
        }
        if (i11 == 2) {
            C8541r.m11034b(objPerformCredentialsAuthentication);
            return objPerformCredentialsAuthentication;
        }
        if (i11 == 3) {
            C8541r.m11034b(objPerformCredentialsAuthentication);
            return objPerformCredentialsAuthentication;
        }
        if (i11 != 4) {
            if (i11 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objPerformCredentialsAuthentication);
            return objPerformCredentialsAuthentication;
        }
        interfaceC21233l2 = (InterfaceC21233l) c160062.L$1;
        options2 = (Options) c160062.L$0;
        C8541r.m11034b(objPerformCredentialsAuthentication);
        uICredentialsAuthenticationTask = this;
        Expected expected = (Expected) objPerformCredentialsAuthentication;
        if (expected instanceof Expected.Success) {
            return expected;
        }
        if (!(expected instanceof Expected.Failure)) {
            throw new C8537n();
        }
        Expected.Failure failure = (Expected.Failure) expected;
        if (!uICredentialsAuthenticationTask.shouldContinueToLoudAuth(failure.getException())) {
            return expected;
        }
        failure.getException();
        c160062.L$0 = null;
        c160062.L$1 = null;
        c160062.label = 5;
        Object objPerformAuthWithUI3 = LoudAuthenticationKt.performAuthWithUI(options2, interfaceC21233l2, c160062);
        return objPerformAuthWithUI3 == enumC18475a ? enumC18475a : objPerformAuthWithUI3;
    }

    private final boolean shouldContinueToLoudAuth(AMSException rootError) {
        Object next;
        for (AMSException aMSException : AMSExceptionKt.amsErrorsSequence(rootError)) {
            if (aMSException != null && aMSException.errorCode == AMSException.ErrorCode.idmsAccountLoginFailed.value) {
                Iterator it = UICredentialsAuthenticationTaskKt.httpCodeSequence(rootError).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    int iIntValue = ((Number) next).intValue();
                    if (500 <= iIntValue && iIntValue < 600) {
                        break;
                    }
                }
                return ((Integer) next) == null;
            }
        }
        return false;
    }

    public final Object perform(Options options, AuthenticateRequest.Type type, InterfaceC21233l<? super PageViewState, Unit> interfaceC21233l, Continuation<? super Expected<MediaAccount>> continuation) {
        return performInternal(options, type, interfaceC21233l, continuation);
    }

    public final Object performNonInteractive(Options options, AuthenticateRequest.Type type, Continuation<? super Expected<MediaAccount>> continuation) {
        return performInternal(options, type, null, continuation);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\b\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001B©\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00130\u0012\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b.\u0010/J\"\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00130\u0012HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b4\u00103J\u0010\u00105\u001a\u00020\u0018HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0018HÆ\u0003¢\u0006\u0004\b9\u00106J\u0012\u0010:\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b:\u00103JÂ\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00130\u00122\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u00182\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b=\u00103J\u0010\u0010?\u001a\u00020>HÖ\u0001¢\u0006\u0004\b?\u0010@J\u001a\u0010B\u001a\u00020\u00182\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bB\u0010CR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010D\u001a\u0004\bE\u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010F\u001a\u0004\bG\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010H\u001a\u0004\bI\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010J\u001a\u0004\bK\u0010'R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010L\u001a\u0004\bM\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010N\u001a\u0004\bO\u0010+R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010P\u001a\u0004\bQ\u0010-R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010R\u001a\u0004\bS\u0010/R)\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0015\u0010T\u001a\u0004\bU\u00101R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010V\u001a\u0004\bW\u00103R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0017\u0010V\u001a\u0004\bX\u00103R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010Y\u001a\u0004\bZ\u00106R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010[\u001a\u0004\b\\\u00108R\u0017\u0010\u001c\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u001c\u0010Y\u001a\u0004\b]\u00106R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010V\u001a\u0004\b^\u00103¨\u0006_"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;", "", "Landroid/content/Context;", "context", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bag", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "platform", "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;", "pageViewStateHandler", "LFj/i;", "Lkotlin/Pair;", "", "additionalHTTPHeaders", Event.USER_AGENT, "userAgentSuffix", "", "allowNonActivityContext", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "authContext", "allowDismissAgeMismatchDialog", "overrideA", "<init>", "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;LFj/i;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/mediaservices/amskit/authentication/AuthContext;ZLjava/lang/String;)V", "component1", "()Landroid/content/Context;", "component2", "()LNj/G;", "component3", "()Lcom/apple/mediaservices/amskit/AMSKit;", "component4", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "component5", "()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "component6", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "component7", "()Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "component8", "()Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;", "component9", "()LFj/i;", "component10", "()Ljava/lang/String;", "component11", "component12", "()Z", "component13", "()Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "component14", "component15", "copy", "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;LFj/i;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/mediaservices/amskit/authentication/AuthContext;ZLjava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroid/content/Context;", "getContext", "LNj/G;", "getScope", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit", "Lcom/apple/mediaservices/amskit/bag/BagService;", "getBag", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "getIdMSBagService", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getAccount", "Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "getPlatform", "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;", "getPageViewStateHandler", "LFj/i;", "getAdditionalHTTPHeaders", "Ljava/lang/String;", "getUserAgent", "getUserAgentSuffix", "Z", "getAllowNonActivityContext", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "getAuthContext", "getAllowDismissAgeMismatchDialog", "getOverrideA", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class Options {
        public static final int $stable = 8;
        private final MediaAccount account;
        private final InterfaceC1460i<Pair<String, String>> additionalHTTPHeaders;
        private final boolean allowDismissAgeMismatchDialog;
        private final boolean allowNonActivityContext;
        private final AMSKit amsKit;
        private final AuthContext authContext;
        private final BagService bag;
        private final Context context;
        private final IdMSBagService idMSBagService;
        private final String overrideA;
        private final IPageViewStateHandler pageViewStateHandler;
        private final Platform platform;
        private final InterfaceC4052G scope;
        private final String userAgent;
        private final String userAgentSuffix;

        public Options(Context context, InterfaceC4052G scope, AMSKit amsKit, BagService bag, IdMSBagService idMSBagService, MediaAccount mediaAccount, Platform platform, IPageViewStateHandler pageViewStateHandler, InterfaceC1460i<Pair<String, String>> additionalHTTPHeaders, String str, String str2, boolean z10, AuthContext authContext, boolean z11, String str3) {
            C19981l.m26525g(context, "context");
            C19981l.m26525g(scope, "scope");
            C19981l.m26525g(amsKit, "amsKit");
            C19981l.m26525g(bag, "bag");
            C19981l.m26525g(idMSBagService, "idMSBagService");
            C19981l.m26525g(platform, "platform");
            C19981l.m26525g(pageViewStateHandler, "pageViewStateHandler");
            C19981l.m26525g(additionalHTTPHeaders, "additionalHTTPHeaders");
            this.context = context;
            this.scope = scope;
            this.amsKit = amsKit;
            this.bag = bag;
            this.idMSBagService = idMSBagService;
            this.account = mediaAccount;
            this.platform = platform;
            this.pageViewStateHandler = pageViewStateHandler;
            this.additionalHTTPHeaders = additionalHTTPHeaders;
            this.userAgent = str;
            this.userAgentSuffix = str2;
            this.allowNonActivityContext = z10;
            this.authContext = authContext;
            this.allowDismissAgeMismatchDialog = z11;
            this.overrideA = str3;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getUserAgent() {
            return this.userAgent;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getUserAgentSuffix() {
            return this.userAgentSuffix;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final boolean getAllowNonActivityContext() {
            return this.allowNonActivityContext;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final AuthContext getAuthContext() {
            return this.authContext;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final boolean getAllowDismissAgeMismatchDialog() {
            return this.allowDismissAgeMismatchDialog;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getOverrideA() {
            return this.overrideA;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final InterfaceC4052G getScope() {
            return this.scope;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final AMSKit getAmsKit() {
            return this.amsKit;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final BagService getBag() {
            return this.bag;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final IdMSBagService getIdMSBagService() {
            return this.idMSBagService;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final MediaAccount getAccount() {
            return this.account;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Platform getPlatform() {
            return this.platform;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final IPageViewStateHandler getPageViewStateHandler() {
            return this.pageViewStateHandler;
        }

        public final InterfaceC1460i<Pair<String, String>> component9() {
            return this.additionalHTTPHeaders;
        }

        public final Options copy(Context context, InterfaceC4052G scope, AMSKit amsKit, BagService bag, IdMSBagService idMSBagService, MediaAccount account, Platform platform, IPageViewStateHandler pageViewStateHandler, InterfaceC1460i<Pair<String, String>> additionalHTTPHeaders, String userAgent, String userAgentSuffix, boolean allowNonActivityContext, AuthContext authContext, boolean allowDismissAgeMismatchDialog, String overrideA) {
            C19981l.m26525g(context, "context");
            C19981l.m26525g(scope, "scope");
            C19981l.m26525g(amsKit, "amsKit");
            C19981l.m26525g(bag, "bag");
            C19981l.m26525g(idMSBagService, "idMSBagService");
            C19981l.m26525g(platform, "platform");
            C19981l.m26525g(pageViewStateHandler, "pageViewStateHandler");
            C19981l.m26525g(additionalHTTPHeaders, "additionalHTTPHeaders");
            return new Options(context, scope, amsKit, bag, idMSBagService, account, platform, pageViewStateHandler, additionalHTTPHeaders, userAgent, userAgentSuffix, allowNonActivityContext, authContext, allowDismissAgeMismatchDialog, overrideA);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Options)) {
                return false;
            }
            Options options = (Options) other;
            return C19981l.m26521c(this.context, options.context) && C19981l.m26521c(this.scope, options.scope) && C19981l.m26521c(this.amsKit, options.amsKit) && C19981l.m26521c(this.bag, options.bag) && C19981l.m26521c(this.idMSBagService, options.idMSBagService) && C19981l.m26521c(this.account, options.account) && this.platform == options.platform && C19981l.m26521c(this.pageViewStateHandler, options.pageViewStateHandler) && C19981l.m26521c(this.additionalHTTPHeaders, options.additionalHTTPHeaders) && C19981l.m26521c(this.userAgent, options.userAgent) && C19981l.m26521c(this.userAgentSuffix, options.userAgentSuffix) && this.allowNonActivityContext == options.allowNonActivityContext && C19981l.m26521c(this.authContext, options.authContext) && this.allowDismissAgeMismatchDialog == options.allowDismissAgeMismatchDialog && C19981l.m26521c(this.overrideA, options.overrideA);
        }

        public final MediaAccount getAccount() {
            return this.account;
        }

        public final InterfaceC1460i<Pair<String, String>> getAdditionalHTTPHeaders() {
            return this.additionalHTTPHeaders;
        }

        public final boolean getAllowDismissAgeMismatchDialog() {
            return this.allowDismissAgeMismatchDialog;
        }

        public final boolean getAllowNonActivityContext() {
            return this.allowNonActivityContext;
        }

        public final AMSKit getAmsKit() {
            return this.amsKit;
        }

        public final AuthContext getAuthContext() {
            return this.authContext;
        }

        public final BagService getBag() {
            return this.bag;
        }

        public final Context getContext() {
            return this.context;
        }

        public final IdMSBagService getIdMSBagService() {
            return this.idMSBagService;
        }

        public final String getOverrideA() {
            return this.overrideA;
        }

        public final IPageViewStateHandler getPageViewStateHandler() {
            return this.pageViewStateHandler;
        }

        public final Platform getPlatform() {
            return this.platform;
        }

        public final InterfaceC4052G getScope() {
            return this.scope;
        }

        public final String getUserAgent() {
            return this.userAgent;
        }

        public final String getUserAgentSuffix() {
            return this.userAgentSuffix;
        }

        public int hashCode() {
            int iHashCode = (this.idMSBagService.hashCode() + ((this.bag.hashCode() + ((this.amsKit.hashCode() + ((this.scope.hashCode() + (this.context.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
            MediaAccount mediaAccount = this.account;
            int iHashCode2 = (this.additionalHTTPHeaders.hashCode() + ((this.pageViewStateHandler.hashCode() + ((this.platform.hashCode() + ((iHashCode + (mediaAccount == null ? 0 : mediaAccount.hashCode())) * 31)) * 31)) * 31)) * 31;
            String str = this.userAgent;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.userAgentSuffix;
            int iM2296b = C1364j.m2296b((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.allowNonActivityContext);
            AuthContext authContext = this.authContext;
            int iM2296b2 = C1364j.m2296b((iM2296b + (authContext == null ? 0 : authContext.hashCode())) * 31, 31, this.allowDismissAgeMismatchDialog);
            String str3 = this.overrideA;
            return iM2296b2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Options(context=");
            sb2.append(this.context);
            sb2.append(", scope=");
            sb2.append(this.scope);
            sb2.append(", amsKit=");
            sb2.append(this.amsKit);
            sb2.append(", bag=");
            sb2.append(this.bag);
            sb2.append(", idMSBagService=");
            sb2.append(this.idMSBagService);
            sb2.append(", account=");
            sb2.append(this.account);
            sb2.append(", platform=");
            sb2.append(this.platform);
            sb2.append(", pageViewStateHandler=");
            sb2.append(this.pageViewStateHandler);
            sb2.append(", additionalHTTPHeaders=");
            sb2.append(this.additionalHTTPHeaders);
            sb2.append(", userAgent=");
            sb2.append(this.userAgent);
            sb2.append(", userAgentSuffix=");
            sb2.append(this.userAgentSuffix);
            sb2.append(", allowNonActivityContext=");
            sb2.append(this.allowNonActivityContext);
            sb2.append(", authContext=");
            sb2.append(this.authContext);
            sb2.append(", allowDismissAgeMismatchDialog=");
            sb2.append(this.allowDismissAgeMismatchDialog);
            sb2.append(", overrideA=");
            return C1787a.m3020f(sb2, this.overrideA, ')');
        }

        public /* synthetic */ Options(Context context, InterfaceC4052G interfaceC4052G, AMSKit aMSKit, BagService bagService, IdMSBagService idMSBagService, MediaAccount mediaAccount, Platform platform, IPageViewStateHandler iPageViewStateHandler, InterfaceC1460i interfaceC1460i, String str, String str2, boolean z10, AuthContext authContext, boolean z11, String str3, int i10, C19976g c19976g) {
            this(context, interfaceC4052G, aMSKit, bagService, idMSBagService, mediaAccount, platform, iPageViewStateHandler, (i10 & 256) != 0 ? C1455d.f4488a : interfaceC1460i, (i10 & 512) != 0 ? null : str, (i10 & 1024) != 0 ? null : str2, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? false : z10, (i10 & 4096) != 0 ? null : authContext, (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? false : z11, (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? null : str3);
        }
    }
}
