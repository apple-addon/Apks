package com.apple.mediaservices.amsuikit.pageview;

import Nj.C1699g;
import Nj.C1709l;
import Nj.G;
import Nj.Y;
import com.apple.android.music.library3.W;
import com.apple.android.music.playback.BR;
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
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001!B3\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\u0006\u0010\u0011\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u000f2\u0006\u0010\u0011\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "modalState", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "dialogHandler", "Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;", "webContainerPageContentsHandler", "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;", "pageViewContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "<init>", "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V", "handleAuthentication", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "request", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handlePageRequest", "Lcom/apple/mediaservices/amskit/presentation/PageRequestResult;", "Lcom/apple/mediaservices/amskit/presentation/PageRequest;", "(Lcom/apple/mediaservices/amskit/presentation/PageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleDialog", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleOpenUrl", "", "url", "Ljava/net/URL;", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Factory", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageViewFinanceHandler implements FinanceRequestHandler {
    public static final int $stable = 8;
    private final IUIDialogHandler dialogHandler;
    private final ModalBottomSheetState<PageViewContents, PageViewResult> modalState;
    private final PageViewContext pageViewContext;
    private final IWebContainerPageContentsHandler webContainerPageContentsHandler;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleAuthentication$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler", f = "PageViewFinanceHandler.kt", l = {40}, m = "handleAuthentication")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageViewFinanceHandler.this.handleAuthentication(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleOpenUrl$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LNj/G;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "<anonymous>", "(LNj/G;)Lcom/apple/mediaservices/amskit/bindings/Expected;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleOpenUrl$2", f = "PageViewFinanceHandler.kt", l = {BR.extendGradientColor}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<G, Continuation<? super Expected<Unit>>, Object> {
        final /* synthetic */ URL $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(URL url, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$url = url;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PageViewFinanceHandler.this.new AnonymousClass2(this.$url, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Expected<Unit>> continuation) {
            return ((AnonymousClass2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                p020ai.r.b(obj);
                IWebContainerPageContentsHandler iWebContainerPageContentsHandler = PageViewFinanceHandler.this.webContainerPageContentsHandler;
                URL url = this.$url;
                IWebHandler.OpenURLType openURLType = IWebHandler.OpenURLType.AttemptApp;
                this.label = 1;
                if (iWebContainerPageContentsHandler.handleOpenUrl(url, openURLType, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Expected.INSTANCE.success(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handlePageRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler", f = "PageViewFinanceHandler.kt", l = {BR.hideEndMargin}, m = "handlePageRequest")
    public static final class C42711 extends p150gi.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C42711(Continuation<? super C42711> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageViewFinanceHandler.this.handlePageRequest(null, this);
        }
    }

    public PageViewFinanceHandler(ModalBottomSheetState<PageViewContents, PageViewResult> modalState, IUIDialogHandler dialogHandler, IWebContainerPageContentsHandler webContainerPageContentsHandler, PageViewContext pageViewContext) {
        kotlin.jvm.internal.l.g(modalState, "modalState");
        kotlin.jvm.internal.l.g(dialogHandler, "dialogHandler");
        kotlin.jvm.internal.l.g(webContainerPageContentsHandler, "webContainerPageContentsHandler");
        kotlin.jvm.internal.l.g(pageViewContext, "pageViewContext");
        this.modalState = modalState;
        this.dialogHandler = dialogHandler;
        this.webContainerPageContentsHandler = webContainerPageContentsHandler;
        this.pageViewContext = pageViewContext;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandler
    public Object handleAuthentication(AuthenticateRequest authenticateRequest, Continuation<? super Expected<AuthenticateResult>> continuation) {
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
        Object objHandleAuthentication = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            p020ai.r.b(objHandleAuthentication);
            IWebContainerPageContentsHandler iWebContainerPageContentsHandler = this.webContainerPageContentsHandler;
            anonymousClass1.label = 1;
            objHandleAuthentication = iWebContainerPageContentsHandler.handleAuthentication(authenticateRequest, anonymousClass1);
            if (objHandleAuthentication == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objHandleAuthentication);
        }
        Expected expected = (Expected) objHandleAuthentication;
        if (expected instanceof Expected.Success) {
            AuthenticateResult authenticateResult = (AuthenticateResult) ((Expected.Success) expected).getValue();
            this.webContainerPageContentsHandler.updateAccount(authenticateResult.getAccount());
            return Expected.INSTANCE.success(authenticateResult);
        }
        if (!(expected instanceof Expected.Failure)) {
            throw new p020ai.n();
        }
        return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
    }

    @Override // com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler
    public Object handleDialog(DialogRequest dialogRequest, Continuation<? super Expected<DialogResult>> continuation) throws Throwable {
        final C1709l c1709l = new C1709l(1, W.c(continuation));
        c1709l.s();
        final PageViewState.Dialog dialog = new PageViewState.Dialog(dialogRequest, false, false, new p308oi.l<Expected<DialogResult>, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleDialog$2$dialog$1
            @Override // p308oi.l
            public /* bridge */ /* synthetic */ Unit invoke(Expected<DialogResult> expected) {
                invoke2(expected);
                return Unit.f62964a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Expected<DialogResult> r10) {
                kotlin.jvm.internal.l.g(r10, "r");
                c1709l.resumeWith(r10);
            }
        }, 6, null);
        this.dialogHandler.handleDialog(dialog);
        c1709l.u(new p308oi.l<Throwable, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleDialog$2$1
            @Override // p308oi.l
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.f62964a;
            }

            /* JADX WARN: Code duplicated, block: B:6:0x001d  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                Expected<DialogResult> expectedFailure;
                String defaultAction = dialog.getDialogRequest().getDefaultAction();
                if (defaultAction != null) {
                    expectedFailure = DialogResult.Companion.make$default(DialogResult.INSTANCE, dialog.getDialogRequest(), defaultAction, null, 4, null);
                    if (expectedFailure == null) {
                        expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.cancelled, AMSException.Category.Generic, "dialog coroutine cancelled", (String) null, th2, (AMSAnyMap) null, 40, (C5263g) null));
                    }
                } else {
                    expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.cancelled, AMSException.Category.Generic, "dialog coroutine cancelled", (String) null, th2, (AMSAnyMap) null, 40, (C5263g) null));
                }
                this.dialogHandler.completeDialog(dialog, expectedFailure);
            }
        });
        Object objR = c1709l.r();
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    @Override // com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler
    public Object handleOpenUrl(URL url, Continuation<? super Expected<Unit>> continuation) {
        Xj.c cVar = Y.f13596a;
        return C1699g.f(Xj.b.f26480b, new AnonymousClass2(url, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandler
    public Object handlePageRequest(PageRequest pageRequest, Continuation<? super Expected<PageRequestResult>> continuation) throws Throwable {
        C42711 c42711;
        if (continuation instanceof C42711) {
            c42711 = (C42711) continuation;
            int i10 = c42711.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42711.label = i10 - Integer.MIN_VALUE;
            } else {
                c42711 = new C42711(continuation);
            }
        } else {
            c42711 = new C42711(continuation);
        }
        Object objR = c42711.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42711.label;
        if (i11 == 0) {
            p020ai.r.b(objR);
            c42711.L$0 = pageRequest;
            c42711.label = 1;
            final C1709l c1709l = new C1709l(1, W.c(c42711));
            c1709l.s();
            PageViewContents.Companion companion = PageViewContents.INSTANCE;
            PageViewContents pageViewContentsLoading = companion.loading();
            final ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modalAddModal$default = ModalBottomSheetState.addModal$default(this.modalState, pageViewContentsLoading, false, false, new p308oi.l<PageViewResult, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handlePageRequest$interruptionResult$1$modal$1
                @Override // p308oi.l
                public /* bridge */ /* synthetic */ Unit invoke(PageViewResult pageViewResult) {
                    invoke2(pageViewResult);
                    return Unit.f62964a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(PageViewResult it) {
                    kotlin.jvm.internal.l.g(it, "it");
                    c1709l.resumeWith(it);
                }
            }, 6, null);
            String string = pageRequest.getUrl().toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            if (!(companion.fromStyle(new PageViewStyle.DynamicPage(string), this.pageViewContext, pageViewContentsLoading, modalAddModal$default) instanceof PageViewContents.Companion.FromStyleResult.Contents)) {
                throw new IllegalArgumentException("from style should never produce a dialog here");
            }
            c1709l.u(new p308oi.l<Throwable, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handlePageRequest$interruptionResult$1$2
                @Override // p308oi.l
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                    invoke2(th2);
                    return Unit.f62964a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    this.this$0.modalState.remove$AMSUIKit_release(modalAddModal$default);
                }
            });
            objR = c1709l.r();
            if (objR == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objR);
        }
        PageViewResult pageViewResult = (PageViewResult) objR;
        if (pageViewResult == null) {
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.userCancelled, AMSException.Category.Generic, "User exited the dynamic page without completing it", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
        }
        if (pageViewResult.equals(PageViewResult.SMSVerified.INSTANCE)) {
            pageViewResult.toString();
            return Expected.INSTANCE.success(new PageRequestResult());
        }
        if (pageViewResult instanceof PageViewResult.Error) {
            PageViewResult.Error error = (PageViewResult.Error) pageViewResult;
            error.getException();
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "Dynamic page exited with an error", (String) null, error.getException(), (AMSAnyMap) null, 40, (C5263g) null));
        }
        pageViewResult.toString();
        return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.inconsistentState, AMSException.Category.Generic, "Dynamic page exited unexpected result " + pageViewResult, (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0012\u001a\u00020\u0013R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "", "modalState", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "dialogHandler", "Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;", "webContainerPageContentsHandler", "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;", "pageViewContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "defaultAuthContext", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "<init>", "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lcom/apple/mediaservices/amskit/authentication/AuthContext;)V", "getPageViewContext", "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "make", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 8;
        private final AuthContext defaultAuthContext;
        private final IUIDialogHandler dialogHandler;
        private final ModalBottomSheetState<PageViewContents, PageViewResult> modalState;
        private final PageViewContext pageViewContext;
        private final IWebContainerPageContentsHandler webContainerPageContentsHandler;

        public Factory(ModalBottomSheetState<PageViewContents, PageViewResult> modalState, IUIDialogHandler dialogHandler, IWebContainerPageContentsHandler webContainerPageContentsHandler, PageViewContext pageViewContext, AuthContext authContext) {
            kotlin.jvm.internal.l.g(modalState, "modalState");
            kotlin.jvm.internal.l.g(dialogHandler, "dialogHandler");
            kotlin.jvm.internal.l.g(webContainerPageContentsHandler, "webContainerPageContentsHandler");
            kotlin.jvm.internal.l.g(pageViewContext, "pageViewContext");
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

        public /* synthetic */ Factory(ModalBottomSheetState modalBottomSheetState, IUIDialogHandler iUIDialogHandler, IWebContainerPageContentsHandler iWebContainerPageContentsHandler, PageViewContext pageViewContext, AuthContext authContext, int i10, C5263g c5263g) {
            this(modalBottomSheetState, iUIDialogHandler, iWebContainerPageContentsHandler, pageViewContext, (i10 & 16) != 0 ? null : authContext);
        }
    }
}
