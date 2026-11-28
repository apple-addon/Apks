.class public final Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;,
        Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\"\u0008\u0007\u0018\u00002\u00020\u0001:\u0002MNBi\u0008\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0006\u0012\u0012\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012&\u0008\u0002\u0010\u000f\u001a \u0008\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000b0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011B\u00d9\u0001\u0008\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\n\u0008\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0014\u0008\u0002\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\u0006\u0010%\u001a\u00020$\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0006\u0012\u0006\u0010&\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010(\u001a\u00020\'\u0012&\u0008\u0002\u0010\u000f\u001a \u0008\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000b0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\r\u00a2\u0006\u0004\u0008\u0010\u0010)B\u00c7\u0001\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\n\u0008\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0014\u0008\u0002\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\u0006\u0010%\u001a\u00020$\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0006\u0012&\u0008\u0002\u0010\u000f\u001a \u0008\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000b0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\r\u00a2\u0006\u0004\u0008\u0010\u0010*J/\u00101\u001a\u00020\u000b2\n\u0008\u0002\u0010,\u001a\u0004\u0018\u00010+2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u000b0\tH\u0000\u00a2\u0006\u0004\u0008/\u00100R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u00102\u001a\u0004\u00083\u00104R+\u0010<\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00068@@BX\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00086\u00107\u001a\u0004\u00088\u00109\"\u0004\u0008:\u0010;R\u0014\u0010\u0013\u001a\u00020\u00128@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008=\u0010>R\u0014\u0010\u0015\u001a\u00020\u00148@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008?\u0010@R\u0014\u0010\u0017\u001a\u00020\u00168@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008A\u0010BR\u0014\u0010\u0019\u001a\u00020\u00188@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008C\u0010DR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008E\u0010FR\u0014\u0010\u001f\u001a\u00020\u001e8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008G\u0010HR\u0014\u0010!\u001a\u00020 8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008I\u0010JR\"\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008K\u0010L\u00a8\u0006O"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
        "",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;",
        "style",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;",
        "pageViewContext",
        "",
        "allowDismiss",
        "enableBackButton",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
        "",
        "onClose",
        "Lkotlin/Function2;",
        "Lkotlin/coroutines/Continuation;",
        "beforeModalClose",
        "<init>",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;ZZLoi/l;Loi/p;)V",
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
        "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;",
        "onMetricsEvent",
        "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;",
        "pageViewStateHandler",
        "enableExperimentalWebContainers",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;",
        "webContainerOptions",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZZZLcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Loi/p;)V",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZZLoi/p;)V",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "metricsOverlay",
        "Lgk/z;",
        "builderAction",
        "handleClickMetricsEvent$AMSUIKit_release",
        "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)V",
        "handleClickMetricsEvent",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;",
        "getPageViewContext$AMSUIKit_release",
        "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;",
        "<set-?>",
        "isMainDialogComplete$delegate",
        "Lz0/t0;",
        "isMainDialogComplete$AMSUIKit_release",
        "()Z",
        "setMainDialogComplete",
        "(Z)V",
        "isMainDialogComplete",
        "getContext$AMSUIKit_release",
        "()Landroid/content/Context;",
        "getScope$AMSUIKit_release",
        "()LNj/G;",
        "getAmsKit$AMSUIKit_release",
        "()Lcom/apple/mediaservices/amskit/AMSKit;",
        "getBagService$AMSUIKit_release",
        "()Lcom/apple/mediaservices/amskit/bag/BagService;",
        "getAccount$AMSUIKit_release",
        "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "getBundleInfo$AMSUIKit_release",
        "()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "getPlatform$AMSUIKit_release",
        "()Lcom/apple/mediaservices/amsuikit/pageview/Platform;",
        "getOnMetricsEvent$AMSUIKit_release",
        "()Loi/l;",
        "WebContainerOptions",
        "Dialog",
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
.field private final isMainDialogComplete$delegate:Lz0/t0;

