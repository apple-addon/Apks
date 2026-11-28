.class public final Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00d4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u000c\u0012\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001cj\u0002`\u001f\u00a2\u0006\u0004\u0008!\u0010\"J\u000f\u0010#\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010\'\u001a\u00020\u00142\u0006\u0010&\u001a\u00020%H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J%\u0010,\u001a\u00020\u00142\u0006\u0010&\u001a\u00020%2\u000c\u0010+\u001a\u0008\u0012\u0004\u0012\u00020*0)H\u0016\u00a2\u0006\u0004\u0008,\u0010-J\r\u0010.\u001a\u00020\u0014\u00a2\u0006\u0004\u0008.\u0010$J\r\u0010/\u001a\u00020\u0014\u00a2\u0006\u0004\u0008/\u0010$JC\u0010:\u001a\u0002072&\u0008\u0002\u00104\u001a \u0008\u0001\u0012\u0004\u0012\u000201\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001402\u0012\u0006\u0012\u0004\u0018\u000103\u0018\u0001002\n\u0008\u0002\u00106\u001a\u0004\u0018\u000105H\u0000\u00a2\u0006\u0004\u00088\u00109J\r\u0010<\u001a\u00020;\u00a2\u0006\u0004\u0008<\u0010=R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010>\u001a\u0004\u0008?\u0010@R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010A\u001a\u0004\u0008B\u0010CR\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010D\u001a\u0004\u0008E\u0010FR\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010G\u001a\u0004\u0008H\u0010IR\u0017\u0010\u000b\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010J\u001a\u0004\u0008K\u0010LR$\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u0010M\u001a\u0004\u0008N\u0010O\"\u0004\u0008P\u0010QR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010R\u001a\u0004\u0008S\u0010TR\u0017\u0010\u0011\u001a\u00020\u00108\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010U\u001a\u0004\u0008V\u0010WR%\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00128\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010X\u001a\u0004\u0008Y\u0010ZR\u0017\u0010\u0017\u001a\u00020\u00168\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010[\u001a\u0004\u0008\\\u0010]R\u0017\u0010\u0019\u001a\u00020\u00188\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010^\u001a\u0004\u0008_\u0010`R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010a\u001a\u0004\u0008b\u0010cR\'\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001cj\u0002`\u001f8\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010d\u001a\u0004\u0008e\u0010fR\u001f\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010h0g8\u0006\u00a2\u0006\u000c\n\u0004\u0008i\u0010j\u001a\u0004\u0008k\u0010lR#\u0010n\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00020m0g8\u0006\u00a2\u0006\u000c\n\u0004\u0008n\u0010j\u001a\u0004\u0008o\u0010lR\"\u0010q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010p0g8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008q\u0010j\u001a\u0004\u0008r\u0010lR\u001a\u0010t\u001a\u0008\u0012\u0004\u0012\u00020%0s8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008t\u0010uR\u0016\u0010v\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008v\u0010^R\u001a\u0010&\u001a\u0008\u0012\u0004\u0012\u00020%0w8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008x\u0010y\u00a8\u0006z"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;",
        "Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;",
        "Landroid/content/Context;",
        "context",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "bagService",
        "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;",
        "idMSBagService",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "account",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "bundleInfo",
        "Lcom/apple/mediaservices/amsuikit/pageview/Platform;",
        "platform",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;",
        "",
        "onMetricsEvent",
        "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;",
        "pageViewStateHandler",
        "",
        "enableExperimentalWebContainers",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;",
        "webContainerOptions",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewModalState;",
        "modalState",
        "<init>",
        "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZLcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;)V",
        "cancelDialogs",
        "()V",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;",
        "dialog",
        "handleDialog",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;)V",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
        "result",
        "completeDialog",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;Lcom/apple/mediaservices/amskit/bindings/Expected;)V",
        "onPresented",
        "onPresenterGone",
        "Lkotlin/Function2;",
        "Ljava/net/URL;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "onLegacyWebView",
        "Lcom/apple/mediaservices/amskit/authentication/AuthContext;",
        "defaultAuthContext",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;",
        "makeFinanceHandlerFactory$AMSUIKit_release",
        "(Loi/p;Lcom/apple/mediaservices/amskit/authentication/AuthContext;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;",
        "makeFinanceHandlerFactory",
        "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;",
        "makeWebContainerPageContentsHandlerFactory",
        "()Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;",
        "Landroid/content/Context;",
        "getContext",
        "()Landroid/content/Context;",
        "LNj/G;",
        "getScope",
        "()LNj/G;",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "getAmsKit",
        "()Lcom/apple/mediaservices/amskit/AMSKit;",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "getBagService",
        "()Lcom/apple/mediaservices/amskit/bag/BagService;",
        "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;",
        "getIdMSBagService",
        "()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "getAccount",
        "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "setAccount",
        "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "getBundleInfo",
        "()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "Lcom/apple/mediaservices/amsuikit/pageview/Platform;",
        "getPlatform",
        "()Lcom/apple/mediaservices/amsuikit/pageview/Platform;",
        "Loi/l;",
        "getOnMetricsEvent",
        "()Loi/l;",
        "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;",
        "getPageViewStateHandler",
        "()Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;",
        "Z",
        "getEnableExperimentalWebContainers",
        "()Z",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;",
        "getWebContainerOptions",
        "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;",
        "getModalState",
        "()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;",
        "LQj/j0;",
        "LV0/y;",
        "tintColorHint",
        "LQj/j0;",
        "getTintColorHint",
        "()LQj/j0;",
        "Ljava/lang/ref/WeakReference;",
        "activityContextHint",
        "getActivityContextHint",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
        "nestedAuthPageViewState",
        "getNestedAuthPageViewState$AMSUIKit_release",
        "LM0/q;",
        "_dialog",
        "LM0/q;",
        "isPresenterGone",
        "",
        "getDialog$AMSUIKit_release",
        "()Ljava/util/List;",
        "AMSUIKit_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final _dialog:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;",
            ">;"
        }
    .end annotation
