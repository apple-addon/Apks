package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a;\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\fH\u0081@¢\u0006\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015*$\b\u0000\u0010\u0018\"\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060\u00162\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060\u0016¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "dialogRequest", "", "allowDismiss", "enableBackButton", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "", "onClose", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;", "createUIDialog", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;ZZLoi/l;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "Landroid/app/Activity;", "awaitActivity", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "LHj/a;", "ACTIVITY_CONTEXT_TIMEOUT", "J", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "PageViewModalState", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PageViewStateKt {
    private static final long ACTIVITY_CONTEXT_TIMEOUT = 0;
    private static final java.lang.String TAG = "PageViewState";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Landroid/app/Activity;", "<anonymous>", "(LNj/G;)Landroid/app/Activity;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2", f = "PageViewState.kt", l = {336}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super android.app.Activity>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState $this_awaitActivity;
        int label;

        public AnonymousClass2(com.apple.mediaservices.amsuikit.pageview.PageViewState r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.PageViewStateKt.AnonymousClass2> r2) {
                r0 = this;
                r0.$this_awaitActivity = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2 r1 = new com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2
                com.apple.mediaservices.amsuikit.pageview.PageViewState r0 = r0.$this_awaitActivity
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super android.app.Activity> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2 r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewStateKt.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super android.app.Activity> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.mediaservices.amsuikit.pageview.PageViewState r4 = r3.$this_awaitActivity
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r4 = r4.getPageViewContext$AMSUIKit_release()
                Qj.j0 r4 = r4.getActivityContextHint()
                com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2$invokeSuspend$$inlined$mapNotNull$1 r1 = new com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2$invokeSuspend$$inlined$mapNotNull$1
                r1.<init>(r4)
                r3.label = r2
                java.lang.Object r3 = com.apple.android.music.library3.Q0.v(r1, r3)
                if (r3 != r0) goto L30
                return r0
            L30:
                return r3
        }
    }

    static {
            int r0 = Hj.a.f6551d
            r0 = 2
            Hj.c r1 = Hj.c.SECONDS
            long r0 = Gj.C1149a.u(r0, r1)
            com.apple.mediaservices.amsuikit.pageview.PageViewStateKt.ACTIVITY_CONTEXT_TIMEOUT = r0
            return
    }

    public static /* synthetic */ kotlin.Unit a(java.util.concurrent.atomic.AtomicBoolean r0, p308oi.l r1, com.apple.mediaservices.amskit.dialoghandling.DialogRequest r2, com.apple.mediaservices.amskit.bindings.Expected r3) {
            kotlin.Unit r0 = createUIDialog$lambda$2(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ android.app.Activity access$awaitActivity$liveActivity(java.lang.ref.WeakReference r0) {
            android.app.Activity r0 = awaitActivity$liveActivity(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState.Dialog access$createUIDialog(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r0, boolean r1, boolean r2, p308oi.l r3) {
            com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog r0 = createUIDialog(r0, r1, r2, r3)
            return r0
    }

    public static final java.lang.Object awaitActivity(com.apple.mediaservices.amsuikit.pageview.PageViewState r4, kotlin.coroutines.Continuation<? super android.app.Activity> r5) {
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r4.getPageViewContext$AMSUIKit_release()
            Qj.j0 r0 = r0.getActivityContextHint()
            java.lang.Object r0 = r0.getValue()
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            android.app.Activity r0 = awaitActivity$liveActivity(r0)
            if (r0 != 0) goto L25
            long r0 = com.apple.mediaservices.amsuikit.pageview.PageViewStateKt.ACTIVITY_CONTEXT_TIMEOUT
            com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2 r2 = new com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2
            r3 = 0
            r2.<init>(r4, r3)
            long r0 = Nj.S.e(r0)
            java.lang.Object r4 = Nj.S0.d(r0, r2, r5)
            return r4
        L25:
            return r0
    }

    private static final android.app.Activity awaitActivity$liveActivity(java.lang.ref.WeakReference<android.content.Context> r2) {
            java.lang.Object r2 = r2.get()
            android.content.Context r2 = (android.content.Context) r2
            r0 = 0
            if (r2 == 0) goto L1d
            android.app.Activity r2 = com.apple.mediaservices.amsuikit.utils.ContextUtilsKt.findActivity(r2)
            if (r2 == 0) goto L1d
            boolean r1 = r2.isDestroyed()
            if (r1 != 0) goto L1d
            boolean r1 = r2.isFinishing()
            if (r1 == 0) goto L1c
            goto L1d
        L1c:
            return r2
        L1d:
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewResult.DialogResult b(com.apple.mediaservices.amskit.dialoghandling.DialogResult r0) {
            com.apple.mediaservices.amsuikit.pageview.PageViewResult$DialogResult r0 = createUIDialog$lambda$2$lambda$0(r0)
            return r0
    }

    private static final com.apple.mediaservices.amsuikit.pageview.PageViewState.Dialog createUIDialog(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r3, boolean r4, boolean r5, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r6) {
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog r1 = new com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog
            com.apple.mediaservices.amsuikit.pageview.r r2 = new com.apple.mediaservices.amsuikit.pageview.r
            r2.<init>(r0, r6, r3)
            r1.<init>(r3, r4, r5, r2)
            return r1
    }

    private static final kotlin.Unit createUIDialog$lambda$2(java.util.concurrent.atomic.AtomicBoolean r2, p308oi.l r3, com.apple.mediaservices.amskit.dialoghandling.DialogRequest r4, com.apple.mediaservices.amskit.bindings.Expected r5) {
            java.lang.String r0 = "dialogResult"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 1
            boolean r2 = r2.getAndSet(r0)
            if (r2 == 0) goto Lf
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        Lf:
            K.Z0 r2 = new K.Z0
            r0 = 4
            r2.<init>(r0)
            com.apple.mediaservices.amskit.bindings.Expected r2 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r5, r2)
            boolean r5 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r5 == 0) goto L24
            com.apple.mediaservices.amskit.bindings.Expected$Success r2 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r2
            java.lang.Object r2 = r2.getValue()
            goto L45
        L24:
            boolean r5 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r5 == 0) goto L4d
            com.apple.mediaservices.amskit.bindings.Expected$Failure r2 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r2
            r2.getException()
            com.apple.mediaservices.amsuikit.pageview.PageViewResult$Error r2 = new com.apple.mediaservices.amsuikit.pageview.PageViewResult$Error
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Dialog closed without valid action:  "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5.<init>(r4)
            r2.<init>(r5)
        L45:
            com.apple.mediaservices.amsuikit.pageview.PageViewResult r2 = (com.apple.mediaservices.amsuikit.pageview.PageViewResult) r2
            r3.invoke(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L4d:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
    }

    private static final com.apple.mediaservices.amsuikit.pageview.PageViewResult.DialogResult createUIDialog$lambda$2$lambda$0(com.apple.mediaservices.amskit.dialoghandling.DialogResult r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amsuikit.pageview.PageViewResult$DialogResult r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewResult$DialogResult
            r0.<init>(r1)
            return r0
    }
}
