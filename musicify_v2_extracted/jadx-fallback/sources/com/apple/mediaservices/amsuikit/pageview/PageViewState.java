package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\b\u0007\u0018\u00002\u00020\u0001:\u0002MNBi\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012&\b\u0002\u0010\u000f\u001a \b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011BÙ\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\u0006\u0010%\u001a\u00020$\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010&\u001a\u00020\u0006\u0012\b\b\u0002\u0010(\u001a\u00020'\u0012&\b\u0002\u0010\u000f\u001a \b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010)BÇ\u0001\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\u0006\u0010%\u001a\u00020$\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012&\b\u0002\u0010\u000f\u001a \b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010*J/\u00101\u001a\u00020\u000b2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u000b0\tH\u0000¢\u0006\u0004\b/\u00100R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b3\u00104R+\u0010<\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00068@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0014\u0010\u0013\u001a\u00020\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010\u0015\u001a\u00020\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010\u0017\u001a\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0014\u0010\u0019\u001a\u00020\u00188@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0014\u0010\u001f\u001a\u00020\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010!\u001a\u00020 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\"\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bK\u0010L¨\u0006O"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", "style", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "pageViewContext", "", "allowDismiss", "enableBackButton", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "", "onClose", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "beforeModalClose", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;ZZLoi/l;Loi/p;)V", "Landroid/content/Context;", "context", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "platform", "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;", "onMetricsEvent", "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;", "pageViewStateHandler", "enableExperimentalWebContainers", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;", "webContainerOptions", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZZZLcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Loi/p;)V", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZZLoi/p;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "metricsOverlay", "Lgk/z;", "builderAction", "handleClickMetricsEvent$AMSUIKit_release", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)V", "handleClickMetricsEvent", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "getPageViewContext$AMSUIKit_release", "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "<set-?>", "isMainDialogComplete$delegate", "Lz0/t0;", "isMainDialogComplete$AMSUIKit_release", "()Z", "setMainDialogComplete", "(Z)V", "isMainDialogComplete", "getContext$AMSUIKit_release", "()Landroid/content/Context;", "getScope$AMSUIKit_release", "()LNj/G;", "getAmsKit$AMSUIKit_release", "()Lcom/apple/mediaservices/amskit/AMSKit;", "getBagService$AMSUIKit_release", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "getAccount$AMSUIKit_release", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getBundleInfo$AMSUIKit_release", "()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "getPlatform$AMSUIKit_release", "()Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "getOnMetricsEvent$AMSUIKit_release", "()Loi/l;", "WebContainerOptions", "Dialog", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageViewState {
    public static final int $stable = 8;
    private final p506z0.InterfaceC7000t0 isMainDialogComplete$delegate;
    private final com.apple.mediaservices.amsuikit.pageview.PageViewContext pageViewContext;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\"\u0010\u0013\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JJ\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b$\u0010\u0011R)\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n0\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b&\u0010\u0014¨\u0006'"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;", "", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "dialogRequest", "", "allowDismiss", "enableBackButton", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "", "onComplete", "<init>", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;ZZLoi/l;)V", "component1", "()Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "component2", "()Z", "component3", "component4", "()Loi/l;", "copy", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;ZZLoi/l;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "getDialogRequest", "Z", "getAllowDismiss", "getEnableBackButton", "Loi/l;", "getOnComplete", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dialog {
        public static final int $stable = 8;
        private final boolean allowDismiss;
        private final com.apple.mediaservices.amskit.dialoghandling.DialogRequest dialogRequest;
        private final boolean enableBackButton;
        private final p308oi.l<com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>, kotlin.Unit> onComplete;

        public Dialog(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r2, boolean r3, boolean r4, p308oi.l<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>, kotlin.Unit> r5) {
                r1 = this;
                java.lang.String r0 = "dialogRequest"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "onComplete"
                kotlin.jvm.internal.l.g(r5, r0)
                r1.<init>()
                r1.dialogRequest = r2
                r1.allowDismiss = r3
                r1.enableBackButton = r4
                r1.onComplete = r5
                return
        }

        public /* synthetic */ Dialog(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r2, boolean r3, boolean r4, p308oi.l r5, int r6, kotlin.jvm.internal.C5263g r7) {
                r1 = this;
                r7 = r6 & 2
                r0 = 1
                if (r7 == 0) goto L6
                r3 = r0
            L6:
                r6 = r6 & 4
                if (r6 == 0) goto Lb
                r4 = r0
            Lb:
                r1.<init>(r2, r3, r4, r5)
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState.Dialog copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewState.Dialog r0, com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1, boolean r2, boolean r3, p308oi.l r4, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1 = r0.dialogRequest
            L6:
                r6 = r5 & 2
                if (r6 == 0) goto Lc
                boolean r2 = r0.allowDismiss
            Lc:
                r6 = r5 & 4
                if (r6 == 0) goto L12
                boolean r3 = r0.enableBackButton
            L12:
                r5 = r5 & 8
                if (r5 == 0) goto L18
                oi.l<com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>, kotlin.Unit> r4 = r0.onComplete
            L18:
                com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog r0 = r0.copy(r1, r2, r3, r4)
                return r0
        }

        public final com.apple.mediaservices.amskit.dialoghandling.DialogRequest component1() {
                r0 = this;
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r0 = r0.dialogRequest
                return r0
        }

        public final boolean component2() {
                r0 = this;
                boolean r0 = r0.allowDismiss
                return r0
        }

        public final boolean component3() {
                r0 = this;
                boolean r0 = r0.enableBackButton
                return r0
        }

        public final p308oi.l<com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>, kotlin.Unit> component4() {
                r0 = this;
                oi.l<com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>, kotlin.Unit> r0 = r0.onComplete
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.PageViewState.Dialog copy(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1, boolean r2, boolean r3, p308oi.l<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>, kotlin.Unit> r4) {
                r0 = this;
                java.lang.String r0 = "dialogRequest"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "onComplete"
                kotlin.jvm.internal.l.g(r4, r0)
                com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog
                r0.<init>(r1, r2, r3, r4)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewState.Dialog
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog r5 = (com.apple.mediaservices.amsuikit.pageview.PageViewState.Dialog) r5
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1 = r4.dialogRequest
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r3 = r5.dialogRequest
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                boolean r1 = r4.allowDismiss
                boolean r3 = r5.allowDismiss
                if (r1 == r3) goto L1e
                return r2
            L1e:
                boolean r1 = r4.enableBackButton
                boolean r3 = r5.enableBackButton
                if (r1 == r3) goto L25
                return r2
            L25:
                oi.l<com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>, kotlin.Unit> r4 = r4.onComplete
                oi.l<com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>, kotlin.Unit> r5 = r5.onComplete
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L30
                return r2
            L30:
                return r0
        }

        public final boolean getAllowDismiss() {
                r0 = this;
                boolean r0 = r0.allowDismiss
                return r0
        }

        public final com.apple.mediaservices.amskit.dialoghandling.DialogRequest getDialogRequest() {
                r0 = this;
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r0 = r0.dialogRequest
                return r0
        }

        public final boolean getEnableBackButton() {
                r0 = this;
                boolean r0 = r0.enableBackButton
                return r0
        }

        public final p308oi.l<com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>, kotlin.Unit> getOnComplete() {
                r0 = this;
                oi.l<com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>, kotlin.Unit> r0 = r0.onComplete
                return r0
        }

        public int hashCode() {
                r3 = this;
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r0 = r3.dialogRequest
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                boolean r2 = r3.allowDismiss
                int r0 = F9.j.b(r0, r1, r2)
                boolean r2 = r3.enableBackButton
                int r0 = F9.j.b(r0, r1, r2)
                oi.l<com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>, kotlin.Unit> r3 = r3.onComplete
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Dialog(dialogRequest="
                r0.<init>(r1)
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1 = r2.dialogRequest
                r0.append(r1)
                java.lang.String r1 = ", allowDismiss="
                r0.append(r1)
                boolean r1 = r2.allowDismiss
                r0.append(r1)
                java.lang.String r1 = ", enableBackButton="
                r0.append(r1)
                boolean r1 = r2.enableBackButton
                r0.append(r1)
                java.lang.String r1 = ", onComplete="
                r0.append(r1)
                oi.l<com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>, kotlin.Unit> r2 = r2.onComplete
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;", "", "userAgentOverride", "", "pageData", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "<init>", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "getUserAgentOverride", "()Ljava/lang/String;", "getPageData", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class WebContainerOptions {
        public static final int $stable = 8;
        private final com.apple.mediaservices.amskit.datastorage.AMSAnyMap pageData;
        private final java.lang.String userAgentOverride;

        public WebContainerOptions() {
                r2 = this;
                r0 = 0
                r1 = 3
                r2.<init>(r0, r0, r1, r0)
                return
        }

        public WebContainerOptions(java.lang.String r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
                r0 = this;
                r0.<init>()
                r0.userAgentOverride = r1
                r0.pageData = r2
                return
        }

        public /* synthetic */ WebContainerOptions(java.lang.String r2, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3, int r4, kotlin.jvm.internal.C5263g r5) {
                r1 = this;
                r5 = r4 & 1
                r0 = 0
                if (r5 == 0) goto L6
                r2 = r0
            L6:
                r4 = r4 & 2
                if (r4 == 0) goto Lb
                r3 = r0
            Lb:
                r1.<init>(r2, r3)
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState.WebContainerOptions copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewState.WebContainerOptions r0, java.lang.String r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                java.lang.String r1 = r0.userAgentOverride
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r0.pageData
            Lc:
                com.apple.mediaservices.amsuikit.pageview.PageViewState$WebContainerOptions r0 = r0.copy(r1, r2)
                return r0
        }

        public final java.lang.String component1() {
                r0 = this;
                java.lang.String r0 = r0.userAgentOverride
                return r0
        }

        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap component2() {
                r0 = this;
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.pageData
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.PageViewState.WebContainerOptions copy(java.lang.String r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.PageViewState$WebContainerOptions r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewState$WebContainerOptions
                r0.<init>(r1, r2)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewState.WebContainerOptions
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.PageViewState$WebContainerOptions r5 = (com.apple.mediaservices.amsuikit.pageview.PageViewState.WebContainerOptions) r5
                java.lang.String r1 = r4.userAgentOverride
                java.lang.String r3 = r5.userAgentOverride
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4 = r4.pageData
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r5 = r5.pageData
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getPageData() {
                r0 = this;
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.pageData
                return r0
        }

        public final java.lang.String getUserAgentOverride() {
                r0 = this;
                java.lang.String r0 = r0.userAgentOverride
                return r0
        }

        public int hashCode() {
                r2 = this;
                java.lang.String r0 = r2.userAgentOverride
                r1 = 0
                if (r0 != 0) goto L7
                r0 = r1
                goto Lb
            L7:
                int r0 = r0.hashCode()
            Lb:
                int r0 = r0 * 31
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r2.pageData
                if (r2 != 0) goto L12
                goto L16
            L12:
                int r1 = r2.hashCode()
            L16:
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "WebContainerOptions(userAgentOverride="
                r0.<init>(r1)
                java.lang.String r1 = r2.userAgentOverride
                r0.append(r1)
                java.lang.String r1 = ", pageData="
                r0.append(r1)
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r2.pageData
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public PageViewState(com.apple.mediaservices.amsuikit.pageview.PageViewStyle r18, android.content.Context r19, Nj.G r20, com.apple.mediaservices.amskit.AMSKit r21, com.apple.mediaservices.amskit.bag.BagService r22, com.apple.mediaservices.amskit.idms.IdMSBagService r23, com.apple.mediaservices.amskit.accounts.MediaAccount r24, com.apple.mediaservices.amskit.AndroidBundleInfo r25, com.apple.mediaservices.amsuikit.pageview.Platform r26, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r27, p308oi.l<? super com.apple.mediaservices.amsuikit.AMSUIMetricsEvent, kotlin.Unit> r28, com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r29, boolean r30, boolean r31, p308oi.p<? super com.apple.mediaservices.amsuikit.pageview.PageViewResult, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r32) {
            r17 = this;
            r0 = r27
            java.lang.String r1 = "style"
            r2 = r18
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "context"
            r4 = r19
            kotlin.jvm.internal.l.g(r4, r1)
            java.lang.String r1 = "scope"
            r5 = r20
            kotlin.jvm.internal.l.g(r5, r1)
            java.lang.String r1 = "amsKit"
            r6 = r21
            kotlin.jvm.internal.l.g(r6, r1)
            java.lang.String r1 = "bagService"
            r7 = r22
            kotlin.jvm.internal.l.g(r7, r1)
            java.lang.String r1 = "idMSBagService"
            r8 = r23
            kotlin.jvm.internal.l.g(r8, r1)
            java.lang.String r1 = "bundleInfo"
            r10 = r25
            kotlin.jvm.internal.l.g(r10, r1)
            java.lang.String r1 = "platform"
            r11 = r26
            kotlin.jvm.internal.l.g(r11, r1)
            java.lang.String r1 = "onClose"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "pageViewStateHandler"
            r13 = r29
            kotlin.jvm.internal.l.g(r13, r1)
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r3 = new com.apple.mediaservices.amsuikit.pageview.PageViewContext
            com.apple.mediaservices.amsuikit.pageview.PageViewState$WebContainerOptions r15 = new com.apple.mediaservices.amsuikit.pageview.PageViewState$WebContainerOptions
            r1 = 3
            r9 = 0
            r15.<init>(r9, r9, r1, r9)
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r1 = new com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState
            r12 = r30
            r14 = r31
            r1.<init>(r9, r12, r14, r0)
            r14 = 0
            r9 = r24
            r12 = r28
            r16 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r19 = r17
            r22 = r30
            r23 = r31
            r25 = r32
            r24 = r0
            r20 = r2
            r21 = r3
            r19.<init>(r20, r21, r22, r23, r24, r25)
            return
    }

    public /* synthetic */ PageViewState(com.apple.mediaservices.amsuikit.pageview.PageViewStyle r20, android.content.Context r21, Nj.G r22, com.apple.mediaservices.amskit.AMSKit r23, com.apple.mediaservices.amskit.bag.BagService r24, com.apple.mediaservices.amskit.idms.IdMSBagService r25, com.apple.mediaservices.amskit.accounts.MediaAccount r26, com.apple.mediaservices.amskit.AndroidBundleInfo r27, com.apple.mediaservices.amsuikit.pageview.Platform r28, p308oi.l r29, p308oi.l r30, com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r31, boolean r32, boolean r33, p308oi.p r34, int r35, kotlin.jvm.internal.C5263g r36) {
            r19 = this;
            r0 = r35
            r1 = r0 & 64
            r2 = 0
            if (r1 == 0) goto L9
            r10 = r2
            goto Lb
        L9:
            r10 = r26
        Lb:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L15
            com.apple.mediaservices.amskit.AndroidBundleInfo r1 = r23.getBundleInfo()
            r11 = r1
            goto L17
        L15:
            r11 = r27
        L17:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L23
            Nj.B r1 = new Nj.B
            r3 = 7
            r1.<init>(r3)
            r13 = r1
            goto L25
        L23:
            r13 = r29
        L25:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            r3 = 1
            if (r1 == 0) goto L2d
            r16 = r3
            goto L2f
        L2d:
            r16 = r32
        L2f:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L36
            r17 = r3
            goto L38
        L36:
            r17 = r33
        L38:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L53
            r18 = r2
        L3e:
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r12 = r28
            r14 = r30
            r15 = r31
            goto L56
        L53:
            r18 = r34
            goto L3e
        L56:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return
    }

    @com.apple.mediaservices.amsuikit.pageview.UnstableWebContainersAPI
    public PageViewState(com.apple.mediaservices.amsuikit.pageview.PageViewStyle r18, android.content.Context r19, Nj.G r20, com.apple.mediaservices.amskit.AMSKit r21, com.apple.mediaservices.amskit.bag.BagService r22, com.apple.mediaservices.amskit.idms.IdMSBagService r23, com.apple.mediaservices.amskit.accounts.MediaAccount r24, com.apple.mediaservices.amskit.AndroidBundleInfo r25, com.apple.mediaservices.amsuikit.pageview.Platform r26, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r27, p308oi.l<? super com.apple.mediaservices.amsuikit.AMSUIMetricsEvent, kotlin.Unit> r28, com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r29, boolean r30, boolean r31, boolean r32, com.apple.mediaservices.amsuikit.pageview.PageViewState.WebContainerOptions r33, p308oi.p<? super com.apple.mediaservices.amsuikit.pageview.PageViewResult, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r34) {
            r17 = this;
            r0 = r27
            java.lang.String r1 = "style"
            r2 = r18
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "context"
            r4 = r19
            kotlin.jvm.internal.l.g(r4, r1)
            java.lang.String r1 = "scope"
            r5 = r20
            kotlin.jvm.internal.l.g(r5, r1)
            java.lang.String r1 = "amsKit"
            r6 = r21
            kotlin.jvm.internal.l.g(r6, r1)
            java.lang.String r1 = "bagService"
            r7 = r22
            kotlin.jvm.internal.l.g(r7, r1)
            java.lang.String r1 = "idMSBagService"
            r8 = r23
            kotlin.jvm.internal.l.g(r8, r1)
            java.lang.String r1 = "bundleInfo"
            r10 = r25
            kotlin.jvm.internal.l.g(r10, r1)
            java.lang.String r1 = "platform"
            r11 = r26
            kotlin.jvm.internal.l.g(r11, r1)
            java.lang.String r1 = "onClose"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "pageViewStateHandler"
            r13 = r29
            kotlin.jvm.internal.l.g(r13, r1)
            java.lang.String r1 = "webContainerOptions"
            r15 = r33
            kotlin.jvm.internal.l.g(r15, r1)
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r3 = new com.apple.mediaservices.amsuikit.pageview.PageViewContext
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r1 = new com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState
            r9 = 0
            r12 = r30
            r14 = r31
            r1.<init>(r9, r12, r14, r0)
            r9 = r24
            r12 = r28
            r14 = r32
            r16 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r19 = r17
            r22 = r30
            r23 = r31
            r25 = r34
            r24 = r0
            r20 = r2
            r21 = r3
            r19.<init>(r20, r21, r22, r23, r24, r25)
            return
    }

    public /* synthetic */ PageViewState(com.apple.mediaservices.amsuikit.pageview.PageViewStyle r22, android.content.Context r23, Nj.G r24, com.apple.mediaservices.amskit.AMSKit r25, com.apple.mediaservices.amskit.bag.BagService r26, com.apple.mediaservices.amskit.idms.IdMSBagService r27, com.apple.mediaservices.amskit.accounts.MediaAccount r28, com.apple.mediaservices.amskit.AndroidBundleInfo r29, com.apple.mediaservices.amsuikit.pageview.Platform r30, p308oi.l r31, p308oi.l r32, com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r33, boolean r34, boolean r35, boolean r36, com.apple.mediaservices.amsuikit.pageview.PageViewState.WebContainerOptions r37, p308oi.p r38, int r39, kotlin.jvm.internal.C5263g r40) {
            r21 = this;
            r0 = r39
            r1 = r0 & 64
            r2 = 0
            if (r1 == 0) goto L9
            r10 = r2
            goto Lb
        L9:
            r10 = r28
        Lb:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L15
            com.apple.mediaservices.amskit.AndroidBundleInfo r1 = r25.getBundleInfo()
            r11 = r1
            goto L17
        L15:
            r11 = r29
        L17:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L23
            I.J0 r1 = new I.J0
            r3 = 7
            r1.<init>(r3)
            r13 = r1
            goto L25
        L23:
            r13 = r31
        L25:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            r3 = 1
            if (r1 == 0) goto L2d
            r16 = r3
            goto L2f
        L2d:
            r16 = r34
        L2f:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L36
            r17 = r3
            goto L38
        L36:
            r17 = r35
        L38:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L47
            com.apple.mediaservices.amsuikit.pageview.PageViewState$WebContainerOptions r1 = new com.apple.mediaservices.amsuikit.pageview.PageViewState$WebContainerOptions
            r3 = 3
            r1.<init>(r2, r2, r3, r2)
            r19 = r1
            goto L49
        L47:
            r19 = r37
        L49:
            r1 = 65536(0x10000, float:9.1835E-41)
            r0 = r0 & r1
            if (r0 == 0) goto L67
            r20 = r2
        L50:
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
            r9 = r27
            r12 = r30
            r14 = r32
            r15 = r33
            r18 = r36
            goto L6a
        L67:
            r20 = r38
            goto L50
        L6a:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
    }

    @com.apple.mediaservices.amsuikit.pageview.UnstableWebContainersAPI
    public PageViewState(com.apple.mediaservices.amsuikit.pageview.PageViewStyle r8, com.apple.mediaservices.amsuikit.pageview.PageViewContext r9, boolean r10, boolean r11, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r12, p308oi.p<? super com.apple.mediaservices.amsuikit.pageview.PageViewResult, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r13) {
            r7 = this;
            java.lang.String r0 = "style"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "pageViewContext"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "onClose"
            kotlin.jvm.internal.l.g(r12, r0)
            r7.<init>()
            r7.pageViewContext = r9
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r7.isMainDialogComplete$delegate = r0
            r8.toString()
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$Companion r0 = com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion
            com.apple.mediaservices.amsuikit.pageview.PageViewContents r2 = r0.loading()
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r1 = r9.getModalState()
            if (r13 == 0) goto L39
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$BeforeModalClose r3 = new com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$BeforeModalClose
            Nj.G r4 = r9.getScope()
            r3.<init>(r4, r13)
        L34:
            r4 = r11
            r5 = r12
            r6 = r3
            r3 = r10
            goto L3b
        L39:
            r3 = 0
            goto L34
        L3b:
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r10 = r1.createModal(r2, r3, r4, r5, r6)
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$Companion$FromStyleResult r8 = r0.fromStyle(r8, r9, r2, r10)
            boolean r11 = r8 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion.FromStyleResult.Contents
            if (r11 == 0) goto L4f
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r7 = r9.getModalState()
            r7.addModal(r10)
            return
        L4f:
            boolean r10 = r8 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion.FromStyleResult.Dialog
            if (r10 == 0) goto L67
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$Companion$FromStyleResult$Dialog r8 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion.FromStyleResult.Dialog) r8
            com.apple.mediaservices.amskit.dialoghandling.DialogRequest r8 = r8.getDialogRequest()
            D1.y r10 = new D1.y
            r11 = 2
            r10.<init>(r5, r11, r7)
            com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog r7 = com.apple.mediaservices.amsuikit.pageview.PageViewStateKt.access$createUIDialog(r8, r3, r4, r10)
            r9.handleDialog(r7)
            return
        L67:
            ai.n r7 = new ai.n
            r7.<init>()
            throw r7
    }

    public /* synthetic */ PageViewState(com.apple.mediaservices.amsuikit.pageview.PageViewStyle r2, com.apple.mediaservices.amsuikit.pageview.PageViewContext r3, boolean r4, boolean r5, p308oi.l r6, p308oi.p r7, int r8, kotlin.jvm.internal.C5263g r9) {
            r1 = this;
            r9 = r8 & 4
            r0 = 1
            if (r9 == 0) goto L6
            r4 = r0
        L6:
            r9 = r8 & 8
            if (r9 == 0) goto Lb
            r5 = r0
        Lb:
            r8 = r8 & 32
            if (r8 == 0) goto L10
            r7 = 0
        L10:
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    private static final kotlin.Unit _init_$lambda$0(com.apple.mediaservices.amsuikit.pageview.PageViewResult r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit _init_$lambda$1(com.apple.mediaservices.amsuikit.pageview.PageViewResult r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit _init_$lambda$3(p308oi.l r1, com.apple.mediaservices.amsuikit.pageview.PageViewState r2, com.apple.mediaservices.amsuikit.pageview.PageViewResult r3) {
            java.lang.String r0 = "pageViewResult"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.invoke(r3)
            r1 = 1
            r2.setMainDialogComplete(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.pageview.PageViewResult r0) {
            kotlin.Unit r0 = _init_$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(p308oi.l r0, com.apple.mediaservices.amsuikit.pageview.PageViewState r1, com.apple.mediaservices.amsuikit.pageview.PageViewResult r2) {
            kotlin.Unit r0 = _init_$lambda$3(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(com.apple.mediaservices.amsuikit.pageview.PageViewResult r0) {
            kotlin.Unit r0 = _init_$lambda$1(r0)
            return r0
    }

    public static /* synthetic */ void handleClickMetricsEvent$AMSUIKit_release$default(com.apple.mediaservices.amsuikit.pageview.PageViewState r0, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1, p308oi.l r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            r0.handleClickMetricsEvent$AMSUIKit_release(r1, r2)
            return
    }

    private final void setMainDialogComplete(boolean r1) {
            r0 = this;
            z0.t0 r0 = r0.isMainDialogComplete$delegate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    public final com.apple.mediaservices.amskit.accounts.MediaAccount getAccount$AMSUIKit_release() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r0.pageViewContext
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = r0.getAccount()
            return r0
    }

    public final com.apple.mediaservices.amskit.AMSKit getAmsKit$AMSUIKit_release() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r0.pageViewContext
            com.apple.mediaservices.amskit.AMSKit r0 = r0.getAmsKit()
            return r0
    }

    public final com.apple.mediaservices.amskit.bag.BagService getBagService$AMSUIKit_release() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r0.pageViewContext
            com.apple.mediaservices.amskit.bag.BagService r0 = r0.getBagService()
            return r0
    }

    public final com.apple.mediaservices.amskit.AndroidBundleInfo getBundleInfo$AMSUIKit_release() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r0.pageViewContext
            com.apple.mediaservices.amskit.AndroidBundleInfo r0 = r0.getBundleInfo()
            return r0
    }

    public final android.content.Context getContext$AMSUIKit_release() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r0.pageViewContext
            android.content.Context r0 = r0.getContext()
            return r0
    }

    public final p308oi.l<com.apple.mediaservices.amsuikit.AMSUIMetricsEvent, kotlin.Unit> getOnMetricsEvent$AMSUIKit_release() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r0.pageViewContext
            oi.l r0 = r0.getOnMetricsEvent()
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.PageViewContext getPageViewContext$AMSUIKit_release() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r0.pageViewContext
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.Platform getPlatform$AMSUIKit_release() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r0.pageViewContext
            com.apple.mediaservices.amsuikit.pageview.Platform r0 = r0.getPlatform()
            return r0
    }

    public final Nj.G getScope$AMSUIKit_release() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r0.pageViewContext
            Nj.G r0 = r0.getScope()
            return r0
    }

    public final void handleClickMetricsEvent$AMSUIKit_release(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, p308oi.l<? super gk.z, kotlin.Unit> r3) {
            r1 = this;
            java.lang.String r0 = "builderAction"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r1.pageViewContext
            oi.l r1 = r1.getOnMetricsEvent()
            if (r1 != 0) goto Le
            return
        Le:
            com.apple.mediaservices.amsuikit.AMSUIMetricsEvent$Click r0 = new com.apple.mediaservices.amsuikit.AMSUIMetricsEvent$Click
            r0.<init>(r2, r3)
            r1.invoke(r0)
            return
    }

    public final boolean isMainDialogComplete$AMSUIKit_release() {
            r0 = this;
            z0.t0 r0 = r0.isMainDialogComplete$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }
}