.end field

.field private volatile account:Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

.field private final activityContextHint:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;>;"
        }
    .end annotation
.end field

.field private final amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

.field private final bagService:Lcom/apple/mediaservices/amskit/bag/BagService;

.field private final bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

.field private final context:Landroid/content/Context;

.field private final enableExperimentalWebContainers:Z

.field private final idMSBagService:Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

.field private volatile isPresenterGone:Z

.field private final modalState:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            ">;"
        }
    .end annotation
.end field

.field private final nestedAuthPageViewState:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            ">;"
        }
    .end annotation
.end field

.field private final onMetricsEvent:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final pageViewStateHandler:Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;

.field private final platform:Lcom/apple/mediaservices/amsuikit/pageview/Platform;

.field private final scope:LNj/G;

.field private final tintColorHint:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "LV0/y;",
            ">;"
        }
    .end annotation
.end field

.field private final webContainerOptions:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;


# direct methods
.method public constructor <init>(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZLcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LNj/G;",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/bag/BagService;",
            "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Lcom/apple/mediaservices/amsuikit/pageview/Platform;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;",
            "Lkotlin/Unit;",
            ">;",
            "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;",
            "Z",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            ">;)V"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "amsKit"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bagService"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "idMSBagService"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bundleInfo"

    invoke-static {p7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "platform"

    invoke-static {p8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "pageViewStateHandler"

    invoke-static {p10, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "webContainerOptions"

    invoke-static {p12, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "modalState"

    invoke-static {p13, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->context:Landroid/content/Context;

    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->scope:LNj/G;

    .line 4
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 5
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->bagService:Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 6
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->idMSBagService:Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 7
    iput-object p6, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->account:Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 8
    iput-object p7, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 9
    iput-object p8, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->platform:Lcom/apple/mediaservices/amsuikit/pageview/Platform;

    .line 10
    iput-object p9, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->onMetricsEvent:Loi/l;

    .line 11
    iput-object p10, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->pageViewStateHandler:Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;

    .line 12
    iput-boolean p11, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->enableExperimentalWebContainers:Z

    .line 13
    iput-object p12, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->webContainerOptions:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;

    .line 14
    iput-object p13, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->modalState:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    const/4 p1, 0x0

    .line 15
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object p2

    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->tintColorHint:LQj/j0;

    .line 16
    new-instance p2, Ljava/lang/ref/WeakReference;

    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-static {p2}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object p2

    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->activityContextHint:LQj/j0;

    .line 17
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->nestedAuthPageViewState:LQj/j0;

    .line 18
    new-instance p1, LM0/q;

    invoke-direct {p1}, LM0/q;-><init>()V

    .line 19
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->_dialog:LM0/q;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZLcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;ILkotlin/jvm/internal/g;)V
    .locals 15

    and-int/lit8 v0, p14, 0x20

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    move-object v7, v0

    goto :goto_0

    :cond_0
    move-object/from16 v7, p6

    :goto_0
    and-int/lit8 v0, p14, 0x40

    if-eqz v0, :cond_1

    .line 20
    invoke-virtual/range {p3 .. p3}, Lcom/apple/mediaservices/amskit/AMSKit;->getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    move-result-object v0

    move-object v8, v0

    :goto_1
    move-object v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v14, p13

    goto :goto_2

    :cond_1
    move-object/from16 v8, p7

    goto :goto_1

    .line 21
    :goto_2
    invoke-direct/range {v1 .. v14}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;-><init>(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZLcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;)V

    return-void
.end method

.method private final cancelDialogs()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->_dialog:LM0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LM0/r;->c(LM0/q;)LM0/v;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v0, v0, LM0/v;->c:LD0/c;

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;->getDialogRequest()Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    sget-object v2, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 36
    .line 37
    sget-object v4, Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;->UserCancelled:Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;

    .line 38
    .line 39
    new-instance v3, Lcom/apple/mediaservices/amskit/AMSException;

    .line 40
    .line 41
    const-string v5, "dialog cancelled because its PageView was removed"

    .line 42
    .line 43
    const-string v6, ""

    .line 44
    .line 45
    const/4 v7, 0x0

    .line 46
    const/4 v8, 0x0

    .line 47
    invoke-direct/range {v3 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2, v3}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {p0, v1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->completeDialog(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;Lcom/apple/mediaservices/amskit/bindings/Expected;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    return-void
.end method

.method public static synthetic makeFinanceHandlerFactory$AMSUIKit_release$default(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Loi/p;Lcom/apple/mediaservices/amskit/authentication/AuthContext;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;
    .locals 1

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p4, :cond_0

    .line 5
    .line 6
    move-object p1, v0

    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    move-object p2, v0

    .line 12
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->makeFinanceHandlerFactory$AMSUIKit_release(Loi/p;Lcom/apple/mediaservices/amskit/authentication/AuthContext;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method


# virtual methods
.method public completeDialog(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;Lcom/apple/mediaservices/amskit/bindings/Expected;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "dialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "result"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->_dialog:LM0/q;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LM0/q;->remove(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;->getOnComplete()Loi/l;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-interface {p0, p2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->account:Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getActivityContextHint()LQj/j0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/j0<",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->activityContextHint:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAmsKit()Lcom/apple/mediaservices/amskit/AMSKit;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getBagService()Lcom/apple/mediaservices/amskit/bag/BagService;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->bagService:Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getContext()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDialog$AMSUIKit_release()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->_dialog:LM0/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEnableExperimentalWebContainers()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->enableExperimentalWebContainers:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getIdMSBagService()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->idMSBagService:Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getModalState()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->modalState:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getNestedAuthPageViewState$AMSUIKit_release()LQj/j0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/j0<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->nestedAuthPageViewState:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOnMetricsEvent()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->onMetricsEvent:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPageViewStateHandler()Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->pageViewStateHandler:Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlatform()Lcom/apple/mediaservices/amsuikit/pageview/Platform;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->platform:Lcom/apple/mediaservices/amsuikit/pageview/Platform;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getScope()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTintColorHint()LQj/j0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/j0<",
            "LV0/y;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->tintColorHint:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getWebContainerOptions()Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->webContainerOptions:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;

    .line 2
    .line 3
    return-object p0
.end method

.method public handleDialog(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;)V
    .locals 1

    .line 1
    const-string v0, "dialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->_dialog:LM0/q;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    iget-boolean p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->isPresenterGone:Z

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->cancelDialogs()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final makeFinanceHandlerFactory$AMSUIKit_release(Loi/p;Lcom/apple/mediaservices/amskit/authentication/AuthContext;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/p<",
            "-",
            "Ljava/net/URL;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/apple/mediaservices/amskit/authentication/AuthContext;",
            ")",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->makeWebContainerPageContentsHandlerFactory()Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v4, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext$makeFinanceHandlerFactory$adaptor$1;

    .line 6
    .line 7
    invoke-direct {v4, v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext$makeFinanceHandlerFactory$adaptor$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;Loi/p;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 11
    .line 12
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->modalState:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    .line 13
    .line 14
    move-object v5, p0

    .line 15
    move-object v3, p0

    .line 16
    move-object v6, p2

    .line 17
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lcom/apple/mediaservices/amskit/authentication/AuthContext;)V

    .line 18
    .line 19
    .line 20
    return-object v1
.end method

.method public final makeWebContainerPageContentsHandlerFactory()Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext$makeWebContainerPageContentsHandlerFactory$1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext$makeWebContainerPageContentsHandlerFactory$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final onPresented()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->isPresenterGone:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onPresenterGone()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->isPresenterGone:Z

    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->cancelDialogs()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final setAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->account:Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 2
    .line 3
    return-void
.end method
