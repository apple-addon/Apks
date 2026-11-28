.class public final Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B/\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\nR\u001a\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000eR#\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000f8\u0006\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010\u0012\u0012\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;",
        "Landroidx/lifecycle/b0;",
        "",
        "containerId",
        "",
        "queryParams",
        "Lj8/u;",
        "dataSource",
        "<init>",
        "(Ljava/lang/String;Ljava/util/Map;Lj8/u;)V",
        "Lj8/u;",
        "LPj/h;",
        "",
        "loadShelves",
        "LPj/h;",
        "LQj/x0;",
        "Lcom/apple/android/music/concerts/x;",
        "shelvesUiStateFlow",
        "LQj/x0;",
        "getShelvesUiStateFlow",
        "()LQj/x0;",
        "getShelvesUiStateFlow$annotations",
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
.field private final dataSource:Lj8/u;

.field private final loadShelves:LPj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/h<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final shelvesUiStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/concerts/x;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/Map;Lj8/u;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lj8/u;",
            ")V"
        }
    .end annotation

    const-string v0, "queryParams"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dataSource"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 4
    iput-object p3, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;->dataSource:Lj8/u;

    const/4 p3, -0x1

    const/4 v0, 0x0

    const/4 v1, 0x6

    .line 5
    invoke-static {p3, v1, v0}, LPj/k;->a(IILPj/a;)LPj/c;

    move-result-object p3

    iput-object p3, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;->loadShelves:LPj/h;

    .line 6
    invoke-static {p3}, Lcom/apple/android/music/library3/Q0;->D(LPj/v;)LQj/c;

    move-result-object p3

    .line 7
    new-instance v1, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$b;

    invoke-direct {v1, p0, v0}, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$b;-><init>(Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;Lkotlin/coroutines/Continuation;)V

    .line 8
    new-instance v2, LQj/y;

    invoke-direct {v2, p3, v1}, LQj/y;-><init>(LQj/g;Loi/p;)V

    .line 9
    new-instance p3, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$d;

    invoke-direct {p3, p0, p1, p2, v0}, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$d;-><init>(Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    invoke-static {v2, p3}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    move-result-object p1

    .line 10
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    move-result-object p2

    const/4 p3, 0x2

    .line 11
    invoke-static {p3}, LQj/u0$a;->a(I)LQj/w0;

    move-result-object p3

    .line 12
    sget-object v0, Lcom/apple/android/music/concerts/x$b;->a:Lcom/apple/android/music/concerts/x$b;

    .line 13
    invoke-static {p1, p2, p3, v0}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;->shelvesUiStateFlow:LQj/x0;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/util/Map;Lj8/u;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    .line 1
    new-instance p3, Lj8/u;

    invoke-direct {p3}, Lj8/u;-><init>()V

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;-><init>(Ljava/lang/String;Ljava/util/Map;Lj8/u;)V

    return-void
.end method

.method public static final synthetic access$getDataSource$p(Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;)Lj8/u;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;->dataSource:Lj8/u;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getLoadShelves$p(Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;)LPj/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;->loadShelves:LPj/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic getShelvesUiStateFlow$annotations()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final getShelvesUiStateFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/concerts/x;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;->shelvesUiStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method
