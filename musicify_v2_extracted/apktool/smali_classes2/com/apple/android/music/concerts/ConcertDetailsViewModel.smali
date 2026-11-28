.class public final Lcom/apple/android/music/concerts/ConcertDetailsViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/concerts/ConcertDetailsViewModel$a;,
        Lcom/apple/android/music/concerts/ConcertDetailsViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u0000 #2\u00020\u0001:\u0002$%B%\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u000cR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u000cR\u001a\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R(\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\"\u0004\u0008\u0019\u0010\u001aR#\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001b8\u0006\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010\u001e\u0012\u0004\u0008!\u0010\"\u001a\u0004\u0008\u001f\u0010 \u00a8\u0006&"
    }
    d2 = {
        "Lcom/apple/android/music/concerts/ConcertDetailsViewModel;",
        "Landroidx/lifecycle/b0;",
        "",
        "concertId",
        "artistId",
        "Lj8/u;",
        "dataSource",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Lj8/u;)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getConcertData",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Ljava/lang/String;",
        "LPj/h;",
        "",
        "loadPage",
        "LPj/h;",
        "concert",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Lz0/t0;",
        "",
        "showTicketSheetState",
        "Lz0/t0;",
        "getShowTicketSheetState",
        "()Lz0/t0;",
        "setShowTicketSheetState",
        "(Lz0/t0;)V",
        "LQj/x0;",
        "Lcom/apple/android/music/concerts/l;",
        "concertDetailsUiState",
        "LQj/x0;",
        "getConcertDetailsUiState",
        "()LQj/x0;",
        "getConcertDetailsUiState$annotations",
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

.field public static final Companion:Lcom/apple/android/music/concerts/ConcertDetailsViewModel$a;

.field private static final TAG:Ljava/lang/String; = "ConcertDetailsViewModel"


# instance fields
.field private final artistId:Ljava/lang/String;

.field private concert:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private final concertDetailsUiState:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/concerts/l;",
            ">;"
        }
    .end annotation
.end field

.field private final concertId:Ljava/lang/String;

.field private final loadPage:LPj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/h<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private showTicketSheetState:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->Companion:Lcom/apple/android/music/concerts/ConcertDetailsViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lj8/u;)V
    .locals 3

    const-string v0, "dataSource"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->concertId:Ljava/lang/String;

    .line 5
    iput-object p2, p0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->artistId:Ljava/lang/String;

    const/4 p1, -0x1

    const/4 v0, 0x0

    const/4 v1, 0x6

    .line 6
    invoke-static {p1, v1, v0}, LPj/k;->a(IILPj/a;)LPj/c;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->loadPage:LPj/h;

    .line 7
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->showTicketSheetState:Lz0/t0;

    .line 8
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->D(LPj/v;)LQj/c;

    move-result-object p1

    .line 9
    new-instance v1, Lcom/apple/android/music/concerts/ConcertDetailsViewModel$c;

    invoke-direct {v1, p0, v0}, Lcom/apple/android/music/concerts/ConcertDetailsViewModel$c;-><init>(Lcom/apple/android/music/concerts/ConcertDetailsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 10
    new-instance v2, LQj/y;

    invoke-direct {v2, p1, v1}, LQj/y;-><init>(LQj/g;Loi/p;)V

    .line 11
    new-instance p1, Lcom/apple/android/music/concerts/ConcertDetailsViewModel$e;

    invoke-direct {p1, v0, p3, p0}, Lcom/apple/android/music/concerts/ConcertDetailsViewModel$e;-><init>(Lkotlin/coroutines/Continuation;Lj8/u;Lcom/apple/android/music/concerts/ConcertDetailsViewModel;)V

    invoke-static {v2, p1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    move-result-object p1

    .line 12
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    move-result-object p3

    const/4 v0, 0x2

    .line 13
    invoke-static {v0}, LQj/u0$a;->a(I)LQj/w0;

    move-result-object v0

    .line 14
    new-instance v1, Lcom/apple/android/music/concerts/l$b;

    invoke-direct {v1, p2}, Lcom/apple/android/music/concerts/l$b;-><init>(Ljava/lang/String;)V

    .line 15
    invoke-static {p1, p3, v0, v1}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->concertDetailsUiState:LQj/x0;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Lj8/u;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    .line 1
    new-instance p3, Lj8/u;

    invoke-direct {p3}, Lj8/u;-><init>()V

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;-><init>(Ljava/lang/String;Ljava/lang/String;Lj8/u;)V

    return-void
.end method

.method public static final synthetic access$getConcertId$p(Lcom/apple/android/music/concerts/ConcertDetailsViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->concertId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getLoadPage$p(Lcom/apple/android/music/concerts/ConcertDetailsViewModel;)LPj/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->loadPage:LPj/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$setConcert$p(Lcom/apple/android/music/concerts/ConcertDetailsViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->concert:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic getConcertDetailsUiState$annotations()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final getConcertData()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->concert:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getConcertDetailsUiState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/concerts/l;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->concertDetailsUiState:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getShowTicketSheetState()Lz0/t0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->showTicketSheetState:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setShowTicketSheetState(Lz0/t0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->showTicketSheetState:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method
