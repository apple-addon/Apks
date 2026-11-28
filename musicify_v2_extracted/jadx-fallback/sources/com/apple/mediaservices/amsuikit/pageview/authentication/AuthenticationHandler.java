package com.apple.mediaservices.amsuikit.pageview.authentication;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;", "Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;", "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;", "options", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "", "onNeedPageView", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Loi/l;)V", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "request", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "handleDialog", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/net/URL;", "url", "handleOpenUrl", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;", "Loi/l;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthenticationHandler implements com.apple.mediaservices.amskit.authentication.IInterruptHandler {
    public static final int $stable = 8;
    private final p308oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewState, kotlin.Unit> onNeedPageView;
    private final com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options options;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler$handleDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler", f = "AuthenticationHandler.kt", l = {92}, m = "handleDialog")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler this$0;

        public AnonymousClass1(com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.handleDialog(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler$handleOpenUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler", f = "AuthenticationHandler.kt", l = {85}, m = "handleOpenUrl")
    public static final class C42721 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler this$0;

        public C42721(com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler.C42721> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.handleOpenUrl(r0, r1)
                return r1
        }
    }

    public AuthenticationHandler(com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options r2, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewState, kotlin.Unit> r3) {
            r1 = this;
            java.lang.String r0 = "options"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "onNeedPageView"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.options = r2
            r1.onNeedPageView = r3
            return
    }

    public static final /* synthetic */ p308oi.l access$getOnNeedPageView$p(com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler r0) {
            oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewState, kotlin.Unit> r0 = r0.onNeedPageView
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options access$getOptions$p(com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler r0) {
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r0 = r0.options
            return r0
    }

    @Override // com.apple.mediaservices.amskit.authentication.IInterruptHandler
    public java.lang.Object handleDialog(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r28, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>> r29) {
            r27 = this;
            r0 = r28
            r1 = r29
            boolean r2 = r1 instanceof com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler.AnonymousClass1
            if (r2 == 0) goto L19
            r2 = r1
            com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler$handleDialog$1 r2 = (com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler.AnonymousClass1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L19
            int r3 = r3 - r4
            r2.label = r3
            r3 = r27
            goto L20
        L19:
            com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler$handleDialog$1 r2 = new com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler$handleDialog$1
            r3 = r27
            r2.<init>(r3, r1)
        L20:
            java.lang.Object r1 = r2.result
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r2.label
            r6 = 1
            if (r5 == 0) goto L4d
            if (r5 != r6) goto L45
            java.lang.Object r0 = r2.L$2
            com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler$handleDialog$1 r0 = (com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler.AnonymousClass1) r0
            java.lang.Object r0 = r2.L$1
            r3 = r0
            com.apple.mediaservices.amskit.bindings.Expected$Companion r3 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r3
            java.lang.Object r0 = r2.L$0
            com.apple.mediaservices.amskit.dialoghandling.DialogRequest r0 = (com.apple.mediaservices.amskit.dialoghandling.DialogRequest) r0
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L3d com.apple.mediaservices.amskit.AMSException -> L42
            goto Le3
        L3d:
            r0 = move-exception
            r7 = r0
            r1 = r3
            goto Lf2
        L42:
            r0 = move-exception
            goto L107
        L45:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4d:
            p020ai.r.b(r1)
            java.util.Objects.toString(r0)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            r2.L$0 = r0     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            r2.L$1 = r1     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            r2.L$2 = r2     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            r2.label = r6     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            Nj.l r5 = new Nj.l     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            kotlin.coroutines.Continuation r2 = com.apple.android.music.library3.W.c(r2)     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            r5.<init>(r6, r2)     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            r5.s()     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            com.apple.mediaservices.amsuikit.pageview.PageViewStyle$Dialog r8 = new com.apple.mediaservices.amsuikit.pageview.PageViewStyle$Dialog     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            r8.<init>(r0)     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r0 = access$getOptions$p(r3)     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            android.content.Context r9 = r0.getContext()     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r0 = access$getOptions$p(r3)     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            Nj.G r10 = r0.getScope()     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r0 = access$getOptions$p(r3)     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            com.apple.mediaservices.amskit.AMSKit r11 = r0.getAmsKit()     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r0 = access$getOptions$p(r3)     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            com.apple.mediaservices.amskit.bag.BagService r12 = r0.getBag()     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r0 = access$getOptions$p(r3)     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            com.apple.mediaservices.amskit.idms.IdMSBagService r13 = r0.getIdMSBagService()     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r0 = access$getOptions$p(r3)     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            com.apple.mediaservices.amskit.accounts.MediaAccount r14 = r0.getAccount()     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r0 = access$getOptions$p(r3)     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            com.apple.mediaservices.amsuikit.pageview.Platform r16 = r0.getPlatform()     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r0 = access$getOptions$p(r3)     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r19 = r0.getPageViewStateHandler()     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            com.apple.mediaservices.amsuikit.pageview.PageViewState$WebContainerOptions r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewState$WebContainerOptions     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            r2 = 3
            r6 = 0
            r0.<init>(r6, r6, r2, r6)     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            com.apple.mediaservices.amsuikit.pageview.PageViewState r7 = new com.apple.mediaservices.amsuikit.pageview.PageViewState     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler$handleDialog$2$dialogResult$1$pageViewState$1 r2 = new com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler$handleDialog$2$dialogResult$1$pageViewState$1     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            r2.<init>(r5)     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            r25 = 77952(0x13080, float:1.09234E-40)
            r26 = 0
            r15 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 1
            r24 = 0
            r23 = r0
            r17 = r2
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            oi.l r0 = access$getOnNeedPageView$p(r3)     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            r0.invoke(r7)     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            java.lang.Object r0 = r5.r()     // Catch: java.lang.Throwable -> Lec com.apple.mediaservices.amskit.AMSException -> Lef
            if (r0 != r4) goto Le1
            return r4
        Le1:
            r3 = r1
            r1 = r0
        Le3:
            com.apple.mediaservices.amskit.dialoghandling.DialogResult r1 = (com.apple.mediaservices.amskit.dialoghandling.DialogResult) r1     // Catch: java.lang.Throwable -> L3d com.apple.mediaservices.amskit.AMSException -> L42
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L3d com.apple.mediaservices.amskit.AMSException -> L42
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.success(r1)     // Catch: java.lang.Throwable -> L3d com.apple.mediaservices.amskit.AMSException -> L42
            return r0
        Lec:
            r0 = move-exception
            r7 = r0
            goto Lf2
        Lef:
            r0 = move-exception
            r3 = r1
            goto L107
        Lf2:
            com.apple.mediaservices.amskit.AMSException r2 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r3 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
            com.apple.mediaservices.amskit.AMSException$Category r4 = com.apple.mediaservices.amskit.AMSException.Category.Jni
            r9 = 40
            r10 = 0
            java.lang.String r5 = "unknown jni error"
            r6 = 0
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r1.failure(r2)
            goto L10b
        L107:
            com.apple.mediaservices.amskit.bindings.Expected r0 = r3.failure(r0)
        L10b:
            return r0
    }

    @Override // com.apple.mediaservices.amskit.authentication.IInterruptHandler
    public java.lang.Object handleOpenUrl(java.net.URL r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler.C42721
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler$handleOpenUrl$1 r0 = (com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler.C42721) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler$handleOpenUrl$1 r0 = new com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler$handleOpenUrl$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L44
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            java.util.Objects.toString(r5)
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r4 = r4.options
            com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r4 = r4.getPageViewStateHandler()
            r0.label = r3
            java.lang.Object r4 = r4.handleOpenUrl(r5, r0)
            if (r4 != r1) goto L44
            return r1
        L44:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            kotlin.Unit r5 = kotlin.Unit.f62964a
            com.apple.mediaservices.amskit.bindings.Expected r4 = r4.success(r5)
            return r4
    }
}
