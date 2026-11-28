package com.apple.mediaservices.amsuikit.pageview.sheets;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt$VerifyView$3$1$2", f = "VerifySMSView.kt", l = {103}, m = "invokeSuspend")
public final class VerifySMSViewKt$VerifyView$3$1$2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory $handlerFactory;
    final /* synthetic */ p308oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS, kotlin.Unit> $onRequestNewCode;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState $state;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS $verifySMS;
    int label;

    public VerifySMSViewKt$VerifyView$3$1$2(com.apple.mediaservices.amsuikit.pageview.PageViewState r1, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS r2, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r3, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS, kotlin.Unit> r4, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt$VerifyView$3$1$2> r5) {
            r0 = this;
            r0.$state = r1
            r0.$verifySMS = r2
            r0.$handlerFactory = r3
            r0.$onRequestNewCode = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt$VerifyView$3$1$2 r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt$VerifyView$3$1$2
            com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r6.$state
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r2 = r6.$verifySMS
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r3 = r6.$handlerFactory
            oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS, kotlin.Unit> r4 = r6.$onRequestNewCode
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt$VerifyView$3$1$2 r0 = (com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt$VerifyView$3$1$2) r0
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
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.label
            r2 = 1
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L17
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> Le com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L13
            r8 = r9
            goto L4f
        Le:
            r0 = move-exception
            r10 = r0
            r8 = r9
            goto L81
        L13:
            r0 = move-exception
            r10 = r0
            r8 = r9
            goto L6e
        L17:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L1f:
            p020ai.r.b(r10)
            com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r9.$state     // Catch: java.lang.Throwable -> L68 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6b
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r10 = r9.$verifySMS     // Catch: java.lang.Throwable -> L68 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6b
            java.lang.String r10 = r10.getMsisdn()     // Catch: java.lang.Throwable -> L68 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6b
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r3 = r9.$verifySMS     // Catch: java.lang.Throwable -> L68 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6b
            java.lang.String r3 = r3.getProductCode()     // Catch: java.lang.Throwable -> L68 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6b
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r4 = r9.$verifySMS     // Catch: java.lang.Throwable -> L68 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6b
            java.lang.String r4 = r4.getCarrier()     // Catch: java.lang.Throwable -> L68 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6b
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r5 = r9.$verifySMS     // Catch: java.lang.Throwable -> L68 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6b
            java.lang.String r5 = r5.getCarrierName()     // Catch: java.lang.Throwable -> L68 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6b
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r6 = r9.$handlerFactory     // Catch: java.lang.Throwable -> L68 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6b
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r7 = r9.$verifySMS     // Catch: java.lang.Throwable -> L68 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6b
            java.lang.String r7 = r7.getSessionId()     // Catch: java.lang.Throwable -> L68 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6b
            r9.label = r2     // Catch: java.lang.Throwable -> L68 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6b
            r8 = r9
            r2 = r10
            java.lang.Object r10 = com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.sendSMS(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L62 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L65
            if (r10 != r0) goto L4f
            return r0
        L4f:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r10 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS) r10     // Catch: java.lang.Throwable -> L62 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L65
            oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS, kotlin.Unit> r9 = r8.$onRequestNewCode     // Catch: java.lang.Throwable -> L62 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L65
            r9.invoke(r10)     // Catch: java.lang.Throwable -> L62 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L65
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r9 = r8.$verifySMS
            z0.t0 r9 = r9.isResendCodeLoading()
        L5c:
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            r9.setValue(r10)
            goto L7e
        L62:
            r0 = move-exception
        L63:
            r10 = r0
            goto L81
        L65:
            r0 = move-exception
        L66:
            r10 = r0
            goto L6e
        L68:
            r0 = move-exception
            r8 = r9
            goto L63
        L6b:
            r0 = move-exception
            r8 = r9
            goto L66
        L6e:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r9 = r8.$verifySMS     // Catch: java.lang.Throwable -> L62
            z0.t0 r9 = r9.getError()     // Catch: java.lang.Throwable -> L62
            r9.setValue(r10)     // Catch: java.lang.Throwable -> L62
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r9 = r8.$verifySMS
            z0.t0 r9 = r9.isResendCodeLoading()
            goto L5c
        L7e:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L81:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r9 = r8.$verifySMS
            z0.t0 r9 = r9.isResendCodeLoading()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r9.setValue(r0)
            throw r10
    }
}
