.class public final Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;
.super Lcom/airbnb/epoxy/paging/PagedListEpoxyController;
.source "MusicApp"

# interfaces
.implements Lya/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController$a;,
        Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/paging/PagedListEpoxyController<",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;",
        "Lya/l;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u0000 ?2\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002@AB)\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0014\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0014\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\u001b\u0010\u0017\u001a\u00020\u00102\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u0015H\u0014\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\u00102\u0010\u0010\u001b\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u001a0\u0019H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ%\u0010!\u001a\u0006\u0012\u0002\u0008\u00030\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\u0008\u0010 \u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u0015\u0010%\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#\u00a2\u0006\u0004\u0008%\u0010&J\u0017\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\'H\u0016\u00a2\u0006\u0004\u0008)\u0010*J\r\u0010+\u001a\u00020\u0010\u00a2\u0006\u0004\u0008+\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010-R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010.R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00105RD\u00109\u001a$\u0012\u0004\u0012\u00020\n\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u000108070\u0019\u0018\u0001068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010<\"\u0004\u0008=\u0010>\u00a8\u0006B"
    }
    d2 = {
        "Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;",
        "Lcom/airbnb/epoxy/paging/PagedListEpoxyController;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Lya/l;",
        "Landroid/content/Context;",
        "ctx",
        "Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;",
        "viewModel",
        "Lya/t;",
        "mAccumulatorFactory",
        "",
        "pageTitle",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;Lya/t;Ljava/lang/String;)V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "",
        "onAttachedToRecyclerView",
        "(Landroidx/recyclerview/widget/RecyclerView;)V",
        "onDetachedFromRecyclerView",
        "Ljava/lang/RuntimeException;",
        "Lkotlin/RuntimeException;",
        "exception",
        "onExceptionSwallowed",
        "(Ljava/lang/RuntimeException;)V",
        "",
        "Lcom/airbnb/epoxy/w;",
        "models",
        "addModels",
        "(Ljava/util/List;)V",
        "",
        "currentPosition",
        "item",
        "buildItemModel",
        "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/airbnb/epoxy/w;",
        "LZ6/f;",
        "dataSource",
        "updateViewController",
        "(LZ6/f;)V",
        "Lcom/apple/android/music/player/a;",
        "state",
        "setPlaybackState",
        "(Lcom/apple/android/music/player/a;)V",
        "requestModelsVisibilityCheck",
        "()V",
        "Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;",
        "Lya/t;",
        "Ljava/lang/String;",
        "Lcom/airbnb/epoxy/M;",
        "mVisibilityTracker",
        "Lcom/airbnb/epoxy/M;",
        "Lcom/apple/android/music/common/t0;",
        "mViewCtrl",
        "Lcom/apple/android/music/common/t0;",
        "",
        "Lcom/apple/android/music/utils/t0;",
        "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        "badgingMap",
        "Ljava/util/Map;",
        "getBadgingMap",
        "()Ljava/util/Map;",
        "setBadgingMap",
        "(Ljava/util/Map;)V",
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

.field public static final Companion:Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController$a;

.field private static final TAG:Ljava/lang/String; = "PaginatedPathRoomEpoxyController"


# instance fields
.field private badgingMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;"
        }
    .end annotation
.end field

.field private final mAccumulatorFactory:Lya/t;

.field private final mViewCtrl:Lcom/apple/android/music/common/t0;

.field private final mVisibilityTracker:Lcom/airbnb/epoxy/M;

.field private final pageTitle:Ljava/lang/String;

