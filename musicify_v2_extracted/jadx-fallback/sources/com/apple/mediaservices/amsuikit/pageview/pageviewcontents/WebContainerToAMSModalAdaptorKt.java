package com.apple.mediaservices.amsuikit.pageview.pageviewcontents;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a4\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0081@¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;", "controller", "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;", "webHandler", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "", "onClose", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;", "wrapInAdaptorViewController", "(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebContainerToAMSModalAdaptorKt {
    private static final java.lang.String TAG = "WebContainerToAMSModalAdaptor";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerToAMSModalAdaptorKt", f = "WebContainerToAMSModalAdaptor.kt", l = {42}, m = "wrapInAdaptorViewController")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;

        public AnonymousClass1(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerToAMSModalAdaptorKt.AnonymousClass1> r1) {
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
                java.lang.Object r1 = com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerToAMSModalAdaptorKt.wrapInAdaptorViewController(r2, r2, r2, r1)
                return r1
        }
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebHandlerWithResult r0, p308oi.l r1, boolean r2) {
            kotlin.Unit r0 = wrapInAdaptorViewController$lambda$0(r0, r1, r2)
            return r0
    }

    public static final java.lang.Object wrapInAdaptorViewController(com.apple.mediaservices.amskit.webcontainers.WebViewController r5, com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebHandlerWithResult r6, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r7, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.WebContainerRoot> r8) {
            boolean r0 = r8 instanceof com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerToAMSModalAdaptorKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1 r0 = (com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerToAMSModalAdaptorKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1 r0 = new com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.L$1
            com.apple.mediaservices.amskit.webcontainers.AdaptorViewController r5 = (com.apple.mediaservices.amskit.webcontainers.AdaptorViewController) r5
            java.lang.Object r6 = r0.L$0
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.AdapterView r6 = (com.apple.mediaservices.amsuikit.pageview.pageviewcontents.AdapterView) r6
            p020ai.r.b(r8)
            goto L59
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            p020ai.r.b(r8)
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.AdapterView r8 = new com.apple.mediaservices.amsuikit.pageview.pageviewcontents.AdapterView
            com.apple.android.music.data.emoji.db.dao.b r2 = new com.apple.android.music.data.emoji.db.dao.b
            r4 = 1
            r2.<init>(r6, r4, r7)
            r8.<init>(r2)
            com.apple.mediaservices.amskit.webcontainers.AdaptorViewController r6 = new com.apple.mediaservices.amskit.webcontainers.AdaptorViewController
            r6.<init>(r5, r8)
            r0.L$0 = r8
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r5 = r6.present(r5, r0)
            if (r5 != r1) goto L57
            return r1
        L57:
            r5 = r6
            r6 = r8
        L59:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$WebContainerRoot r7 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$WebContainerRoot
            r7.<init>(r5, r6)
            return r7
    }

    private static final kotlin.Unit wrapInAdaptorViewController$lambda$0(com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebHandlerWithResult r0, p308oi.l r1, boolean r2) {
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.getResult()
            if (r0 != 0) goto Lc
            com.apple.mediaservices.amsuikit.pageview.PageViewResult$UserCancelled r0 = com.apple.mediaservices.amsuikit.pageview.PageViewResult.UserCancelled.INSTANCE
            r1.invoke(r0)
            goto L14
        Lc:
            com.apple.mediaservices.amsuikit.pageview.PageViewResult$WebContainerResult r2 = new com.apple.mediaservices.amsuikit.pageview.PageViewResult$WebContainerResult
            r2.<init>(r0)
            r1.invoke(r2)
        L14:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
