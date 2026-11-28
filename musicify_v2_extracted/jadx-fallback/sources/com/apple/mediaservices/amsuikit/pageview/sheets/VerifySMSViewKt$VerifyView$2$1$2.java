package com.apple.mediaservices.amsuikit.pageview.sheets;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt$VerifyView$2$1$2", f = "VerifySMSView.kt", l = {77}, m = "invokeSuspend")
public final class VerifySMSViewKt$VerifyView$2$1$2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory $handlerFactory;
    final /* synthetic */ p308oi.a<kotlin.Unit> $onClose;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState $state;
    final /* synthetic */ java.lang.String $verificationCode;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS $verifySMS;
    int label;

    public VerifySMSViewKt$VerifyView$2$1$2(com.apple.mediaservices.amsuikit.pageview.PageViewState r1, java.lang.String r2, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS r3, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r4, p308oi.a<kotlin.Unit> r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt$VerifyView$2$1$2> r6) {
            r0 = this;
            r0.$state = r1
            r0.$verificationCode = r2
            r0.$verifySMS = r3
            r0.$handlerFactory = r4
            r0.$onClose = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt$VerifyView$2$1$2 r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt$VerifyView$2$1$2
            com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r7.$state
            java.lang.String r2 = r7.$verificationCode
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r3 = r7.$verifySMS
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r4 = r7.$handlerFactory
            oi.a<kotlin.Unit> r5 = r7.$onClose
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt$VerifyView$2$1$2 r0 = (com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt$VerifyView$2$1$2) r0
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
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            p020ai.r.b(r6)     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> Lf
            goto L2d
        Ld:
            r6 = move-exception
            goto L51
        Lf:
            r6 = move-exception
            goto L3e
        L11:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L19:
            p020ai.r.b(r6)
            com.apple.mediaservices.amsuikit.pageview.PageViewState r6 = r5.$state     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> Lf
            java.lang.String r1 = r5.$verificationCode     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> Lf
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r3 = r5.$verifySMS     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> Lf
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r4 = r5.$handlerFactory     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> Lf
            r5.label = r2     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> Lf
            java.lang.Object r6 = com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.verifySMS(r6, r1, r3, r4, r5)     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> Lf
            if (r6 != r0) goto L2d
            return r0
        L2d:
            oi.a<kotlin.Unit> r6 = r5.$onClose     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> Lf
            r6.invoke()     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> Lf
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r5 = r5.$verifySMS
            z0.t0 r5 = r5.isContinueLoading()
        L38:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r5.setValue(r6)
            goto L4e
        L3e:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r0 = r5.$verifySMS     // Catch: java.lang.Throwable -> Ld
            z0.t0 r0 = r0.getError()     // Catch: java.lang.Throwable -> Ld
            r0.setValue(r6)     // Catch: java.lang.Throwable -> Ld
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r5 = r5.$verifySMS
            z0.t0 r5 = r5.isContinueLoading()
            goto L38
        L4e:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L51:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r5 = r5.$verifySMS
            z0.t0 r5 = r5.isContinueLoading()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r5.setValue(r0)
            throw r6
    }
}
