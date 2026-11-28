package com.apple.mediaservices.amsuikit.pageview;

import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.authentication.AuthContext;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import com.apple.mediaservices.amskit.network.FinanceRequestHandler;
import com.apple.mediaservices.amskit.presentation.PageRequest;
import com.apple.mediaservices.amskit.presentation.PageRequestResult;
import com.apple.mediaservices.amskit.webcontainers.IWebHandler;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState;
import com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4111l;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001!B3\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\u0006\u0010\u0011\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u000f2\u0006\u0010\u0011\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "modalState", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "dialogHandler", "Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;", "webContainerPageContentsHandler", "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;", "pageViewContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "<init>", "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V", "handleAuthentication", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "request", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handlePageRequest", "Lcom/apple/mediaservices/amskit/presentation/PageRequestResult;", "Lcom/apple/mediaservices/amskit/presentation/PageRequest;", "(Lcom/apple/mediaservices/amskit/presentation/PageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleDialog", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleOpenUrl", "", "url", "Ljava/net/URL;", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Factory", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PageViewFinanceHandler implements FinanceRequestHandler {
    public static final int $stable = 8;
    private final IUIDialogHandler dialogHandler;
    private final ModalBottomSheetState<PageViewContents, PageViewResult> modalState;
    private final PageViewContext pageViewContext;
    private final IWebContainerPageContentsHandler webContainerPageContentsHandler;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleAuthentication$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler", m24904f = "PageViewFinanceHandler.kt", m24905l = {40}, m24906m = "handleAuthentication")
    public static final class C159901 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C159901(Continuation<? super C159901> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageViewFinanceHandler.this.handleAuthentication(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleOpenUrl$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LNj/G;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "<anonymous>", "(LNj/G;)Lcom/apple/mediaservices/amskit/bindings/Expected;"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleOpenUrl$2", m24904f = "PageViewFinanceHandler.kt", m24905l = {C13449BR.extendGradientColor}, m24906m = "invokeSuspend")
    public static final class C159912 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Expected<Unit>>, Object> {
        final /* synthetic */ URL $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C159912(URL url, Continuation<? super C159912> continuation) {
            super(2, continuation);
            this.$url = url;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PageViewFinanceHandler.this.new C159912(this.$url, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Expected<Unit>> continuation) {
            return ((C159912) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                IWebContainerPageContentsHandler iWebContainerPageContentsHandler = PageViewFinanceHandler.this.webContainerPageContentsHandler;
                URL url = this.$url;
                IWebHandler.OpenURLType openURLType = IWebHandler.OpenURLType.AttemptApp;
                this.label = 1;
                if (iWebContainerPageContentsHandler.handleOpenUrl(url, openURLType, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Expected.INSTANCE.success(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handlePageRequest$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler", m24904f = "PageViewFinanceHandler.kt", m24905l = {C13449BR.hideEndMargin}, m24906m = "handlePageRequest")
    public static final class C159921 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C159921(Continuation<? super C159921> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageViewFinanceHandler.this.handlePageRequest(null, this);
        }
    }

    public PageViewFinanceHandler(ModalBottomSheetState<PageViewContents, PageViewResult> modalState, IUIDialogHandler dialogHandler, IWebContainerPageContentsHandler webContainerPageContentsHandler, PageViewContext pageViewContext) {
        C19981l.m26525g(modalState, "modalState");
        C19981l.m26525g(dialogHandler, "dialogHandler");
        C19981l.m26525g(webContainerPageContentsHandler, "webContainerPageContentsHandler");
        C19981l.m26525g(pageViewContext, "pageViewContext");
        this.modalState = modalState;
        this.dialogHandler = dialogHandler;
        this.webContainerPageContentsHandler = webContainerPageContentsHandler;
        this.pageViewContext = pageViewContext;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandler
    public Object handleAuthentication(AuthenticateRequest authenticateRequest, Continuation<? super Expected<AuthenticateResult>> continuation) {
        C159901 c159901;
        if (continuation instanceof C159901) {
            c159901 = (C159901) continuation;
            int i10 = c159901.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c159901.label = i10 - Integer.MIN_VALUE;
            } else {
                c159901 = new C159901(continuation);
            }
        } else {
            c159901 = new C159901(continuation);
        }
        Object objHandleAuthentication = c159901.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c159901.label;
        if (i11 == 0) {
            C8541r.m11034b(objHandleAuthentication);
            IWebContainerPageContentsHandler iWebContainerPageContentsHandler = this.webContainerPageContentsHandler;
            c159901.label = 1;
            objHandleAuthentication = iWebContainerPageContentsHandler.handleAuthentication(authenticateRequest, c159901);
            if (objHandleAuthentication == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objHandleAuthentication);
        }
        Expected expected = (Expected) objHandleAuthentication;
        if (expected instanceof Expected.Success) {
            AuthenticateResult authenticateResult = (AuthenticateResult) ((Expected.Success) expected).getValue();
            this.webContainerPageContentsHandler.updateAccount(authenticateResult.getAccount());
            return Expected.INSTANCE.success(authenticateResult);
        }
        if (!(expected instanceof Expected.Failure)) {
            throw new C8537n();
        }
        return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
    }

    @Override // com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler
    public Object handleDialog(DialogRequest dialogRequest, Continuation<? super Expected<DialogResult>> continuation) throws Throwable {
        final C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        final PageViewState.Dialog dialog = new PageViewState.Dialog(dialogRequest, false, false, new InterfaceC21233l<Expected<DialogResult>, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleDialog$2$dialog$1
            @Override // p803oi.InterfaceC21233l
            public /* bridge */ /* synthetic */ Unit invoke(Expected<DialogResult> expected) {
                invoke2(expected);
                return Unit.f64582a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Expected<DialogResult> r10) {
                C19981l.m26525g(r10, "r");
                c4111l.resumeWith(r10);
            }
        }, 6, null);
        this.dialogHandler.handleDialog(dialog);
        c4111l.m6247u(new InterfaceC21233l<Throwable, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleDialog$2$1
            @Override // p803oi.InterfaceC21233l
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.f64582a;
            }

            /* JADX WARN: Code duplicated, block: B:6:0x001d  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                Expected<DialogResult> expectedFailure;
                String defaultAction = dialog.getDialogRequest().getDefaultAction();
                if (defaultAction != null) {
                    expectedFailure = DialogResult.Companion.make$default(DialogResult.INSTANCE, dialog.getDialogRequest(), defaultAction, null, 4, null);
                    if (expectedFailure == null) {
                        expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.cancelled, AMSException.Category.Generic, "dialog coroutine cancelled", (String) null, th2, (AMSAnyMap) null, 40, (C19976g) null));
                    }
                } else {
                    expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.cancelled, AMSException.Category.Generic, "dialog coroutine cancelled", (String) null, th2, (AMSAnyMap) null, 40, (C19976g) null));
                }
                this.dialogHandler.completeDialog(dialog, expectedFailure);
            }
        });
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    @Override // com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler
    public Object handleOpenUrl(URL url, Continuation<? super Expected<Unit>> continuation) {
        C7858c c7858c = C4087Y.f13770a;
        return C4101g.m6224f(ExecutorC7857b.f26834b, new C159912(url, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandler
    public Object handlePageRequest(PageRequest pageRequest, Continuation<? super Expected<PageRequestResult>> continuation) throws Throwable {
        C159921 c159921;
        if (continuation instanceof C159921) {
            c159921 = (C159921) continuation;
            int i10 = c159921.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c159921.label = i10 - Integer.MIN_VALUE;
            } else {
                c159921 = new C159921(continuation);
            }
        } else {
            c159921 = new C159921(continuation);
        }
        Object objM6244r = c159921.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c159921.label;
        if (i11 == 0) {
            C8541r.m11034b(objM6244r);
            c159921.L$0 = pageRequest;
            c159921.label = 1;
            final C4111l c4111l = new C4111l(1, C12957W.m16698c(c159921));
            c4111l.m6245s();
            PageViewContents.Companion companion = PageViewContents.INSTANCE;
            PageViewContents pageViewContentsLoading = companion.loading();
            final ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modalAddModal$default = ModalBottomSheetState.addModal$default(this.modalState, pageViewContentsLoading, false, false, new InterfaceC21233l<PageViewResult, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handlePageRequest$interruptionResult$1$modal$1
                @Override // p803oi.InterfaceC21233l
                public /* bridge */ /* synthetic */ Unit invoke(PageViewResult pageViewResult) {
                    invoke2(pageViewResult);
                    return Unit.f64582a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(PageViewResult it) {
                    C19981l.m26525g(it, "it");
                    c4111l.resumeWith(it);
                }
            }, 6, null);
            String string = pageRequest.getUrl().toString();
            C19981l.m26524f(string, "toString(...)");
            if (!(companion.fromStyle(new PageViewStyle.DynamicPage(string), this.pageViewContext, pageViewContentsLoading, modalAddModal$default) instanceof PageViewContents.Companion.FromStyleResult.Contents)) {
                throw new IllegalArgumentException("from style should never produce a dialog here");
            }
            c4111l.m6247u(new InterfaceC21233l<Throwable, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handlePageRequest$interruptionResult$1$2
                @Override // p803oi.InterfaceC21233l
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                    invoke2(th2);
                    return Unit.f64582a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    this.this$0.modalState.remove$AMSUIKit_release(modalAddModal$default);
                }
            });
            objM6244r = c4111l.m6244r();
            if (objM6244r == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM6244r);
        }
        PageViewResult pageViewResult = (PageViewResult) objM6244r;
        if (pageViewResult == null) {
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.userCancelled, AMSException.Category.Generic, "User exited the dynamic page without completing it", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
        }
        if (pageViewResult.equals(PageViewResult.SMSVerified.INSTANCE)) {
            pageViewResult.toString();
            return Expected.INSTANCE.success(new PageRequestResult());
        }
        if (pageViewResult instanceof PageViewResult.Error) {
            PageViewResult.Error error = (PageViewResult.Error) pageViewResult;
            error.getException();
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "Dynamic page exited with an error", (String) null, error.getException(), (AMSAnyMap) null, 40, (C19976g) null));
        }
        pageViewResult.toString();
        return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.inconsistentState, AMSException.Category.Generic, "Dynamic page exited unexpected result " + pageViewResult, (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0012\u001a\u00020\u0013R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "", "modalState", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "dialogHandler", "Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;", "webContainerPageContentsHandler", "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;", "pageViewContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "defaultAuthContext", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "<init>", "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lcom/apple/mediaservices/amskit/authentication/AuthContext;)V", "getPageViewContext", "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "make", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Factory {
        public static final int $stable = 8;
        private final AuthContext defaultAuthContext;
        private final IUIDialogHandler dialogHandler;
        private final ModalBottomSheetState<PageViewContents, PageViewResult> modalState;
        private final PageViewContext pageViewContext;
        private final IWebContainerPageContentsHandler webContainerPageContentsHandler;

        public Factory(ModalBottomSheetState<PageViewContents, PageViewResult> modalState, IUIDialogHandler dialogHandler, IWebContainerPageContentsHandler webContainerPageContentsHandler, PageViewContext pageViewContext, AuthContext authContext) {
            C19981l.m26525g(modalState, "modalState");
            C19981l.m26525g(dialogHandler, "dialogHandler");
            C19981l.m26525g(webContainerPageContentsHandler, "webContainerPageContentsHandler");
            C19981l.m26525g(pageViewContext, "pageViewContext");
            this.modalState = modalState;
            this.dialogHandler = dialogHandler;
            this.webContainerPageContentsHandler = webContainerPageContentsHandler;
            this.pageViewContext = pageViewContext;
            this.defaultAuthContext = authContext;
        }

        public final PageViewContext getPageViewContext() {
            return this.pageViewContext;
        }

        public final FinanceRequestHandler make() {
            PageViewFinanceHandler pageViewFinanceHandler = new PageViewFinanceHandler(this.modalState, this.dialogHandler, this.webContainerPageContentsHandler, this.pageViewContext);
            return this.defaultAuthContext != null ? new PageViewFinanceHandler$Factory$make$1(pageViewFinanceHandler, this) : pageViewFinanceHandler;
        }

        public /* synthetic */ Factory(ModalBottomSheetState modalBottomSheetState, IUIDialogHandler iUIDialogHandler, IWebContainerPageContentsHandler iWebContainerPageContentsHandler, PageViewContext pageViewContext, AuthContext authContext, int i10, C19976g c19976g) {
            this(modalBottomSheetState, iUIDialogHandler, iWebContainerPageContentsHandler, pageViewContext, (i10 & 16) != 0 ? null : authContext);
        }
    }
}
