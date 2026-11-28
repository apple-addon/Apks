.class public final Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$a;,
        Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001cB\u001b\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0008R\u001a\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000cR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u0010\u0008\u001a\u0004\u0008\u000e\u0010\u000f\"\u0004\u0008\u0010\u0010\u0011R#\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00128\u0006\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010\u0015\u0012\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;",
        "Landroidx/lifecycle/b0;",
        "",
        "artistId",
        "Lj8/u;",
        "dataSource",
        "<init>",
        "(Ljava/lang/String;Lj8/u;)V",
        "Ljava/lang/String;",
        "LPj/h;",
        "",
        "loadPage",
        "LPj/h;",
        "shareUrl",
        "getShareUrl",
        "()Ljava/lang/String;",
        "setShareUrl",
        "(Ljava/lang/String;)V",
        "LQj/x0;",
        "Lcom/apple/android/music/concerts/c;",
        "uiState",
        "LQj/x0;",
        "getUiState",
        "()LQj/x0;",
        "getUiState$annotations",
        "()V",
        "Companion",
        "a",
        "b",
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

.field public static final Companion:Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$a;

.field private static final TAG:Ljava/lang/String; = "ArtistConcertRoomViewModel"


# instance fields
.field private final artistId:Ljava/lang/String;

.field private final loadPage:LPj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/h<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private shareUrl:Ljava/lang/String;

.field private final uiState:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/concerts/c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;->Companion:Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lj8/u;)V
    .locals 4

    const-string v0, "dataSource"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;->artistId:Ljava/lang/String;

    const/4 v0, -0x1

    const/4 v1, 0x0

    const/4 v2, 0x6

    .line 5
    invoke-static {v0, v2, v1}, LPj/k;->a(IILPj/a;)LPj/c;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;->loadPage:LPj/h;

    .line 6
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->D(LPj/v;)LQj/c;

    move-result-object v0

    .line 7
    new-instance v2, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$d;

    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$d;-><init>(Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;Lkotlin/coroutines/Continuation;)V

    .line 8
    new-instance v3, LQj/y;

    invoke-direct {v3, v0, v2}, LQj/y;-><init>(LQj/g;Loi/p;)V

    .line 9
    new-instance v0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;

    invoke-direct {v0, v1, p2, p0}, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;-><init>(Lkotlin/coroutines/Continuation;Lj8/u;Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;)V

    invoke-static {v3, v0}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    move-result-object p2

    .line 10
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    move-result-object v0

    const/4 v1, 0x2

    .line 11
    invoke-static {v1}, LQj/u0$a;->a(I)LQj/w0;

    move-result-object v1

    .line 12
    new-instance v2, Lcom/apple/android/music/concerts/c$b;

    invoke-direct {v2, p1}, Lcom/apple/android/music/concerts/c$b;-><init>(Ljava/lang/String;)V

    .line 13
    invoke-static {p2, v0, v1, v2}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;->uiState:LQj/x0;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lj8/u;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 1
    new-instance p2, Lj8/u;

    invoke-direct {p2}, Lj8/u;-><init>()V

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;-><init>(Ljava/lang/String;Lj8/u;)V

    return-void
.end method

.method public static final synthetic access$getArtistId$p(Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;->artistId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getLoadPage$p(Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;)LPj/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;->loadPage:LPj/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic getUiState$annotations()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final getShareUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;->shareUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUiState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/concerts/c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;->uiState:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setShareUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;->shareUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