.field private final pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZZLoi/p;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;",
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
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;",
            "Lkotlin/Unit;",
            ">;",
            "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;",
            "ZZ",
            "Loi/p<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    move-object/from16 v0, p10

    const-string v1, "style"

    move-object/from16 v2, p1

    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "context"

    move-object/from16 v4, p2

    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "scope"

    move-object/from16 v5, p3

    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "amsKit"

    move-object/from16 v6, p4

    invoke-static {v6, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "bagService"

    move-object/from16 v7, p5

    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "idMSBagService"

    move-object/from16 v8, p6

    invoke-static {v8, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "bundleInfo"

    move-object/from16 v10, p8

    invoke-static {v10, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "platform"

    move-object/from16 v11, p9

    invoke-static {v11, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "onClose"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "pageViewStateHandler"

    move-object/from16 v13, p12

    invoke-static {v13, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    new-instance v3, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 31
    new-instance v15, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;

    const/4 v1, 0x3

    const/4 v9, 0x0

    invoke-direct {v15, v9, v9, v1, v9}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 32
    new-instance v1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    move/from16 v12, p13

    move/from16 v14, p14

    invoke-direct {v1, v9, v12, v14, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;-><init>(Ljava/lang/Object;ZZLoi/l;)V

    const/4 v14, 0x0

    move-object/from16 v9, p7

    move-object/from16 v12, p11

    move-object/from16 v16, v1

    .line 33
    invoke-direct/range {v3 .. v16}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;-><init>(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZLcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;)V

    move-object/from16 p2, p0

    move/from16 p5, p13

    move/from16 p6, p14

    move-object/from16 p8, p15

    move-object/from16 p7, v0

    move-object/from16 p3, v2

    move-object/from16 p4, v3

    .line 34
    invoke-direct/range {p2 .. p8}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;ZZLoi/l;Loi/p;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZZLoi/p;ILkotlin/jvm/internal/g;)V
    .locals 19

    move/from16 v0, p16

    and-int/lit8 v1, v0, 0x40

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v10, v2

    goto :goto_0

    :cond_0
    move-object/from16 v10, p7

    :goto_0
    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_1

    .line 27
    invoke-virtual/range {p4 .. p4}, Lcom/apple/mediaservices/amskit/AMSKit;->getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    move-result-object v1

    move-object v11, v1

    goto :goto_1

    :cond_1
    move-object/from16 v11, p8

    :goto_1
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_2

    .line 28
    new-instance v1, LNj/B;

    const/4 v3, 0x7

    invoke-direct {v1, v3}, LNj/B;-><init>(I)V

    move-object v13, v1

    goto :goto_2

    :cond_2
    move-object/from16 v13, p10

    :goto_2
    and-int/lit16 v1, v0, 0x1000

    const/4 v3, 0x1

    if-eqz v1, :cond_3

    move/from16 v16, v3

    goto :goto_3

    :cond_3
    move/from16 v16, p13

    :goto_3
    and-int/lit16 v1, v0, 0x2000

    if-eqz v1, :cond_4

    move/from16 v17, v3

    goto :goto_4

    :cond_4
    move/from16 v17, p14

    :goto_4
    and-int/lit16 v0, v0, 0x4000

    if-eqz v0, :cond_5

    move-object/from16 v18, v2

    :goto_5
    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move-object/from16 v5, p2

    move-object/from16 v6, p3

    move-object/from16 v7, p4

    move-object/from16 v8, p5

    move-object/from16 v9, p6

    move-object/from16 v12, p9

    move-object/from16 v14, p11

    move-object/from16 v15, p12

    goto :goto_6

    :cond_5
    move-object/from16 v18, p15

    goto :goto_5

    .line 29
    :goto_6
    invoke-direct/range {v3 .. v18}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZZLoi/p;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZZZLcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Loi/p;)V
    .locals 17
    .annotation build Lcom/apple/mediaservices/amsuikit/pageview/UnstableWebContainersAPI;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;",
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
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;",
            "Lkotlin/Unit;",
            ">;",
            "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;",
            "ZZZ",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;",
            "Loi/p<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    move-object/from16 v0, p10

    const-string v1, "style"

    move-object/from16 v2, p1

    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "context"

    move-object/from16 v4, p2

    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "scope"

    move-object/from16 v5, p3

    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "amsKit"

    move-object/from16 v6, p4

    invoke-static {v6, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "bagService"

    move-object/from16 v7, p5

    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "idMSBagService"

    move-object/from16 v8, p6

    invoke-static {v8, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "bundleInfo"

    move-object/from16 v10, p8

    invoke-static {v10, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "platform"

    move-object/from16 v11, p9

    invoke-static {v11, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "onClose"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "pageViewStateHandler"

    move-object/from16 v13, p12

    invoke-static {v13, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "webContainerOptions"

    move-object/from16 v15, p16

    invoke-static {v15, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    new-instance v3, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 24
    new-instance v1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    const/4 v9, 0x0

    move/from16 v12, p13

    move/from16 v14, p14

    invoke-direct {v1, v9, v12, v14, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;-><init>(Ljava/lang/Object;ZZLoi/l;)V

    move-object/from16 v9, p7

    move-object/from16 v12, p11

    move/from16 v14, p15

    move-object/from16 v16, v1

    .line 25
    invoke-direct/range {v3 .. v16}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;-><init>(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZLcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;)V

    move-object/from16 p2, p0

    move/from16 p5, p13

    move/from16 p6, p14

    move-object/from16 p8, p17

    move-object/from16 p7, v0

    move-object/from16 p3, v2

    move-object/from16 p4, v3

    .line 26
    invoke-direct/range {p2 .. p8}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;ZZLoi/l;Loi/p;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZZZLcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Loi/p;ILkotlin/jvm/internal/g;)V
    .locals 21

    move/from16 v0, p18

    and-int/lit8 v1, v0, 0x40

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v10, v2

    goto :goto_0

    :cond_0
    move-object/from16 v10, p7

    :goto_0
    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_1

    .line 19
    invoke-virtual/range {p4 .. p4}, Lcom/apple/mediaservices/amskit/AMSKit;->getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    move-result-object v1

    move-object v11, v1

    goto :goto_1

    :cond_1
    move-object/from16 v11, p8

    :goto_1
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_2

    .line 20
    new-instance v1, LI/J0;

    const/4 v3, 0x7

    invoke-direct {v1, v3}, LI/J0;-><init>(I)V

    move-object v13, v1

    goto :goto_2

    :cond_2
    move-object/from16 v13, p10

    :goto_2
    and-int/lit16 v1, v0, 0x1000

    const/4 v3, 0x1

    if-eqz v1, :cond_3

    move/from16 v16, v3

    goto :goto_3

    :cond_3
    move/from16 v16, p13

    :goto_3
    and-int/lit16 v1, v0, 0x2000

    if-eqz v1, :cond_4

    move/from16 v17, v3

    goto :goto_4

    :cond_4
    move/from16 v17, p14

    :goto_4
    const v1, 0x8000

    and-int/2addr v1, v0

    if-eqz v1, :cond_5

    .line 21
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;

    const/4 v3, 0x3

    invoke-direct {v1, v2, v2, v3, v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    move-object/from16 v19, v1

    goto :goto_5

    :cond_5
    move-object/from16 v19, p16

    :goto_5
    const/high16 v1, 0x10000

    and-int/2addr v0, v1

    if-eqz v0, :cond_6

    move-object/from16 v20, v2

    :goto_6
    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move-object/from16 v5, p2

    move-object/from16 v6, p3

    move-object/from16 v7, p4

    move-object/from16 v8, p5

    move-object/from16 v9, p6

    move-object/from16 v12, p9

    move-object/from16 v14, p11

    move-object/from16 v15, p12

    move/from16 v18, p15

    goto :goto_7

    :cond_6
    move-object/from16 v20, p17

    goto :goto_6

    .line 22
    :goto_7
    invoke-direct/range {v3 .. v20}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZZZLcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Loi/p;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;ZZLoi/l;Loi/p;)V
    .locals 7
    .annotation build Lcom/apple/mediaservices/amsuikit/pageview/UnstableWebContainersAPI;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;",
            "ZZ",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-string v0, "style"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "pageViewContext"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onClose"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 3
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->isMainDialogComplete$delegate:Lz0/t0;

    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion;

    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion;->loading()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    move-result-object v2

    .line 6
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getModalState()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    move-result-object v1

    if-eqz p6, :cond_0

    .line 7
    new-instance v3, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getScope()LNj/G;

    move-result-object v4

    invoke-direct {v3, v4, p6}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;-><init>(LNj/G;Loi/p;)V

    :goto_0
    move v4, p4

    move-object v5, p5

    move-object v6, v3

    move v3, p3

    goto :goto_1

    :cond_0
    const/4 v3, 0x0

    goto :goto_0

    .line 8
    :goto_1
    invoke-virtual/range {v1 .. v6}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->createModal(Ljava/lang/Object;ZZLoi/l;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    move-result-object p3

    .line 9
    invoke-virtual {v0, p1, p2, v2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion;->fromStyle(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult;

    move-result-object p1

    .line 10
    instance-of p4, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult$Contents;

    if-eqz p4, :cond_1

    .line 11
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getModalState()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    move-result-object p0

    invoke-virtual {p0, p3}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->addModal(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)V

    return-void

    .line 12
    :cond_1
    instance-of p3, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult$Dialog;

    if-eqz p3, :cond_2

    .line 13
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult$Dialog;

    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult$Dialog;->getDialogRequest()Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    move-result-object p1

    new-instance p3, LD1/y;

    const/4 p4, 0x2

    invoke-direct {p3, v5, p4, p0}, LD1/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-static {p1, v3, v4, p3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStateKt;->access$createUIDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;ZZLoi/l;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;

    move-result-object p0

    .line 14
    invoke-virtual {p2, p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->handleDialog(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;)V

    return-void

    .line 15
    :cond_2
    new-instance p0, Lai/n;

    .line 16
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 17
    throw p0
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;ZZLoi/l;Loi/p;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p8, p7, 0x4

    const/4 v0, 0x1

    if-eqz p8, :cond_0

    move p3, v0

    :cond_0
    and-int/lit8 p8, p7, 0x8

    if-eqz p8, :cond_1

    move p4, v0

    :cond_1
    and-int/lit8 p7, p7, 0x20

    if-eqz p7, :cond_2

    const/4 p6, 0x0

    .line 18
    :cond_2
    invoke-direct/range {p0 .. p6}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;ZZLoi/l;Loi/p;)V

    return-void
.end method

.method private static final _init_$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method

.method private static final _init_$lambda$1(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method

.method private static final _init_$lambda$3(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "pageViewResult"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->setMainDialogComplete(Z)V

    .line 11
    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->_init_$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->_init_$lambda$3(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->_init_$lambda$1(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic handleClickMetricsEvent$AMSUIKit_release$default(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->handleClickMetricsEvent$AMSUIKit_release(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final setMainDialogComplete(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->isMainDialogComplete$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final getAccount$AMSUIKit_release()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getAmsKit$AMSUIKit_release()Lcom/apple/mediaservices/amskit/AMSKit;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getAmsKit()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getBagService$AMSUIKit_release()Lcom/apple/mediaservices/amskit/bag/BagService;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getBagService()Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getBundleInfo$AMSUIKit_release()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getContext$AMSUIKit_release()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getOnMetricsEvent$AMSUIKit_release()Loi/l;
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
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getOnMetricsEvent()Loi/l;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getPageViewContext$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlatform$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/pageview/Platform;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getPlatform()Lcom/apple/mediaservices/amsuikit/pageview/Platform;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getScope$AMSUIKit_release()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getScope()LNj/G;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final handleClickMetricsEvent$AMSUIKit_release(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Loi/l<",
            "-",
            "Lgk/z;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "builderAction"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getOnMetricsEvent()Loi/l;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;

    .line 16
    .line 17
    invoke-direct {v0, p1, p2}, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final isMainDialogComplete$AMSUIKit_release()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->isMainDialogComplete$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method