.field private final viewModel:Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->Companion:Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;Lya/t;Ljava/lang/String;)V
    .locals 7

    .line 1
    const-string v0, "ctx"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "viewModel"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "mAccumulatorFactory"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v5, 0x7

    .line 20
    const/4 v6, 0x0

    .line 21
    move-object v1, p0

    .line 22
    invoke-direct/range {v1 .. v6}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;-><init>(Landroid/os/Handler;Landroid/os/Handler;Landroidx/recyclerview/widget/m$e;ILkotlin/jvm/internal/g;)V

    .line 23
    .line 24
    .line 25
    iput-object p2, v1, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->viewModel:Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;

    .line 26
    .line 27
    iput-object p3, v1, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->mAccumulatorFactory:Lya/t;

    .line 28
    .line 29
    iput-object p4, v1, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->pageTitle:Ljava/lang/String;

    .line 30
    .line 31
    new-instance p0, Lc8/c;

    .line 32
    .line 33
    invoke-direct {p0}, Lc8/c;-><init>()V

    .line 34
    .line 35
    .line 36
    new-instance p2, Lc8/b;

    .line 37
    .line 38
    invoke-direct {p2, p0}, Lc8/b;-><init>(Lc8/c;)V

    .line 39
    .line 40
    .line 41
    iput-object p2, v1, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 42
    .line 43
    new-instance p0, Lcom/apple/android/music/common/t0;

    .line 44
    .line 45
    const/4 p2, 0x0

    .line 46
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/common/t0;-><init>(Landroid/content/Context;Lp7/a;)V

    .line 47
    .line 48
    .line 49
    iput-object p0, v1, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->mViewCtrl:Lcom/apple/android/music/common/t0;

    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public addModels(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "models"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->pageTitle:Ljava/lang/String;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v0, Lcom/apple/android/music/f1;

    .line 18
    .line 19
    invoke-direct {v0}, Lcom/apple/android/music/f1;-><init>()V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->pageTitle:Ljava/lang/String;

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    new-array v2, v2, [Ljava/lang/CharSequence;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    aput-object v1, v2, v3

    .line 29
    .line 30
    const-string v1, "pageTitle:"

    .line 31
    .line 32
    invoke-virtual {v0, v1, v2}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->pageTitle:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 38
    .line 39
    .line 40
    iput-object v1, v0, Lcom/apple/android/music/f1;->k:Ljava/lang/String;

    .line 41
    .line 42
    new-instance v1, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController$c;

    .line 43
    .line 44
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v1, v0, Lcom/airbnb/epoxy/w;->h:Lcom/airbnb/epoxy/w$b;

    .line 48
    .line 49
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->mAccumulatorFactory:Lya/t;

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getModelCountBuiltSoFar()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    iput v1, v0, Lya/k;->i:I

    .line 59
    .line 60
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->addModels(Ljava/util/List;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public buildItemModel(ILcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/airbnb/epoxy/w;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ")",
            "Lcom/airbnb/epoxy/w<",
            "*>;"
        }
    .end annotation

    if-eqz p2, :cond_7

    .line 2
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    move-result-object v0

    .line 3
    iget v0, v0, Lcom/airbnb/epoxy/s;->l:I

    .line 4
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getSpanCount()I

    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 5
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    move-result-object v0

    .line 6
    iget v0, v0, Lcom/airbnb/epoxy/s;->l:I

    const/4 v1, 0x1

    if-le v0, p1, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    new-instance v2, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController$b;

    .line 8
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 9
    iget-object v4, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->mAccumulatorFactory:Lya/t;

    .line 10
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getSpanCount()I

    move-result v3

    if-eq v3, v1, :cond_2

    if-nez v0, :cond_1

    goto :goto_1

    .line 11
    :cond_1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getSpanSizeLookup()Landroidx/recyclerview/widget/GridLayoutManager$c;

    move-result-object v0

    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getSpanCount()I

    move-result v1

    invoke-virtual {v0, p1, v1}, Landroidx/recyclerview/widget/GridLayoutManager$c;->d(II)I

    move-result p1

    :cond_2
    :goto_1
    move v9, p1

    .line 12
    iget-object v6, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->mViewCtrl:Lcom/apple/android/music/common/t0;

    .line 13
    iget-object v7, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->badgingMap:Ljava/util/Map;

    .line 14
    iget-object p1, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->viewModel:Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->isAddMusicMode()Z

    move-result v10

    .line 15
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p1, "viewCtrl"

    invoke-static {v6, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    iget-object p1, v4, Lya/t;->m:LJ9/a;

    if-eqz p1, :cond_3

    .line 17
    iput-object p1, v6, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 18
    :cond_3
    new-instance v3, Lya/m;

    const/4 v8, 0x0

    move-object v5, p2

    invoke-direct/range {v3 .. v10}, Lya/m;-><init>(Lya/t;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/t0;Ljava/util/Map;Ljava/lang/String;IZ)V

    .line 19
    invoke-virtual {v3, v2}, Lya/m;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_4

    .line 20
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    new-instance p2, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p2}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 21
    :cond_4
    iget-object p2, v2, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController$b;->a:Lcom/airbnb/epoxy/l;

    if-nez p2, :cond_6

    if-eqz p1, :cond_5

    .line 22
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    new-instance p1, Ljava/lang/Throwable;

    invoke-direct {p1}, Ljava/lang/Throwable;-><init>()V

    .line 23
    :cond_5
    new-instance p1, Lq7/i;

    invoke-direct {p1}, Lq7/i;-><init>()V

    iget-object p0, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->mAccumulatorFactory:Lya/t;

    invoke-virtual {p0, v5}, Lya/k;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    move-result-object p0

    .line 24
    invoke-virtual {p1, p0}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    return-object p1

    :cond_6
    return-object p2

    :cond_7
    move-object v5, p2

    .line 25
    new-instance p1, Ljava/lang/Throwable;

    invoke-direct {p1}, Ljava/lang/Throwable;-><init>()V

    .line 26
    new-instance p1, Lq7/i;

    invoke-direct {p1}, Lq7/i;-><init>()V

    iget-object p0, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->mAccumulatorFactory:Lya/t;

    invoke-virtual {p0, v5}, Lya/k;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    move-result-object p0

    .line 27
    invoke-virtual {p1, p0}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    return-object p1
.end method

.method public bridge synthetic buildItemModel(ILjava/lang/Object;)Lcom/airbnb/epoxy/w;
    .locals 0

    .line 1
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->buildItemModel(ILcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/airbnb/epoxy/w;

    move-result-object p0

    return-object p0
.end method

.method public final getBadgingMap()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->badgingMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public onAttachedToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->mAccumulatorFactory:Lya/t;

    .line 7
    .line 8
    iget-object v0, v0, Lya/k;->e:Lya/k$a;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/r;->removeModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/r;->addModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lcom/airbnb/epoxy/M;->c(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/M;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    instance-of p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 31
    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    check-cast p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 p0, 0x0

    .line 38
    :goto_0
    if-eqz p0, :cond_1

    .line 39
    .line 40
    const/4 p1, 0x1

    .line 41
    iput-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->b0:Z

    .line 42
    .line 43
    :cond_1
    return-void
.end method

.method public onDetachedFromRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->mAccumulatorFactory:Lya/t;

    .line 7
    .line 8
    iget-object v0, v0, Lya/k;->e:Lya/k$a;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/r;->removeModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/M;->c(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onExceptionSwallowed(Ljava/lang/RuntimeException;)V
    .locals 1

    .line 1
    const-string v0, "exception"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/r;->onExceptionSwallowed(Ljava/lang/RuntimeException;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final requestModelsVisibilityCheck()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/airbnb/epoxy/M;->b()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/M;->d(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final setBadgingMap(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->badgingMap:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public setPlaybackState(Lcom/apple/android/music/player/a;)V
    .locals 2

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->mAccumulatorFactory:Lya/t;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object v1, v0, Lya/k;->f:Lcom/apple/android/music/player/a;

    .line 12
    .line 13
    iput-object p1, v0, Lya/k;->f:Lcom/apple/android/music/player/a;

    .line 14
    .line 15
    invoke-virtual {p1, v1}, Lcom/apple/android/music/player/a;->e(Lcom/apple/android/music/player/a;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->requestForcedModelBuild()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final updateViewController(LZ6/f;)V
    .locals 1

    .line 1
    const-string v0, "dataSource"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->mViewCtrl:Lcom/apple/android/music/common/t0;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/apple/android/music/common/r;->a:LZ6/f;

    .line 9
    .line 10
    return-void
.end method
