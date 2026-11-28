.class public final Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Factory"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\u0008\u0007\u0018\u00002\u00020\u0001B?\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0008\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0006\u0010\u0012\u001a\u00020\u0013R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011R\u0010\u0010\u000c\u001a\u0004\u0018\u00010\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;",
        "",
        "modalState",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
        "dialogHandler",
        "Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;",
        "webContainerPageContentsHandler",
        "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;",
        "pageViewContext",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;",
        "defaultAuthContext",
        "Lcom/apple/mediaservices/amskit/authentication/AuthContext;",
        "<init>",
        "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lcom/apple/mediaservices/amskit/authentication/AuthContext;)V",
        "getPageViewContext",
        "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;",
        "make",
        "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;",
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
.field private final defaultAuthContext:Lcom/apple/mediaservices/amskit/authentication/AuthContext;

.field private final dialogHandler:Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;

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

.field private final pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

.field private final webContainerPageContentsHandler:Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lcom/apple/mediaservices/amskit/authentication/AuthContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            ">;",
            "Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;",
            "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;",
            "Lcom/apple/mediaservices/amskit/authentication/AuthContext;",
            ")V"
        }
    .end annotation

    const-string v0, "modalState"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dialogHandler"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "webContainerPageContentsHandler"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "pageViewContext"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;->modalState:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;->dialogHandler:Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;

    .line 4
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;->webContainerPageContentsHandler:Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;

    .line 5
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;->pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 6
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;->defaultAuthContext:Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lcom/apple/mediaservices/amskit/authentication/AuthContext;ILkotlin/jvm/internal/g;)V
    .locals 6

    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_0

    const/4 p5, 0x0

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    .line 7
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lcom/apple/mediaservices/amskit/authentication/AuthContext;)V

    return-void
.end method

.method public static final synthetic access$getDefaultAuthContext$p(Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;)Lcom/apple/mediaservices/amskit/authentication/AuthContext;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;->defaultAuthContext:Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final getPageViewContext()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;->pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 2
    .line 3
    return-object p0
.end method

.method public final make()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;->modalState:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;->dialogHandler:Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;->webContainerPageContentsHandler:Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;->pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 10
    .line 11
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;->defaultAuthContext:Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory$make$1;

    .line 19
    .line 20
    invoke-direct {v1, v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory$make$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;)V

    .line 21
    .line 22
    .line 23
    return-object v1

    .line 24
    :cond_0
    return-object v0
.end method
