.class public final Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$a;,
        Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001cB\u001b\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\t\u0010\nR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u000bR\u001a\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R#\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00128\u0006\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010\u0015\u0012\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;",
        "Landroidx/lifecycle/b0;",
        "",
        "songId",
        "Lgb/b;",
        "dataSource",
        "<init>",
        "(Ljava/lang/String;Lgb/b;)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getSongCreditsData",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Ljava/lang/String;",
        "LPj/h;",
        "",
        "loadPage",
        "LPj/h;",
        "songCredits",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "LQj/x0;",
        "Lcom/apple/android/music/songcredits2/viewmodel/a;",
        "songCreditsUiState",
        "LQj/x0;",
        "getSongCreditsUiState",
        "()LQj/x0;",
        "getSongCreditsUiState$annotations",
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

.field public static final Companion:Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$a;

.field private static final TAG:Ljava/lang/String; = "SongCreditsViewModel"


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

.field private songCredits:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private final songCreditsUiState:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/songcredits2/viewmodel/a;",
            ">;"
        }
    .end annotation
.end field

.field private final songId:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;->Companion:Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lgb/b;)V
    .locals 3

    const-string v0, "dataSource"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;->songId:Ljava/lang/String;

    const/4 p1, -0x1

    const/4 v0, 0x0

    const/4 v1, 0x6

    .line 6
    invoke-static {p1, v1, v0}, LPj/k;->a(IILPj/a;)LPj/c;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;->loadPage:LPj/h;

    .line 7
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->D(LPj/v;)LQj/c;

    move-result-object p1

    .line 8
    new-instance v1, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$c;

    invoke-direct {v1, p0, v0}, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$c;-><init>(Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    new-instance v2, LQj/y;

    invoke-direct {v2, p1, v1}, LQj/y;-><init>(LQj/g;Loi/p;)V

    .line 10
    new-instance p1, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$f;

    invoke-direct {p1, v0, p2, p0}, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$f;-><init>(Lkotlin/coroutines/Continuation;Lgb/b;Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;)V

    invoke-static {v2, p1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    move-result-object p1

    .line 11
    new-instance p2, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$e;

    const/4 v1, 0x3

    .line 12
    invoke-direct {p2, v1, v0}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    new-instance v0, LQj/z;

    invoke-direct {v0, p1, p2}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 14
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    move-result-object p1

    const/4 p2, 0x2

    .line 15
    invoke-static {p2}, LQj/u0$a;->a(I)LQj/w0;

    move-result-object p2

    .line 16
    sget-object v1, Lcom/apple/android/music/songcredits2/viewmodel/a$b;->a:Lcom/apple/android/music/songcredits2/viewmodel/a$b;

    .line 17
    invoke-static {v0, p1, p2, v1}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;->songCreditsUiState:LQj/x0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lgb/b;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 1
    new-instance p2, Lgb/b;

    .line 2
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 3
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;-><init>(Ljava/lang/String;Lgb/b;)V

    return-void
.end method

.method public static final synthetic access$getLoadPage$p(Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;)LPj/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;->loadPage:LPj/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getSongId$p(Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;->songId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$setSongCredits$p(Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;->songCredits:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic getSongCreditsUiState$annotations()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final getSongCreditsData()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;->songCredits:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSongCreditsUiState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/songcredits2/viewmodel/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;->songCreditsUiState:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method
