.class public final Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0007\u0018\u00002\u00020\u0001:\u0001?B\u001b\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J#\u0010\u0017\u001a\u00020\u00162\u0008\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00082\u0006\u0010\u0019\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u001dR\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00080\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u001f\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00080!8\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%R\u001c\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010 R\u001f\u0010\'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0!8\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u0010#\u001a\u0004\u0008(\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010+R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010,R\u001a\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\n0-8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\u001a\u00100\u001a\u0008\u0012\u0004\u0012\u00020\n0-8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u0010/R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u00103R#\u00105\u001a\u0008\u0012\u0004\u0012\u0002040!8\u0006\u00a2\u0006\u0012\n\u0004\u00085\u0010#\u0012\u0004\u00087\u0010\u0012\u001a\u0004\u00086\u0010%R#\u00109\u001a\u0008\u0012\u0004\u0012\u0002080!8\u0006\u00a2\u0006\u0012\n\u0004\u00089\u0010#\u0012\u0004\u0008;\u0010\u0012\u001a\u0004\u0008:\u0010%R#\u0010<\u001a\u0008\u0012\u0004\u0012\u00020)0!8\u0006\u00a2\u0006\u0012\n\u0004\u0008<\u0010#\u0012\u0004\u0008>\u0010\u0012\u001a\u0004\u0008=\u0010%\u00a8\u0006@"
    }
    d2 = {
        "Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;",
        "Landroidx/lifecycle/b0;",
        "",
        "preselectedYear",
        "Lwa/U;",
        "dataSource",
        "<init>",
        "(Ljava/lang/String;Lwa/U;)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "year",
        "",
        "onYearSelected",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "Lwa/B0;",
        "tab",
        "onTabSelected",
        "(Lwa/B0;)V",
        "reload",
        "()V",
        "reloadMainContent",
        "previousTab",
        "currentTab",
        "",
        "shouldShowLoading",
        "(Lwa/B0;Lwa/B0;)Z",
        "data",
        "prepareMainContentData",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Ljava/lang/String;",
        "Lwa/U;",
        "LQj/j0;",
        "_selectedYearStateFlow",
        "LQj/j0;",
        "LQj/x0;",
        "selectedYearStateFlow",
        "LQj/x0;",
        "getSelectedYearStateFlow",
        "()LQj/x0;",
        "_selectedTabStateFlow",
        "selectedTabStateFlow",
        "getSelectedTabStateFlow",
        "Lcom/apple/android/music/replayinapp/b;",
        "previousMainUiState",
        "Lcom/apple/android/music/replayinapp/b;",
        "Lwa/B0;",
        "LPj/h;",
        "loadPage",
        "LPj/h;",
        "loadMainContent",
        "",
        "firstYearOfListening",
        "I",
        "Lcom/apple/android/music/replayinapp/s;",
        "yearSelectorUiStateFlow",
        "getYearSelectorUiStateFlow",
        "getYearSelectorUiStateFlow$annotations",
        "Lcom/apple/android/music/replayinapp/r;",
        "tabBarUiStateFlow",
        "getTabBarUiStateFlow",
        "getTabBarUiStateFlow$annotations",
        "mainContentUiState",
        "getMainContentUiState",
        "getMainContentUiState$annotations",
        "a",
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
.field private final _selectedTabStateFlow:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lwa/B0;",
            ">;"
        }
    .end annotation
.end field

.field private final _selectedYearStateFlow:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private final dataSource:Lwa/U;

.field private firstYearOfListening:I

.field private final loadMainContent:LPj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/h<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final loadPage:LPj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/h<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final mainContentUiState:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/replayinapp/b;",
            ">;"
        }
    .end annotation
.end field

.field private final preselectedYear:Ljava/lang/String;

.field private previousMainUiState:Lcom/apple/android/music/replayinapp/b;

.field private previousTab:Lwa/B0;

.field private final selectedTabStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lwa/B0;",
            ">;"
        }
    .end annotation
.end field

