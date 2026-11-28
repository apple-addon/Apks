package com.apple.mediaservices.amsuikit.pageview.authentication;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "options", "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;", "loudAuthPageViewState", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)V", "handleOpenUrl", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "url", "Ljava/net/URL;", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleDialog", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "request", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CheckAgeMismatchHandler implements com.apple.mediaservices.amskit.network.FinanceRequestHandler {
    public static final int $stable = 8;
    private final com.apple.mediaservices.amsuikit.pageview.PageViewState loudAuthPageViewState;
    private final com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options options;

    public CheckAgeMismatchHandler(com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options r2, com.apple.mediaservices.amsuikit.pageview.PageViewState r3) {
            r1 = this;
            java.lang.String r0 = "options"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "loudAuthPageViewState"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.options = r2
            r1.loudAuthPageViewState = r3
            return
    }

    public static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState access$getLoudAuthPageViewState$p(com.apple.mediaservices.amsuikit.pageview.authentication.CheckAgeMismatchHandler r0) {
            com.apple.mediaservices.amsuikit.pageview.PageViewState r0 = r0.loudAuthPageViewState
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options access$getOptions$p(com.apple.mediaservices.amsuikit.pageview.authentication.CheckAgeMismatchHandler r0) {
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r0 = r0.options
            return r0
    }

    @Override // com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler
    public java.lang.Object handleDialog(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>> r6) {
            r4 = this;
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r6 = com.apple.android.music.library3.W.c(r6)
            r1 = 1
            r0.<init>(r1, r6)
            r0.s()
            com.apple.mediaservices.amsuikit.pageview.PageViewState r6 = access$getLoudAuthPageViewState$p(r4)
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r6 = r6.getPageViewContext$AMSUIKit_release()
            com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog r1 = new com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r2 = access$getOptions$p(r4)
            boolean r2 = r2.getAllowDismissAgeMismatchDialog()
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r4 = access$getOptions$p(r4)
            boolean r4 = r4.getAllowDismissAgeMismatchDialog()
            com.apple.mediaservices.amsuikit.pageview.authentication.CheckAgeMismatchHandler$handleDialog$2$dialog$1 r3 = new com.apple.mediaservices.amsuikit.pageview.authentication.CheckAgeMismatchHandler$handleDialog$2$dialog$1
            r3.<init>(r0)
            r1.<init>(r5, r2, r4, r3)
            com.apple.mediaservices.amsuikit.pageview.authentication.CheckAgeMismatchHandler$handleDialog$2$1 r4 = new com.apple.mediaservices.amsuikit.pageview.authentication.CheckAgeMismatchHandler$handleDialog$2$1
            r4.<init>(r6, r1)
            r0.u(r4)
            r6.handleDialog(r1)
            java.lang.Object r4 = r0.r()
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            return r4
    }

    @Override // com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler
    public java.lang.Object handleOpenUrl(java.net.URL r12, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r13) {
            r11 = this;
            java.lang.String r13 = "No activity found to open URL "
            com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            java.util.Objects.toString(r12)     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r11 = r11.options     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b android.content.ActivityNotFoundException -> L3e
            android.content.Context r11 = r11.getContext()     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b android.content.ActivityNotFoundException -> L3e
            android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b android.content.ActivityNotFoundException -> L3e
            java.lang.String r2 = "android.intent.action.VIEW"
            java.lang.String r3 = r12.toString()     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b android.content.ActivityNotFoundException -> L3e
            java.lang.String r4 = "toString(...)"
            kotlin.jvm.internal.l.f(r3, r4)     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b android.content.ActivityNotFoundException -> L3e
            android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b android.content.ActivityNotFoundException -> L3e
            r0.<init>(r2, r3)     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b android.content.ActivityNotFoundException -> L3e
            r2 = 268435456(0x10000000, float:2.524355E-29)
            android.content.Intent r0 = r0.addFlags(r2)     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b android.content.ActivityNotFoundException -> L3e
            java.lang.String r2 = "android.intent.category.BROWSABLE"
            android.content.Intent r0 = r0.addCategory(r2)     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b android.content.ActivityNotFoundException -> L3e
            r11.startActivity(r0)     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b android.content.ActivityNotFoundException -> L3e
            kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b
            com.apple.mediaservices.amskit.bindings.Expected r11 = r1.success(r11)     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b
            return r11
        L37:
            r0 = move-exception
            r11 = r0
            r7 = r11
            goto L5e
        L3b:
            r0 = move-exception
            r11 = r0
            goto L73
        L3e:
            r0 = move-exception
            r11 = r0
            r6 = r11
            com.apple.mediaservices.amskit.bindings.Expected$Companion r11 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b
            com.apple.mediaservices.amskit.AMSErrorCode$Generic r3 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.NotSupported     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b
            r0.<init>(r13)     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b
            r0.append(r12)     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b
            java.lang.String r4 = r0.toString()     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b
            java.lang.String r5 = ""
            com.apple.mediaservices.amskit.AMSException r2 = new com.apple.mediaservices.amskit.AMSException     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b
            r7 = 0
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b
            com.apple.mediaservices.amskit.bindings.Expected r11 = r11.failure(r2)     // Catch: java.lang.Throwable -> L37 com.apple.mediaservices.amskit.AMSException -> L3b
            return r11
        L5e:
            com.apple.mediaservices.amskit.AMSException r2 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r3 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
            com.apple.mediaservices.amskit.AMSException$Category r4 = com.apple.mediaservices.amskit.AMSException.Category.Jni
            r9 = 40
            r10 = 0
            java.lang.String r5 = "unknown jni error"
            r6 = 0
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            com.apple.mediaservices.amskit.bindings.Expected r11 = r1.failure(r2)
            goto L77
        L73:
            com.apple.mediaservices.amskit.bindings.Expected r11 = r1.failure(r11)
        L77:
            return r11
    }
}
