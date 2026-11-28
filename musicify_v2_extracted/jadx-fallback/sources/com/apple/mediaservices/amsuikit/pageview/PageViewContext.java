package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001cj\u0002`\u001f¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00142\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J%\u0010,\u001a\u00020\u00142\u0006\u0010&\u001a\u00020%2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0016¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0014¢\u0006\u0004\b.\u0010$J\r\u0010/\u001a\u00020\u0014¢\u0006\u0004\b/\u0010$JC\u0010:\u001a\u0002072&\b\u0002\u00104\u001a \b\u0001\u0012\u0004\u0012\u000201\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001402\u0012\u0006\u0012\u0004\u0018\u000103\u0018\u0001002\n\b\u0002\u00106\u001a\u0004\u0018\u000105H\u0000¢\u0006\u0004\b8\u00109J\r\u0010<\u001a\u00020;¢\u0006\u0004\b<\u0010=R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010J\u001a\u0004\bK\u0010LR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010R\u001a\u0004\bS\u0010TR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010U\u001a\u0004\bV\u0010WR%\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0015\u0010X\u001a\u0004\bY\u0010ZR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010[\u001a\u0004\b\\\u0010]R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010^\u001a\u0004\b_\u0010`R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010a\u001a\u0004\bb\u0010cR'\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001cj\u0002`\u001f8\u0006¢\u0006\f\n\u0004\b \u0010d\u001a\u0004\be\u0010fR\u001f\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010h0g8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR#\u0010n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020m0g8\u0006¢\u0006\f\n\u0004\bn\u0010j\u001a\u0004\bo\u0010lR\"\u0010q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010p0g8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bq\u0010j\u001a\u0004\br\u0010lR\u001a\u0010t\u001a\b\u0012\u0004\u0012\u00020%0s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010v\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010^R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020%0w8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bx\u0010y¨\u0006z"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;", "Landroid/content/Context;", "context", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "platform", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;", "", "onMetricsEvent", "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;", "pageViewStateHandler", "", "enableExperimentalWebContainers", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;", "webContainerOptions", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewModalState;", "modalState", "<init>", "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZLcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;)V", "cancelDialogs", "()V", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;", "dialog", "handleDialog", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;)V", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "result", "completeDialog", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;Lcom/apple/mediaservices/amskit/bindings/Expected;)V", "onPresented", "onPresenterGone", "Lkotlin/Function2;", "Ljava/net/URL;", "Lkotlin/coroutines/Continuation;", "", "onLegacyWebView", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "defaultAuthContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "makeFinanceHandlerFactory$AMSUIKit_release", "(Loi/p;Lcom/apple/mediaservices/amskit/authentication/AuthContext;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "makeFinanceHandlerFactory", "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;", "makeWebContainerPageContentsHandlerFactory", "()Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit", "()Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/bag/BagService;", "getBagService", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "getIdMSBagService", "()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "setAccount", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "getBundleInfo", "()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "getPlatform", "()Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "Loi/l;", "getOnMetricsEvent", "()Loi/l;", "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;", "getPageViewStateHandler", "()Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;", "Z", "getEnableExperimentalWebContainers", "()Z", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;", "getWebContainerOptions", "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "getModalState", "()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "LQj/j0;", "LV0/y;", "tintColorHint", "LQj/j0;", "getTintColorHint", "()LQj/j0;", "Ljava/lang/ref/WeakReference;", "activityContextHint", "getActivityContextHint", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "nestedAuthPageViewState", "getNestedAuthPageViewState$AMSUIKit_release", "LM0/q;", "_dialog", "LM0/q;", "isPresenterGone", "", "getDialog$AMSUIKit_release", "()Ljava/util/List;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageViewContext implements com.apple.mediaservices.amsuikit.pageview.IUIDialogHandler {
    public static final int $stable = 8;
    private final M0.q<com.apple.mediaservices.amsuikit.pageview.PageViewState.Dialog> _dialog;
    private volatile com.apple.mediaservices.amskit.accounts.MediaAccount account;
    private final Qj.j0<java.lang.ref.WeakReference<android.content.Context>> activityContextHint;
    private final com.apple.mediaservices.amskit.AMSKit amsKit;
    private final com.apple.mediaservices.amskit.bag.BagService bagService;
    private final com.apple.mediaservices.amskit.AndroidBundleInfo bundleInfo;
    private final android.content.Context context;
    private final boolean enableExperimentalWebContainers;
    private final com.apple.mediaservices.amskit.idms.IdMSBagService idMSBagService;
    private volatile boolean isPresenterGone;
    private final com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> modalState;
    private final Qj.j0<com.apple.mediaservices.amsuikit.pageview.PageViewState> nestedAuthPageViewState;
    private final p308oi.l<com.apple.mediaservices.amsuikit.AMSUIMetricsEvent, kotlin.Unit> onMetricsEvent;
    private final com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler pageViewStateHandler;
    private final com.apple.mediaservices.amsuikit.pageview.Platform platform;
    private final Nj.G scope;
    private final Qj.j0<V0.C2558y> tintColorHint;
    private final com.apple.mediaservices.amsuikit.pageview.PageViewState.WebContainerOptions webContainerOptions;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewContext$makeWebContainerPageContentsHandlerFactory$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000U\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016J\u001e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001c¨\u0006\u001d"}, d2 = {"com/apple/mediaservices/amsuikit/pageview/PageViewContext$makeWebContainerPageContentsHandlerFactory$1", "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;", "launchUrlWithIntent", "", "url", "Ljava/net/URL;", "bypassDeepLink", "", "handleDialog", "dialog", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;", "handleOpenUrl", "type", "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleAuthentication", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "request", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAccount", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "presentPrivacySplash", "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", "privacyIdentifier", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler {
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContext this$0;

        /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewContext$makeWebContainerPageContentsHandlerFactory$1$WhenMappings */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

            static {
                    com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType[] r0 = com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType r1 = com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.Standard     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType r1 = com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.AttemptApp     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType r1 = com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.UniversalLink     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType r1 = com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.BypassUniversalLink     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    com.apple.mediaservices.amsuikit.pageview.PageViewContext.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0 = r0
                    return
            }
        }

        public AnonymousClass1(com.apple.mediaservices.amsuikit.pageview.PageViewContext r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.authentication.AuthenticateResult a(com.apple.mediaservices.amskit.accounts.MediaAccount r0) {
                com.apple.mediaservices.amskit.authentication.AuthenticateResult r0 = handleAuthentication$lambda$2(r0)
                return r0
        }

        public static /* synthetic */ kotlin.Unit b(com.apple.mediaservices.amsuikit.pageview.PageViewContext r0, com.apple.mediaservices.amsuikit.pageview.PageViewState r1) {
                kotlin.Unit r0 = handleAuthentication$lambda$1(r0, r1)
                return r0
        }

        private static final kotlin.Unit handleAuthentication$lambda$1(com.apple.mediaservices.amsuikit.pageview.PageViewContext r1, com.apple.mediaservices.amsuikit.pageview.PageViewState r2) {
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r2, r0)
                Qj.j0 r1 = r1.getNestedAuthPageViewState$AMSUIKit_release()
                r1.setValue(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }

        private static final com.apple.mediaservices.amskit.authentication.AuthenticateResult handleAuthentication$lambda$2(com.apple.mediaservices.amskit.accounts.MediaAccount r1) {
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amskit.authentication.AuthenticateResult r0 = new com.apple.mediaservices.amskit.authentication.AuthenticateResult
                r0.<init>(r1)
                return r0
        }

        private final void launchUrlWithIntent(java.net.URL r3, boolean r4) {
                r2 = this;
                java.lang.String r3 = r3.toString()
                java.lang.String r0 = "toString(...)"
                kotlin.jvm.internal.l.f(r3, r0)
                android.net.Uri r3 = android.net.Uri.parse(r3)
                android.content.Intent r0 = new android.content.Intent
                java.lang.String r1 = "android.intent.action.VIEW"
                r0.<init>(r1, r3)
                r3 = 268435456(0x10000000, float:2.524355E-29)
                r0.addFlags(r3)
                if (r4 == 0) goto L20
                java.lang.String r3 = "android.intent.category.BROWSABLE"
                r0.addCategory(r3)
            L20:
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r2 = r2.this$0
                android.content.Context r2 = r2.getContext()
                r2.startActivity(r0)
                return
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler
        public java.lang.Object handleAuthentication(com.apple.mediaservices.amskit.authentication.AuthenticateRequest r25, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.authentication.AuthenticateResult>> r26) {
                r24 = this;
                r0 = r24
                r1 = r26
                boolean r2 = r1 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1
                if (r2 == 0) goto L17
                r2 = r1
                com.apple.mediaservices.amsuikit.pageview.PageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1 r2 = (com.apple.mediaservices.amsuikit.pageview.PageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L17
                int r3 = r3 - r4
                r2.label = r3
                goto L1c
            L17:
                com.apple.mediaservices.amsuikit.pageview.PageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1 r2 = new com.apple.mediaservices.amsuikit.pageview.PageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1
                r2.<init>(r0, r1)
            L1c:
                java.lang.Object r1 = r2.result
                fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
                int r4 = r2.label
                r5 = 1
                if (r4 == 0) goto L33
                if (r4 != r5) goto L2b
                p020ai.r.b(r1)
                goto L93
            L2b:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L33:
                p020ai.r.b(r1)
                com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r6 = new com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r0.this$0
                android.content.Context r7 = r1.getContext()
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r0.this$0
                Nj.G r8 = r1.getScope()
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r0.this$0
                com.apple.mediaservices.amskit.AMSKit r9 = r1.getAmsKit()
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r0.this$0
                com.apple.mediaservices.amskit.bag.BagService r10 = r1.getBagService()
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r0.this$0
                com.apple.mediaservices.amskit.idms.IdMSBagService r11 = r1.getIdMSBagService()
                com.apple.mediaservices.amskit.accounts.MediaAccount r12 = r25.getAccount()
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r0.this$0
                com.apple.mediaservices.amsuikit.pageview.Platform r13 = r1.getPlatform()
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r0.this$0
                com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r14 = r1.getPageViewStateHandler()
                com.apple.mediaservices.amskit.authentication.AuthContext r19 = r25.getAuthContext()
                r20 = 0
                r21 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r22 = 28416(0x6f00, float:3.9819E-41)
                r23 = 0
                r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r0.this$0
                Ck.l0 r1 = new Ck.l0
                r4 = 7
                r1.<init>(r0, r4)
                com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask r0 = com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.INSTANCE
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r4 = r25.getType()
                r2.label = r5
                java.lang.Object r1 = r0.perform(r6, r4, r1, r2)
                if (r1 != r3) goto L93
                return r3
            L93:
                com.apple.mediaservices.amskit.bindings.Expected r1 = (com.apple.mediaservices.amskit.bindings.Expected) r1
                S.k r0 = new S.k
                r2 = 6
                r0.<init>(r2)
                com.apple.mediaservices.amskit.bindings.Expected r0 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r1, r0)
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler
        public void handleDialog(com.apple.mediaservices.amsuikit.pageview.PageViewState.Dialog r2) {
                r1 = this;
                java.lang.String r0 = "dialog"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r1.this$0
                r1.handleDialog(r2)
                return
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler
        public java.lang.Object handleOpenUrl(java.net.URL r4, com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                r3 = this;
                int[] r0 = com.apple.mediaservices.amsuikit.pageview.PageViewContext.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0
                int r5 = r5.ordinal()
                r5 = r0[r5]
                r0 = 0
                r1 = 1
                if (r5 == r1) goto L35
                r2 = 2
                if (r5 == r2) goto L23
                r6 = 3
                if (r5 == r6) goto L1f
                r6 = 4
                if (r5 != r6) goto L19
                r3.launchUrlWithIntent(r4, r1)
                goto L38
            L19:
                ai.n r3 = new ai.n
                r3.<init>()
                throw r3
            L1f:
                r3.launchUrlWithIntent(r4, r0)
                goto L38
            L23:
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r3 = r3.this$0
                com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r3 = r3.getPageViewStateHandler()
                java.lang.Object r3 = r3.handleOpenUrl(r4, r6)
                fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
                if (r3 != r4) goto L32
                return r3
            L32:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L35:
                r3.launchUrlWithIntent(r4, r0)
            L38:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler
        public java.lang.Object presentPrivacySplash(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle>> r2) {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r0.this$0
                com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r0 = r0.getPageViewStateHandler()
                java.lang.Object r0 = r0.presentPrivacySplash(r1, r2)
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler
        public void updateAccount(com.apple.mediaservices.amskit.accounts.MediaAccount r2) {
                r1 = this;
                java.lang.String r0 = "account"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r1 = r1.this$0
                r1.setAccount(r2)
                return
        }
    }

    public PageViewContext(android.content.Context r2, Nj.G r3, com.apple.mediaservices.amskit.AMSKit r4, com.apple.mediaservices.amskit.bag.BagService r5, com.apple.mediaservices.amskit.idms.IdMSBagService r6, com.apple.mediaservices.amskit.accounts.MediaAccount r7, com.apple.mediaservices.amskit.AndroidBundleInfo r8, com.apple.mediaservices.amsuikit.pageview.Platform r9, p308oi.l<? super com.apple.mediaservices.amsuikit.AMSUIMetricsEvent, kotlin.Unit> r10, com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r11, boolean r12, com.apple.mediaservices.amsuikit.pageview.PageViewState.WebContainerOptions r13, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r14) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "bagService"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "idMSBagService"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "bundleInfo"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "platform"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "pageViewStateHandler"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "webContainerOptions"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "modalState"
            kotlin.jvm.internal.l.g(r14, r0)
            r1.<init>()
            r1.context = r2
            r1.scope = r3
            r1.amsKit = r4
            r1.bagService = r5
            r1.idMSBagService = r6
            r1.account = r7
            r1.bundleInfo = r8
            r1.platform = r9
            r1.onMetricsEvent = r10
            r1.pageViewStateHandler = r11
            r1.enableExperimentalWebContainers = r12
            r1.webContainerOptions = r13
            r1.modalState = r14
            r2 = 0
            Qj.y0 r3 = Qj.z0.a(r2)
            r1.tintColorHint = r3
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r2)
            Qj.y0 r3 = Qj.z0.a(r3)
            r1.activityContextHint = r3
            Qj.y0 r2 = Qj.z0.a(r2)
            r1.nestedAuthPageViewState = r2
            M0.q r2 = new M0.q
            r2.<init>()
            r1._dialog = r2
            return
    }

    public /* synthetic */ PageViewContext(android.content.Context r16, Nj.G r17, com.apple.mediaservices.amskit.AMSKit r18, com.apple.mediaservices.amskit.bag.BagService r19, com.apple.mediaservices.amskit.idms.IdMSBagService r20, com.apple.mediaservices.amskit.accounts.MediaAccount r21, com.apple.mediaservices.amskit.AndroidBundleInfo r22, com.apple.mediaservices.amsuikit.pageview.Platform r23, p308oi.l r24, com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r25, boolean r26, com.apple.mediaservices.amsuikit.pageview.PageViewState.WebContainerOptions r27, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r28, int r29, kotlin.jvm.internal.C5263g r30) {
            r15 = this;
            r0 = r29 & 32
            if (r0 == 0) goto L7
            r0 = 0
            r7 = r0
            goto L9
        L7:
            r7 = r21
        L9:
            r0 = r29 & 64
            if (r0 == 0) goto L2a
            com.apple.mediaservices.amskit.AndroidBundleInfo r0 = r18.getBundleInfo()
            r8 = r0
        L12:
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r9 = r23
            r10 = r24
            r11 = r25
            r12 = r26
            r13 = r27
            r14 = r28
            goto L2d
        L2a:
            r8 = r22
            goto L12
        L2d:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
    }

    private final void cancelDialogs() {
            r9 = this;
            M0.q<com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog> r0 = r9._dialog
            r0.getClass()
            M0.v r0 = M0.r.c(r0)
            D0.c r0 = r0.f11951c
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L39
            java.lang.Object r1 = r0.next()
            com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewState.Dialog) r1
            com.apple.mediaservices.amskit.dialoghandling.DialogRequest r2 = r1.getDialogRequest()
            java.util.Objects.toString(r2)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSErrorCode$Generic r4 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.UserCancelled
            com.apple.mediaservices.amskit.AMSException r3 = new com.apple.mediaservices.amskit.AMSException
            java.lang.String r5 = "dialog cancelled because its PageView was removed"
            java.lang.String r6 = ""
            r7 = 0
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r2 = r2.failure(r3)
            r9.completeDialog(r1, r2)
            goto Lf
        L39:
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory makeFinanceHandlerFactory$AMSUIKit_release$default(com.apple.mediaservices.amsuikit.pageview.PageViewContext r1, p308oi.p r2, com.apple.mediaservices.amskit.authentication.AuthContext r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r1 = r1.makeFinanceHandlerFactory$AMSUIKit_release(r2, r3)
            return r1
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.IUIDialogHandler
    public void completeDialog(com.apple.mediaservices.amsuikit.pageview.PageViewState.Dialog r2, com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult> r3) {
            r1 = this;
            java.lang.String r0 = "dialog"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r3, r0)
            M0.q<com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog> r1 = r1._dialog
            boolean r1 = r1.remove(r2)
            if (r1 == 0) goto L19
            oi.l r1 = r2.getOnComplete()
            r1.invoke(r3)
        L19:
            return
    }

    public final com.apple.mediaservices.amskit.accounts.MediaAccount getAccount() {
            r0 = this;
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = r0.account
            return r0
    }

    public final Qj.j0<java.lang.ref.WeakReference<android.content.Context>> getActivityContextHint() {
            r0 = this;
            Qj.j0<java.lang.ref.WeakReference<android.content.Context>> r0 = r0.activityContextHint
            return r0
    }

    public final com.apple.mediaservices.amskit.AMSKit getAmsKit() {
            r0 = this;
            com.apple.mediaservices.amskit.AMSKit r0 = r0.amsKit
            return r0
    }

    public final com.apple.mediaservices.amskit.bag.BagService getBagService() {
            r0 = this;
            com.apple.mediaservices.amskit.bag.BagService r0 = r0.bagService
            return r0
    }

    public final com.apple.mediaservices.amskit.AndroidBundleInfo getBundleInfo() {
            r0 = this;
            com.apple.mediaservices.amskit.AndroidBundleInfo r0 = r0.bundleInfo
            return r0
    }

    public final android.content.Context getContext() {
            r0 = this;
            android.content.Context r0 = r0.context
            return r0
    }

    public final java.util.List<com.apple.mediaservices.amsuikit.pageview.PageViewState.Dialog> getDialog$AMSUIKit_release() {
            r0 = this;
            M0.q<com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog> r0 = r0._dialog
            return r0
    }

    public final boolean getEnableExperimentalWebContainers() {
            r0 = this;
            boolean r0 = r0.enableExperimentalWebContainers
            return r0
    }

    public final com.apple.mediaservices.amskit.idms.IdMSBagService getIdMSBagService() {
            r0 = this;
            com.apple.mediaservices.amskit.idms.IdMSBagService r0 = r0.idMSBagService
            return r0
    }

    public final com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> getModalState() {
            r0 = this;
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r0 = r0.modalState
            return r0
    }

    public final Qj.j0<com.apple.mediaservices.amsuikit.pageview.PageViewState> getNestedAuthPageViewState$AMSUIKit_release() {
            r0 = this;
            Qj.j0<com.apple.mediaservices.amsuikit.pageview.PageViewState> r0 = r0.nestedAuthPageViewState
            return r0
    }

    public final p308oi.l<com.apple.mediaservices.amsuikit.AMSUIMetricsEvent, kotlin.Unit> getOnMetricsEvent() {
            r0 = this;
            oi.l<com.apple.mediaservices.amsuikit.AMSUIMetricsEvent, kotlin.Unit> r0 = r0.onMetricsEvent
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler getPageViewStateHandler() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r0 = r0.pageViewStateHandler
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.Platform getPlatform() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.Platform r0 = r0.platform
            return r0
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    public final Qj.j0<V0.C2558y> getTintColorHint() {
            r0 = this;
            Qj.j0<V0.y> r0 = r0.tintColorHint
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.PageViewState.WebContainerOptions getWebContainerOptions() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewState$WebContainerOptions r0 = r0.webContainerOptions
            return r0
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.IUIDialogHandler
    public void handleDialog(com.apple.mediaservices.amsuikit.pageview.PageViewState.Dialog r2) {
            r1 = this;
            java.lang.String r0 = "dialog"
            kotlin.jvm.internal.l.g(r2, r0)
            M0.q<com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog> r0 = r1._dialog
            r0.add(r2)
            boolean r2 = r1.isPresenterGone
            if (r2 == 0) goto L11
            r1.cancelDialogs()
        L11:
            return
    }

    public final com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory makeFinanceHandlerFactory$AMSUIKit_release(p308oi.p<? super java.net.URL, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r8, com.apple.mediaservices.amskit.authentication.AuthContext r9) {
            r7 = this;
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler r0 = r7.makeWebContainerPageContentsHandlerFactory()
            com.apple.mediaservices.amsuikit.pageview.PageViewContext$makeFinanceHandlerFactory$adaptor$1 r4 = new com.apple.mediaservices.amsuikit.pageview.PageViewContext$makeFinanceHandlerFactory$adaptor$1
            r4.<init>(r0, r8)
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r1 = new com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r2 = r7.modalState
            r5 = r7
            r3 = r7
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
    }

    public final com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler makeWebContainerPageContentsHandlerFactory() {
            r1 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewContext$makeWebContainerPageContentsHandlerFactory$1 r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContext$makeWebContainerPageContentsHandlerFactory$1
            r0.<init>(r1)
            return r0
    }

    public final void onPresented() {
            r1 = this;
            r0 = 0
            r1.isPresenterGone = r0
            return
    }

    public final void onPresenterGone() {
            r1 = this;
            r0 = 1
            r1.isPresenterGone = r0
            r1.cancelDialogs()
            return
    }

    public final void setAccount(com.apple.mediaservices.amskit.accounts.MediaAccount r1) {
            r0 = this;
            r0.account = r1
            return
    }
}
