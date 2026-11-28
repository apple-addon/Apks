package com.apple.mediaservices.amsuikit.pageview.authentication;

import Nj.C1709l;
import com.apple.android.music.library3.W;
import com.apple.mediaservices.amskit.AMSErrorCode;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.authentication.IInterruptHandler;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import com.apple.mediaservices.amsuikit.AMSUIException;
import com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.PageViewStyle;
import java.net.URL;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import p150gi.e;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;", "Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;", "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;", "options", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "", "onNeedPageView", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Loi/l;)V", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "request", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "handleDialog", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/net/URL;", "url", "handleOpenUrl", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;", "Loi/l;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthenticationHandler implements IInterruptHandler {
    public static final int $stable = 8;
    private final l<PageViewState, Unit> onNeedPageView;
    private final UICredentialsAuthenticationTask.Options options;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler$handleDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler", f = "AuthenticationHandler.kt", l = {92}, m = "handleDialog")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthenticationHandler.this.handleDialog(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler$handleOpenUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler", f = "AuthenticationHandler.kt", l = {85}, m = "handleOpenUrl")
    public static final class C42721 extends c {
        int label;
        /* synthetic */ Object result;

        public C42721(Continuation<? super C42721> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthenticationHandler.this.handleOpenUrl(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AuthenticationHandler(UICredentialsAuthenticationTask.Options options, l<? super PageViewState, Unit> onNeedPageView) {
        kotlin.jvm.internal.l.g(options, "options");
        kotlin.jvm.internal.l.g(onNeedPageView, "onNeedPageView");
        this.options = options;
        this.onNeedPageView = onNeedPageView;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.apple.mediaservices.amskit.authentication.IInterruptHandler
    public Object handleDialog(DialogRequest dialogRequest, Continuation<? super Expected<DialogResult>> continuation) {
        AnonymousClass1 anonymousClass1;
        AuthenticationHandler authenticationHandler;
        Expected.Companion companion;
        Throwable th2;
        Expected.Companion companion2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
                authenticationHandler = this;
            } else {
                authenticationHandler = this;
                anonymousClass1 = authenticationHandler.new AnonymousClass1(continuation);
            }
        } else {
            authenticationHandler = this;
            anonymousClass1 = authenticationHandler.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(obj);
            Objects.toString(dialogRequest);
            companion = Expected.INSTANCE;
            try {
                anonymousClass1.L$0 = dialogRequest;
                anonymousClass1.L$1 = companion;
                anonymousClass1.L$2 = anonymousClass1;
                anonymousClass1.label = 1;
                final C1709l c1709l = new C1709l(1, W.c(anonymousClass1));
                c1709l.s();
                authenticationHandler.onNeedPageView.invoke(new PageViewState(new PageViewStyle.Dialog(dialogRequest), authenticationHandler.options.getContext(), authenticationHandler.options.getScope(), authenticationHandler.options.getAmsKit(), authenticationHandler.options.getBag(), authenticationHandler.options.getIdMSBagService(), authenticationHandler.options.getAccount(), null, authenticationHandler.options.getPlatform(), new l<PageViewResult, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler$handleDialog$2$dialogResult$1$pageViewState$1
                    @Override // p308oi.l
                    public /* bridge */ /* synthetic */ Unit invoke(PageViewResult pageViewResult) {
                        invoke2(pageViewResult);
                        return Unit.f62964a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(PageViewResult pageViewResult) {
                        kotlin.jvm.internal.l.g(pageViewResult, "pageViewResult");
                        if (pageViewResult instanceof PageViewResult.DialogResult) {
                            ContinuationExtensionsKt.resumeIfActive(c1709l, ((PageViewResult.DialogResult) pageViewResult).getDialogResult());
                            return;
                        }
                        if (pageViewResult.equals(PageViewResult.UserCancelled.INSTANCE)) {
                            ContinuationExtensionsKt.resumeWithExceptionIfActive(c1709l, new AMSException(AMSErrorCode.Generic.UserCancelled, "Authentication dialog cancelled", "", (Throwable) null, (AMSAnyMap) null));
                            return;
                        }
                        pageViewResult.toString();
                        ContinuationExtensionsKt.resumeWithExceptionIfActive(c1709l, new AMSUIException("Authentication dialog returned unexpected result " + pageViewResult, null, 2, null));
                    }
                }, null, authenticationHandler.options.getPageViewStateHandler(), false, false, true, new PageViewState.WebContainerOptions(null, null, 3, null), null, 77952, null));
                Object objR = c1709l.r();
                if (objR == aVar) {
                    return aVar;
                }
                companion2 = companion;
                obj = objR;
            } catch (AMSException e10) {
                e = e10;
                companion2 = companion;
                return companion2.failure(e);
            } catch (Throwable th3) {
                th2 = th3;
                return companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C5263g) null));
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (Expected.Companion) anonymousClass1.L$1;
            try {
                r.b(obj);
            } catch (AMSException e11) {
                e = e11;
                return companion2.failure(e);
            } catch (Throwable th4) {
                th2 = th4;
                companion = companion2;
                return companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C5263g) null));
            }
        }
        return Expected.INSTANCE.success((DialogResult) obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.authentication.IInterruptHandler
    public Object handleOpenUrl(URL url, Continuation<? super Expected<Unit>> continuation) {
        C42721 c42721;
        if (continuation instanceof C42721) {
            c42721 = (C42721) continuation;
            int i10 = c42721.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42721.label = i10 - Integer.MIN_VALUE;
            } else {
                c42721 = new C42721(continuation);
            }
        } else {
            c42721 = new C42721(continuation);
        }
        Object obj = c42721.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c42721.label;
        if (i11 == 0) {
            r.b(obj);
            Objects.toString(url);
            IPageViewStateHandler pageViewStateHandler = this.options.getPageViewStateHandler();
            c42721.label = 1;
            if (pageViewStateHandler.handleOpenUrl(url, c42721) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Expected.INSTANCE.success(Unit.f62964a);
    }
}
