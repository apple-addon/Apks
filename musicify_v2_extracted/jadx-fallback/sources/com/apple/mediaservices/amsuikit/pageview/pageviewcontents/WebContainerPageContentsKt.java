package com.apple.mediaservices.amsuikit.pageview.pageviewcontents;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a4\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"TAG", "", "handleWebContainerPage", "", "displayPage", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "modal", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "url", "pageViewContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebContainerPageContentsKt {
    private static final java.lang.String TAG = "WebContainerPageContents";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerPageContentsKt$handleWebContainerPage$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerPageContentsKt$handleWebContainerPage$1", f = "WebContainerPageContents.kt", l = {52, 62, 63, 94, 100}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents $displayPage;
        final /* synthetic */ com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> $modal;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContext $pageViewContext;
        final /* synthetic */ java.lang.String $url;
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;

        public AnonymousClass1(com.apple.mediaservices.amsuikit.pageview.PageViewContext r1, java.lang.String r2, com.apple.mediaservices.amsuikit.pageview.PageViewContents r3, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r4, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerPageContentsKt.AnonymousClass1> r5) {
                r0 = this;
                r0.$pageViewContext = r1
                r0.$url = r2
                r0.$displayPage = r3
                r0.$modal = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        public static /* synthetic */ kotlin.Unit c(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal r0, com.apple.mediaservices.amsuikit.pageview.PageViewResult r1) {
                kotlin.Unit r0 = invokeSuspend$lambda$1(r0, r1)
                return r0
        }

        private static final kotlin.Unit invokeSuspend$lambda$1(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal r0, com.apple.mediaservices.amsuikit.pageview.PageViewResult r1) {
                r0.requestClose$AMSUIKit_release(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerPageContentsKt$handleWebContainerPage$1 r0 = new com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerPageContentsKt$handleWebContainerPage$1
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r6.$pageViewContext
                java.lang.String r2 = r6.$url
                com.apple.mediaservices.amsuikit.pageview.PageViewContents r3 = r6.$displayPage
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r4 = r6.$modal
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerPageContentsKt$handleWebContainerPage$1 r0 = (com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerPageContentsKt.AnonymousClass1) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r29) {
                r28 = this;
                r4 = r28
                java.lang.String r7 = "Error: url is not supported "
                fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r4.label
                r9 = 0
                r10 = 5
                r11 = 4
                r12 = 3
                r1 = 2
                r2 = 1
                if (r0 == 0) goto L61
                if (r0 == r2) goto L5b
                if (r0 == r1) goto L4f
                if (r0 == r12) goto L3c
                if (r0 == r11) goto L31
                if (r0 != r10) goto L29
                java.lang.Object r0 = r4.L$0
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$WebContainerRoot r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.WebContainerRoot) r0
                p020ai.r.b(r29)     // Catch: java.lang.Throwable -> L26
                r1 = r0
                r0 = r29
                goto L185
            L26:
                r0 = move-exception
                goto L1b8
            L29:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L31:
                java.lang.Object r0 = r4.L$0
                com.apple.mediaservices.amskit.webcontainers.WebViewController r0 = (com.apple.mediaservices.amskit.webcontainers.WebViewController) r0
                p020ai.r.b(r29)     // Catch: java.lang.Throwable -> L26
                r1 = r29
                goto L167
            L3c:
                java.lang.Object r0 = r4.L$1
                com.apple.mediaservices.amskit.bag.Bag r0 = (com.apple.mediaservices.amskit.bag.Bag) r0
                java.lang.Object r1 = r4.L$0
                com.apple.mediaservices.amskit.accounts.MediaAccount r1 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r1
                p020ai.r.b(r29)     // Catch: java.lang.Throwable -> L26
                r2 = r29
            L49:
                r17 = r0
                r20 = r1
                goto Le8
            L4f:
                java.lang.Object r0 = r4.L$0
                com.apple.mediaservices.amskit.accounts.MediaAccount r0 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r0
                p020ai.r.b(r29)     // Catch: java.lang.Throwable -> L26
                r1 = r0
                r0 = r29
                goto Lce
            L5b:
                p020ai.r.b(r29)     // Catch: java.lang.Throwable -> L26
                r0 = r29
                goto L94
            L61:
                p020ai.r.b(r29)
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r4.$pageViewContext     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amskit.accounts.MediaAccount r0 = r0.getAccount()     // Catch: java.lang.Throwable -> L26
                if (r0 != 0) goto L9e
                com.apple.mediaservices.amskit.accounts.AccountProvider r0 = new com.apple.mediaservices.amskit.accounts.AccountProvider     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r3 = r4.$pageViewContext     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amskit.AMSKit r3 = r3.getAmsKit()     // Catch: java.lang.Throwable -> L26
                r0.<init>(r3)     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r3 = r4.$pageViewContext     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amskit.AMSKit r3 = r3.getAmsKit()     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amskit.AndroidBundleInfo r3 = r3.getBundleInfo()     // Catch: java.lang.Throwable -> L26
                java.lang.String r3 = r3.getAccountClientIdentifier()     // Catch: java.lang.Throwable -> L26
                java.lang.String r5 = "getAccountClientIdentifier(...)"
                kotlin.jvm.internal.l.f(r3, r5)     // Catch: java.lang.Throwable -> L26
                r4.label = r2     // Catch: java.lang.Throwable -> L26
                java.lang.Object r0 = r0.getLocalMediaAccount(r3, r4)     // Catch: java.lang.Throwable -> L26
                if (r0 != r8) goto L94
                goto L184
            L94:
                com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0     // Catch: java.lang.Throwable -> L26
                java.lang.Object r0 = r0.getOrThrow()     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amskit.accounts.MediaAccount r0 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r0     // Catch: java.lang.Throwable -> L26
                if (r0 == 0) goto La0
            L9e:
                r13 = r0
                goto Lb6
            La0:
                com.apple.mediaservices.amskit.AMSException r13 = new com.apple.mediaservices.amskit.AMSException     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amskit.AMSException$ErrorCode r14 = com.apple.mediaservices.amskit.AMSException.ErrorCode.accountMissing     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amskit.AMSException$Category r15 = com.apple.mediaservices.amskit.AMSException.Category.Accounts     // Catch: java.lang.Throwable -> L26
                java.lang.String r16 = "getLocalMediaAccount returned null"
                r18 = 0
                r19 = 0
                r20 = 56
                r21 = 0
                r17 = 0
                r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21)     // Catch: java.lang.Throwable -> L26
                throw r13     // Catch: java.lang.Throwable -> L26
            Lb6:
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r4.$pageViewContext     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amskit.bag.BagService r0 = r0.getBagService()     // Catch: java.lang.Throwable -> L26
                r4.L$0 = r13     // Catch: java.lang.Throwable -> L26
                r4.label = r1     // Catch: java.lang.Throwable -> L26
                r5 = 7
                r6 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                java.lang.Object r0 = com.apple.mediaservices.amskit.bag.BagService.createBag$default(r0, r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L26
                if (r0 != r8) goto Lcd
                goto L184
            Lcd:
                r1 = r13
            Lce:
                com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0     // Catch: java.lang.Throwable -> L26
                java.lang.Object r0 = r0.getOrThrow()     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amskit.bag.Bag r0 = (com.apple.mediaservices.amskit.bag.Bag) r0     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.PageView r2 = com.apple.mediaservices.amsuikit.pageview.PageView.INSTANCE     // Catch: java.lang.Throwable -> L26
                java.lang.String r3 = r4.$url     // Catch: java.lang.Throwable -> L26
                r4.L$0 = r1     // Catch: java.lang.Throwable -> L26
                r4.L$1 = r0     // Catch: java.lang.Throwable -> L26
                r4.label = r12     // Catch: java.lang.Throwable -> L26
                java.lang.Object r2 = r2.isSupportedURL(r3, r0, r4)     // Catch: java.lang.Throwable -> L26
                if (r2 != r8) goto L49
                goto L184
            Le8:
                java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> L26
                boolean r0 = r2.booleanValue()     // Catch: java.lang.Throwable -> L26
                java.lang.String r1 = r4.$url     // Catch: java.lang.Throwable -> L26
                if (r0 == 0) goto L1a2
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory r24 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r4.$pageViewContext     // Catch: java.lang.Throwable -> L26
                android.content.Context r13 = r0.getContext()     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r4.$pageViewContext     // Catch: java.lang.Throwable -> L26
                Nj.G r14 = r0.getScope()     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r4.$pageViewContext     // Catch: java.lang.Throwable -> L26
                Qj.j0 r15 = r0.getTintColorHint()     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r4.$pageViewContext     // Catch: java.lang.Throwable -> L26
                Qj.j0 r16 = r0.getActivityContextHint()     // Catch: java.lang.Throwable -> L26
                r12 = r24
                r12.<init>(r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> L26
                r24 = r12
                com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler r0 = new com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r4.$pageViewContext     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.PageViewState$WebContainerOptions r1 = r1.getWebContainerOptions()     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r2 = r4.$pageViewContext     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler r2 = r2.makeWebContainerPageContentsHandlerFactory()     // Catch: java.lang.Throwable -> L26
                r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amskit.webcontainers.WebViewController r18 = new com.apple.mediaservices.amskit.webcontainers.WebViewController     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r4.$pageViewContext     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amskit.AMSKit r19 = r1.getAmsKit()     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r4.$pageViewContext     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amskit.bag.BagService r21 = r1.getBagService()     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r4.$pageViewContext     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amskit.idms.IdMSBagService r22 = r1.getIdMSBagService()     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r4.$pageViewContext     // Catch: java.lang.Throwable -> L26
                Nj.G r25 = r1.getScope()     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r4.$pageViewContext     // Catch: java.lang.Throwable -> L26
                android.content.Context r26 = r1.getContext()     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r4.$pageViewContext     // Catch: java.lang.Throwable -> L26
                Qj.j0 r27 = r1.getActivityContextHint()     // Catch: java.lang.Throwable -> L26
                r23 = r0
                r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26, r27)     // Catch: java.lang.Throwable -> L26
                r0 = r18
                r1 = r23
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r2 = r4.$modal     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.pageviewcontents.b r3 = new com.apple.mediaservices.amsuikit.pageview.pageviewcontents.b     // Catch: java.lang.Throwable -> L26
                r3.<init>(r2)     // Catch: java.lang.Throwable -> L26
                r4.L$0 = r0     // Catch: java.lang.Throwable -> L26
                r4.L$1 = r9     // Catch: java.lang.Throwable -> L26
                r4.label = r11     // Catch: java.lang.Throwable -> L26
                java.lang.Object r1 = com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerToAMSModalAdaptorKt.wrapInAdaptorViewController(r0, r1, r3, r4)     // Catch: java.lang.Throwable -> L26
                if (r1 != r8) goto L167
                goto L184
            L167:
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$WebContainerRoot r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.WebContainerRoot) r1     // Catch: java.lang.Throwable -> L26
                java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> L26
                java.lang.String r3 = r4.$url     // Catch: java.lang.Throwable -> L26
                r2.<init>(r3)     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r3 = r4.$pageViewContext     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amsuikit.pageview.PageViewState$WebContainerOptions r3 = r3.getWebContainerOptions()     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r3.getPageData()     // Catch: java.lang.Throwable -> L26
                r4.L$0 = r1     // Catch: java.lang.Throwable -> L26
                r4.label = r10     // Catch: java.lang.Throwable -> L26
                java.lang.Object r0 = r0.loadURL(r2, r3, r4)     // Catch: java.lang.Throwable -> L26
                if (r0 != r8) goto L185
            L184:
                return r8
            L185:
                com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0     // Catch: java.lang.Throwable -> L26
                boolean r2 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L26
                if (r2 != 0) goto L19b
                boolean r0 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L26
                if (r0 == 0) goto L195
                com.apple.mediaservices.amsuikit.pageview.PageViewContents r0 = r4.$displayPage     // Catch: java.lang.Throwable -> L26
                r0.updateDisplayPage(r1)     // Catch: java.lang.Throwable -> L26
                goto L1c4
            L195:
                ai.n r0 = new ai.n     // Catch: java.lang.Throwable -> L26
                r0.<init>()     // Catch: java.lang.Throwable -> L26
                throw r0     // Catch: java.lang.Throwable -> L26
            L19b:
                com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0     // Catch: java.lang.Throwable -> L26
                com.apple.mediaservices.amskit.AMSException r0 = r0.getException()     // Catch: java.lang.Throwable -> L26
                throw r0     // Catch: java.lang.Throwable -> L26
            L1a2:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L26
                r0.<init>(r7)     // Catch: java.lang.Throwable -> L26
                r0.append(r1)     // Catch: java.lang.Throwable -> L26
                java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L26
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L26
                java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L26
                r1.<init>(r0)     // Catch: java.lang.Throwable -> L26
                throw r1     // Catch: java.lang.Throwable -> L26
            L1b8:
                com.apple.mediaservices.amsuikit.pageview.PageViewContents r1 = r4.$displayPage
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error r2 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error
                int r3 = com.apple.applemediaservices.amsuikit.R.string.error_general_error
                r2.<init>(r3, r0, r9)
                r1.updateDisplayPage(r2)
            L1c4:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public static final void handleWebContainerPage(com.apple.mediaservices.amsuikit.pageview.PageViewContents r8, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r9, java.lang.String r10, com.apple.mediaservices.amsuikit.pageview.PageViewContext r11) {
            java.lang.String r0 = "displayPage"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "modal"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "pageViewContext"
            kotlin.jvm.internal.l.g(r11, r0)
            Nj.G r0 = r11.getScope()
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerPageContentsKt$handleWebContainerPage$1 r2 = new com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerPageContentsKt$handleWebContainerPage$1
            r7 = 0
            r5 = r8
            r6 = r9
            r4 = r10
            r3 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            r8 = 2
            r9 = 0
            Nj.C1699g.c(r0, r1, r9, r2, r8)
            return
    }
}
