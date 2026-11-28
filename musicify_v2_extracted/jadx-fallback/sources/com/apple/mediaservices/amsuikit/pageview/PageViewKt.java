package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a{\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022$\u0010\u000e\u001a \b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\t2$\u0010\u0010\u001a \b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\t2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\u0011\u001a%\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018²\u0006\u000e\u0010\u0017\u001a\u0004\u0018\u00010\u00008\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "state", "Lkotlin/Function0;", "", "onClose", "LO0/i;", "modifier", "PageView", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;LO0/i;Lz0/n;II)V", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "Lkotlin/coroutines/Continuation;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "", "onAuthenticate", "Ljava/net/URL;", "onLegacyWebView", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/p;Loi/p;LO0/i;Lz0/n;II)V", "PageViewDialog", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Lz0/n;I)V", "", "TAG", "Ljava/lang/String;", "nestedAuthPageViewState", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PageViewKt {
    private static final java.lang.String TAG = "PageView";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$5, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass5 implements p308oi.r<com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult>, com.apple.mediaservices.amsuikit.pageview.PageViewContents, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ p308oi.p<java.net.URL, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $onLegacyWebView;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState $state;

        /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$5$2, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class AnonymousClass2 implements p308oi.r<H.InterfaceC1175m, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
            final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents $bottomSheetState;
            final /* synthetic */ p308oi.p<java.net.URL, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $onLegacyWebView;
            final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState $state;
            final /* synthetic */ com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> $this_NavigableModalBottomSheet;


            public AnonymousClass2(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r1, com.apple.mediaservices.amsuikit.pageview.PageViewState r2, p308oi.p<? super java.net.URL, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3, com.apple.mediaservices.amsuikit.pageview.PageViewContents r4) {
                    r0 = this;
                    r0.$this_NavigableModalBottomSheet = r1
                    r0.$state = r2
                    r0.$onLegacyWebView = r3
                    r0.$bottomSheetState = r4
                    r0.<init>()
                    return
            }

            public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r0) {
                    kotlin.Unit r0 = invoke$lambda$24$lambda$23(r0)
                    return r0
            }

            public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory b(com.apple.mediaservices.amsuikit.pageview.PageViewState r0, p308oi.p r1, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Transacting r2) {
                    com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r0 = invoke$lambda$4$lambda$3(r0, r1, r2)
                    return r0
            }

            public static /* synthetic */ kotlin.Unit c(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r0) {
                    kotlin.Unit r0 = invoke$lambda$12$lambda$11(r0)
                    return r0
            }

            public static /* synthetic */ kotlin.Unit d(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r0) {
                    kotlin.Unit r0 = invoke$lambda$20$lambda$19(r0)
                    return r0
            }

            public static /* synthetic */ kotlin.Unit f(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r0, com.apple.mediaservices.amsuikit.pageview.PageViewResult r1) {
                    kotlin.Unit r0 = invoke$lambda$14$lambda$13(r0, r1)
                    return r0
            }

            public static /* synthetic */ kotlin.Unit g(com.apple.mediaservices.amsuikit.pageview.PageViewContents r0, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS r1) {
                    kotlin.Unit r0 = invoke$lambda$22$lambda$21(r0, r1)
                    return r0
            }

            public static /* synthetic */ kotlin.Unit h(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r0, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage r1) {
                    kotlin.Unit r0 = invoke$lambda$1$lambda$0(r0, r1)
                    return r0
            }

            public static /* synthetic */ kotlin.Unit i(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r0, com.apple.mediaservices.amsuikit.pageview.PageViewContents r1, com.apple.mediaservices.amsuikit.pageview.PageViewState r2, java.lang.String r3) {
                    kotlin.Unit r0 = invoke$lambda$6$lambda$5(r0, r1, r2, r3)
                    return r0
            }

            private static final kotlin.Unit invoke$lambda$1$lambda$0(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r1, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage r2) {
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r1 = r1.getModal$AMSUIKit_release()
                    com.apple.mediaservices.amsuikit.pageview.PageViewResult$Error r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewResult$Error
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error r2 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.Error) r2
                    java.lang.Throwable r2 = r2.getCause()
                    r0.<init>(r2)
                    r1.requestClose$AMSUIKit_release(r0)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }

            private static final kotlin.Unit invoke$lambda$10$lambda$9(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r1, com.apple.mediaservices.amsuikit.pageview.PageViewResult r2) {
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.l.g(r2, r0)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r1 = r1.getModal$AMSUIKit_release()
                    r1.requestClose$AMSUIKit_release(r2)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }

            private static final kotlin.Unit invoke$lambda$12$lambda$11(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r1) {
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r1 = r1.getModal$AMSUIKit_release()
                    com.apple.mediaservices.amsuikit.pageview.PageViewResult$UserCancelled r0 = com.apple.mediaservices.amsuikit.pageview.PageViewResult.UserCancelled.INSTANCE
                    r1.requestClose$AMSUIKit_release(r0)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }

            private static final kotlin.Unit invoke$lambda$14$lambda$13(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r1, com.apple.mediaservices.amsuikit.pageview.PageViewResult r2) {
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.l.g(r2, r0)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r1 = r1.getModal$AMSUIKit_release()
                    r1.requestClose$AMSUIKit_release(r2)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }

            private static final kotlin.Unit invoke$lambda$16$lambda$15(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r1, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS r2) {
                    java.lang.String r0 = "page"
                    kotlin.jvm.internal.l.g(r2, r0)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r1 = r1.getModal$AMSUIKit_release()
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents
                    r0.<init>(r2)
                    r1.addPage(r0)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }

            private static final kotlin.Unit invoke$lambda$18$lambda$17(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r1) {
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r1 = r1.getModal$AMSUIKit_release()
                    com.apple.mediaservices.amsuikit.pageview.PageViewResult$UserCancelled r0 = com.apple.mediaservices.amsuikit.pageview.PageViewResult.UserCancelled.INSTANCE
                    r1.requestClose$AMSUIKit_release(r0)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }

            private static final kotlin.Unit invoke$lambda$20$lambda$19(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r1) {
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r1 = r1.getModal$AMSUIKit_release()
                    com.apple.mediaservices.amsuikit.pageview.PageViewResult$UserCancelled r0 = com.apple.mediaservices.amsuikit.pageview.PageViewResult.UserCancelled.INSTANCE
                    r1.requestClose$AMSUIKit_release(r0)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }

            private static final kotlin.Unit invoke$lambda$22$lambda$21(com.apple.mediaservices.amsuikit.pageview.PageViewContents r1, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS r2) {
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.l.g(r2, r0)
                    r1.updateDisplayPage(r2)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }

            private static final kotlin.Unit invoke$lambda$24$lambda$23(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r1) {
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r1 = r1.getModal$AMSUIKit_release()
                    com.apple.mediaservices.amsuikit.pageview.PageViewResult$SMSVerified r0 = com.apple.mediaservices.amsuikit.pageview.PageViewResult.SMSVerified.INSTANCE
                    r1.requestClose$AMSUIKit_release(r0)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }

            private static final com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory invoke$lambda$4$lambda$3(com.apple.mediaservices.amsuikit.pageview.PageViewState r2, p308oi.p r3, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Transacting r4) {
                    java.lang.String r0 = "action"
                    kotlin.jvm.internal.l.g(r4, r0)
                    com.apple.mediaservices.amsuikit.pageview.PageViewContext r2 = r2.getPageViewContext$AMSUIKit_release()
                    boolean r0 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink
                    r1 = 0
                    if (r0 == 0) goto L11
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$ChannelLink r4 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink) r4
                    goto L12
                L11:
                    r4 = r1
                L12:
                    if (r4 == 0) goto L1e
                    com.apple.mediaservices.amskit.authentication.AuthContext$Companion r0 = com.apple.mediaservices.amskit.authentication.AuthContext.Companion
                    java.lang.String r4 = r4.getLinkParams()
                    com.apple.mediaservices.amskit.authentication.AuthContext r1 = com.apple.mediaservices.amskit.authentication.AuthContextChannelLinkKt.fromChannelLink(r0, r4)
                L1e:
                    com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r2 = r2.makeFinanceHandlerFactory$AMSUIKit_release(r3, r1)
                    return r2
            }

            private static final kotlin.Unit invoke$lambda$6$lambda$5(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r1, com.apple.mediaservices.amsuikit.pageview.PageViewContents r2, com.apple.mediaservices.amsuikit.pageview.PageViewState r3, java.lang.String r4) {
                    java.lang.String r0 = "url"
                    kotlin.jvm.internal.l.g(r4, r0)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r0 = r1.getModal$AMSUIKit_release()
                    z0.D1 r0 = r0.getCurrentPage$AMSUIKit_release()
                    java.lang.Object r0 = r0.getValue()
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$PageWithState r0 = (com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.PageWithState) r0
                    java.lang.Object r0 = r0.getState()
                    if (r0 == r2) goto L1c
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
                L1c:
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$Companion r2 = com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents r2 = r2.loading()
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r0 = r1.getModal$AMSUIKit_release()
                    r0.addPage(r2)
                    com.apple.mediaservices.amsuikit.pageview.PageViewStyle$URL r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewStyle$URL
                    r0.<init>(r4)
                    com.apple.mediaservices.amsuikit.pageview.PageViewContext r3 = r3.getPageViewContext$AMSUIKit_release()
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r1 = r1.getModal$AMSUIKit_release()
                    com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.handleURLPageStyle(r0, r3, r2, r1)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }

            private static final kotlin.Unit invoke$lambda$8$lambda$7(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r1) {
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r1 = r1.getModal$AMSUIKit_release()
                    com.apple.mediaservices.amsuikit.pageview.PageViewResult$UserCancelled r0 = com.apple.mediaservices.amsuikit.pageview.PageViewResult.UserCancelled.INSTANCE
                    r1.requestClose$AMSUIKit_release(r0)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }

            public static /* synthetic */ kotlin.Unit l(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r0, com.apple.mediaservices.amsuikit.pageview.PageViewResult r1) {
                    kotlin.Unit r0 = invoke$lambda$10$lambda$9(r0, r1)
                    return r0
            }

            public static /* synthetic */ kotlin.Unit m(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r0) {
                    kotlin.Unit r0 = invoke$lambda$8$lambda$7(r0)
                    return r0
            }

            public static /* synthetic */ kotlin.Unit n(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r0, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS r1) {
                    kotlin.Unit r0 = invoke$lambda$16$lambda$15(r0, r1)
                    return r0
            }

            public static /* synthetic */ kotlin.Unit o(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r0) {
                    kotlin.Unit r0 = invoke$lambda$18$lambda$17(r0)
                    return r0
            }

            @Override // p308oi.r
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(H.InterfaceC1175m r1, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                    r0 = this;
                    H.m r1 = (H.InterfaceC1175m) r1
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage r2 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage) r2
                    z0.n r3 = (p506z0.InterfaceC6988n) r3
                    java.lang.Number r4 = (java.lang.Number) r4
                    int r4 = r4.intValue()
                    r0.invoke(r1, r2, r3, r4)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }

            public final void invoke(H.InterfaceC1175m r13, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage r14, p506z0.InterfaceC6988n r15, int r16) {
                    r12 = this;
                    java.lang.String r2 = "$this$AnimatedContent"
                    kotlin.jvm.internal.l.g(r13, r2)
                    java.lang.String r2 = "pageContentsState"
                    kotlin.jvm.internal.l.g(r14, r2)
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Loading r2 = com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.Loading.INSTANCE
                    boolean r2 = r14.equals(r2)
                    r3 = 6
                    r4 = 0
                    if (r2 == 0) goto L29
                    r0 = 2027728291(0x78dcada3, float:3.5807096E34)
                    r15.P(r0)
                    O0.i$a r0 = O0.i.a.f14365a
                    r1 = 1065353216(0x3f800000, float:1.0)
                    O0.i r0 = S.C2062f1.d(r0, r1)
                    com.apple.mediaservices.amsuikit.pageview.sheets.LoadingViewKt.LoadingView(r0, r15, r3, r4)
                    r15.J()
                    return
                L29:
                    boolean r2 = r14 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.Error
                    z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
                    r7 = 1
                    r8 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
                    if (r2 == 0) goto L84
                    r2 = 2027732136(0x78dcbca8, float:3.5816616E34)
                    r15.P(r2)
                    r2 = r14
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error r2 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.Error) r2
                    int r3 = r2.getMessageID()
                    java.lang.String r3 = O1.q.s(r15, r3)
                    r15.P(r8)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r8 = r12.$this_NavigableModalBottomSheet
                    boolean r8 = r15.C(r8)
                    r9 = r16 & 112(0x70, float:1.57E-43)
                    r9 = r9 ^ 48
                    r10 = 32
                    if (r9 <= r10) goto L5b
                    boolean r9 = r15.C(r14)
                    if (r9 != 0) goto L61
                L5b:
                    r9 = r16 & 48
                    if (r9 != r10) goto L60
                    goto L61
                L60:
                    r7 = r4
                L61:
                    r7 = r7 | r8
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r0 = r12.$this_NavigableModalBottomSheet
                    java.lang.Object r8 = r15.A()
                    if (r7 != 0) goto L6c
                    if (r8 != r6) goto L74
                L6c:
                    com.apple.mediaservices.amsuikit.pageview.f r8 = new com.apple.mediaservices.amsuikit.pageview.f
                    r8.<init>(r0, r14)
                    r15.t(r8)
                L74:
                    oi.a r8 = (p308oi.a) r8
                    r15.J()
                    oi.a r0 = r2.getOnRetry()
                    com.apple.mediaservices.amsuikit.pageview.sheets.ErrorViewKt.ErrorView(r3, r8, r0, r15, r4)
                    r15.J()
                    return
                L84:
                    boolean r2 = r14 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct
                    r4 = 5004770(0x4c5de2, float:7.013177E-39)
                    if (r2 == 0) goto L143
                    r2 = 2027744602(0x78dced5a, float:3.584748E34)
                    r15.P(r2)
                    r1 = r14
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct) r1
                    r2 = r1
                    com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r12.$state
                    r15.P(r8)
                    com.apple.mediaservices.amsuikit.pageview.PageViewState r3 = r12.$state
                    boolean r3 = r15.C(r3)
                    oi.p<java.net.URL, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r7 = r12.$onLegacyWebView
                    boolean r7 = r15.C(r7)
                    r3 = r3 | r7
                    com.apple.mediaservices.amsuikit.pageview.PageViewState r7 = r12.$state
                    oi.p<java.net.URL, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r8 = r12.$onLegacyWebView
                    java.lang.Object r9 = r15.A()
                    if (r3 != 0) goto Lb3
                    if (r9 != r6) goto Lbb
                Lb3:
                    com.apple.mediaservices.amsuikit.pageview.k r9 = new com.apple.mediaservices.amsuikit.pageview.k
                    r9.<init>(r7, r8)
                    r15.t(r9)
                Lbb:
                    oi.l r9 = (p308oi.l) r9
                    r15.J()
                    r3 = -1746271574(0xffffffff97ea02aa, float:-1.5122568E-24)
                    r15.P(r3)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r3 = r12.$this_NavigableModalBottomSheet
                    boolean r3 = r15.C(r3)
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents r7 = r12.$bottomSheetState
                    boolean r7 = r15.O(r7)
                    r3 = r3 | r7
                    com.apple.mediaservices.amsuikit.pageview.PageViewState r7 = r12.$state
                    boolean r7 = r15.C(r7)
                    r3 = r3 | r7
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r7 = r12.$this_NavigableModalBottomSheet
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents r8 = r12.$bottomSheetState
                    com.apple.mediaservices.amsuikit.pageview.PageViewState r10 = r12.$state
                    java.lang.Object r11 = r15.A()
                    if (r3 != 0) goto Le8
                    if (r11 != r6) goto Lf0
                Le8:
                    com.apple.mediaservices.amsuikit.pageview.l r11 = new com.apple.mediaservices.amsuikit.pageview.l
                    r11.<init>(r7, r8, r10)
                    r15.t(r11)
                Lf0:
                    r3 = r11
                    oi.l r3 = (p308oi.l) r3
                    r15.J()
                    r15.P(r4)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r7 = r12.$this_NavigableModalBottomSheet
                    boolean r7 = r15.C(r7)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r8 = r12.$this_NavigableModalBottomSheet
                    java.lang.Object r10 = r15.A()
                    if (r7 != 0) goto L109
                    if (r10 != r6) goto L111
                L109:
                    com.apple.mediaservices.amsuikit.pageview.m r10 = new com.apple.mediaservices.amsuikit.pageview.m
                    r10.<init>(r8)
                    r15.t(r10)
                L111:
                    oi.a r10 = (p308oi.a) r10
                    r15.J()
                    r15.P(r4)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r4 = r12.$this_NavigableModalBottomSheet
                    boolean r4 = r15.C(r4)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r0 = r12.$this_NavigableModalBottomSheet
                    java.lang.Object r7 = r15.A()
                    if (r4 != 0) goto L129
                    if (r7 != r6) goto L131
                L129:
                    com.apple.mediaservices.amsuikit.pageview.n r7 = new com.apple.mediaservices.amsuikit.pageview.n
                    r7.<init>(r0)
                    r15.t(r7)
                L131:
                    oi.l r7 = (p308oi.l) r7
                    r15.J()
                    r5 = r7
                    r7 = 0
                    r6 = r15
                    r0 = r2
                    r2 = r9
                    r4 = r10
                    com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt.ServiceProductView(r0, r1, r2, r3, r4, r5, r6, r7)
                    r15.J()
                    return
                L143:
                    boolean r2 = r14 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter
                    r8 = 0
                    r9 = 2
                    if (r2 == 0) goto L1ac
                    r2 = 2027793441(0x78ddac21, float:3.59684E34)
                    r15.P(r2)
                    r1 = r14
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter) r1
                    r2 = r1
                    com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r12.$state
                    com.apple.mediaservices.amsuikit.pageview.PageViewContext r3 = r1.getPageViewContext$AMSUIKit_release()
                    oi.p<java.net.URL, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r7 = r12.$onLegacyWebView
                    com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r3 = com.apple.mediaservices.amsuikit.pageview.PageViewContext.makeFinanceHandlerFactory$AMSUIKit_release$default(r3, r7, r8, r9, r8)
                    r15.P(r4)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r7 = r12.$this_NavigableModalBottomSheet
                    boolean r7 = r15.C(r7)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r8 = r12.$this_NavigableModalBottomSheet
                    java.lang.Object r9 = r15.A()
                    if (r7 != 0) goto L172
                    if (r9 != r6) goto L17a
                L172:
                    com.apple.mediaservices.amsuikit.pageview.o r9 = new com.apple.mediaservices.amsuikit.pageview.o
                    r9.<init>(r8)
                    r15.t(r9)
                L17a:
                    oi.a r9 = (p308oi.a) r9
                    r15.J()
                    r15.P(r4)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r4 = r12.$this_NavigableModalBottomSheet
                    boolean r4 = r15.C(r4)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r0 = r12.$this_NavigableModalBottomSheet
                    java.lang.Object r7 = r15.A()
                    if (r4 != 0) goto L192
                    if (r7 != r6) goto L19a
                L192:
                    com.apple.mediaservices.amsuikit.pageview.p r7 = new com.apple.mediaservices.amsuikit.pageview.p
                    r7.<init>(r0)
                    r15.t(r7)
                L19a:
                    r4 = r7
                    oi.l r4 = (p308oi.l) r4
                    r15.J()
                    r6 = 0
                    r5 = r15
                    r0 = r2
                    r2 = r3
                    r3 = r9
                    com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt.ServiceMultiPlatterView(r0, r1, r2, r3, r4, r5, r6)
                    r15.J()
                    return
                L1ac:
                    boolean r2 = r14 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.SendSMS
                    if (r2 == 0) goto L214
                    r2 = -1562418410(0xffffffffa2df6316, float:-6.0549182E-18)
                    r15.P(r2)
                    r1 = r14
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$SendSMS r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.SendSMS) r1
                    com.apple.mediaservices.amsuikit.pageview.PageViewState r2 = r12.$state
                    com.apple.mediaservices.amsuikit.pageview.PageViewContext r2 = r2.getPageViewContext$AMSUIKit_release()
                    oi.p<java.net.URL, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r3 = r12.$onLegacyWebView
                    com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r2 = com.apple.mediaservices.amsuikit.pageview.PageViewContext.makeFinanceHandlerFactory$AMSUIKit_release$default(r2, r3, r8, r9, r8)
                    com.apple.mediaservices.amsuikit.pageview.PageViewState r3 = r12.$state
                    r15.P(r4)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r7 = r12.$this_NavigableModalBottomSheet
                    boolean r7 = r15.C(r7)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r8 = r12.$this_NavigableModalBottomSheet
                    java.lang.Object r9 = r15.A()
                    if (r7 != 0) goto L1da
                    if (r9 != r6) goto L1e2
                L1da:
                    com.apple.mediaservices.amsuikit.pageview.q r9 = new com.apple.mediaservices.amsuikit.pageview.q
                    r9.<init>(r8)
                    r15.t(r9)
                L1e2:
                    oi.l r9 = (p308oi.l) r9
                    r15.J()
                    r15.P(r4)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r4 = r12.$this_NavigableModalBottomSheet
                    boolean r4 = r15.C(r4)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r0 = r12.$this_NavigableModalBottomSheet
                    java.lang.Object r7 = r15.A()
                    if (r4 != 0) goto L1fa
                    if (r7 != r6) goto L202
                L1fa:
                    com.apple.mediaservices.amsuikit.pageview.g r7 = new com.apple.mediaservices.amsuikit.pageview.g
                    r7.<init>(r0)
                    r15.t(r7)
                L202:
                    oi.a r7 = (p308oi.a) r7
                    r15.J()
                    r6 = 0
                    r5 = r15
                    r4 = r2
                    r0 = r3
                    r3 = r7
                    r2 = r9
                    com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt.SendSMSView(r0, r1, r2, r3, r4, r5, r6)
                    r15.J()
                    return
                L214:
                    boolean r2 = r14 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS
                    if (r2 == 0) goto L29e
                    r2 = -1561908894(0xffffffffa2e72962, float:-6.265649E-18)
                    r15.P(r2)
                    r1 = r14
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS) r1
                    com.apple.mediaservices.amsuikit.pageview.PageViewState r2 = r12.$state
                    com.apple.mediaservices.amsuikit.pageview.PageViewContext r2 = r2.getPageViewContext$AMSUIKit_release()
                    oi.p<java.net.URL, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r3 = r12.$onLegacyWebView
                    com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r2 = com.apple.mediaservices.amsuikit.pageview.PageViewContext.makeFinanceHandlerFactory$AMSUIKit_release$default(r2, r3, r8, r9, r8)
                    r3 = r1
                    com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r12.$state
                    r15.P(r4)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r7 = r12.$this_NavigableModalBottomSheet
                    boolean r7 = r15.C(r7)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r8 = r12.$this_NavigableModalBottomSheet
                    java.lang.Object r9 = r15.A()
                    if (r7 != 0) goto L243
                    if (r9 != r6) goto L24b
                L243:
                    com.apple.mediaservices.amsuikit.pageview.h r9 = new com.apple.mediaservices.amsuikit.pageview.h
                    r9.<init>(r8)
                    r15.t(r9)
                L24b:
                    oi.a r9 = (p308oi.a) r9
                    r15.J()
                    r15.P(r4)
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents r7 = r12.$bottomSheetState
                    boolean r7 = r15.O(r7)
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents r8 = r12.$bottomSheetState
                    java.lang.Object r10 = r15.A()
                    if (r7 != 0) goto L263
                    if (r10 != r6) goto L26b
                L263:
                    com.apple.mediaservices.amsuikit.pageview.i r10 = new com.apple.mediaservices.amsuikit.pageview.i
                    r10.<init>(r8)
                    r15.t(r10)
                L26b:
                    oi.l r10 = (p308oi.l) r10
                    r15.J()
                    r15.P(r4)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r4 = r12.$this_NavigableModalBottomSheet
                    boolean r4 = r15.C(r4)
                    com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r0 = r12.$this_NavigableModalBottomSheet
                    java.lang.Object r7 = r15.A()
                    if (r4 != 0) goto L283
                    if (r7 != r6) goto L28b
                L283:
                    com.apple.mediaservices.amsuikit.pageview.j r7 = new com.apple.mediaservices.amsuikit.pageview.j
                    r7.<init>(r0)
                    r15.t(r7)
                L28b:
                    r4 = r7
                    oi.a r4 = (p308oi.a) r4
                    r15.J()
                    r7 = 0
                    r6 = r15
                    r5 = r2
                    r0 = r3
                    r2 = r9
                    r3 = r10
                    com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt.VerifyView(r0, r1, r2, r3, r4, r5, r6, r7)
                    r15.J()
                    return
                L29e:
                    boolean r0 = r14 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.WebContainerRoot
                    if (r0 == 0) goto L2bb
                    r0 = 2027844629(0x78de7415, float:3.6095135E34)
                    r15.P(r0)
                    com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$5$2$13 r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$5$2$13
                    r0.<init>(r14)
                    r1 = -1912236659(0xffffffff8e05958d, float:-1.6465522E-30)
                    H0.h r0 = H0.i.c(r1, r7, r0, r15)
                    com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerViewThemeKt.WebContainerTheme(r0, r15, r3)
                    r15.J()
                    return
                L2bb:
                    r0 = 2027729385(0x78dcb1e9, float:3.5809805E34)
                    r15.P(r0)
                    r15.J()
                    ai.n r0 = new ai.n
                    r0.<init>()
                    throw r0
            }
        }

        public AnonymousClass5(com.apple.mediaservices.amsuikit.pageview.PageViewState r1, p308oi.p<? super java.net.URL, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2) {
                r0 = this;
                r0.$state = r1
                r0.$onLegacyWebView = r2
                r0.<init>()
                return
        }

        public static /* synthetic */ H.C1154b0 a(H.InterfaceC1183q r0) {
                H.b0 r0 = invoke$lambda$1$lambda$0(r0)
                return r0
        }

        private static final H.C1154b0 invoke$lambda$1$lambda$0(H.InterfaceC1183q r2) {
                java.lang.String r0 = "$this$AnimatedContent"
                kotlin.jvm.internal.l.g(r2, r0)
                r2 = 0
                r0 = 3
                H.N0 r1 = H.C1182p0.e(r2, r0)
                H.P0 r2 = H.C1182p0.f(r2, r0)
                int r0 = H.C1155c.f5745b
                H.b0 r0 = new H.b0
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.r
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r1, com.apple.mediaservices.amsuikit.pageview.PageViewContents r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r0 = this;
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope r1 = (com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope) r1
                com.apple.mediaservices.amsuikit.pageview.PageViewContents r2 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents) r2
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r0.invoke(r1, r2, r3, r4)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        public final void invoke(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetScope<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r11, com.apple.mediaservices.amsuikit.pageview.PageViewContents r12, p506z0.InterfaceC6988n r13, int r14) {
                r10 = this;
                java.lang.String r14 = "$this$NavigableModalBottomSheet"
                kotlin.jvm.internal.l.g(r11, r14)
                java.lang.String r14 = "bottomSheetState"
                kotlin.jvm.internal.l.g(r12, r14)
                z0.D1 r14 = r12.getDisplayPage()
                java.lang.Object r14 = r14.getValue()
                r0 = r14
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage) r0
                O0.i$a r14 = O0.i.a.f14365a
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r1 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
                r2 = 6
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r1 = r1.getColorScheme(r13, r2)
                com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r1 = r1.getAppleColorScheme()
                long r1 = r1.m504getSystemBackgroundSecondary0d7_KjU()
                V0.a0$a r3 = V0.a0.f23213a
                O0.i r1 = K.C1565w.b(r14, r1, r3)
                r14 = 1849434622(0x6e3c21fe, float:1.4556069E28)
                r13.P(r14)
                java.lang.Object r14 = r13.A()
                z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
                if (r14 != r2) goto L42
                com.apple.mediaservices.amsuikit.pageview.e r14 = new com.apple.mediaservices.amsuikit.pageview.e
                r14.<init>()
                r13.t(r14)
            L42:
                r2 = r14
                oi.l r2 = (p308oi.l) r2
                r13.J()
                com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$5$2 r14 = new com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$5$2
                com.apple.mediaservices.amsuikit.pageview.PageViewState r3 = r10.$state
                oi.p<java.net.URL, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r10 = r10.$onLegacyWebView
                r14.<init>(r11, r3, r10, r12)
                r10 = -520794432(0xffffffffe0f54ec0, float:-1.4141021E20)
                r11 = 1
                H0.h r6 = H0.i.c(r10, r11, r14, r13)
                r4 = 0
                r5 = 0
                r3 = 0
                r8 = 1573248(0x180180, float:2.20459E-39)
                r9 = 56
                r7 = r13
                H.C1155c.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return
        }
    }

    public static final void PageView(com.apple.mediaservices.amsuikit.pageview.PageViewState r8, p308oi.a<kotlin.Unit> r9, O0.i r10, p506z0.InterfaceC6988n r11, int r12, int r13) {
            java.lang.String r2 = "state"
            kotlin.jvm.internal.l.g(r8, r2)
            java.lang.String r2 = "onClose"
            kotlin.jvm.internal.l.g(r9, r2)
            r2 = 1918553034(0x725acbca, float:4.3337023E30)
            z0.q r5 = r11.i(r2)
            r2 = r13 & 1
            if (r2 == 0) goto L18
            r2 = r12 | 6
            goto L28
        L18:
            r2 = r12 & 6
            if (r2 != 0) goto L27
            boolean r2 = r5.C(r8)
            if (r2 == 0) goto L24
            r2 = 4
            goto L25
        L24:
            r2 = 2
        L25:
            r2 = r2 | r12
            goto L28
        L27:
            r2 = r12
        L28:
            r3 = r13 & 2
            if (r3 == 0) goto L2f
            r2 = r2 | 48
            goto L3f
        L2f:
            r3 = r12 & 48
            if (r3 != 0) goto L3f
            boolean r3 = r5.C(r9)
            if (r3 == 0) goto L3c
            r3 = 32
            goto L3e
        L3c:
            r3 = 16
        L3e:
            r2 = r2 | r3
        L3f:
            r3 = r13 & 4
            if (r3 == 0) goto L46
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L56
        L46:
            r4 = r12 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L56
            boolean r6 = r5.O(r10)
            if (r6 == 0) goto L53
            r6 = 256(0x100, float:3.59E-43)
            goto L55
        L53:
            r6 = 128(0x80, float:1.8E-43)
        L55:
            r2 = r2 | r6
        L56:
            r6 = r2 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r6 != r7) goto L68
            boolean r6 = r5.j()
            if (r6 != 0) goto L63
            goto L68
        L63:
            r5.I()
            r3 = r10
            goto L87
        L68:
            if (r3 == 0) goto L6e
            O0.i$a r3 = O0.i.a.f14365a
            r4 = r3
            goto L6f
        L6e:
            r4 = r10
        L6f:
            r3 = r2 & 14
            r3 = r3 | 3456(0xd80, float:4.843E-42)
            r6 = r2 & 112(0x70, float:1.57E-43)
            r3 = r3 | r6
            r6 = 57344(0xe000, float:8.0356E-41)
            int r2 = r2 << 6
            r2 = r2 & r6
            r6 = r3 | r2
            r2 = 0
            r3 = 0
            r7 = 0
            r0 = r8
            r1 = r9
            PageView(r0, r1, r2, r3, r4, r5, r6, r7)
            r3 = r4
        L87:
            z0.S0 r7 = r5.a0()
            if (r7 == 0) goto L99
            com.apple.mediaservices.amsuikit.pageview.a r0 = new com.apple.mediaservices.amsuikit.pageview.a
            r6 = 0
            r1 = r8
            r2 = r9
            r4 = r12
            r5 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L99:
            return
    }

    @p020ai.InterfaceC2824d
    public static final void PageView(com.apple.mediaservices.amsuikit.pageview.PageViewState r17, p308oi.a<kotlin.Unit> r18, p308oi.p<? super com.apple.mediaservices.amskit.authentication.AuthenticateRequest, ? super kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.authentication.AuthenticateResult>, ? extends java.lang.Object> r19, p308oi.p<? super java.net.URL, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r20, O0.i r21, p506z0.InterfaceC6988n r22, int r23, int r24) {
            r1 = r17
            r2 = r18
            r0 = r20
            r10 = r23
            java.lang.String r3 = "state"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "onClose"
            kotlin.jvm.internal.l.g(r2, r3)
            r3 = -839596694(0xffffffffcdf4c56a, float:-5.133223E8)
            r4 = r22
            z0.q r7 = r4.i(r3)
            r3 = r24 & 1
            if (r3 == 0) goto L22
            r3 = r10 | 6
            goto L32
        L22:
            r3 = r10 & 6
            if (r3 != 0) goto L31
            boolean r3 = r7.C(r1)
            if (r3 == 0) goto L2e
            r3 = 4
            goto L2f
        L2e:
            r3 = 2
        L2f:
            r3 = r3 | r10
            goto L32
        L31:
            r3 = r10
        L32:
            r4 = r24 & 2
            if (r4 == 0) goto L39
            r3 = r3 | 48
            goto L49
        L39:
            r4 = r10 & 48
            if (r4 != 0) goto L49
            boolean r4 = r7.C(r2)
            if (r4 == 0) goto L46
            r4 = 32
            goto L48
        L46:
            r4 = 16
        L48:
            r3 = r3 | r4
        L49:
            r4 = r24 & 8
            if (r4 == 0) goto L50
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L60
        L50:
            r4 = r10 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L60
            boolean r4 = r7.C(r0)
            if (r4 == 0) goto L5d
            r4 = 2048(0x800, float:2.87E-42)
            goto L5f
        L5d:
            r4 = 1024(0x400, float:1.435E-42)
        L5f:
            r3 = r3 | r4
        L60:
            r4 = r24 & 16
            if (r4 == 0) goto L6a
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
        L66:
            r5 = r21
        L68:
            r11 = r3
            goto L7d
        L6a:
            r5 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L66
            r5 = r21
            boolean r6 = r7.O(r5)
            if (r6 == 0) goto L79
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L7b
        L79:
            r6 = 8192(0x2000, float:1.148E-41)
        L7b:
            r3 = r3 | r6
            goto L68
        L7d:
            r3 = r11 & 9235(0x2413, float:1.2941E-41)
            r6 = 9234(0x2412, float:1.294E-41)
            if (r3 != r6) goto L8f
            boolean r3 = r7.j()
            if (r3 != 0) goto L8a
            goto L8f
        L8a:
            r7.I()
            goto L1a5
        L8f:
            if (r4 == 0) goto L94
            O0.i$a r3 = O0.i.a.f14365a
            r5 = r3
        L94:
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r3 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r4 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r3 = r3.getColorScheme(r7, r4)
            long r3 = r3.m458getTintColor0d7_KjU()
            z0.E1 r6 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r6 = r7.y(r6)
            r12 = r6
            android.content.Context r12 = (android.content.Context) r12
            kotlin.Unit r6 = kotlin.Unit.f62964a
            r13 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
            r7.P(r13)
            boolean r8 = r7.C(r1)
            boolean r9 = r7.f(r3)
            r8 = r8 | r9
            java.lang.Object r9 = r7.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != 0) goto Lc3
            if (r9 != r14) goto Lcc
        Lc3:
            com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$2$1 r9 = new com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$2$1
            r8 = 0
            r9.<init>(r1, r3, r8)
            r7.t(r9)
        Lcc:
            oi.p r9 = (p308oi.p) r9
            r15 = 0
            r7.Y(r15)
            p506z0.V.g(r6, r9, r7)
            r7.P(r13)
            boolean r3 = r7.C(r1)
            boolean r4 = r7.C(r12)
            r3 = r3 | r4
            java.lang.Object r4 = r7.A()
            if (r3 != 0) goto Le9
            if (r4 != r14) goto Lf2
        Le9:
            com.apple.mediaservices.amsuikit.pageview.b r4 = new com.apple.mediaservices.amsuikit.pageview.b
            r3 = 0
            r4.<init>(r1, r3, r12)
            r7.t(r4)
        Lf2:
            oi.l r4 = (p308oi.l) r4
            r7.Y(r15)
            p506z0.V.a(r1, r12, r4, r7)
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r3 = r1.getPageViewContext$AMSUIKit_release()
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r3 = r3.getModalState()
            r4 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r7.P(r4)
            java.lang.Object r4 = r7.A()
            if (r4 != r14) goto L117
            Rb.m r4 = new Rb.m
            r6 = 2
            r4.<init>(r6)
            r7.t(r4)
        L117:
            oi.a r4 = (p308oi.a) r4
            r7.Y(r15)
            com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$5 r6 = new com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$5
            r6.<init>(r1, r0)
            r8 = 473549836(0x1c39cc0c, float:6.147509E-22)
            r9 = 1
            H0.h r6 = H0.i.c(r8, r9, r6, r7)
            int r8 = r11 << 3
            r8 = r8 & 896(0x380, float:1.256E-42)
            r8 = r8 | 24624(0x6030, float:3.4506E-41)
            int r9 = r11 >> 3
            r9 = r9 & 7168(0x1c00, float:1.0045E-41)
            r8 = r8 | r9
            r9 = 0
            r16 = r4
            r4 = r2
            r2 = r3
            r3 = r16
            com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.NavigableModalBottomSheet(r2, r3, r4, r5, r6, r7, r8, r9)
            r2 = r4
            r3 = r5
            r4 = r11 & 126(0x7e, float:1.77E-43)
            PageViewDialog(r1, r2, r7, r4)
            r7.P(r13)
            boolean r4 = r7.C(r1)
            boolean r5 = r7.C(r12)
            r4 = r4 | r5
            java.lang.Object r5 = r7.A()
            if (r4 != 0) goto L159
            if (r5 != r14) goto L162
        L159:
            com.apple.android.music.settings2.fragment.z r5 = new com.apple.android.music.settings2.fragment.z
            r4 = 1
            r5.<init>(r1, r4, r12)
            r7.t(r5)
        L162:
            oi.l r5 = (p308oi.l) r5
            r7.Y(r15)
            p506z0.V.c(r1, r5, r7)
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r4 = r1.getPageViewContext$AMSUIKit_release()
            Qj.j0 r4 = r4.getNestedAuthPageViewState$AMSUIKit_release()
            z0.t0 r4 = C4.f.c(r4, r7)
            com.apple.mediaservices.amsuikit.pageview.PageViewState r4 = PageView$lambda$10(r4)
            if (r4 != 0) goto L17d
            goto L1a4
        L17d:
            r5 = 5004770(0x4c5de2, float:7.013177E-39)
            r7.P(r5)
            boolean r5 = r7.C(r1)
            java.lang.Object r6 = r7.A()
            if (r5 != 0) goto L18f
            if (r6 != r14) goto L198
        L18f:
            F5.j r6 = new F5.j
            r5 = 7
            r6.<init>(r1, r5)
            r7.t(r6)
        L198:
            r5 = r6
            oi.a r5 = (p308oi.a) r5
            r7.Y(r15)
            r9 = 4
            r6 = 0
            r8 = 0
            PageView(r4, r5, r6, r7, r8, r9)
        L1a4:
            r5 = r3
        L1a5:
            z0.S0 r8 = r7.a0()
            if (r8 == 0) goto L1b9
            com.apple.mediaservices.amsuikit.pageview.c r0 = new com.apple.mediaservices.amsuikit.pageview.c
            r3 = r19
            r4 = r20
            r7 = r24
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L1b9:
            return
    }

    private static final kotlin.Unit PageView$lambda$0(com.apple.mediaservices.amsuikit.pageview.PageViewState r6, p308oi.a r7, O0.i r8, int r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
            r9 = r9 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r9)
            r0 = r6
            r1 = r7
            r2 = r8
            r5 = r10
            r3 = r11
            PageView(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    private static final com.apple.mediaservices.amsuikit.pageview.PageViewState PageView$lambda$10(p506z0.D1<com.apple.mediaservices.amsuikit.pageview.PageViewState> r0) {
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsuikit.pageview.PageViewState r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r0
            return r0
    }

    private static final kotlin.Unit PageView$lambda$13$lambda$12$lambda$11(com.apple.mediaservices.amsuikit.pageview.PageViewState r1) {
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r1.getPageViewContext$AMSUIKit_release()
            Qj.j0 r1 = r1.getNestedAuthPageViewState$AMSUIKit_release()
            r0 = 0
            r1.setValue(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit PageView$lambda$14(com.apple.mediaservices.amsuikit.pageview.PageViewState r8, p308oi.a r9, p308oi.p r10, p308oi.p r11, O0.i r12, int r13, int r14, p506z0.InterfaceC6988n r15, int r16) {
            r13 = r13 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r13)
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r7 = r14
            r5 = r15
            PageView(r0, r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    private static final p506z0.Q PageView$lambda$4$lambda$3(com.apple.mediaservices.amsuikit.pageview.PageViewState r1, android.content.Context r2, p506z0.S r3) {
            java.lang.String r0 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r1.getPageViewContext$AMSUIKit_release()
            Qj.j0 r1 = r1.getActivityContextHint()
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r2)
            r1.setValue(r3)
            com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$lambda$4$lambda$3$$inlined$onDispose$1 r3 = new com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$lambda$4$lambda$3$$inlined$onDispose$1
            r3.<init>(r1, r2)
            return r3
    }

    private static final com.apple.mediaservices.amsuikit.pageview.PageViewResult PageView$lambda$6$lambda$5() {
            com.apple.mediaservices.amsuikit.pageview.PageViewResult$UserCancelled r0 = com.apple.mediaservices.amsuikit.pageview.PageViewResult.UserCancelled.INSTANCE
            return r0
    }

    private static final p506z0.Q PageView$lambda$9$lambda$8(com.apple.mediaservices.amsuikit.pageview.PageViewState r1, android.content.Context r2, p506z0.S r3) {
            java.lang.String r0 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r3 = r1.getPageViewContext$AMSUIKit_release()
            r3.onPresented()
            com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$lambda$9$lambda$8$$inlined$onDispose$1 r3 = new com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$lambda$9$lambda$8$$inlined$onDispose$1
            r3.<init>(r2, r1)
            return r3
    }

    private static final void PageViewDialog(com.apple.mediaservices.amsuikit.pageview.PageViewState r12, p308oi.a<kotlin.Unit> r13, p506z0.InterfaceC6988n r14, int r15) {
            r0 = 0
            r1 = 1762609397(0x690f48f5, float:1.0826308E25)
            z0.q r6 = r14.i(r1)
            r14 = r15 & 6
            r1 = 4
            if (r14 != 0) goto L18
            boolean r14 = r6.C(r12)
            if (r14 == 0) goto L15
            r14 = r1
            goto L16
        L15:
            r14 = 2
        L16:
            r14 = r14 | r15
            goto L19
        L18:
            r14 = r15
        L19:
            r2 = r15 & 48
            r9 = 32
            if (r2 != 0) goto L2a
            boolean r2 = r6.C(r13)
            if (r2 == 0) goto L27
            r2 = r9
            goto L29
        L27:
            r2 = 16
        L29:
            r14 = r14 | r2
        L2a:
            r2 = r14 & 19
            r3 = 18
            if (r2 != r3) goto L3c
            boolean r2 = r6.j()
            if (r2 != 0) goto L37
            goto L3c
        L37:
            r6.I()
            goto Le6
        L3c:
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r2 = r12.getPageViewContext$AMSUIKit_release()
            java.util.List r2 = r2.getDialog$AMSUIKit_release()
            java.lang.Object r2 = p042bi.v.d0(r2)
            com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog r2 = (com.apple.mediaservices.amsuikit.pageview.PageViewState.Dialog) r2
            r3 = 1650522020(0x6260f7a4, float:1.0374788E21)
            r6.P(r3)
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            r11 = 1
            if (r2 != 0) goto L56
            goto Lb6
        L56:
            r3 = 1644323245(0x620261ad, float:6.0127875E20)
            com.apple.mediaservices.amskit.dialoghandling.DialogRequest r4 = r2.getDialogRequest()
            r6.F(r3, r4)
            r3 = r2
            com.apple.mediaservices.amskit.dialoghandling.DialogRequest r2 = r3.getDialogRequest()
            r4 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
            r6.P(r4)
            boolean r4 = r6.C(r12)
            boolean r5 = r6.C(r3)
            r4 = r4 | r5
            java.lang.Object r5 = r6.A()
            if (r4 != 0) goto L7c
            if (r5 != r10) goto L84
        L7c:
            com.apple.mediaservices.amsuikit.pageview.d r5 = new com.apple.mediaservices.amsuikit.pageview.d
            r5.<init>(r12, r0, r3)
            r6.t(r5)
        L84:
            oi.l r5 = (p308oi.l) r5
            r6.Y(r0)
            S1.H r4 = new S1.H
            boolean r7 = r3.getEnableBackButton()
            if (r7 == 0) goto L99
            boolean r7 = r3.getAllowDismiss()
            if (r7 == 0) goto L99
            r7 = r11
            goto L9a
        L99:
            r7 = r0
        L9a:
            boolean r3 = r3.getAllowDismiss()
            r4.<init>(r1, r7, r3)
            O0.i$a r1 = O0.i.a.f14365a
            java.lang.String r3 = "dialog"
            O0.i r1 = p312p1.C5651c1.a(r1, r3)
            r7 = 3072(0xc00, float:4.305E-42)
            r8 = 0
            r3 = r5
            r5 = r1
            com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog(r2, r3, r4, r5, r6, r7, r8)
            r6.Y(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
        Lb6:
            r6.Y(r0)
            boolean r1 = r12.isMainDialogComplete$AMSUIKit_release()
            if (r1 == 0) goto Le6
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r2 = 5004770(0x4c5de2, float:7.013177E-39)
            r6.P(r2)
            r14 = r14 & 112(0x70, float:1.57E-43)
            if (r14 != r9) goto Lcc
            goto Lcd
        Lcc:
            r11 = r0
        Lcd:
            java.lang.Object r14 = r6.A()
            if (r11 != 0) goto Ld5
            if (r14 != r10) goto Lde
        Ld5:
            com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageViewDialog$2$1 r14 = new com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageViewDialog$2$1
            r2 = 0
            r14.<init>(r13, r2)
            r6.t(r14)
        Lde:
            oi.p r14 = (p308oi.p) r14
            r6.Y(r0)
            p506z0.V.g(r1, r14, r6)
        Le6:
            z0.S0 r14 = r6.a0()
            if (r14 == 0) goto Lf3
            W.I r0 = new W.I
            r0.<init>(r12, r13, r15)
            r14.f85921d = r0
        Lf3:
            return
    }

    private static final kotlin.Unit PageViewDialog$lambda$17$lambda$16$lambda$15(com.apple.mediaservices.amsuikit.pageview.PageViewState r1, com.apple.mediaservices.amsuikit.pageview.PageViewState.Dialog r2, com.apple.mediaservices.amskit.bindings.Expected r3) {
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r1.getPageViewContext$AMSUIKit_release()
            r1.completeDialog(r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit PageViewDialog$lambda$19(com.apple.mediaservices.amsuikit.pageview.PageViewState r0, p308oi.a r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            r2 = r2 | 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            PageViewDialog(r0, r1, r3, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ p506z0.Q a(com.apple.mediaservices.amsuikit.pageview.PageViewState r0, android.content.Context r1, p506z0.S r2) {
            z0.Q r0 = PageView$lambda$9$lambda$8(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ p506z0.Q b(com.apple.mediaservices.amsuikit.pageview.PageViewState r0, android.content.Context r1, p506z0.S r2) {
            z0.Q r0 = PageView$lambda$4$lambda$3(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(com.apple.mediaservices.amsuikit.pageview.PageViewState r0) {
            kotlin.Unit r0 = PageView$lambda$13$lambda$12$lambda$11(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(com.apple.mediaservices.amsuikit.pageview.PageViewState r0, p308oi.a r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            kotlin.Unit r0 = PageViewDialog$lambda$19(r0, r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ kotlin.Unit e(com.apple.mediaservices.amsuikit.pageview.PageViewState r0, com.apple.mediaservices.amsuikit.pageview.PageViewState.Dialog r1, com.apple.mediaservices.amskit.bindings.Expected r2) {
            kotlin.Unit r0 = PageViewDialog$lambda$17$lambda$16$lambda$15(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit f(com.apple.mediaservices.amsuikit.pageview.PageViewState r0, p308oi.a r1, p308oi.p r2, p308oi.p r3, O0.i r4, int r5, int r6, p506z0.InterfaceC6988n r7, int r8) {
            kotlin.Unit r0 = PageView$lambda$14(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewResult g() {
            com.apple.mediaservices.amsuikit.pageview.PageViewResult r0 = PageView$lambda$6$lambda$5()
            return r0
    }

    public static /* synthetic */ kotlin.Unit h(com.apple.mediaservices.amsuikit.pageview.PageViewState r0, p308oi.a r1, O0.i r2, int r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
            kotlin.Unit r0 = PageView$lambda$0(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }
}