.field private final selectedYearStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private final tabBarUiStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/replayinapp/r;",
            ">;"
        }
    .end annotation
.end field

.field private final yearSelectorUiStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/replayinapp/s;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Lwa/U;)V
    .locals 6

    const-string v0, "dataSource"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->preselectedYear:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->dataSource:Lwa/U;

    const/4 p1, 0x0

    .line 7
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object p2

    iput-object p2, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->_selectedYearStateFlow:LQj/j0;

    .line 8
    invoke-static {p2}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    move-result-object p2

    iput-object p2, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->selectedYearStateFlow:LQj/x0;

    .line 9
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->_selectedTabStateFlow:LQj/j0;

    .line 10
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->selectedTabStateFlow:LQj/x0;

    const/4 v1, -0x1

    const/4 v2, 0x6

    .line 11
    invoke-static {v1, v2, p1}, LPj/k;->a(IILPj/a;)LPj/c;

    move-result-object v3

    iput-object v3, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->loadPage:LPj/h;

    .line 12
    invoke-static {v1, v2, p1}, LPj/k;->a(IILPj/a;)LPj/c;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->loadMainContent:LPj/h;

    const/16 v2, 0x7df

    .line 13
    iput v2, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->firstYearOfListening:I

    .line 14
    invoke-static {v3}, Lcom/apple/android/music/library3/Q0;->D(LPj/v;)LQj/c;

    move-result-object v2

    .line 15
    new-instance v3, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$m;

    invoke-direct {v3, p0, p1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$m;-><init>(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lkotlin/coroutines/Continuation;)V

    .line 16
    new-instance v4, LQj/y;

    invoke-direct {v4, v2, v3}, LQj/y;-><init>(LQj/g;Loi/p;)V

    .line 17
    new-instance v2, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$n;

    const/4 v3, 0x2

    .line 18
    invoke-direct {v2, v3, p1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 19
    invoke-static {v4, v2}, Lcom/apple/android/music/library3/Q0;->C(LQj/g;Loi/p;)LRj/k;

    move-result-object v2

    .line 20
    new-instance v3, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$i;

    invoke-direct {v3, p0, p1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$i;-><init>(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lkotlin/coroutines/Continuation;)V

    invoke-static {v2, v3}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    move-result-object v2

    .line 21
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    move-result-object v3

    .line 22
    sget-object v4, LQj/u0$a;->b:LQj/v0;

    .line 23
    sget-object v5, Lcom/apple/android/music/replayinapp/s$b;->a:Lcom/apple/android/music/replayinapp/s$b;

    .line 24
    invoke-static {v2, v3, v4, v5}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->yearSelectorUiStateFlow:LQj/x0;

    .line 25
    new-instance v2, LQj/a0;

    invoke-direct {v2, p2}, LQj/a0;-><init>(LQj/g;)V

    .line 26
    new-instance p2, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$j;

    invoke-direct {p2, p0, p1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$j;-><init>(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lkotlin/coroutines/Continuation;)V

    invoke-static {v2, p2}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    move-result-object p2

    .line 27
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    move-result-object v2

    .line 28
    sget-object v3, Lcom/apple/android/music/replayinapp/r$b;->a:Lcom/apple/android/music/replayinapp/r$b;

    .line 29
    invoke-static {p2, v2, v4, v3}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    move-result-object p2

    iput-object p2, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->tabBarUiStateFlow:LQj/x0;

    .line 30
    invoke-static {v1}, Lcom/apple/android/music/library3/Q0;->D(LPj/v;)LQj/c;

    move-result-object p2

    .line 31
    new-instance v1, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$b;

    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$b;-><init>(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lkotlin/coroutines/Continuation;)V

    .line 32
    new-instance v2, LQj/y;

    invoke-direct {v2, p2, v1}, LQj/y;-><init>(LQj/g;Loi/p;)V

    .line 33
    new-instance p2, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$c;

    const/4 v1, 0x3

    .line 34
    invoke-direct {p2, v1, p1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 35
    new-instance v1, LQj/f0;

    invoke-direct {v1, v2, v0, p2}, LQj/f0;-><init>(LQj/g;LQj/g;Loi/q;)V

    .line 36
    new-instance p2, LQj/a0;

    invoke-direct {p2, v1}, LQj/a0;-><init>(LQj/g;)V

    .line 37
    new-instance v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$k;

    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$k;-><init>(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lkotlin/coroutines/Continuation;)V

    invoke-static {p2, v0}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    move-result-object p1

    .line 38
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    move-result-object p2

    .line 39
    sget-object v0, Lcom/apple/android/music/replayinapp/b$c;->a:Lcom/apple/android/music/replayinapp/b$c;

    .line 40
    invoke-static {p1, p2, v4, v0}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->mainContentUiState:LQj/x0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lwa/U;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 1
    new-instance p2, Lwa/U;

    .line 2
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 3
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;-><init>(Ljava/lang/String;Lwa/U;)V

    return-void
.end method

.method public static final synthetic access$getDataSource$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;)Lwa/U;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->dataSource:Lwa/U;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getFirstYearOfListening$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->firstYearOfListening:I

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic access$getLoadMainContent$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;)LPj/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->loadMainContent:LPj/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getLoadPage$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;)LPj/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->loadPage:LPj/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getPreselectedYear$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->preselectedYear:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getPreviousMainUiState$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;)Lcom/apple/android/music/replayinapp/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->previousMainUiState:Lcom/apple/android/music/replayinapp/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getPreviousTab$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;)Lwa/B0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->previousTab:Lwa/B0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_selectedTabStateFlow$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->_selectedTabStateFlow:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_selectedYearStateFlow$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->_selectedYearStateFlow:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$prepareMainContentData(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->prepareMainContentData(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$setFirstYearOfListening$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->firstYearOfListening:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setPreviousMainUiState$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lcom/apple/android/music/replayinapp/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->previousMainUiState:Lcom/apple/android/music/replayinapp/b;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setPreviousTab$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lwa/B0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->previousTab:Lwa/B0;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$shouldShowLoading(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lwa/B0;Lwa/B0;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->shouldShowLoading(Lwa/B0;Lwa/B0;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic getMainContentUiState$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getTabBarUiStateFlow$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getYearSelectorUiStateFlow$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final prepareMainContentData(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 16

    .line 1
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getViews()Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Views;->getOrder()[Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    if-eqz v0, :cond_11

    .line 20
    .line 21
    array-length v2, v0

    .line 22
    const/4 v4, 0x0

    .line 23
    :goto_1
    if-ge v4, v2, :cond_11

    .line 24
    .line 25
    aget-object v5, v0, v4

    .line 26
    .line 27
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    if-eqz v6, :cond_1

    .line 32
    .line 33
    invoke-interface {v6, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    check-cast v6, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 38
    .line 39
    if-eqz v6, :cond_1

    .line 40
    .line 41
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    if-eqz v6, :cond_1

    .line 46
    .line 47
    invoke-static {v6}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    goto :goto_2

    .line 52
    :cond_1
    const/4 v6, 0x0

    .line 53
    :goto_2
    const-string v7, "year-summary-comparison"

    .line 54
    .line 55
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    if-eqz v7, :cond_e

    .line 60
    .line 61
    new-instance v7, Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 64
    .line 65
    .line 66
    new-instance v8, Ljava/util/ArrayList;

    .line 67
    .line 68
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 72
    .line 73
    .line 74
    move-result-object v9

    .line 75
    if-eqz v9, :cond_2

    .line 76
    .line 77
    invoke-interface {v9, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v9

    .line 81
    check-cast v9, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 82
    .line 83
    if-eqz v9, :cond_2

    .line 84
    .line 85
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 86
    .line 87
    .line 88
    move-result-object v9

    .line 89
    if-eqz v9, :cond_2

    .line 90
    .line 91
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getComparisonOrder()[Lcom/apple/android/music/mediaapi/models/internals/Comparison;

    .line 92
    .line 93
    .line 94
    move-result-object v9

    .line 95
    goto :goto_3

    .line 96
    :cond_2
    const/4 v9, 0x0

    .line 97
    :goto_3
    if-eqz v9, :cond_b

    .line 98
    .line 99
    array-length v10, v9

    .line 100
    const/4 v11, 0x0

    .line 101
    :goto_4
    if-ge v11, v10, :cond_b

    .line 102
    .line 103
    aget-object v12, v9, v11

    .line 104
    .line 105
    if-eqz v6, :cond_6

    .line 106
    .line 107
    move-object v13, v6

    .line 108
    check-cast v13, Ljava/lang/Iterable;

    .line 109
    .line 110
    new-instance v14, Ljava/util/ArrayList;

    .line 111
    .line 112
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 113
    .line 114
    .line 115
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 116
    .line 117
    .line 118
    move-result-object v13

    .line 119
    :cond_3
    :goto_5
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 120
    .line 121
    .line 122
    move-result v15

    .line 123
    if-eqz v15, :cond_4

    .line 124
    .line 125
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v15

    .line 129
    instance-of v1, v15, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 130
    .line 131
    if-eqz v1, :cond_3

    .line 132
    .line 133
    invoke-virtual {v14, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    goto :goto_5

    .line 137
    :cond_4
    new-instance v1, Ljava/util/ArrayList;

    .line 138
    .line 139
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v14}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 143
    .line 144
    .line 145
    move-result-object v13

    .line 146
    :cond_5
    :goto_6
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 147
    .line 148
    .line 149
    move-result v14

    .line 150
    if-eqz v14, :cond_7

    .line 151
    .line 152
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v14

    .line 156
    move-object v15, v14

    .line 157
    check-cast v15, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 158
    .line 159
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v15

    .line 163
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/Comparison;->getType()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    invoke-static {v15, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v3

    .line 171
    if-eqz v3, :cond_5

    .line 172
    .line 173
    invoke-virtual {v1, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    goto :goto_6

    .line 177
    :cond_6
    const/4 v1, 0x0

    .line 178
    :cond_7
    if-eqz v1, :cond_a

    .line 179
    .line 180
    new-instance v3, Ljava/util/ArrayList;

    .line 181
    .line 182
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 183
    .line 184
    .line 185
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 186
    .line 187
    .line 188
    move-result-object v13

    .line 189
    :cond_8
    :goto_7
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 190
    .line 191
    .line 192
    move-result v14

    .line 193
    if-eqz v14, :cond_9

    .line 194
    .line 195
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v14

    .line 199
    move-object v15, v14

    .line 200
    check-cast v15, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 201
    .line 202
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/MusicSummaries;->unwrapEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 203
    .line 204
    .line 205
    move-result-object v15

    .line 206
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 207
    .line 208
    .line 209
    move-result-object v15

    .line 210
    if-eqz v15, :cond_8

    .line 211
    .line 212
    invoke-virtual {v3, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    goto :goto_7

    .line 216
    :cond_9
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 217
    .line 218
    .line 219
    move-result v3

    .line 220
    const/4 v13, 0x2

    .line 221
    if-ne v3, v13, :cond_a

    .line 222
    .line 223
    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 227
    .line 228
    .line 229
    :cond_a
    add-int/lit8 v11, v11, 0x1

    .line 230
    .line 231
    goto/16 :goto_4

    .line 232
    .line 233
    :cond_b
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    if-eqz v1, :cond_c

    .line 238
    .line 239
    invoke-interface {v1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 244
    .line 245
    if-eqz v1, :cond_c

    .line 246
    .line 247
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    if-eqz v1, :cond_c

    .line 252
    .line 253
    const/4 v3, 0x0

    .line 254
    new-array v6, v3, [Lcom/apple/android/music/mediaapi/models/internals/Comparison;

    .line 255
    .line 256
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v3

    .line 260
    check-cast v3, [Lcom/apple/android/music/mediaapi/models/internals/Comparison;

    .line 261
    .line 262
    invoke-virtual {v1, v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->setComparisonOrder([Lcom/apple/android/music/mediaapi/models/internals/Comparison;)V

    .line 263
    .line 264
    .line 265
    :cond_c
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    if-eqz v1, :cond_d

    .line 270
    .line 271
    invoke-interface {v1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 276
    .line 277
    if-eqz v1, :cond_d

    .line 278
    .line 279
    const/4 v3, 0x0

    .line 280
    new-array v5, v3, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 281
    .line 282
    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v5

    .line 286
    check-cast v5, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 287
    .line 288
    invoke-virtual {v1, v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->setEntities([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 289
    .line 290
    .line 291
    goto :goto_9

    .line 292
    :cond_d
    const/4 v3, 0x0

    .line 293
    goto :goto_9

    .line 294
    :cond_e
    const/4 v3, 0x0

    .line 295
    invoke-static {v5, v6}, Lcom/apple/android/music/replayinapp/q;->e(Ljava/lang/String;Ljava/util/List;)Ljava/util/ArrayList;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    if-eqz v1, :cond_f

    .line 300
    .line 301
    new-array v6, v3, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 302
    .line 303
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v1

    .line 307
    check-cast v1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 308
    .line 309
    goto :goto_8

    .line 310
    :cond_f
    const/4 v1, 0x0

    .line 311
    :goto_8
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 312
    .line 313
    .line 314
    move-result-object v6

    .line 315
    if-eqz v6, :cond_10

    .line 316
    .line 317
    invoke-interface {v6, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object v5

    .line 321
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 322
    .line 323
    if-eqz v5, :cond_10

    .line 324
    .line 325
    invoke-virtual {v5, v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->setEntities([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 326
    .line 327
    .line 328
    :cond_10
    :goto_9
    add-int/lit8 v4, v4, 0x1

    .line 329
    .line 330
    goto/16 :goto_1

    .line 331
    .line 332
    :cond_11
    return-object p1
.end method

.method private final shouldShowLoading(Lwa/B0;Lwa/B0;)Z
    .locals 0

    .line 1
    instance-of p0, p1, Lwa/m;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    instance-of p0, p2, Lwa/Q0;

    .line 6
    .line 7
    if-nez p0, :cond_4

    .line 8
    .line 9
    :cond_0
    instance-of p0, p1, Lwa/Q0;

    .line 10
    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    instance-of p0, p2, Lwa/m;

    .line 14
    .line 15
    if-nez p0, :cond_4

    .line 16
    .line 17
    :cond_1
    const/4 p0, 0x0

    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    invoke-interface {p1}, Lwa/B0;->getYear()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    goto :goto_0

    .line 29
    :cond_2
    move-object p1, p0

    .line 30
    :goto_0
    if-eqz p2, :cond_3

    .line 31
    .line 32
    invoke-interface {p2}, Lwa/B0;->getYear()I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    :cond_3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-nez p0, :cond_5

    .line 45
    .line 46
    :cond_4
    const/4 p0, 0x1

    .line 47
    return p0

    .line 48
    :cond_5
    const/4 p0, 0x0

    .line 49
    return p0
.end method


# virtual methods
.method public final getMainContentUiState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/replayinapp/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->mainContentUiState:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSelectedTabStateFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lwa/B0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->selectedTabStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSelectedYearStateFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->selectedYearStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTabBarUiStateFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/replayinapp/r;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->tabBarUiStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getYearSelectorUiStateFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/replayinapp/s;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->yearSelectorUiStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onTabSelected(Lwa/B0;)V
    .locals 3

    .line 1
    const-string v0, "tab"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$e;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, v2, p1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$e;-><init>(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lkotlin/coroutines/Continuation;Lwa/B0;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x3

    .line 17
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final onYearSelected(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 3

    .line 1
    const-string v0, "year"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$f;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p1, p0, v2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$f;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x3

    .line 17
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final reload()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$g;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$g;-><init>(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final reloadMainContent()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$h;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$h;-><init>(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method
