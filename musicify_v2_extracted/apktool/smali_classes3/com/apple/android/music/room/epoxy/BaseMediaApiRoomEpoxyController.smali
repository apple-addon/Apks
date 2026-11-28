.class public abstract Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;
.super Lcom/airbnb/epoxy/Typed2EpoxyController;
.source "MusicApp"

# interfaces
.implements Lya/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/airbnb/epoxy/Typed2EpoxyController<",
        "TT;",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "+",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/utils/t0<",
        "+",
        "Ljava/lang/String;",
        "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        ">;>;>;>;",
        "Lya/l;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\'\u0018\u0000 8*\u0004\u0008\u0000\u0010\u000120\u0012\u0004\u0012\u00028\u0000\u0012&\u0012$\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005\u0018\u00010\u00030\u00022\u00020\u0008:\u00019B\u001d\u0012\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011JA\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00028\u00002(\u0010\u0013\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005\u0018\u00010\u0003H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0015\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0015\u00a2\u0006\u0004\u0008\u001e\u0010\u001dJ\u001b\u0010\"\u001a\u00020\u000f2\n\u0010!\u001a\u00060\u001fj\u0002` H\u0014\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0004\u00a2\u0006\u0004\u0008$\u0010\u0011J\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u0004H\u0004\u00a2\u0006\u0004\u0008&\u0010\'R \u0010\n\u001a\u0008\u0012\u0004\u0012\u00028\u00000\t8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010(\u001a\u0004\u0008)\u0010*R\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00080\u00101\u001a\u0004\u00082\u00103RF\u00106\u001a2\u0012\u0004\u0012\u00028\u0000\u0012&\u0012$\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005\u0018\u00010\u0003\u0018\u0001058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00086\u00107\u00a8\u0006:"
    }
    d2 = {
        "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;",
        "T",
        "Lcom/airbnb/epoxy/Typed2EpoxyController;",
        "",
        "",
        "",
        "Lcom/apple/android/music/utils/t0;",
        "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        "Lya/l;",
        "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;",
        "mViewModel",
        "Lya/k;",
        "mAccumulatorFactory",
        "<init>",
        "(Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;Lya/k;)V",
        "",
        "rebuildModels",
        "()V",
        "data1",
        "data2",
        "setData",
        "(Ljava/lang/Object;Ljava/util/Map;)V",
        "Lcom/apple/android/music/player/a;",
        "state",
        "setPlaybackState",
        "(Lcom/apple/android/music/player/a;)V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "onAttachedToRecyclerView",
        "(Landroidx/recyclerview/widget/RecyclerView;)V",
        "onDetachedFromRecyclerView",
        "Ljava/lang/RuntimeException;",
        "Lkotlin/RuntimeException;",
        "exception",
        "onExceptionSwallowed",
        "(Ljava/lang/RuntimeException;)V",
        "listenToMediaLibraryState",
        "pageTitle",
        "buildTitleModel",
        "(Ljava/lang/String;)V",
        "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;",
        "getMViewModel",
        "()Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;",
        "Lya/k;",
        "Lcom/airbnb/epoxy/M;",
        "mVisibilityTracker",
        "Lcom/airbnb/epoxy/M;",
        "LAh/a;",
        "mCompDisposable$delegate",
        "Lai/k;",
        "getMCompDisposable",
        "()LAh/a;",
        "mCompDisposable",
        "Lkotlin/Pair;",
        "mCurrentData",
        "Lkotlin/Pair;",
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

.field public static final Companion:Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController$a;

.field private static final TAG:Ljava/lang/String; = "BaseMediaApiRoomEpoxyController"


# instance fields
.field private final mAccumulatorFactory:Lya/k;

.field private final mCompDisposable$delegate:Lai/k;

.field private mCurrentData:Lkotlin/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Pair<",
            "+TT;+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;>;"
        }
    .end annotation
.end field

