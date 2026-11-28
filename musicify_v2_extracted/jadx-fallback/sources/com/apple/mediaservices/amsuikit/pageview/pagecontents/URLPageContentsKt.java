package com.apple.mediaservices.amsuikit.pageview.pagecontents;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a4\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tH\u0001\u001a4\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0001\u001a4\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0005H\u0001\u001a:\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0005H\u0083@¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"handleURLPageStyle", "", "style", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$URL;", "pageViewContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "pageViewContents", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "modal", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "handleBagURLPageStyle", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$BagURL;", "pageViewState", "handleIdMSBagURLPageStyle", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;", "handleURLPage", "displayPage", "url", "", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class URLPageContentsKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleBagURLPageStyle$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleBagURLPageStyle$1", f = "URLPageContents.kt", l = {51, 56}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> $modal;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents $pageViewContents;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContext $pageViewState;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewStyle.BagURL $style;
        int label;

        public AnonymousClass1(com.apple.mediaservices.amsuikit.pageview.PageViewContext r1, com.apple.mediaservices.amsuikit.pageview.PageViewStyle.BagURL r2, com.apple.mediaservices.amsuikit.pageview.PageViewContents r3, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r4, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.AnonymousClass1> r5) {
                r0 = this;
                r0.$pageViewState = r1
                r0.$style = r2
                r0.$pageViewContents = r3
                r0.$modal = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleBagURLPageStyle$1 r0 = new com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleBagURLPageStyle$1
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r6.$pageViewState
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$BagURL r2 = r6.$style
                com.apple.mediaservices.amsuikit.pageview.PageViewContents r3 = r6.$pageViewContents
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r4 = r6.$modal
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleBagURLPageStyle$1 r0 = (com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.AnonymousClass1) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L11
                goto L7b
            L11:
                r0 = move-exception
                r12 = r0
                r8 = r11
                goto L6e
            L15:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1d:
                p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L11
                r8 = r11
                goto L3a
            L22:
                p020ai.r.b(r12)
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r12 = r11.$pageViewState     // Catch: java.lang.Throwable -> L6b
                com.apple.mediaservices.amskit.bag.BagService r4 = r12.getBagService()     // Catch: java.lang.Throwable -> L6b
                r11.label = r3     // Catch: java.lang.Throwable -> L6b
                r5 = 0
                r6 = 0
                r7 = 0
                r9 = 7
                r10 = 0
                r8 = r11
                java.lang.Object r12 = com.apple.mediaservices.amskit.bag.BagService.createBag$default(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L68
                if (r12 != r0) goto L3a
                goto L67
            L3a:
                com.apple.mediaservices.amskit.bindings.Expected r12 = (com.apple.mediaservices.amskit.bindings.Expected) r12     // Catch: java.lang.Throwable -> L68
                java.lang.Object r11 = r12.getOrThrow()     // Catch: java.lang.Throwable -> L68
                com.apple.mediaservices.amskit.bag.Bag r11 = (com.apple.mediaservices.amskit.bag.Bag) r11     // Catch: java.lang.Throwable -> L68
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$BagURL r12 = r8.$style     // Catch: java.lang.Throwable -> L68
                java.lang.String r12 = r12.getKey()     // Catch: java.lang.Throwable -> L68
                com.apple.mediaservices.amskit.bindings.Expected r11 = r11.urlForKey(r12)     // Catch: java.lang.Throwable -> L68
                java.lang.Object r11 = r11.getOrThrow()     // Catch: java.lang.Throwable -> L68
                java.net.URL r11 = (java.net.URL) r11     // Catch: java.lang.Throwable -> L68
                java.lang.String r11 = r11.toExternalForm()     // Catch: java.lang.Throwable -> L68
                com.apple.mediaservices.amsuikit.pageview.PageViewContents r12 = r8.$pageViewContents     // Catch: java.lang.Throwable -> L68
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r1 = r8.$modal     // Catch: java.lang.Throwable -> L68
                kotlin.jvm.internal.l.d(r11)     // Catch: java.lang.Throwable -> L68
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r3 = r8.$pageViewState     // Catch: java.lang.Throwable -> L68
                r8.label = r2     // Catch: java.lang.Throwable -> L68
                java.lang.Object r11 = com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.access$handleURLPage(r12, r1, r11, r3, r8)     // Catch: java.lang.Throwable -> L68
                if (r11 != r0) goto L7b
            L67:
                return r0
            L68:
                r0 = move-exception
            L69:
                r12 = r0
                goto L6e
            L6b:
                r0 = move-exception
                r8 = r11
                goto L69
            L6e:
                com.apple.mediaservices.amsuikit.pageview.PageViewContents r11 = r8.$pageViewContents
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error
                int r1 = com.apple.applemediaservices.amsuikit.R.string.error_general_error
                r2 = 0
                r0.<init>(r1, r12, r2)
                r11.updateDisplayPage(r0)
            L7b:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleIdMSBagURLPageStyle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleIdMSBagURLPageStyle$1", f = "URLPageContents.kt", l = {77, 82}, m = "invokeSuspend")
    public static final class C42781 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> $modal;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents $pageViewContents;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContext $pageViewState;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewStyle.IdMSBagURL $style;
        int label;

        public C42781(com.apple.mediaservices.amsuikit.pageview.PageViewContext r1, com.apple.mediaservices.amsuikit.pageview.PageViewStyle.IdMSBagURL r2, com.apple.mediaservices.amsuikit.pageview.PageViewContents r3, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r4, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.C42781> r5) {
                r0 = this;
                r0.$pageViewState = r1
                r0.$style = r2
                r0.$pageViewContents = r3
                r0.$modal = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleIdMSBagURLPageStyle$1 r0 = new com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleIdMSBagURLPageStyle$1
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r6.$pageViewState
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$IdMSBagURL r2 = r6.$style
                com.apple.mediaservices.amsuikit.pageview.PageViewContents r3 = r6.$pageViewContents
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r4 = r6.$modal
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleIdMSBagURLPageStyle$1 r0 = (com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.C42781) r0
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
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L10
                goto L6b
            L10:
                r6 = move-exception
                goto L5e
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L10
                goto L30
            L1e:
                p020ai.r.b(r6)
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r6 = r5.$pageViewState     // Catch: java.lang.Throwable -> L10
                com.apple.mediaservices.amskit.idms.IdMSBagService r6 = r6.getIdMSBagService()     // Catch: java.lang.Throwable -> L10
                r5.label = r3     // Catch: java.lang.Throwable -> L10
                java.lang.Object r6 = r6.getStaticBag(r5)     // Catch: java.lang.Throwable -> L10
                if (r6 != r0) goto L30
                goto L5d
            L30:
                com.apple.mediaservices.amskit.bindings.Expected r6 = (com.apple.mediaservices.amskit.bindings.Expected) r6     // Catch: java.lang.Throwable -> L10
                java.lang.Object r6 = r6.getOrThrow()     // Catch: java.lang.Throwable -> L10
                com.apple.mediaservices.amskit.idms.IdMSStaticBag r6 = (com.apple.mediaservices.amskit.idms.IdMSStaticBag) r6     // Catch: java.lang.Throwable -> L10
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$IdMSBagURL r1 = r5.$style     // Catch: java.lang.Throwable -> L10
                java.lang.String r1 = r1.getKey()     // Catch: java.lang.Throwable -> L10
                com.apple.mediaservices.amskit.bindings.Expected r6 = r6.getURL(r1)     // Catch: java.lang.Throwable -> L10
                java.lang.Object r6 = r6.getOrThrow()     // Catch: java.lang.Throwable -> L10
                java.net.URL r6 = (java.net.URL) r6     // Catch: java.lang.Throwable -> L10
                java.lang.String r6 = r6.toExternalForm()     // Catch: java.lang.Throwable -> L10
                com.apple.mediaservices.amsuikit.pageview.PageViewContents r1 = r5.$pageViewContents     // Catch: java.lang.Throwable -> L10
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r3 = r5.$modal     // Catch: java.lang.Throwable -> L10
                kotlin.jvm.internal.l.d(r6)     // Catch: java.lang.Throwable -> L10
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r4 = r5.$pageViewState     // Catch: java.lang.Throwable -> L10
                r5.label = r2     // Catch: java.lang.Throwable -> L10
                java.lang.Object r5 = com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.access$handleURLPage(r1, r3, r6, r4, r5)     // Catch: java.lang.Throwable -> L10
                if (r5 != r0) goto L6b
            L5d:
                return r0
            L5e:
                com.apple.mediaservices.amsuikit.pageview.PageViewContents r5 = r5.$pageViewContents
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error
                int r1 = com.apple.applemediaservices.amsuikit.R.string.error_general_error
                r2 = 0
                r0.<init>(r1, r6, r2)
                r5.updateDisplayPage(r0)
            L6b:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleURLPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt", f = "URLPageContents.kt", l = {98}, m = "handleURLPage")
    public static final class C42791 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;

        public C42791(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.C42791> r1) {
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
                java.lang.Object r1 = com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.access$handleURLPage(r2, r2, r2, r2, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleURLPageStyle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleURLPageStyle$1", f = "URLPageContents.kt", l = {30}, m = "invokeSuspend")
    public static final class C42801 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> $modal;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents $pageViewContents;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContext $pageViewContext;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewStyle.URL $style;
        int label;

        public C42801(com.apple.mediaservices.amsuikit.pageview.PageViewContents r1, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r2, com.apple.mediaservices.amsuikit.pageview.PageViewStyle.URL r3, com.apple.mediaservices.amsuikit.pageview.PageViewContext r4, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.C42801> r5) {
                r0 = this;
                r0.$pageViewContents = r1
                r0.$modal = r2
                r0.$style = r3
                r0.$pageViewContext = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleURLPageStyle$1 r0 = new com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleURLPageStyle$1
                com.apple.mediaservices.amsuikit.pageview.PageViewContents r1 = r6.$pageViewContents
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r2 = r6.$modal
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$URL r3 = r6.$style
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r4 = r6.$pageViewContext
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleURLPageStyle$1 r0 = (com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.C42801) r0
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
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p020ai.r.b(r6)     // Catch: java.lang.Throwable -> Ld
                goto L3c
            Ld:
                r6 = move-exception
                goto L2f
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                p020ai.r.b(r6)
                com.apple.mediaservices.amsuikit.pageview.PageViewContents r6 = r5.$pageViewContents     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r1 = r5.$modal     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$URL r3 = r5.$style     // Catch: java.lang.Throwable -> Ld
                java.lang.String r3 = r3.getUrl()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r4 = r5.$pageViewContext     // Catch: java.lang.Throwable -> Ld
                r5.label = r2     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r5 = com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.access$handleURLPage(r6, r1, r3, r4, r5)     // Catch: java.lang.Throwable -> Ld
                if (r5 != r0) goto L3c
                return r0
            L2f:
                com.apple.mediaservices.amsuikit.pageview.PageViewContents r5 = r5.$pageViewContents
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error
                int r1 = com.apple.applemediaservices.amsuikit.R.string.error_general_error
                r2 = 0
                r0.<init>(r1, r6, r2)
                r5.updateDisplayPage(r0)
            L3c:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type a(com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type r0) {
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r0 = handleURLPage$lambda$0(r0)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$handleURLPage(com.apple.mediaservices.amsuikit.pageview.PageViewContents r0, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal r1, java.lang.String r2, com.apple.mediaservices.amsuikit.pageview.PageViewContext r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = handleURLPage(r0, r1, r2, r3, r4)
            return r0
    }

    public static final void handleBagURLPageStyle(com.apple.mediaservices.amsuikit.pageview.PageViewContents r7, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r8, com.apple.mediaservices.amsuikit.pageview.PageViewStyle.BagURL r9, com.apple.mediaservices.amsuikit.pageview.PageViewContext r10) {
            java.lang.String r0 = "pageViewContents"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "modal"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "style"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "pageViewState"
            kotlin.jvm.internal.l.g(r10, r0)
            Nj.G r0 = r10.getScope()
            com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleBagURLPageStyle$1 r1 = new com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleBagURLPageStyle$1
            r6 = 0
            r4 = r7
            r5 = r8
            r3 = r9
            r2 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            r7 = 3
            r8 = 0
            Nj.C1699g.c(r0, r8, r8, r1, r7)
            return
    }

    public static final void handleIdMSBagURLPageStyle(com.apple.mediaservices.amsuikit.pageview.PageViewContents r7, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r8, com.apple.mediaservices.amsuikit.pageview.PageViewStyle.IdMSBagURL r9, com.apple.mediaservices.amsuikit.pageview.PageViewContext r10) {
            java.lang.String r0 = "pageViewContents"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "modal"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "style"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "pageViewState"
            kotlin.jvm.internal.l.g(r10, r0)
            Nj.G r0 = r10.getScope()
            com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleIdMSBagURLPageStyle$1 r1 = new com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleIdMSBagURLPageStyle$1
            r6 = 0
            r4 = r7
            r5 = r8
            r3 = r9
            r2 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            r7 = 3
            r8 = 0
            Nj.C1699g.c(r0, r8, r8, r1, r7)
            return
    }

    private static final java.lang.Object handleURLPage(com.apple.mediaservices.amsuikit.pageview.PageViewContents r9, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r10, java.lang.String r11, com.apple.mediaservices.amsuikit.pageview.PageViewContext r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            boolean r0 = r13 instanceof com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.C42791
            if (r0 == 0) goto L14
            r0 = r13
            com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleURLPage$1 r0 = (com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.C42791) r0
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
            com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleURLPage$1 r0 = new com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleURLPage$1
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r5.result
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L44
            if (r1 != r2) goto L3c
            java.lang.Object r9 = r5.L$3
            r12 = r9
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r12 = (com.apple.mediaservices.amsuikit.pageview.PageViewContext) r12
            java.lang.Object r9 = r5.L$2
            r11 = r9
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r9 = r5.L$1
            r10 = r9
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r10 = (com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal) r10
            java.lang.Object r9 = r5.L$0
            com.apple.mediaservices.amsuikit.pageview.PageViewContents r9 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents) r9
            p020ai.r.b(r13)
            goto L61
        L3c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L44:
            p020ai.r.b(r13)
            com.apple.mediaservices.amskit.bag.BagService r1 = r12.getBagService()
            r5.L$0 = r9
            r5.L$1 = r10
            r5.L$2 = r11
            r5.L$3 = r12
            r5.label = r2
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 7
            r7 = 0
            java.lang.Object r13 = com.apple.mediaservices.amskit.bag.BagService.createBag$default(r1, r2, r3, r4, r5, r6, r7)
            if (r13 != r0) goto L61
            return r0
        L61:
            com.apple.mediaservices.amskit.bindings.Expected r13 = (com.apple.mediaservices.amskit.bindings.Expected) r13
            java.lang.Object r13 = r13.getOrThrow()
            com.apple.mediaservices.amskit.bag.Bag r13 = (com.apple.mediaservices.amskit.bag.Bag) r13
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher r0 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.INSTANCE
            java.net.URL r1 = new java.net.URL
            r1.<init>(r11)
            com.apple.mediaservices.amskit.bindings.Expected r13 = r0.match(r1, r13)
            b0.A r0 = new b0.A
            r1 = 4
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.Expected r13 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r13, r0)
            boolean r0 = r13 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r0 == 0) goto L89
            com.apple.mediaservices.amskit.bindings.Expected$Success r13 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r13
            java.lang.Object r13 = r13.getValue()
            goto L93
        L89:
            boolean r0 = r13 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r0 == 0) goto Lc3
            com.apple.mediaservices.amskit.bindings.Expected$Failure r13 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r13
            r13.getException()
            r13 = 0
        L93:
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r13 = (com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type) r13
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r0 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.Dynamic
            if (r13 != r0) goto L9d
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageContentsKt.handleDynamicPage(r9, r11, r12)
            goto Laa
        L9d:
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r0 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.Web
            if (r13 != r0) goto Lad
            boolean r13 = r12.getEnableExperimentalWebContainers()
            if (r13 == 0) goto Lad
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerPageContentsKt.handleWebContainerPage(r9, r10, r11, r12)
        Laa:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Lad:
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.notSupported
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            java.lang.String r9 = "PageView doesn't support url = "
            java.lang.String r3 = A.b.e(r9, r11)
            r7 = 56
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            throw r0
        Lc3:
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
    }

    private static final com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type handleURLPage$lambda$0(com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            return r1
    }

    public static final void handleURLPageStyle(com.apple.mediaservices.amsuikit.pageview.PageViewStyle.URL r7, com.apple.mediaservices.amsuikit.pageview.PageViewContext r8, com.apple.mediaservices.amsuikit.pageview.PageViewContents r9, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r10) {
            java.lang.String r0 = "style"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "pageViewContext"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "pageViewContents"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "modal"
            kotlin.jvm.internal.l.g(r10, r0)
            Nj.G r0 = r8.getScope()
            com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleURLPageStyle$1 r1 = new com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleURLPageStyle$1
            r6 = 0
            r4 = r7
            r5 = r8
            r2 = r9
            r3 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            r7 = 3
            r8 = 0
            Nj.C1699g.c(r0, r8, r8, r1, r7)
            return
    }
}
