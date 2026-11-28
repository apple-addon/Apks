package com.apple.mediaservices.amsuikit.pageview.authentication;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a4\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0081@¢\u0006\u0004\b\b\u0010\t\u001aB\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0083@¢\u0006\u0004\b\u000f\u0010\u0010\u001a.\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u0000H\u0083@¢\u0006\u0004\b\u0014\u0010\u0015\u001a.\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0013\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0003H\u0083@¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001d\u001a\u00020\u001a8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;", "options", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "", "onNeedPageView", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "performAuthWithUI", "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", "style", "LNj/N;", "resultHandled", "Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthPageViewOutcome;", "showLoudAuthPageView", "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;LNj/N;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pageViewState", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "pageViewResult", "handleLoudAuthResult", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;", "loudAuthPageViewState", "handleWebContainerResult", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "AUTHENTICATE_WITH_UI_KEY", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LoudAuthenticationKt {
    public static final java.lang.String AUTHENTICATE_WITH_UI_KEY = "launchSignIn";
    private static final java.lang.String TAG = "IdMSAuthenticationTask";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$handleWebContainerResult$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt", f = "LoudAuthentication.kt", l = {196, 209, 219}, m = "handleWebContainerResult")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;

        public AnonymousClass1(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt.AnonymousClass1> r1) {
                r0 = this;
                r0.<init>(r1)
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
                r2 = 0
                java.lang.Object r1 = com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt.access$handleWebContainerResult(r2, r2, r2, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$performAuthWithUI$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt", f = "LoudAuthentication.kt", l = {52, 59}, m = "performAuthWithUI")
    public static final class C42731 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;

        public C42731(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt.C42731> r1) {
                r0 = this;
                r0.<init>(r1)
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
                r2 = 0
                java.lang.Object r1 = com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt.performAuthWithUI(r2, r2, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$showLoudAuthPageView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt", f = "LoudAuthentication.kt", l = {116}, m = "showLoudAuthPageView")
    public static final class C42741 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;

        public C42741(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt.C42741> r1) {
                r0 = this;
                r0.<init>(r1)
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
                r2 = 0
                java.lang.Object r1 = com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt.access$showLoudAuthPageView(r2, r2, r2, r2, r1)
                return r1
        }
    }

    public static /* synthetic */ kotlin.Unit a(Nj.C1722s r0, com.apple.mediaservices.amsuikit.pageview.PageViewResult r1) {
            kotlin.Unit r0 = showLoudAuthPageView$lambda$1(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$handleLoudAuthResult(com.apple.mediaservices.amsuikit.pageview.PageViewState r0, com.apple.mediaservices.amsuikit.pageview.PageViewResult r1, com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = handleLoudAuthResult(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$handleWebContainerResult(com.apple.mediaservices.amsuikit.pageview.PageViewResult.WebContainerResult r0, com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options r1, com.apple.mediaservices.amsuikit.pageview.PageViewState r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = handleWebContainerResult(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$showLoudAuthPageView(com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options r0, com.apple.mediaservices.amsuikit.pageview.PageViewStyle r1, Nj.N r2, p308oi.l r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = showLoudAuthPageView(r0, r1, r2, r3, r4)
            return r0
    }

    private static final java.lang.Object handleLoudAuthResult(com.apple.mediaservices.amsuikit.pageview.PageViewState r9, com.apple.mediaservices.amsuikit.pageview.PageViewResult r10, com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options r11, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r12) {
            boolean r0 = r10 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewResult.WebContainerResult
            if (r0 == 0) goto Lb
            com.apple.mediaservices.amsuikit.pageview.PageViewResult$WebContainerResult r10 = (com.apple.mediaservices.amsuikit.pageview.PageViewResult.WebContainerResult) r10
            java.lang.Object r9 = handleWebContainerResult(r10, r11, r9, r12)
            return r9
        Lb:
            boolean r9 = r10 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewResult.Error
            if (r9 == 0) goto L38
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.inconsistentState
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "error result returned from authentication pageview, "
            r11.<init>(r12)
            r11.append(r10)
            java.lang.String r3 = r11.toString()
            com.apple.mediaservices.amsuikit.pageview.PageViewResult$Error r10 = (com.apple.mediaservices.amsuikit.pageview.PageViewResult.Error) r10
            java.lang.Throwable r5 = r10.getException()
            r7 = 40
            r8 = 0
            r4 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r0)
            return r9
        L38:
            com.apple.mediaservices.amsuikit.pageview.PageViewResult$UserCancelled r9 = com.apple.mediaservices.amsuikit.pageview.PageViewResult.UserCancelled.INSTANCE
            boolean r9 = kotlin.jvm.internal.l.c(r10, r9)
            if (r9 == 0) goto L58
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.userCancelled
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            r7 = 56
            r8 = 0
            java.lang.String r3 = "user cancelled"
            r4 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r0)
            return r9
        L58:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.inconsistentState
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "unexpected result returned from authentication pageview, "
            r11.<init>(r12)
            r11.append(r10)
            java.lang.String r3 = r11.toString()
            r7 = 56
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r0)
            return r9
    }

    private static final java.lang.Object handleWebContainerResult(com.apple.mediaservices.amsuikit.pageview.PageViewResult.WebContainerResult r18, com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options r19, com.apple.mediaservices.amsuikit.pageview.PageViewState r20, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r21) {
            r0 = r21
            boolean r1 = r0 instanceof com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt.AnonymousClass1
            if (r1 == 0) goto L16
            r1 = r0
            com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$handleWebContainerResult$1 r1 = (com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
        L14:
            r8 = r1
            goto L1c
        L16:
            com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$handleWebContainerResult$1 r1 = new com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$handleWebContainerResult$1
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r8.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r8.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L63
            if (r2 == r6) goto L52
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L37
            java.lang.Object r1 = r8.L$0
            com.apple.mediaservices.amskit.accounts.MediaAccount r1 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r1
            p020ai.r.b(r0)
            goto L1c8
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r2 = r8.L$2
            com.apple.mediaservices.amskit.accounts.MediaAccount r2 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r2
            java.lang.Object r5 = r8.L$1
            com.apple.mediaservices.amsuikit.pageview.PageViewState r5 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r5
            java.lang.Object r6 = r8.L$0
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r6 = (com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options) r6
            p020ai.r.b(r0)
            r7 = r6
            r6 = r2
            goto L19a
        L52:
            java.lang.Object r2 = r8.L$2
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r6 = r8.L$1
            com.apple.mediaservices.amsuikit.pageview.PageViewState r6 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r6
            java.lang.Object r7 = r8.L$0
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r7 = (com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options) r7
            p020ai.r.b(r0)
            goto L151
        L63:
            p020ai.r.b(r0)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r18.getResult()
            boolean r2 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r2 == 0) goto L228
            com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r0
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            gk.c$a r7 = gk.AbstractC5005c.f58899d     // Catch: java.lang.Throwable -> L87 com.apple.mediaservices.amskit.AMSException -> L8a
            java.lang.String r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r0, r3, r6, r3)     // Catch: java.lang.Throwable -> L87 com.apple.mediaservices.amskit.AMSException -> L8a
            gk.l r0 = r7.e(r0)     // Catch: java.lang.Throwable -> L87 com.apple.mediaservices.amskit.AMSException -> L8a
            com.apple.mediaservices.amskit.bindings.Expected r0 = r2.success(r0)     // Catch: java.lang.Throwable -> L87 com.apple.mediaservices.amskit.AMSException -> L8a
            goto La6
        L87:
            r0 = move-exception
            r14 = r0
            goto L8c
        L8a:
            r0 = move-exception
            goto La2
        L8c:
            com.apple.mediaservices.amskit.AMSException r9 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r10 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
            com.apple.mediaservices.amskit.AMSException$Category r11 = com.apple.mediaservices.amskit.AMSException.Category.Jni
            r13 = 0
            r15 = 0
            java.lang.String r12 = "unknown jni error"
            r16 = 40
            r17 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r2.failure(r9)
            goto La6
        La2:
            com.apple.mediaservices.amskit.bindings.Expected r0 = r2.failure(r0)
        La6:
            java.lang.Object r0 = r0.getOrNull()
            gk.l r0 = (gk.l) r0
            if (r0 == 0) goto Lc1
            boolean r2 = r0 instanceof gk.y
            if (r2 == 0) goto Lb5
            gk.y r0 = (gk.y) r0
            goto Lb6
        Lb5:
            r0 = r3
        Lb6:
            if (r0 == 0) goto Lc1
            java.lang.String r2 = "account"
            java.lang.Object r0 = r0.get(r2)
            gk.l r0 = (gk.l) r0
            goto Lc2
        Lc1:
            r0 = r3
        Lc2:
            boolean r2 = r0 instanceof gk.y
            if (r2 == 0) goto Lc9
            gk.y r0 = (gk.y) r0
            goto Lca
        Lc9:
            r0 = r3
        Lca:
            if (r0 != 0) goto Le4
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r1 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r2 = com.apple.mediaservices.amskit.AMSException.ErrorCode.inconsistentState
            com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.WebContainer
            r6 = 0
            r7 = 0
            java.lang.String r4 = "WebContainerResult missing account"
            r5 = 0
            r8 = 56
            r9 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.failure(r1)
            return r0
        Le4:
            java.lang.String r2 = "DSID"
            java.lang.Object r2 = r0.get(r2)
            boolean r7 = r2 instanceof gk.B
            if (r7 == 0) goto Lf1
            gk.B r2 = (gk.B) r2
            goto Lf2
        Lf1:
            r2 = r3
        Lf2:
            if (r2 == 0) goto L100
            fk.F r7 = gk.m.f58931a
            boolean r7 = r2 instanceof gk.w
            if (r7 == 0) goto Lfb
            goto L100
        Lfb:
            java.lang.String r2 = r2.d()
            goto L101
        L100:
            r2 = r3
        L101:
            if (r2 == 0) goto L108
            ai.z r7 = Fi.i.n(r2)
            goto L109
        L108:
            r7 = r3
        L109:
            java.lang.String r9 = "username"
            java.lang.Object r0 = r0.get(r9)
            boolean r9 = r0 instanceof gk.B
            if (r9 == 0) goto L116
            gk.B r0 = (gk.B) r0
            goto L117
        L116:
            r0 = r3
        L117:
            if (r0 == 0) goto L125
            fk.F r9 = gk.m.f58931a
            boolean r9 = r0 instanceof gk.w
            if (r9 == 0) goto L120
            goto L125
        L120:
            java.lang.String r0 = r0.d()
            goto L126
        L125:
            r0 = r3
        L126:
            if (r7 == 0) goto L1f6
            if (r0 != 0) goto L12c
            goto L1f6
        L12c:
            com.apple.mediaservices.amskit.accounts.AccountProvider r9 = new com.apple.mediaservices.amskit.accounts.AccountProvider
            com.apple.mediaservices.amskit.AMSKit r10 = r19.getAmsKit()
            r9.<init>(r10)
            com.apple.mediaservices.amskit.accounts.AccountIdentity r10 = new com.apple.mediaservices.amskit.accounts.AccountIdentity
            long r11 = r7.f29130a
            r10.<init>(r11, r0, r3)
            r7 = r19
            r8.L$0 = r7
            r11 = r20
            r8.L$1 = r11
            r8.L$2 = r2
            r8.label = r6
            java.lang.Object r0 = r9.getMediaAccount(r10, r8)
            if (r0 != r1) goto L150
            goto L1c6
        L150:
            r6 = r11
        L151:
            com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0
            java.lang.Object r0 = r0.getOrNull()
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r0
            if (r0 != 0) goto L177
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r3 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r4 = com.apple.mediaservices.amskit.AMSException.ErrorCode.inconsistentState
            com.apple.mediaservices.amskit.AMSException$Category r5 = com.apple.mediaservices.amskit.AMSException.Category.WebContainer
            java.lang.String r1 = "Could not find account with DSID "
            java.lang.String r6 = A.b.e(r1, r2)
            r8 = 0
            r9 = 0
            r7 = 0
            r10 = 56
            r11 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.failure(r3)
            return r0
        L177:
            android.content.Context r2 = r7.getContext()
            java.lang.Class<android.view.autofill.AutofillManager> r9 = android.view.autofill.AutofillManager.class
            java.lang.Object r2 = r2.getSystemService(r9)
            android.view.autofill.AutofillManager r2 = (android.view.autofill.AutofillManager) r2
            if (r2 == 0) goto L188
            r2.commit()
        L188:
            r8.L$0 = r7
            r8.L$1 = r6
            r8.L$2 = r0
            r8.label = r5
            java.lang.Object r2 = com.apple.mediaservices.amsuikit.pageview.PageViewStateKt.awaitActivity(r6, r8)
            if (r2 != r1) goto L197
            goto L1c6
        L197:
            r5 = r6
            r6 = r0
            r0 = r2
        L19a:
            android.app.Activity r0 = (android.app.Activity) r0
            if (r0 != 0) goto L1a5
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.success(r6)
            return r0
        L1a5:
            com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask r2 = com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask.INSTANCE
            com.apple.mediaservices.amskit.AMSKit r9 = r7.getAmsKit()
            com.apple.mediaservices.amskit.bag.BagService r10 = r7.getBag()
            com.apple.mediaservices.amsuikit.pageview.authentication.CheckAgeMismatchHandler r11 = new com.apple.mediaservices.amsuikit.pageview.authentication.CheckAgeMismatchHandler
            r11.<init>(r7, r5)
            r8.L$0 = r6
            r8.L$1 = r3
            r8.L$2 = r3
            r8.label = r4
            r3 = r0
            r4 = r9
            r5 = r10
            r7 = r11
            java.lang.Object r0 = r2.perform(r3, r4, r5, r6, r7, r8)
            if (r0 != r1) goto L1c7
        L1c6:
            return r1
        L1c7:
            r1 = r6
        L1c8:
            com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0
            boolean r2 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r2 == 0) goto L1d4
            com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0
            r0.getValue()
            goto L1e9
        L1d4:
            boolean r2 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r2 == 0) goto L1f0
            com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0
            com.apple.mediaservices.amskit.AMSException r0 = r0.getException()
            java.lang.String r2 = "IdMSAuthenticationTask"
            java.lang.String r3 = "Age mismatch check failed"
            int r0 = android.util.Log.e(r2, r3, r0)
            Nj.K.c(r0)
        L1e9:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.success(r1)
            return r0
        L1f0:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L1f6:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r8 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r9 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidArgument
            com.apple.mediaservices.amskit.AMSException$Category r10 = com.apple.mediaservices.amskit.AMSException.Category.WebContainer
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "The dsid="
            r2.<init>(r3)
            r2.append(r7)
            java.lang.String r3 = " or username="
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = " was null"
            r2.append(r0)
            java.lang.String r11 = r2.toString()
            r13 = 0
            r14 = 0
            r12 = 0
            r15 = 56
            r16 = 0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r1.failure(r8)
            return r0
        L228:
            boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r1 == 0) goto L239
            com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0
            com.apple.mediaservices.amskit.AMSException r0 = r0.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r0 = r1.failure(r0)
            return r0
        L239:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }

    public static final java.lang.Object performAuthWithUI(com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options r10, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewState, kotlin.Unit> r11, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r12) {
            boolean r0 = r12 instanceof com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt.C42731
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$performAuthWithUI$1 r0 = (com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt.C42731) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$performAuthWithUI$1 r0 = new com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$performAuthWithUI$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4b
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r10 = r0.L$0
            Nj.r r10 = (Nj.r) r10
            p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L2f
            goto L9c
        L2f:
            r0 = move-exception
            r11 = r0
            goto La5
        L33:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3b:
            java.lang.Object r10 = r0.L$1
            Nj.r r10 = (Nj.r) r10
            java.lang.Object r11 = r0.L$0
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r11 = (com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options) r11
            p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L2f
            r9 = r12
            r12 = r10
            r10 = r11
            r11 = r9
            goto L81
        L4b:
            p020ai.r.b(r12)
            if (r11 != 0) goto L68
            com.apple.mediaservices.amskit.bindings.Expected$Companion r10 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidArgument
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            r5 = 0
            r6 = 0
            java.lang.String r3 = "Cannot perform interactive auth in non interactive mode"
            r4 = 0
            r7 = 56
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r10 = r10.failure(r0)
            return r10
        L68:
            Nj.s r12 = new Nj.s
            r12.<init>()
            com.apple.mediaservices.amsuikit.pageview.PageViewStyle$IdMSBagURL r2 = new com.apple.mediaservices.amsuikit.pageview.PageViewStyle$IdMSBagURL     // Catch: java.lang.Throwable -> La2
            java.lang.String r5 = "launchSignIn"
            r2.<init>(r5)     // Catch: java.lang.Throwable -> La2
            r0.L$0 = r10     // Catch: java.lang.Throwable -> La2
            r0.L$1 = r12     // Catch: java.lang.Throwable -> La2
            r0.label = r4     // Catch: java.lang.Throwable -> La2
            java.lang.Object r11 = showLoudAuthPageView(r10, r2, r12, r11, r0)     // Catch: java.lang.Throwable -> La2
            if (r11 != r1) goto L81
            goto L98
        L81:
            com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthPageViewOutcome r11 = (com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthPageViewOutcome) r11     // Catch: java.lang.Throwable -> La2
            com.apple.mediaservices.amsuikit.pageview.PageViewState r2 = r11.component1()     // Catch: java.lang.Throwable -> La2
            com.apple.mediaservices.amsuikit.pageview.PageViewResult r11 = r11.component2()     // Catch: java.lang.Throwable -> La2
            r0.L$0 = r12     // Catch: java.lang.Throwable -> La2
            r4 = 0
            r0.L$1 = r4     // Catch: java.lang.Throwable -> La2
            r0.label = r3     // Catch: java.lang.Throwable -> La2
            java.lang.Object r10 = handleLoudAuthResult(r2, r11, r10, r0)     // Catch: java.lang.Throwable -> La2
            if (r10 != r1) goto L99
        L98:
            return r1
        L99:
            r9 = r12
            r12 = r10
            r10 = r9
        L9c:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            r10.u(r11)
            return r12
        La2:
            r0 = move-exception
            r11 = r0
            r10 = r12
        La5:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            r10.u(r12)
            throw r11
    }

    private static final java.lang.Object showLoudAuthPageView(com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options r25, com.apple.mediaservices.amsuikit.pageview.PageViewStyle r26, Nj.N<kotlin.Unit> r27, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewState, kotlin.Unit> r28, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthPageViewOutcome> r29) {
            r0 = r29
            boolean r1 = r0 instanceof com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt.C42741
            if (r1 == 0) goto L15
            r1 = r0
            com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$showLoudAuthPageView$1 r1 = (com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt.C42741) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$showLoudAuthPageView$1 r1 = new com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$showLoudAuthPageView$1
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.result
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L36
            if (r3 != r4) goto L2e
            java.lang.Object r1 = r1.L$0
            com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r1
            p020ai.r.b(r0)
            goto Lb7
        L2e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L36:
            p020ai.r.b(r0)
            Nj.s r0 = new Nj.s
            r0.<init>()
            android.content.Context r7 = r25.getContext()
            Nj.G r8 = r25.getScope()
            com.apple.mediaservices.amskit.AMSKit r9 = r25.getAmsKit()
            com.apple.mediaservices.amskit.bag.BagService r10 = r25.getBag()
            com.apple.mediaservices.amskit.idms.IdMSBagService r11 = r25.getIdMSBagService()
            com.apple.mediaservices.amskit.accounts.MediaAccount r12 = r25.getAccount()
            com.apple.mediaservices.amsuikit.pageview.Platform r14 = r25.getPlatform()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder r3 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder
            r3.<init>()
            com.apple.mediaservices.amskit.authentication.AuthContext r5 = r25.getAuthContext()
            if (r5 == 0) goto L72
            com.apple.mediaservices.amskit.authentication.AuthContext r5 = r25.getAuthContext()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r5 = r5.toAnyMap()
            java.lang.String r6 = "authContext"
            r3.put(r6, r5)
        L72:
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r3.build()
            com.apple.mediaservices.amsuikit.pageview.PageViewState$WebContainerOptions r5 = new com.apple.mediaservices.amsuikit.pageview.PageViewState$WebContainerOptions
            r6 = 0
            r5.<init>(r6, r3, r4, r6)
            com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r17 = r25.getPageViewStateHandler()
            r21 = r5
            com.apple.mediaservices.amsuikit.pageview.PageViewState r5 = new com.apple.mediaservices.amsuikit.pageview.PageViewState
            F7.r r15 = new F7.r
            r3 = 12
            r15.<init>(r0, r3)
            com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3 r3 = new com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3
            r13 = r27
            r3.<init>(r13, r6)
            r19 = 0
            r20 = 1
            r13 = 0
            r16 = 0
            r18 = 0
            r23 = 12416(0x3080, float:1.7399E-41)
            r24 = 0
            r6 = r26
            r22 = r3
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r3 = r28
            r3.invoke(r5)
            r1.L$0 = r5
            r1.label = r4
            java.lang.Object r0 = r0.O(r1)
            if (r0 != r2) goto Lb6
            return r2
        Lb6:
            r1 = r5
        Lb7:
            com.apple.mediaservices.amsuikit.pageview.PageViewResult r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewResult) r0
            com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthPageViewOutcome r2 = new com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthPageViewOutcome
            r2.<init>(r1, r0)
            return r2
    }

    private static final kotlin.Unit showLoudAuthPageView$lambda$1(Nj.r r1, com.apple.mediaservices.amsuikit.pageview.PageViewResult r2) {
            java.lang.String r0 = "pageViewResult"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.u(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
