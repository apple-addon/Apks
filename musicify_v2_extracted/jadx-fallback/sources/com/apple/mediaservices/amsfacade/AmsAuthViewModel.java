package com.apple.mediaservices.amsfacade;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;", "authType", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "signInBundle", "", "startSignIn", "(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/content/Context;Landroid/os/Bundle;)V", "userClosedPageView", "()V", "reset", "Lcom/apple/mediaservices/amsfacade/AmsApi;", "amsApi", "Lcom/apple/mediaservices/amsfacade/AmsApi;", "", "TAG", "Ljava/lang/String;", "LQj/j0;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "_pageViewState", "LQj/j0;", "LQj/x0;", "pageViewState", "LQj/x0;", "getPageViewState", "()LQj/x0;", "LQj/i0;", "Lcom/apple/mediaservices/amsfacade/ErrorCode;", "_authResult", "LQj/i0;", "LQj/n0;", "authResult", "LQj/n0;", "getAuthResult", "()LQj/n0;", "LNj/r0;", "job", "LNj/r0;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AmsAuthViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    private final java.lang.String TAG;
    private final Qj.i0<com.apple.mediaservices.amsfacade.ErrorCode> _authResult;
    private final Qj.j0<com.apple.mediaservices.amsuikit.pageview.PageViewState> _pageViewState;
    private final com.apple.mediaservices.amsfacade.AmsApi amsApi;
    private final Qj.n0<com.apple.mediaservices.amsfacade.ErrorCode> authResult;
    private Nj.InterfaceC1721r0 job;
    private final Qj.x0<com.apple.mediaservices.amsuikit.pageview.PageViewState> pageViewState;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.AmsAuthViewModel$startSignIn$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsfacade.AmsAuthViewModel$startSignIn$1", f = "AmsAuthViewModel.kt", l = {35, 42, 47}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amsfacade.AmsApi.AuthType $authType;
        final /* synthetic */ android.content.Context $context;
        final /* synthetic */ android.os.Bundle $signInBundle;
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.mediaservices.amsfacade.AmsAuthViewModel this$0;

        public AnonymousClass1(com.apple.mediaservices.amsfacade.AmsAuthViewModel r1, android.content.Context r2, com.apple.mediaservices.amsfacade.AmsApi.AuthType r3, android.os.Bundle r4, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.AmsAuthViewModel.AnonymousClass1> r5) {
                r0 = this;
                r0.this$0 = r1
                r0.$context = r2
                r0.$authType = r3
                r0.$signInBundle = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        public static /* synthetic */ kotlin.Unit c(com.apple.mediaservices.amsfacade.AmsAuthViewModel r0, com.apple.mediaservices.amsuikit.pageview.PageViewState r1) {
                kotlin.Unit r0 = invokeSuspend$lambda$0(r0, r1)
                return r0
        }

        private static final kotlin.Unit invokeSuspend$lambda$0(com.apple.mediaservices.amsfacade.AmsAuthViewModel r0, com.apple.mediaservices.amsuikit.pageview.PageViewState r1) {
                Qj.j0 r0 = com.apple.mediaservices.amsfacade.AmsAuthViewModel.access$get_pageViewState$p(r0)
                r0.setValue(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.mediaservices.amsfacade.AmsAuthViewModel$startSignIn$1 r0 = new com.apple.mediaservices.amsfacade.AmsAuthViewModel$startSignIn$1
                com.apple.mediaservices.amsfacade.AmsAuthViewModel r1 = r6.this$0
                android.content.Context r2 = r6.$context
                com.apple.mediaservices.amsfacade.AmsApi$AuthType r3 = r6.$authType
                android.os.Bundle r4 = r6.$signInBundle
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.L$0 = r7
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsfacade.AmsAuthViewModel$startSignIn$1 r0 = (com.apple.mediaservices.amsfacade.AmsAuthViewModel.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r12.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r0 == 0) goto L2a
                if (r0 == r4) goto L25
                if (r0 == r3) goto L1c
                if (r0 != r2) goto L14
                p020ai.r.b(r13)
                goto L88
            L14:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1c:
                p020ai.r.b(r13)     // Catch: java.lang.Exception -> L21 java.util.concurrent.CancellationException -> L8b
                goto L88
            L21:
                r0 = move-exception
                r13 = r0
                r11 = r12
                goto L66
            L25:
                p020ai.r.b(r13)     // Catch: java.lang.Exception -> L21 java.util.concurrent.CancellationException -> L8b
                r11 = r12
                goto L4f
            L2a:
                p020ai.r.b(r13)
                java.lang.Object r13 = r12.L$0
                r7 = r13
                Nj.G r7 = (Nj.G) r7
                com.apple.mediaservices.amsfacade.AmsAuthViewModel r13 = r12.this$0     // Catch: java.lang.Exception -> L63 java.util.concurrent.CancellationException -> L8b
                com.apple.mediaservices.amsfacade.AmsApi r5 = com.apple.mediaservices.amsfacade.AmsAuthViewModel.access$getAmsApi$p(r13)     // Catch: java.lang.Exception -> L63 java.util.concurrent.CancellationException -> L8b
                android.content.Context r6 = r12.$context     // Catch: java.lang.Exception -> L63 java.util.concurrent.CancellationException -> L8b
                com.apple.mediaservices.amsfacade.AmsApi$AuthType r8 = r12.$authType     // Catch: java.lang.Exception -> L63 java.util.concurrent.CancellationException -> L8b
                android.os.Bundle r9 = r12.$signInBundle     // Catch: java.lang.Exception -> L63 java.util.concurrent.CancellationException -> L8b
                com.apple.mediaservices.amsfacade.AmsAuthViewModel r13 = r12.this$0     // Catch: java.lang.Exception -> L63 java.util.concurrent.CancellationException -> L8b
                com.apple.mediaservices.amsfacade.a r10 = new com.apple.mediaservices.amsfacade.a     // Catch: java.lang.Exception -> L63 java.util.concurrent.CancellationException -> L8b
                r10.<init>(r13)     // Catch: java.lang.Exception -> L63 java.util.concurrent.CancellationException -> L8b
                r12.label = r4     // Catch: java.lang.Exception -> L63 java.util.concurrent.CancellationException -> L8b
                r11 = r12
                java.lang.Object r13 = r5.performUISignIn$app_fuseRelease(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L60 java.util.concurrent.CancellationException -> L8b
                if (r13 != r1) goto L4f
                goto L87
            L4f:
                com.apple.mediaservices.amsfacade.ErrorCode r13 = (com.apple.mediaservices.amsfacade.ErrorCode) r13     // Catch: java.lang.Exception -> L60 java.util.concurrent.CancellationException -> L8b
                com.apple.mediaservices.amsfacade.AmsAuthViewModel r12 = r11.this$0     // Catch: java.lang.Exception -> L60 java.util.concurrent.CancellationException -> L8b
                Qj.i0 r12 = com.apple.mediaservices.amsfacade.AmsAuthViewModel.access$get_authResult$p(r12)     // Catch: java.lang.Exception -> L60 java.util.concurrent.CancellationException -> L8b
                r11.label = r3     // Catch: java.lang.Exception -> L60 java.util.concurrent.CancellationException -> L8b
                java.lang.Object r12 = r12.emit(r13, r11)     // Catch: java.lang.Exception -> L60 java.util.concurrent.CancellationException -> L8b
                if (r12 != r1) goto L88
                goto L87
            L60:
                r0 = move-exception
            L61:
                r13 = r0
                goto L66
            L63:
                r0 = move-exception
                r11 = r12
                goto L61
            L66:
                com.apple.mediaservices.amsfacade.AmsAuthViewModel r12 = r11.this$0
                com.apple.mediaservices.amsfacade.AmsAuthViewModel.access$getTAG$p(r12)
                com.apple.mediaservices.amsfacade.AmsAuthViewModel r12 = r11.this$0
                Qj.i0 r12 = com.apple.mediaservices.amsfacade.AmsAuthViewModel.access$get_authResult$p(r12)
                com.apple.mediaservices.amsfacade.ErrorCode r3 = new com.apple.mediaservices.amsfacade.ErrorCode
                com.apple.mediaservices.amsfacade.Error r4 = com.apple.mediaservices.amsfacade.Error.DefaultFailure
                java.lang.String r5 = r13.getMessage()
                r8 = 0
                r6 = 0
                r7 = 4
                r3.<init>(r4, r5, r6, r7, r8)
                r11.label = r2
                java.lang.Object r12 = r12.emit(r3, r11)
                if (r12 != r1) goto L88
            L87:
                return r1
            L88:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            L8b:
                r0 = move-exception
                r12 = r0
                throw r12
        }
    }

    public AmsAuthViewModel(android.app.Application r4) {
            r3 = this;
            java.lang.String r0 = "app"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.<init>(r4)
            com.apple.mediaservices.amsfacade.AmsApi r4 = com.apple.mediaservices.amsfacade.AmsApiKt.getAmsApi()
            r3.amsApi = r4
            java.lang.String r4 = "AmsAuthViewModel"
            r3.TAG = r4
            r4 = 0
            Qj.y0 r0 = Qj.z0.a(r4)
            r3._pageViewState = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r3.pageViewState = r0
            r0 = 6
            r1 = 1
            r2 = 0
            Qj.o0 r4 = Qj.q0.b(r1, r2, r4, r0)
            r3._authResult = r4
            Qj.k0 r4 = com.apple.android.music.library3.Q0.e(r4)
            r3.authResult = r4
            return
    }

    public static final /* synthetic */ com.apple.mediaservices.amsfacade.AmsApi access$getAmsApi$p(com.apple.mediaservices.amsfacade.AmsAuthViewModel r0) {
            com.apple.mediaservices.amsfacade.AmsApi r0 = r0.amsApi
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$p(com.apple.mediaservices.amsfacade.AmsAuthViewModel r0) {
            java.lang.String r0 = r0.TAG
            return r0
    }

    public static final /* synthetic */ Qj.i0 access$get_authResult$p(com.apple.mediaservices.amsfacade.AmsAuthViewModel r0) {
            Qj.i0<com.apple.mediaservices.amsfacade.ErrorCode> r0 = r0._authResult
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_pageViewState$p(com.apple.mediaservices.amsfacade.AmsAuthViewModel r0) {
            Qj.j0<com.apple.mediaservices.amsuikit.pageview.PageViewState> r0 = r0._pageViewState
            return r0
    }

    public static /* synthetic */ void startSignIn$default(com.apple.mediaservices.amsfacade.AmsAuthViewModel r0, com.apple.mediaservices.amsfacade.AmsApi.AuthType r1, android.content.Context r2, android.os.Bundle r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r0.startSignIn(r1, r2, r3)
            return
    }

    public final Qj.n0<com.apple.mediaservices.amsfacade.ErrorCode> getAuthResult() {
            r0 = this;
            Qj.n0<com.apple.mediaservices.amsfacade.ErrorCode> r0 = r0.authResult
            return r0
    }

    public final Qj.x0<com.apple.mediaservices.amsuikit.pageview.PageViewState> getPageViewState() {
            r0 = this;
            Qj.x0<com.apple.mediaservices.amsuikit.pageview.PageViewState> r0 = r0.pageViewState
            return r0
    }

    public final void reset() {
            r2 = this;
            Nj.r0 r0 = r2.job
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            r2.job = r1
            Qj.j0<com.apple.mediaservices.amsuikit.pageview.PageViewState> r0 = r2._pageViewState
            r0.setValue(r1)
            Qj.i0<com.apple.mediaservices.amsfacade.ErrorCode> r2 = r2._authResult
            r2.h()
            return
    }

    public final void startSignIn(com.apple.mediaservices.amsfacade.AmsApi.AuthType r8, android.content.Context r9, android.os.Bundle r10) {
            r7 = this;
            java.lang.String r0 = "authType"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r9, r0)
            Nj.r0 r0 = r7.job
            if (r0 == 0) goto L16
            boolean r0 = r0.isActive()
            r1 = 1
            if (r0 != r1) goto L16
            return
        L16:
            u3.a r0 = androidx.lifecycle.c0.a(r7)
            com.apple.mediaservices.amsfacade.AmsAuthViewModel$startSignIn$1 r1 = new com.apple.mediaservices.amsfacade.AmsAuthViewModel$startSignIn$1
            r6 = 0
            r2 = r7
            r4 = r8
            r3 = r9
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            r7 = 3
            r8 = 0
            Nj.J0 r7 = Nj.C1699g.c(r0, r8, r8, r1, r7)
            r2.job = r7
            return
    }

    public final void userClosedPageView() {
            r2 = this;
            Qj.j0<com.apple.mediaservices.amsuikit.pageview.PageViewState> r0 = r2._pageViewState
            r1 = 0
            r0.setValue(r1)
            Nj.r0 r2 = r2.job
            if (r2 == 0) goto Ld
            r2.a(r1)
        Ld:
            return
    }
}