.field private final mViewModel:Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final mVisibilityTracker:Lcom/airbnb/epoxy/M;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->Companion:Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;Lya/k;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel<",
            "TT;>;",
            "Lya/k;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "mViewModel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mAccumulatorFactory"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/airbnb/epoxy/Typed2EpoxyController;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->mViewModel:Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->mAccumulatorFactory:Lya/k;

    .line 17
    .line 18
    new-instance p1, Lc8/c;

    .line 19
    .line 20
    invoke-direct {p1}, Lc8/c;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance p2, Lc8/b;

    .line 24
    .line 25
    invoke-direct {p2, p1}, Lc8/b;-><init>(Lc8/c;)V

    .line 26
    .line 27
    .line 28
    iput-object p2, p0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 29
    .line 30
    new-instance p1, LL0/p;

    .line 31
    .line 32
    const/4 p2, 0x7

    .line 33
    invoke-direct {p1, p2}, LL0/p;-><init>(I)V

    .line 34
    .line 35
    .line 36
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->mCompDisposable$delegate:Lai/k;

    .line 41
    .line 42
    return-void
.end method

.method public static synthetic a(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->listenToMediaLibraryState$lambda$2(Ljava/lang/Boolean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic b()LAh/a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->mCompDisposable_delegate$lambda$0()LAh/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final getMCompDisposable()LAh/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->mCompDisposable$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LAh/a;

    .line 8
    .line 9
    return-object p0
.end method

.method private static final listenToMediaLibraryState$lambda$2(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static final mCompDisposable_delegate$lambda$0()LAh/a;
    .locals 1

    .line 1
    new-instance v0, LAh/a;

    .line 2
    .line 3
    invoke-direct {v0}, LAh/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private final rebuildModels()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->mCurrentData:Lkotlin/Pair;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/util/Map;

    .line 14
    .line 15
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->setData(Ljava/lang/Object;Ljava/util/Map;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method


# virtual methods
.method public final buildTitleModel(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "pageTitle"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/f1;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/apple/android/music/f1;-><init>()V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    new-array v1, v1, [Ljava/lang/CharSequence;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-object p1, v1, v2

    .line 16
    .line 17
    const-string v2, "pageTitle:"

    .line 18
    .line 19
    invoke-virtual {v0, v2, v1}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 23
    .line 24
    .line 25
    iput-object p1, v0, Lcom/apple/android/music/f1;->k:Ljava/lang/String;

    .line 26
    .line 27
    new-instance p1, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController$b;

    .line 28
    .line 29
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object p1, v0, Lcom/airbnb/epoxy/w;->h:Lcom/airbnb/epoxy/w$b;

    .line 33
    .line 34
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final getMViewModel()Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->mViewModel:Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;

    .line 2
    .line 3
    return-object p0
.end method

.method public final listenToMediaLibraryState()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->getMCompDisposable()LAh/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LAh/a;->d()V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController$c;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController$c;-><init>(Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {v1, v0}, LF9/o;->l(Lzh/k;Lzh/k;)LKh/o;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, LC3/k;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 24
    .line 25
    sget-object v3, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->TAG:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v0, v1, v2}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-direct {p0}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->getMCompDisposable()LAh/a;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p0, v0}, LAh/a;->c(LAh/b;)Z

    .line 46
    .line 47
    .line 48
    return-void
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
    iget-object v0, p0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->mAccumulatorFactory:Lya/k;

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
    iget-object v0, p0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lcom/airbnb/epoxy/M;->c(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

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
    invoke-direct {p0}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->getMCompDisposable()LAh/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, LAh/a;->d()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->mAccumulatorFactory:Lya/k;

    .line 14
    .line 15
    iget-object v0, v0, Lya/k;->e:Lya/k$a;

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/r;->removeModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/M;->c(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 23
    .line 24
    .line 25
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

.method public bridge synthetic setData(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Ljava/util/Map;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->setData(Ljava/lang/Object;Ljava/util/Map;)V

    return-void
.end method

.method public setData(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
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

    .line 2
    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->mCurrentData:Lkotlin/Pair;

    .line 3
    invoke-super {p0, p1, p2}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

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
    iget-object v0, p0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->mAccumulatorFactory:Lya/k;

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
    invoke-direct {p0}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->rebuildModels()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
