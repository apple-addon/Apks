.class public final Lcom/apple/android/music/radio3/LiveRadioShowViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/radio3/LiveRadioShowViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u001dB\u0011\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ1\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b2\u0014\u0008\u0002\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u001a\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R#\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00158\u0006\u00a2\u0006\u0012\n\u0004\u0008\u0017\u0010\u0018\u0012\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/apple/android/music/radio3/LiveRadioShowViewModel;",
        "Landroidx/lifecycle/b0;",
        "",
        "parentId",
        "<init>",
        "(Ljava/lang/String;)V",
        "",
        "delayMs",
        "",
        "scheduleRefresh",
        "(J)V",
        "",
        "paramsToAdd",
        "queryParams",
        "(Ljava/util/Map;)Ljava/util/Map;",
        "LPj/h;",
        "loadPage",
        "LPj/h;",
        "LNj/r0;",
        "refreshJob",
        "LNj/r0;",
        "LQj/x0;",
        "Lcom/apple/android/music/radio3/e;",
        "scheduleUiStateFlow",
        "LQj/x0;",
        "getScheduleUiStateFlow",
        "()LQj/x0;",
        "getScheduleUiStateFlow$annotations",
        "()V",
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
.field private final loadPage:LPj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/h<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private refreshJob:LNj/r0;

.field private final scheduleUiStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/radio3/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x6

    .line 7
    invoke-static {v0, v2, v1}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel;->loadPage:LPj/h;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->D(LPj/v;)LQj/c;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v2, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$c;

    .line 18
    .line 19
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$c;-><init>(Lcom/apple/android/music/radio3/LiveRadioShowViewModel;Lkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, LQj/y;

    .line 23
    .line 24
    invoke-direct {v3, v0, v2}, LQj/y;-><init>(LQj/g;Loi/p;)V

    .line 25
    .line 26
    .line 27
    new-instance v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$e;

    .line 28
    .line 29
    invoke-direct {v0, p0, p1, v1}, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$e;-><init>(Lcom/apple/android/music/radio3/LiveRadioShowViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v3, v0}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v1, 0x2

    .line 41
    invoke-static {v1}, LQj/u0$a;->a(I)LQj/w0;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    sget-object v2, Lcom/apple/android/music/radio3/e$b;->a:Lcom/apple/android/music/radio3/e$b;

    .line 46
    .line 47
    invoke-static {p1, v0, v1, v2}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel;->scheduleUiStateFlow:LQj/x0;

    .line 52
    .line 53
    return-void
.end method

.method public static final synthetic access$getLoadPage$p(Lcom/apple/android/music/radio3/LiveRadioShowViewModel;)LPj/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel;->loadPage:LPj/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$scheduleRefresh(Lcom/apple/android/music/radio3/LiveRadioShowViewModel;J)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/radio3/LiveRadioShowViewModel;->scheduleRefresh(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic getScheduleUiStateFlow$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final queryParams(Ljava/util/Map;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Lkotlin/Pair;

    .line 2
    .line 3
    const-string v0, "platform"

    .line 4
    .line 5
    const-string v1, "android"

    .line 6
    .line 7
    invoke-direct {p0, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lkotlin/Pair;

    .line 11
    .line 12
    const-string v1, "extend[stations]"

    .line 13
    .line 14
    const-string v2, "editorialArtwork"

    .line 15
    .line 16
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Lkotlin/Pair;

    .line 20
    .line 21
    const-string v2, "include[stations]"

    .line 22
    .line 23
    const-string v3, "events"

    .line 24
    .line 25
    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    new-instance v2, Lkotlin/Pair;

    .line 29
    .line 30
    const-string v3, "art[url]"

    .line 31
    .line 32
    const-string v4, "c"

    .line 33
    .line 34
    invoke-direct {v2, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    filled-new-array {p0, v0, v1, v2}, [Lkotlin/Pair;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {p0}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 46
    .line 47
    .line 48
    return-object p0
.end method

.method public static synthetic queryParams$default(Lcom/apple/android/music/radio3/LiveRadioShowViewModel;Ljava/util/Map;ILjava/lang/Object;)Ljava/util/Map;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, Lbi/y;->a:Lbi/y;

    .line 6
    .line 7
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/radio3/LiveRadioShowViewModel;->queryParams(Ljava/util/Map;)Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private final scheduleRefresh(J)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel;->refreshJob:LNj/r0;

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
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v2, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$b;

    .line 14
    .line 15
    invoke-direct {v2, p1, p2, p0, v1}, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$b;-><init>(JLcom/apple/android/music/radio3/LiveRadioShowViewModel;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x3

    .line 19
    invoke-static {v0, v1, v1, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel;->refreshJob:LNj/r0;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final getScheduleUiStateFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/radio3/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel;->scheduleUiStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method
