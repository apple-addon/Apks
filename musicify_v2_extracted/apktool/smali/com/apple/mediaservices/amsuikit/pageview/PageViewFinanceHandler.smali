.class public final Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001:\u0001!B3\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0008\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u000f2\u0006\u0010\u0011\u001a\u00020\u0016H\u0096@\u00a2\u0006\u0002\u0010\u0017J\u001c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00190\u000f2\u0006\u0010\u0011\u001a\u00020\u001aH\u0096@\u00a2\u0006\u0002\u0010\u001bJ\u001c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u001d0\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@\u00a2\u0006\u0002\u0010 R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;",
        "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;",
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
        "<init>",
        "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V",
        "handleAuthentication",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;",
        "request",
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;",
        "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "handlePageRequest",
        "Lcom/apple/mediaservices/amskit/presentation/PageRequestResult;",
        "Lcom/apple/mediaservices/amskit/presentation/PageRequest;",
        "(Lcom/apple/mediaservices/amskit/presentation/PageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "handleDialog",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;",
        "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "handleOpenUrl",
        "",
        "url",
        "Ljava/net/URL;",
        "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Factory",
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
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V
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
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "modalState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dialogHandler"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "webContainerPageContentsHandler"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "pageViewContext"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;->modalState:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    .line 25
    .line 26
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;->dialogHandler:Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;

    .line 27
    .line 28
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;->webContainerPageContentsHandler:Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;

    .line 29
    .line 30
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;->pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 31
    .line 32
    return-void
.end method

