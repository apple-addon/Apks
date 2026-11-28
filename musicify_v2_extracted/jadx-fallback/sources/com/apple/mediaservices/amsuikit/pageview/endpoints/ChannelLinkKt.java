package com.apple.mediaservices.amsuikit.pageview.endpoints;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a@\u0010\n\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0081@¢\u0006\u0004\b\n\u0010\u000b\u001a,\u0010\r\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0083@¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "handlerFactory", "", "linkParams", "productCode", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "", "onComplete", "channelLink", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "channelLinkInternal", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "TAG", "Ljava/lang/String;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChannelLinkKt {
    private static final java.lang.String TAG = "ChannelLink";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt$channelLink$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt$channelLink$2", f = "ChannelLink.kt", l = {25}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory $handlerFactory;
        final /* synthetic */ java.lang.String $linkParams;
        final /* synthetic */ p308oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> $onComplete;
        final /* synthetic */ java.lang.String $productCode;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState $this_channelLink;
        int label;

        public AnonymousClass2(com.apple.mediaservices.amsuikit.pageview.PageViewState r1, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r2, java.lang.String r3, java.lang.String r4, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt.AnonymousClass2> r6) {
                r0 = this;
                r0.$this_channelLink = r1
                r0.$handlerFactory = r2
                r0.$linkParams = r3
                r0.$productCode = r4
                r0.$onComplete = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt$channelLink$2 r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt$channelLink$2
                com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r7.$this_channelLink
                com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r2 = r7.$handlerFactory
                java.lang.String r3 = r7.$linkParams
                java.lang.String r4 = r7.$productCode
                oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r5 = r7.$onComplete
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt$channelLink$2 r0 = (com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt.AnonymousClass2) r0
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
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)     // Catch: com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L41
                goto L29
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                com.apple.mediaservices.amsuikit.pageview.PageViewState r6 = r5.$this_channelLink     // Catch: com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L41
                com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r1 = r5.$handlerFactory     // Catch: com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L41
                java.lang.String r3 = r5.$linkParams     // Catch: com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L41
                java.lang.String r4 = r5.$productCode     // Catch: com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L41
                r5.label = r2     // Catch: com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L41
                java.lang.Object r6 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt.access$channelLinkInternal(r6, r1, r3, r4, r5)     // Catch: com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L41
                if (r6 != r0) goto L29
                return r0
            L29:
                java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L41
                boolean r6 = r6.booleanValue()     // Catch: com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L41
                if (r6 != 0) goto L34
                kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L41
                return r5
            L34:
                oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r5 = r5.$onComplete
                com.apple.mediaservices.amsuikit.pageview.PageViewResult$UpsellComplete r6 = new com.apple.mediaservices.amsuikit.pageview.PageViewResult$UpsellComplete
                r6.<init>(r2)
                r5.invoke(r6)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            L41:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt$channelLinkInternal$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt", f = "ChannelLink.kt", l = {48, 59}, m = "channelLinkInternal")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;

        public AnonymousClass1(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt.AnonymousClass1> r1) {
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
                java.lang.Object r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt.access$channelLinkInternal(r2, r2, r2, r2, r1)
                return r1
        }
    }

    public static final /* synthetic */ java.lang.Object access$channelLinkInternal(com.apple.mediaservices.amsuikit.pageview.PageViewState r0, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = channelLinkInternal(r0, r1, r2, r3, r4)
            return r0
    }

    public static final java.lang.Object channelLink(com.apple.mediaservices.amsuikit.pageview.PageViewState r8, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r9, java.lang.String r10, java.lang.String r11, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            Nj.G r0 = r8.getScope$AMSUIKit_release()
            ei.e r0 = r0.getCoroutineContext()
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt$channelLink$2 r1 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt$channelLink$2
            r7 = 0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            java.lang.Object r8 = Nj.C1699g.f(r0, r1, r13)
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            if (r8 != r9) goto L1c
            return r8
        L1c:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    private static final java.lang.Object channelLinkInternal(com.apple.mediaservices.amsuikit.pageview.PageViewState r10, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r11, java.lang.String r12, java.lang.String r13, kotlin.coroutines.Continuation<? super java.lang.Boolean> r14) {
            boolean r0 = r14 instanceof com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r14
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt$channelLinkInternal$1 r0 = (com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt$channelLinkInternal$1 r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt$channelLinkInternal$1
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r14 = r5.result
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.label
            r8 = 2
            r2 = 1
            r9 = 0
            if (r1 == 0) goto L4d
            if (r1 == r2) goto L36
            if (r1 != r8) goto L2e
            p020ai.r.b(r14)
            goto Lac
        L2e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L36:
            java.lang.Object r10 = r5.L$3
            r13 = r10
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r10 = r5.L$2
            r12 = r10
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r10 = r5.L$1
            r11 = r10
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r11 = (com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory) r11
            java.lang.Object r10 = r5.L$0
            com.apple.mediaservices.amsuikit.pageview.PageViewState r10 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r10
            p020ai.r.b(r14)
            goto L6a
        L4d:
            p020ai.r.b(r14)
            com.apple.mediaservices.amskit.bag.BagService r1 = r10.getBagService$AMSUIKit_release()
            r5.L$0 = r10
            r5.L$1 = r11
            r5.L$2 = r12
            r5.L$3 = r13
            r5.label = r2
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 7
            r7 = 0
            java.lang.Object r14 = com.apple.mediaservices.amskit.bag.BagService.createBag$default(r1, r2, r3, r4, r5, r6, r7)
            if (r14 != r0) goto L6a
            goto Lab
        L6a:
            com.apple.mediaservices.amskit.bindings.Expected r14 = (com.apple.mediaservices.amskit.bindings.Expected) r14
            java.lang.Object r14 = r14.getOrThrow()
            com.apple.mediaservices.amskit.bag.Bag r14 = (com.apple.mediaservices.amskit.bag.Bag) r14
            com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$Options$Companion r1 = com.apple.mediaservices.amskit.channellinking.ChannelLinkTask.Options.Companion
            com.apple.mediaservices.amskit.AMSKit r1 = r10.getAmsKit$AMSUIKit_release()
            com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$OptionsBuilder r2 = new com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$OptionsBuilder
            r2.<init>(r1, r14)
            com.apple.mediaservices.amskit.accounts.MediaAccount r14 = r10.getAccount$AMSUIKit_release()
            r2.setAccount(r14)
            com.apple.mediaservices.amskit.network.FinanceRequestHandler r11 = r11.make()
            r2.setHandler(r11)
            r2.setProductCode(r13)
            r2.setLinkParams(r12)
            com.apple.mediaservices.amskit.channellinking.ChannelLinkTask$Options r11 = r2.build()
            com.apple.mediaservices.amskit.channellinking.ChannelLinkTask r12 = com.apple.mediaservices.amskit.channellinking.ChannelLinkTask.INSTANCE
            com.apple.mediaservices.amskit.AMSKit r10 = r10.getAmsKit$AMSUIKit_release()
            r5.L$0 = r9
            r5.L$1 = r9
            r5.L$2 = r9
            r5.L$3 = r9
            r5.label = r8
            java.lang.Object r14 = r12.perform(r10, r11, r5)
            if (r14 != r0) goto Lac
        Lab:
            return r0
        Lac:
            com.apple.mediaservices.amskit.bindings.Expected r14 = (com.apple.mediaservices.amskit.bindings.Expected) r14
            boolean r10 = r14 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r10 == 0) goto Lc0
            com.apple.mediaservices.amskit.bindings.Expected$Success r14 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r14
            java.lang.Object r10 = r14.getValue()
            com.apple.mediaservices.amskit.channellinking.ChannelLinkResult r10 = (com.apple.mediaservices.amskit.channellinking.ChannelLinkResult) r10
            java.util.Objects.toString(r10)
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
        Lc0:
            boolean r10 = r14 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r10 == 0) goto Ldd
            com.apple.mediaservices.amskit.bindings.Expected$Failure r14 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r14
            com.apple.mediaservices.amskit.AMSException r10 = r14.getException()
            com.apple.mediaservices.amskit.AMSErrorCode r11 = r10.amsErrorCode
            com.apple.mediaservices.amskit.AMSErrorCode$Generic r12 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.UserCancelled
            if (r11 != r12) goto Ld3
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            return r10
        Ld3:
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r11 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r12 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError
            java.lang.String r13 = "ChannelLinkTask failed"
            r11.<init>(r12, r9, r10, r13)
            throw r11
        Ldd:
            ai.n r10 = new ai.n
            r10.<init>()
            throw r10
    }
}
