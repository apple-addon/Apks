.class public Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;
.super Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/room/viewmodel/IdRoomViewModel$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel<",
        "[",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\t\n\u0002\u0010$\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0017\u0018\u0000 $2\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J#\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\t0\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ#\u0010\u000c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\t0\u0008H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\u000bR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013R$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010\u000f\u001a\u0004\u0008\u0015\u0010\u0011\"\u0004\u0008\u0016\u0010\u0013R.\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001b\"\u0004\u0008\u001c\u0010\u001dR/\u0010#\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\t0\u001e8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\"\u00a8\u0006&"
    }
    d2 = {
        "Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;",
        "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Landroidx/lifecycle/H;",
        "Lcom/apple/android/music/common/T0;",
        "getLiveResult",
        "()Landroidx/lifecycle/H;",
        "load",
        "",
        "id",
        "Ljava/lang/String;",
        "getId",
        "()Ljava/lang/String;",
        "setId",
        "(Ljava/lang/String;)V",
        "pageTitle",
        "getPageTitle",
        "setPageTitle",
        "",
        "pathQueryParams",
        "Ljava/util/Map;",
        "getPathQueryParams",
        "()Ljava/util/Map;",
        "setPathQueryParams",
        "(Ljava/util/Map;)V",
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

.field public static final Companion:Lcom/apple/android/music/room/viewmodel/IdRoomViewModel$a;

.field private static final TAG:Ljava/lang/String; = "IdRoomViewModel"


# instance fields
.field private id:Ljava/lang/String;

.field private final mSeeAllResult$delegate:Lai/k;

.field private pageTitle:Ljava/lang/String;

.field private pathQueryParams:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->Companion:Lcom/apple/android/music/room/viewmodel/IdRoomViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, LC9/G;->l()Ljava/util/Map;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->pathQueryParams:Ljava/util/Map;

    .line 14
    .line 15
    new-instance p1, LO/H;

    .line 16
    .line 17
    const/16 v0, 0x8

    .line 18
    .line 19
    invoke-direct {p1, v0}, LO/H;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->mSeeAllResult$delegate:Lai/k;

    .line 27
    .line 28
    return-void
.end method

.method public static final synthetic access$getMSeeAllResult(Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->getMSeeAllResult()Landroidx/lifecycle/MutableLiveData;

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
    sget-object v0, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic b()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->mSeeAllResult_delegate$lambda$0()Landroidx/lifecycle/MutableLiveData;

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
    iget-object p0, p0, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->mSeeAllResult$delegate:Lai/k;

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
.method public final getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->id:Ljava/lang/String;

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
    invoke-direct {p0}, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->getMSeeAllResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getPageTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->pageTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPathQueryParams()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->pathQueryParams:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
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
    iget-object v0, p0, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->id:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel$b;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel$b;-><init>(Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 15
    .line 16
    sget-object v2, LXj/b;->b:LXj/b;

    .line 17
    .line 18
    invoke-virtual {v2, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v2, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel$c;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel$c;-><init>(Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    const/4 v4, 0x2

    .line 29
    invoke-static {v1, v0, v3, v2, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 30
    .line 31
    .line 32
    invoke-direct {p0}, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->getMSeeAllResult()Landroidx/lifecycle/MutableLiveData;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 38
    .line 39
    const-string v0, "id MUST be set to a non-null value first before attempting to load the result!"

    .line 40
    .line 41
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0
.end method

.method public final setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPageTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->pageTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPathQueryParams(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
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
    iput-object p1, p0, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->pathQueryParams:Ljava/util/Map;

    .line 7
    .line 8
    return-void
.end method
