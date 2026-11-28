package com.apple.mediaservices.amsuikit.pageview.authentication;

import ai.C8541r;
import com.apple.android.music.library3.C12957W;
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
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.net.URL;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;", "Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;", "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;", "options", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "", "onNeedPageView", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Loi/l;)V", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "request", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "handleDialog", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/net/URL;", "url", "handleOpenUrl", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;", "Loi/l;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AuthenticationHandler implements IInterruptHandler {
    public static final int $stable = 8;
    private final InterfaceC21233l<PageViewState, Unit> onNeedPageView;
    private final UICredentialsAuthenticationTask.Options options;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler$handleDialog$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler", m24904f = "AuthenticationHandler.kt", m24905l = {92}, m24906m = "handleDialog")
    public static final class C159981 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C159981(Continuation<? super C159981> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthenticationHandler.this.handleDialog(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler$handleOpenUrl$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler", m24904f = "AuthenticationHandler.kt", m24905l = {85}, m24906m = "handleOpenUrl")
    public static final class C160001 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C160001(Continuation<? super C160001> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthenticationHandler.this.handleOpenUrl(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AuthenticationHandler(UICredentialsAuthenticationTask.Options options, InterfaceC21233l<? super PageViewState, Unit> onNeedPageView) {
        C19981l.m26525g(options, "options");
        C19981l.m26525g(onNeedPageView, "onNeedPageView");
        this.options = options;
        this.onNeedPageView = onNeedPageView;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.apple.mediaservices.amskit.authentication.IInterruptHandler
    public Object handleDialog(DialogRequest dialogRequest, Continuation<? super Expected<DialogResult>> continuation) {
        C159981 c159981;
        AuthenticationHandler authenticationHandler;
        Expected.Companion companion;
        Throwable th2;
        Expected.Companion companion2;
        if (continuation instanceof C159981) {
            c159981 = (C159981) continuation;
            int i10 = c159981.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c159981.label = i10 - Integer.MIN_VALUE;
                authenticationHandler = this;
            } else {
                authenticationHandler = this;
                c159981 = authenticationHandler.new C159981(continuation);
            }
        } else {
            authenticationHandler = this;
            c159981 = authenticationHandler.new C159981(continuation);
        }
        Object obj = c159981.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c159981.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            Objects.toString(dialogRequest);
            companion = Expected.INSTANCE;
            try {
                c159981.L$0 = dialogRequest;
                c159981.L$1 = companion;
                c159981.L$2 = c159981;
                c159981.label = 1;
                final C4111l c4111l = new C4111l(1, C12957W.m16698c(c159981));
                c4111l.m6245s();
                authenticationHandler.onNeedPageView.invoke(new PageViewState(new PageViewStyle.Dialog(dialogRequest), authenticationHandler.options.getContext(), authenticationHandler.options.getScope(), authenticationHandler.options.getAmsKit(), authenticationHandler.options.getBag(), authenticationHandler.options.getIdMSBagService(), authenticationHandler.options.getAccount(), null, authenticationHandler.options.getPlatform(), new InterfaceC21233l<PageViewResult, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler$handleDialog$2$dialogResult$1$pageViewState$1
                    @Override // p803oi.InterfaceC21233l
                    public /* bridge */ /* synthetic */ Unit invoke(PageViewResult pageViewResult) {
                        invoke2(pageViewResult);
                        return Unit.f64582a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(PageViewResult pageViewResult) {
                        C19981l.m26525g(pageViewResult, "pageViewResult");
                        if (pageViewResult instanceof PageViewResult.DialogResult) {
                            ContinuationExtensionsKt.resumeIfActive(c4111l, ((PageViewResult.DialogResult) pageViewResult).getDialogResult());
                            return;
                        }
                        if (pageViewResult.equals(PageViewResult.UserCancelled.INSTANCE)) {
                            ContinuationExtensionsKt.resumeWithExceptionIfActive(c4111l, new AMSException(AMSErrorCode.Generic.UserCancelled, "Authentication dialog cancelled", "", (Throwable) null, (AMSAnyMap) null));
                            return;
                        }
                        pageViewResult.toString();
                        ContinuationExtensionsKt.resumeWithExceptionIfActive(c4111l, new AMSUIException("Authentication dialog returned unexpected result " + pageViewResult, null, 2, null));
                    }
                }, null, authenticationHandler.options.getPageViewStateHandler(), false, false, true, new PageViewState.WebContainerOptions(null, null, 3, null), null, 77952, null));
                Object objM6244r = c4111l.m6244r();
                if (objM6244r == enumC18475a) {
                    return enumC18475a;
                }
                companion2 = companion;
                obj = objM6244r;
            } catch (AMSException e10) {
                e = e10;
                companion2 = companion;
                return companion2.failure(e);
            } catch (Throwable th3) {
                th2 = th3;
                return companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C19976g) null));
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (Expected.Companion) c159981.L$1;
            try {
                C8541r.m11034b(obj);
            } catch (AMSException e11) {
                e = e11;
                return companion2.failure(e);
            } catch (Throwable th4) {
                th2 = th4;
                companion = companion2;
                return companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C19976g) null));
            }
        }
        return Expected.INSTANCE.success((DialogResult) obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.authentication.IInterruptHandler
    public Object handleOpenUrl(URL url, Continuation<? super Expected<Unit>> continuation) {
        C160001 c160001;
        if (continuation instanceof C160001) {
            c160001 = (C160001) continuation;
            int i10 = c160001.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c160001.label = i10 - Integer.MIN_VALUE;
            } else {
                c160001 = new C160001(continuation);
            }
        } else {
            c160001 = new C160001(continuation);
        }
        Object obj = c160001.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c160001.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            Objects.toString(url);
            IPageViewStateHandler pageViewStateHandler = this.options.getPageViewStateHandler();
            c160001.label = 1;
            if (pageViewStateHandler.handleOpenUrl(url, c160001) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Expected.INSTANCE.success(Unit.f64582a);
    }
}
