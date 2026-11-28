.class public final Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;
.super Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/room/viewmodel/PidRoomViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ#\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0\u000b0\nH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ#\u0010\u0010\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0\u000b0\nH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016R/\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0\u000b0\u00178BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;",
        "Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;",
        "Landroid/app/Application;",
        "application",
        "",
        "pid",
        "Landroid/os/Bundle;",
        "args",
        "<init>",
        "(Landroid/app/Application;JLandroid/os/Bundle;)V",
        "Landroidx/lifecycle/H;",
        "Lcom/apple/android/music/common/T0;",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getLiveResult",
        "()Landroidx/lifecycle/H;",
        "load",
        "J",
        "getPid",
        "()J",
        "Landroid/os/Bundle;",
        "getArgs",
        "()Landroid/os/Bundle;",
        "Landroidx/lifecycle/MutableLiveData;",
        "mSeeAllResult$delegate",
        "Lai/k;",
        "getMSeeAllResult",
        "()Landroidx/lifecycle/MutableLiveData;",
        "mSeeAllResult",
        "Companion",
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

.field public static final Companion:Lcom/apple/android/music/room/viewmodel/PidRoomViewModel$a;

.field private static final TAG:Ljava/lang/String; = "PidRoomViewModel"


# instance fields
.field private final args:Landroid/os/Bundle;

.field private final mSeeAllResult$delegate:Lai/k;

.field private final pid:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;->Companion:Lcom/apple/android/music/room/viewmodel/PidRoomViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;JLandroid/os/Bundle;)V
    .locals 1

    const-string v0, "application"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;-><init>(Landroid/app/Application;)V

    iput-wide p2, p0, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;->pid:J

    iput-object p4, p0, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;->args:Landroid/os/Bundle;

    .line 2
    new-instance p1, LN5/U;

    const/4 p2, 0x7

    invoke-direct {p1, p2}, LN5/U;-><init>(I)V

    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;->mSeeAllResult$delegate:Lai/k;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/app/Application;JLandroid/os/Bundle;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 3
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;-><init>(Landroid/app/Application;JLandroid/os/Bundle;)V

    return-void
.end method

.method public static final synthetic access$getMSeeAllResult(Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;->getMSeeAllResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic c()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;->mSeeAllResult_delegate$lambda$0()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final getMSeeAllResult()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;->mSeeAllResult$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/lifecycle/MutableLiveData;

    .line 8
    .line 9
    return-object p0
.end method

.method private static final mSeeAllResult_delegate$lambda$0()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public final getArgs()Landroid/os/Bundle;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;->args:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;->getMSeeAllResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getPid()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;->pid:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public load()Landroidx/lifecycle/H;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel$b;-><init>(Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 11
    .line 12
    sget-object v2, LXj/b;->b:LXj/b;

    .line 13
    .line 14
    invoke-virtual {v2, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v2, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel$c;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel$c;-><init>(Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 v4, 0x2

    .line 25
    invoke-static {v1, v0, v3, v2, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    invoke-direct {p0}, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;->getMSeeAllResult()Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method
