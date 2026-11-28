package com.apple.mediaservices.amsuikit.pageview.authentication;

import Nj.C1709l;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.apple.android.music.library3.W;
import com.apple.mediaservices.amskit.AMSErrorCode;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import com.apple.mediaservices.amskit.network.FinanceRequestHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewContext;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import java.net.URL;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p129fi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "options", "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;", "loudAuthPageViewState", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)V", "handleOpenUrl", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "url", "Ljava/net/URL;", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleDialog", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "request", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CheckAgeMismatchHandler implements FinanceRequestHandler {
    public static final int $stable = 8;
    private final PageViewState loudAuthPageViewState;
    private final UICredentialsAuthenticationTask.Options options;

    public CheckAgeMismatchHandler(UICredentialsAuthenticationTask.Options options, PageViewState loudAuthPageViewState) {
        l.g(options, "options");
        l.g(loudAuthPageViewState, "loudAuthPageViewState");
        this.options = options;
        this.loudAuthPageViewState = loudAuthPageViewState;
    }

    @Override // com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler
    public Object handleDialog(DialogRequest dialogRequest, Continuation<? super Expected<DialogResult>> continuation) throws Throwable {
        final C1709l c1709l = new C1709l(1, W.c(continuation));
        c1709l.s();
        final PageViewContext pageViewContext = this.loudAuthPageViewState.getPageViewContext();
        final PageViewState.Dialog dialog = new PageViewState.Dialog(dialogRequest, this.options.getAllowDismissAgeMismatchDialog(), this.options.getAllowDismissAgeMismatchDialog(), new p308oi.l<Expected<DialogResult>, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.authentication.CheckAgeMismatchHandler$handleDialog$2$dialog$1
            @Override // p308oi.l
            public /* bridge */ /* synthetic */ Unit invoke(Expected<DialogResult> expected) {
                invoke2(expected);
                return Unit.f62964a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Expected<DialogResult> result) {
                l.g(result, "result");
                result.toString();
                ContinuationExtensionsKt.resumeIfActive(c1709l, result);
            }
        });
        c1709l.u(new p308oi.l<Throwable, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.authentication.CheckAgeMismatchHandler$handleDialog$2$1
            @Override // p308oi.l
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.f62964a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                pageViewContext.completeDialog(dialog, Expected.INSTANCE.failure(new AMSException(AMSErrorCode.Generic.UserCancelled, "CheckAgeMismatchTask dialog cancelled", "", (Throwable) null, (AMSAnyMap) null)));
            }
        });
        pageViewContext.handleDialog(dialog);
        Object objR = c1709l.r();
        a aVar = a.COROUTINE_SUSPENDED;
        return objR;
    }

    @Override // com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler
    public Object handleOpenUrl(URL url, Continuation<? super Expected<Unit>> continuation) {
        Expected.Companion companion = Expected.INSTANCE;
        try {
            Objects.toString(url);
            try {
                Context context = this.options.getContext();
                String string = url.toString();
                l.f(string, "toString(...)");
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string)).addFlags(268435456).addCategory("android.intent.category.BROWSABLE"));
                return companion.success(Unit.f62964a);
            } catch (ActivityNotFoundException e10) {
                return Expected.INSTANCE.failure(new AMSException(AMSErrorCode.Generic.NotSupported, "No activity found to open URL " + url, "", e10, (AMSAnyMap) null));
            }
        } catch (AMSException e11) {
            return companion.failure(e11);
        } catch (Throwable th2) {
            return companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C5263g) null));
        }
    }
}
