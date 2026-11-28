package com.apple.mediaservices.amsuikit.pageview.sheets;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt$SendSMSView$2$1$2", f = "SendSMSView.kt", l = {71}, m = "invokeSuspend")
public final class SendSMSViewKt$SendSMSView$2$1$2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory $handlerFactory;
    final /* synthetic */ p308oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS, kotlin.Unit> $onContinue;
    final /* synthetic */ java.lang.String $phoneNumber;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.SendSMS $sendSMS;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState $state;
    int label;

    public SendSMSViewKt$SendSMSView$2$1$2(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.SendSMS r1, com.apple.mediaservices.amsuikit.pageview.PageViewState r2, java.lang.String r3, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r4, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS, kotlin.Unit> r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt$SendSMSView$2$1$2> r6) {
            r0 = this;
            r0.$sendSMS = r1
            r0.$state = r2
            r0.$phoneNumber = r3
            r0.$handlerFactory = r4
            r0.$onContinue = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt$SendSMSView$2$1$2 r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt$SendSMSView$2$1$2
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$SendSMS r1 = r7.$sendSMS
            com.apple.mediaservices.amsuikit.pageview.PageViewState r2 = r7.$state
            java.lang.String r3 = r7.$phoneNumber
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r4 = r7.$handlerFactory
            oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS, kotlin.Unit> r5 = r7.$onContinue
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt$SendSMSView$2$1$2 r0 = (com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt$SendSMSView$2$1$2) r0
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
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.label
            r2 = 1
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L17
            p020ai.r.b(r14)     // Catch: java.lang.Throwable -> Le com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L13
            r10 = r13
            goto L53
        Le:
            r0 = move-exception
            r14 = r0
            r10 = r13
            goto L85
        L13:
            r0 = move-exception
            r14 = r0
            r10 = r13
            goto L72
        L17:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L1f:
            p020ai.r.b(r14)
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$SendSMS r14 = r13.$sendSMS
            z0.t0 r14 = r14.isLoading()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r14.setValue(r1)
            com.apple.mediaservices.amsuikit.pageview.PageViewState r3 = r13.$state     // Catch: java.lang.Throwable -> L6c com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6f
            java.lang.String r4 = r13.$phoneNumber     // Catch: java.lang.Throwable -> L6c com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6f
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$SendSMS r14 = r13.$sendSMS     // Catch: java.lang.Throwable -> L6c com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6f
            java.lang.String r5 = r14.getProductCode()     // Catch: java.lang.Throwable -> L6c com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6f
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$SendSMS r14 = r13.$sendSMS     // Catch: java.lang.Throwable -> L6c com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6f
            java.lang.String r6 = r14.getCarrier()     // Catch: java.lang.Throwable -> L6c com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6f
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$SendSMS r14 = r13.$sendSMS     // Catch: java.lang.Throwable -> L6c com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6f
            java.lang.String r7 = r14.getCarrierName()     // Catch: java.lang.Throwable -> L6c com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6f
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r8 = r13.$handlerFactory     // Catch: java.lang.Throwable -> L6c com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6f
            r13.label = r2     // Catch: java.lang.Throwable -> L6c com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L6f
            r9 = 0
            r11 = 32
            r12 = 0
            r10 = r13
            java.lang.Object r14 = com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.sendSMS$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L66 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L69
            if (r14 != r0) goto L53
            return r0
        L53:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r14 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS) r14     // Catch: java.lang.Throwable -> L66 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L69
            oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS, kotlin.Unit> r13 = r10.$onContinue     // Catch: java.lang.Throwable -> L66 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L69
            r13.invoke(r14)     // Catch: java.lang.Throwable -> L66 com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L69
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$SendSMS r13 = r10.$sendSMS
            z0.t0 r13 = r13.isLoading()
        L60:
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            r13.setValue(r14)
            goto L82
        L66:
            r0 = move-exception
        L67:
            r14 = r0
            goto L85
        L69:
            r0 = move-exception
        L6a:
            r14 = r0
            goto L72
        L6c:
            r0 = move-exception
            r10 = r13
            goto L67
        L6f:
            r0 = move-exception
            r10 = r13
            goto L6a
        L72:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$SendSMS r13 = r10.$sendSMS     // Catch: java.lang.Throwable -> L66
            z0.t0 r13 = r13.getError()     // Catch: java.lang.Throwable -> L66
            r13.setValue(r14)     // Catch: java.lang.Throwable -> L66
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$SendSMS r13 = r10.$sendSMS
            z0.t0 r13 = r13.isLoading()
            goto L60
        L82:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L85:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$SendSMS r13 = r10.$sendSMS
            z0.t0 r13 = r13.isLoading()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r13.setValue(r0)
            throw r14
    }
}
