.class public final Lcom/apple/android/music/applecurator/AppleCuratorViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/applecurator/AppleCuratorViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007*\u00011\u0008\u0007\u0018\u0000 92\u00020\u0001:\u0001:B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ!\u0010\u000f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\u000c0\u000b\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00082\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00082\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\u0015\u0010\u0014R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001a\"\u0004\u0008\u001b\u0010\u001cR\u001b\u0010!\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 R/\u0010&\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\u000c0\"8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008#\u0010\u001e\u001a\u0004\u0008$\u0010%R!\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\'0\"8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008(\u0010\u001e\u001a\u0004\u0008)\u0010%R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u00106R\u0017\u00108\u001a\u0008\u0012\u0004\u0012\u00020\'0\u000b8F\u00a2\u0006\u0006\u001a\u0004\u00087\u0010\u0010\u00a8\u0006;"
    }
    d2 = {
        "Lcom/apple/android/music/applecurator/AppleCuratorViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Landroid/os/Bundle;",
        "arguments",
        "",
        "setArguments",
        "(Landroid/os/Bundle;)V",
        "Landroidx/lifecycle/H;",
        "Lcom/apple/android/music/common/T0;",
        "",
        "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
        "loadAppleCuratorGroupings",
        "()Landroidx/lifecycle/H;",
        "Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;",
        "epoxyController",
        "onSaveInstanceState",
        "(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V",
        "onRestoreInstanceState",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "entity",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getEntity",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "setEntity",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "epoxyBundle$delegate",
        "Lai/k;",
        "getEpoxyBundle",
        "()Landroid/os/Bundle;",
        "epoxyBundle",
        "Landroidx/lifecycle/MutableLiveData;",
        "_groupingsLiveResult$delegate",
        "get_groupingsLiveResult",
        "()Landroidx/lifecycle/MutableLiveData;",
        "_groupingsLiveResult",
        "LX8/o0;",
        "_extrasLiveResult$delegate",
        "get_extrasLiveResult",
        "_extrasLiveResult",
        "",
        "curatorId",
        "Ljava/lang/String;",
        "",
        "persistentId",
        "Ljava/lang/Long;",
        "com/apple/android/music/applecurator/AppleCuratorViewModel$b",
        "fcKindFilter",
        "Lcom/apple/android/music/applecurator/AppleCuratorViewModel$b;",
        "LNj/D;",
        "errorHandler",
        "LNj/D;",
        "getExtrasLiveResult",
        "extrasLiveResult",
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

.field public static final Companion:Lcom/apple/android/music/applecurator/AppleCuratorViewModel$a;

.field private static final TAG:Ljava/lang/String; = "AppleCuratorViewModel"


# instance fields
.field private final _extrasLiveResult$delegate:Lai/k;

.field private final _groupingsLiveResult$delegate:Lai/k;

.field private curatorId:Ljava/lang/String;

.field private entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private final epoxyBundle$delegate:Lai/k;

.field private final errorHandler:LNj/D;

.field private final fcKindFilter:Lcom/apple/android/music/applecurator/AppleCuratorViewModel$b;

.field private persistentId:Ljava/lang/Long;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->Companion:Lcom/apple/android/music/applecurator/AppleCuratorViewModel$a;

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
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, LR4/b;

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    invoke-direct {p1, v0}, LR4/b;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->epoxyBundle$delegate:Lai/k;

    .line 20
    .line 21
    new-instance p1, LSa/d;

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    invoke-direct {p1, v0}, LSa/d;-><init>(I)V

    .line 25
    .line 26
    .line 27
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->_groupingsLiveResult$delegate:Lai/k;

    .line 32
    .line 33
    new-instance p1, LSa/e;

    .line 34
    .line 35
    const/4 v0, 0x2

    .line 36
    invoke-direct {p1, v0}, LSa/e;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->_extrasLiveResult$delegate:Lai/k;

    .line 44
    .line 45
    new-instance p1, Lcom/apple/android/music/applecurator/AppleCuratorViewModel$b;

    .line 46
    .line 47
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->fcKindFilter:Lcom/apple/android/music/applecurator/AppleCuratorViewModel$b;

    .line 51
    .line 52
    new-instance p1, Lcom/apple/android/music/applecurator/AppleCuratorViewModel$d;

    .line 53
    .line 54
    invoke-direct {p1, p0}, Lcom/apple/android/music/applecurator/AppleCuratorViewModel$d;-><init>(Lcom/apple/android/music/applecurator/AppleCuratorViewModel;)V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->errorHandler:LNj/D;

    .line 58
    .line 59
    return-void
.end method

.method private static final _extrasLiveResult_delegate$lambda$2()Landroidx/lifecycle/MutableLiveData;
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

.method private static final _groupingsLiveResult_delegate$lambda$1()Landroidx/lifecycle/MutableLiveData;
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

.method public static synthetic a()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->_groupingsLiveResult_delegate$lambda$1()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$getFcKindFilter$p(Lcom/apple/android/music/applecurator/AppleCuratorViewModel;)Lcom/apple/android/music/applecurator/AppleCuratorViewModel$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->fcKindFilter:Lcom/apple/android/music/applecurator/AppleCuratorViewModel$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_extrasLiveResult(Lcom/apple/android/music/applecurator/AppleCuratorViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->get_extrasLiveResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$get_groupingsLiveResult(Lcom/apple/android/music/applecurator/AppleCuratorViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->get_groupingsLiveResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->_extrasLiveResult_delegate$lambda$2()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic c()Landroid/os/Bundle;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->epoxyBundle_delegate$lambda$0()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final epoxyBundle_delegate$lambda$0()Landroid/os/Bundle;
    .locals 1

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private final getEpoxyBundle()Landroid/os/Bundle;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->epoxyBundle$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/os/Bundle;

    .line 8
    .line 9
    return-object p0
.end method

.method private final get_extrasLiveResult()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "LX8/o0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->_extrasLiveResult$delegate:Lai/k;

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

.method private final get_groupingsLiveResult()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->_groupingsLiveResult$delegate:Lai/k;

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


# virtual methods
.method public final getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getExtrasLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "LX8/o0;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->get_extrasLiveResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final loadAppleCuratorGroupings()Landroidx/lifecycle/H;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->curatorId:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 10
    .line 11
    sget-object v2, LXj/b;->b:LXj/b;

    .line 12
    .line 13
    iget-object v3, p0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->errorHandler:LNj/D;

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    new-instance v3, Lcom/apple/android/music/applecurator/AppleCuratorViewModel$c;

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-direct {v3, v0, p0, v4}, Lcom/apple/android/music/applecurator/AppleCuratorViewModel$c;-><init>(Ljava/lang/String;Lcom/apple/android/music/applecurator/AppleCuratorViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x2

    .line 26
    invoke-static {v1, v2, v4, v3, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 27
    .line 28
    .line 29
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->get_groupingsLiveResult()Landroidx/lifecycle/MutableLiveData;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public final onRestoreInstanceState(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->getEpoxyBundle()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "saved_state_view_holders"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->getEpoxyBundle()Landroid/os/Bundle;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p1, p0}, Lcom/airbnb/epoxy/r;->onRestoreInstanceState(Landroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->getEpoxyBundle()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p1, p0}, Lcom/airbnb/epoxy/r;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final setArguments(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string v0, "arguments"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "item_id"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->curatorId:Ljava/lang/String;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-string v0, "adamId"

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->curatorId:Ljava/lang/String;

    .line 28
    .line 29
    :goto_0
    const-string v0, "medialibrary_pid"

    .line 30
    .line 31
    const-wide/16 v1, 0x0

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iput-object p1, p0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->persistentId:Ljava/lang/Long;

    .line 42
    .line 43
    return-void
.end method

.method public final setEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method