.method public static final synthetic access$getDialogHandler$p(Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;)Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;->dialogHandler:Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getModalState$p(Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;->modalState:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getPageViewContext$p(Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;->pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getWebContainerPageContentsHandler$p(Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;)Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;->webContainerPageContentsHandler:Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public handleAuthentication(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleAuthentication$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleAuthentication$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleAuthentication$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleAuthentication$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleAuthentication$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleAuthentication$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleAuthentication$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleAuthentication$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;->webContainerPageContentsHandler:Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;

    .line 52
    .line 53
    iput v3, v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleAuthentication$1;->label:I

    .line 54
    .line 55
    invoke-interface {p2, p1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;->handleAuthentication(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    if-ne p2, v1, :cond_3

    .line 60
    .line 61
    return-object v1

    .line 62
    :cond_3
    :goto_1
    check-cast p2, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 63
    .line 64
    instance-of p1, p2, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 65
    .line 66
    if-eqz p1, :cond_4

    .line 67
    .line 68
    check-cast p2, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 69
    .line 70
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;

    .line 75
    .line 76
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;->webContainerPageContentsHandler:Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;

    .line 77
    .line 78
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;->getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-interface {p0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;->updateAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V

    .line 83
    .line 84
    .line 85
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 86
    .line 87
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0

    .line 92
    :cond_4
    instance-of p0, p2, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 93
    .line 94
    if-eqz p0, :cond_5

    .line 95
    .line 96
    check-cast p2, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 97
    .line 98
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 103
    .line 104
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    return-object p0

    .line 109
    :cond_5
    new-instance p0, Lai/n;

    .line 110
    .line 111
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 112
    .line 113
    .line 114
    throw p0
.end method

.method public handleDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;

    .line 15
    .line 16
    new-instance v6, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleDialog$2$dialog$1;

    .line 17
    .line 18
    invoke-direct {v6, v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleDialog$2$dialog$1;-><init>(LNj/j;)V

    .line 19
    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v7, 0x6

    .line 24
    const/4 v8, 0x0

    .line 25
    move-object v3, p1

    .line 26
    invoke-direct/range {v2 .. v8}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;ZZLoi/l;ILkotlin/jvm/internal/g;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;->access$getDialogHandler$p(Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;)Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;->handleDialog(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;)V

    .line 34
    .line 35
    .line 36
    new-instance p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleDialog$2$1;

    .line 37
    .line 38
    invoke-direct {p1, v2, p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleDialog$2$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p1}, LNj/l;->u(Loi/l;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 49
    .line 50
    return-object p0
.end method

.method public handleOpenUrl(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object v0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleOpenUrl$2;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handleOpenUrl$2;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;Ljava/net/URL;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p2}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public handlePageRequest(Lcom/apple/mediaservices/amskit/presentation/PageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/presentation/PageRequest;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/presentation/PageRequestResult;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$1;->L$0:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lcom/apple/mediaservices/amskit/presentation/PageRequest;

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iput-object p1, v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$1;->L$0:Ljava/lang/Object;

    .line 56
    .line 57
    iput v3, v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$1;->label:I

    .line 58
    .line 59
    new-instance p2, LNj/l;

    .line 60
    .line 61
    invoke-static {v0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-direct {p2, v3, v0}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2}, LNj/l;->s()V

    .line 69
    .line 70
    .line 71
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion;

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion;->loading()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;->access$getModalState$p(Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    new-instance v6, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$interruptionResult$1$modal$1;

    .line 82
    .line 83
    invoke-direct {v6, p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$interruptionResult$1$modal$1;-><init>(LNj/j;)V

    .line 84
    .line 85
    .line 86
    const/4 v4, 0x0

    .line 87
    const/4 v5, 0x0

    .line 88
    const/4 v7, 0x6

    .line 89
    const/4 v8, 0x0

    .line 90
    invoke-static/range {v2 .. v8}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->addModal$default(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Ljava/lang/Object;ZZLoi/l;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    new-instance v4, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$DynamicPage;

    .line 95
    .line 96
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/presentation/PageRequest;->getUrl()Ljava/net/URL;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    const-string v5, "toString(...)"

    .line 105
    .line 106
    invoke-static {p1, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-direct {v4, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$DynamicPage;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;->access$getPageViewContext$p(Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {v0, v4, p1, v3, v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion;->fromStyle(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    instance-of p1, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult$Contents;

    .line 121
    .line 122
    if-eqz p1, :cond_7

    .line 123
    .line 124
    new-instance p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$interruptionResult$1$2;

    .line 125
    .line 126
    invoke-direct {p1, p0, v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$handlePageRequest$interruptionResult$1$2;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p2, p1}, LNj/l;->u(Loi/l;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p2}, LNj/l;->r()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    if-ne p2, v1, :cond_3

    .line 137
    .line 138
    return-object v1

    .line 139
    :cond_3
    :goto_1
    check-cast p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;

    .line 140
    .line 141
    if-nez p2, :cond_4

    .line 142
    .line 143
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 144
    .line 145
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 146
    .line 147
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->userCancelled:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 148
    .line 149
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 150
    .line 151
    const/4 v5, 0x0

    .line 152
    const/4 v6, 0x0

    .line 153
    const-string v3, "User exited the dynamic page without completing it"

    .line 154
    .line 155
    const/4 v4, 0x0

    .line 156
    const/16 v7, 0x38

    .line 157
    .line 158
    const/4 v8, 0x0

    .line 159
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    return-object p0

    .line 167
    :cond_4
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$SMSVerified;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$SMSVerified;

    .line 168
    .line 169
    invoke-virtual {p2, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result p0

    .line 173
    if-eqz p0, :cond_5

    .line 174
    .line 175
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 179
    .line 180
    new-instance p1, Lcom/apple/mediaservices/amskit/presentation/PageRequestResult;

    .line 181
    .line 182
    invoke-direct {p1}, Lcom/apple/mediaservices/amskit/presentation/PageRequestResult;-><init>()V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    return-object p0

    .line 190
    :cond_5
    instance-of p0, p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$Error;

    .line 191
    .line 192
    if-eqz p0, :cond_6

    .line 193
    .line 194
    check-cast p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$Error;

    .line 195
    .line 196
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$Error;->getException()Ljava/lang/Throwable;

    .line 197
    .line 198
    .line 199
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 200
    .line 201
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 202
    .line 203
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 204
    .line 205
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 206
    .line 207
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$Error;->getException()Ljava/lang/Throwable;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    const/4 v4, 0x0

    .line 212
    const/4 v6, 0x0

    .line 213
    const-string v3, "Dynamic page exited with an error"

    .line 214
    .line 215
    const/16 v7, 0x28

    .line 216
    .line 217
    const/4 v8, 0x0

    .line 218
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    return-object p0

    .line 226
    :cond_6
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 230
    .line 231
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 232
    .line 233
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->inconsistentState:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 234
    .line 235
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 236
    .line 237
    new-instance p1, Ljava/lang/StringBuilder;

    .line 238
    .line 239
    const-string v3, "Dynamic page exited unexpected result "

    .line 240
    .line 241
    invoke-direct {p1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    const/4 v5, 0x0

    .line 252
    const/4 v6, 0x0

    .line 253
    const/4 v4, 0x0

    .line 254
    const/16 v7, 0x38

    .line 255
    .line 256
    const/4 v8, 0x0

    .line 257
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    return-object p0

    .line 265
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 266
    .line 267
    const-string p1, "from style should never produce a dialog here"

    .line 268
    .line 269
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    throw p0
.end method
