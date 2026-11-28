package com.apple.mediaservices.amsuikit.pageview.pageviewcontents;

import ai.C8538o;
import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import com.apple.mediaservices.amskit.network.HTTPRequest;
import com.apple.mediaservices.amskit.network.HTTPRequestBuilder;
import com.apple.mediaservices.amskit.purchase.PurchaseTaskResult;
import com.apple.mediaservices.amskit.webcontainers.IWebHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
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
@Metadata(m26486d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\t2\u0006\u0010\u0016\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u0017J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\t2\u0006\u0010\u0011\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ\"\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096@¢\u0006\u0002\u0010\u001dJ$\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\t2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0096@¢\u0006\u0002\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020%H\u0016J\u0016\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\tH\u0016J\b\u0010+\u001a\u00020(H\u0016J\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\t2\u0006\u0010.\u001a\u00020/H\u0096@¢\u0006\u0002\u00100R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u00061"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;", "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;", "webContainerOptions", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;", "webContainerPageContentsHandler", "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;)V", "result", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getResult", "()Lcom/apple/mediaservices/amskit/bindings/Expected;", "setResult", "(Lcom/apple/mediaservices/amskit/bindings/Expected;)V", "handleAuthenticateRequest", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "request", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleAction", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "action", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleDialogRequest", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "didResolveWithResult", "(Lcom/apple/mediaservices/amskit/bindings/Expected;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleOpenUrl", "url", "Ljava/net/URL;", "type", "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "didEncodeNetworkRequest", "Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "httpRequest", "didFinishPurchaseWithResult", "", "expected", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;", "didDismissController", "presentPrivacySplash", "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", "privacyIdentifier", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
final class WebHandler implements IWebHandlerWithResult {
    private volatile Expected<AMSAnyMap> result;
    private final PageViewState.WebContainerOptions webContainerOptions;
    private final IWebContainerPageContentsHandler webContainerPageContentsHandler;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler$handleOpenUrl$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler", m24904f = "WebContainerPageContents.kt", m24905l = {C13449BR.hasArtistLink}, m24906m = "handleOpenUrl")
    public static final class C160501 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C160501(Continuation<? super C160501> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebHandler.this.handleOpenUrl(null, null, this);
        }
    }

    public WebHandler(PageViewState.WebContainerOptions webContainerOptions, IWebContainerPageContentsHandler webContainerPageContentsHandler) {
        C19981l.m26525g(webContainerOptions, "webContainerOptions");
        C19981l.m26525g(webContainerPageContentsHandler, "webContainerPageContentsHandler");
        this.webContainerOptions = webContainerOptions;
        this.webContainerPageContentsHandler = webContainerPageContentsHandler;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebHandler
    public HTTPRequest didEncodeNetworkRequest(HTTPRequest httpRequest) {
        C19981l.m26525g(httpRequest, "httpRequest");
        String userAgentOverride = this.webContainerOptions.getUserAgentOverride();
        if (userAgentOverride == null) {
            return null;
        }
        HTTPRequestBuilder hTTPRequestBuilder = new HTTPRequestBuilder(httpRequest);
        hTTPRequestBuilder.withHeader("user-agent", userAgentOverride);
        return hTTPRequestBuilder.build();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebHandler
    public void didFinishPurchaseWithResult(Expected<PurchaseTaskResult> expected) {
        C19981l.m26525g(expected, "expected");
        expected.toString();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebHandler
    public Object didResolveWithResult(Expected<AMSAnyMap> expected, Continuation<? super Expected<AMSAny>> continuation) {
        Objects.toString(expected);
        setResult(expected);
        return Expected.INSTANCE.success(new AMSAny());
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebHandlerWithResult
    public Expected<AMSAnyMap> getResult() {
        return this.result;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebHandler
    public Object handleAction(AMSAnyMap aMSAnyMap, Continuation<? super Expected<AMSAny>> continuation) {
        throw new C8538o("An operation is not implemented: Not yet implemented handleAction");
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebHandler
    public Object handleAuthenticateRequest(AuthenticateRequest authenticateRequest, Continuation<? super Expected<AuthenticateResult>> continuation) {
        return this.webContainerPageContentsHandler.handleAuthentication(authenticateRequest, continuation);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebHandler
    public Object handleDialogRequest(DialogRequest dialogRequest, Continuation<? super Expected<DialogResult>> continuation) throws Throwable {
        final C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        this.webContainerPageContentsHandler.handleDialog(new PageViewState.Dialog(dialogRequest, false, false, new InterfaceC21233l<Expected<DialogResult>, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler$handleDialogRequest$2$dialog$1
            @Override // p803oi.InterfaceC21233l
            public /* bridge */ /* synthetic */ Unit invoke(Expected<DialogResult> expected) {
                invoke2(expected);
                return Unit.f64582a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Expected<DialogResult> it) {
                C19981l.m26525g(it, "it");
                c4111l.resumeWith(it);
            }
        }, 6, null));
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.webcontainers.IWebHandler
    public Object handleOpenUrl(URL url, IWebHandler.OpenURLType openURLType, Continuation<? super Expected<AMSAny>> continuation) {
        C160501 c160501;
        Throwable th2;
        Expected.Companion companion;
        AMSException aMSException;
        Expected.Companion companion2;
        if (continuation instanceof C160501) {
            c160501 = (C160501) continuation;
            int i10 = c160501.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c160501.label = i10 - Integer.MIN_VALUE;
            } else {
                c160501 = new C160501(continuation);
            }
        } else {
            c160501 = new C160501(continuation);
        }
        Object obj = c160501.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c160501.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            Objects.toString(url);
            Objects.toString(openURLType);
            Expected.Companion companion3 = Expected.INSTANCE;
            try {
                IWebContainerPageContentsHandler iWebContainerPageContentsHandler = this.webContainerPageContentsHandler;
                c160501.L$0 = companion3;
                c160501.L$1 = companion3;
                c160501.label = 1;
                if (iWebContainerPageContentsHandler.handleOpenUrl(url, openURLType, c160501) == enumC18475a) {
                    return enumC18475a;
                }
                companion2 = companion3;
                companion = companion2;
            } catch (AMSException e10) {
                aMSException = e10;
                companion = companion3;
                return companion.failure(aMSException);
            } catch (Throwable th3) {
                th2 = th3;
                companion = companion3;
                return companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C19976g) null));
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (Expected.Companion) c160501.L$1;
            companion = (Expected.Companion) c160501.L$0;
            try {
                C8541r.m11034b(obj);
            } catch (AMSException e11) {
                aMSException = e11;
                return companion.failure(aMSException);
            } catch (Throwable th4) {
                th2 = th4;
                return companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C19976g) null));
            }
        }
        return companion2.success(new AMSAny((Void) null));
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebHandler
    public Object presentPrivacySplash(String str, Continuation<? super Expected<IPrivacyBundle>> continuation) {
        return this.webContainerPageContentsHandler.presentPrivacySplash(str, continuation);
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebHandlerWithResult
    public void setResult(Expected<AMSAnyMap> expected) {
        this.result = expected;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebHandler
    public void didDismissController() {
    }
}
