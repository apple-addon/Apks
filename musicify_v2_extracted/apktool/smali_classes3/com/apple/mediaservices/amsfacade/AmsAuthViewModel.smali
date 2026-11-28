.class public final Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J)\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0011\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00188\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u001c8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 R\u001a\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R\u001d\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\"0%8\u0006\u00a2\u0006\u000c\n\u0004\u0008&\u0010\'\u001a\u0004\u0008(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010,\u00a8\u0006-"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "app",
        "<init>",
        "(Landroid/app/Application;)V",
        "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;",
        "authType",
        "Landroid/content/Context;",
        "context",
        "Landroid/os/Bundle;",
        "signInBundle",
        "",
        "startSignIn",
        "(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/content/Context;Landroid/os/Bundle;)V",
        "userClosedPageView",
        "()V",
        "reset",
        "Lcom/apple/mediaservices/amsfacade/AmsApi;",
        "amsApi",
        "Lcom/apple/mediaservices/amsfacade/AmsApi;",
        "",
        "TAG",
        "Ljava/lang/String;",
        "LQj/j0;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
        "_pageViewState",
        "LQj/j0;",
        "LQj/x0;",
        "pageViewState",
        "LQj/x0;",
        "getPageViewState",
        "()LQj/x0;",
        "LQj/i0;",
        "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
        "_authResult",
        "LQj/i0;",
        "LQj/n0;",
        "authResult",
        "LQj/n0;",
        "getAuthResult",
        "()LQj/n0;",
        "LNj/r0;",
        "job",
        "LNj/r0;",
        "app_fuseRelease"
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
.field private final TAG:Ljava/lang/String;

.field private final _authResult:LQj/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/i0<",
            "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
            ">;"
        }
    .end annotation
.end field

.field private final _pageViewState:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            ">;"
        }
    .end annotation
.end field

.field private final amsApi:Lcom/apple/mediaservices/amsfacade/AmsApi;

.field private final authResult:LQj/n0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/n0<",
            "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
            ">;"
        }
    .end annotation
.end field

.field private job:LNj/r0;

.field private final pageViewState:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/app/Application;)V
    .locals 3

    .line 1
    const-string v0, "app"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/apple/mediaservices/amsfacade/AmsApiKt;->getAmsApi()Lcom/apple/mediaservices/amsfacade/AmsApi;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->amsApi:Lcom/apple/mediaservices/amsfacade/AmsApi;

    .line 14
    .line 15
    const-string p1, "AmsAuthViewModel"

    .line 16
    .line 17
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->TAG:Ljava/lang/String;

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->_pageViewState:LQj/j0;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->pageViewState:LQj/x0;

    .line 31
    .line 32
    const/4 v0, 0x6

    .line 33
    const/4 v1, 0x1

    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-static {v1, v2, p1, v0}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->_authResult:LQj/i0;

    .line 40
    .line 41
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->e(LQj/o0;)LQj/k0;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->authResult:LQj/n0;

    .line 46
    .line 47
    return-void
.end method

.method public static final synthetic access$getAmsApi$p(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;)Lcom/apple/mediaservices/amsfacade/AmsApi;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->amsApi:Lcom/apple/mediaservices/amsfacade/AmsApi;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$p(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_authResult$p(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;)LQj/i0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->_authResult:LQj/i0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_pageViewState$p(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->_pageViewState:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic startSignIn$default(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/content/Context;Landroid/os/Bundle;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->startSignIn(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/content/Context;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final getAuthResult()LQj/n0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/n0<",
            "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->authResult:LQj/n0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPageViewState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->pageViewState:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final reset()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->job:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iput-object v1, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->job:LNj/r0;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->_pageViewState:LQj/j0;

    .line 12
    .line 13
    invoke-interface {v0, v1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->_authResult:LQj/i0;

    .line 17
    .line 18
    invoke-interface {p0}, LQj/i0;->h()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final startSignIn(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/content/Context;Landroid/os/Bundle;)V
    .locals 7

    .line 1
    const-string v0, "authType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->job:LNj/r0;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x1

    .line 20
    if-ne v0, v1, :cond_0

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;

    .line 28
    .line 29
    const/4 v6, 0x0

    .line 30
    move-object v2, p0

    .line 31
    move-object v4, p1

    .line 32
    move-object v3, p2

    .line 33
    move-object v5, p3

    .line 34
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;-><init>(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;Landroid/content/Context;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    const/4 p0, 0x3

    .line 38
    const/4 p1, 0x0

    .line 39
    invoke-static {v0, p1, p1, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    iput-object p0, v2, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->job:LNj/r0;

    .line 44
    .line 45
    return-void
.end method

.method public final userClosedPageView()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->_pageViewState:LQj/j0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->job:LNj/r0;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method
