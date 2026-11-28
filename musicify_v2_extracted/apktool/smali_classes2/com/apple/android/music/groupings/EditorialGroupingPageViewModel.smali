.class public final Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u0000 42\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000c\u001a\u00020\u000b2\u0008\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\u0008\u000c\u0010\rJ!\u0010\u0012\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000f0\u000e\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u000bH\u0014\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001cR\u001b\u0010#\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\"R(\u0010%\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000f0$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010&R/\u0010+\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000f0\'8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008(\u0010 \u001a\u0004\u0008)\u0010*R!\u0010/\u001a\u0008\u0012\u0004\u0012\u00020,0\'8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008-\u0010 \u001a\u0004\u0008.\u0010*R%\u00101\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000f0\u000e8F\u00a2\u0006\u0006\u001a\u0004\u00080\u0010\u0013R\u0017\u00103\u001a\u0008\u0012\u0004\u0012\u00020,0\u000e8F\u00a2\u0006\u0006\u001a\u0004\u00082\u0010\u0013\u00a8\u00066"
    }
    d2 = {
        "Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "getPageTitle",
        "()Ljava/lang/String;",
        "Landroid/os/Bundle;",
        "arguments",
        "",
        "withArguments",
        "(Landroid/os/Bundle;)V",
        "Landroidx/lifecycle/H;",
        "Lcom/apple/android/music/common/T0;",
        "",
        "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
        "loadGroupingsPageResponse",
        "()Landroidx/lifecycle/H;",
        "Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;",
        "epoxyCtrl",
        "onSaveInstanceState",
        "(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V",
        "onRestoreInstanceState",
        "onCleared",
        "()V",
        "groupingId",
        "Ljava/lang/String;",
        "groupingUrl",
        "groupingPageTitle",
        "epoxyBundle$delegate",
        "Lai/k;",
        "getEpoxyBundle",
        "()Landroid/os/Bundle;",
        "epoxyBundle",
        "Landroidx/lifecycle/K;",
        "internalGroupingsObs",
        "Landroidx/lifecycle/K;",
        "Landroidx/lifecycle/MutableLiveData;",
        "internalGroupingsLiveResult$delegate",
        "getInternalGroupingsLiveResult",
        "()Landroidx/lifecycle/MutableLiveData;",
        "internalGroupingsLiveResult",
        "LX8/o0;",
        "internalExtrasLiveResult$delegate",
        "getInternalExtrasLiveResult",
        "internalExtrasLiveResult",
        "getGroupingsLiveResult",
        "groupingsLiveResult",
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

.field public static final Companion:Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$a;

.field private static final TAG:Ljava/lang/String; = "EditorialGroupingPageViewModel"


# instance fields
.field private final epoxyBundle$delegate:Lai/k;

.field private groupingId:Ljava/lang/String;

.field private groupingPageTitle:Ljava/lang/String;

.field private groupingUrl:Ljava/lang/String;

.field private final internalExtrasLiveResult$delegate:Lai/k;

.field private final internalGroupingsLiveResult$delegate:Lai/k;

.field private final internalGroupingsObs:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
            ">;>;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->Companion:Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$a;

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
    new-instance p1, LRb/g;

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    invoke-direct {p1, v0}, LRb/g;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->epoxyBundle$delegate:Lai/k;

    .line 20
    .line 21
    new-instance p1, LX8/s;

    .line 22
    .line 23
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->internalGroupingsObs:Landroidx/lifecycle/K;

    .line 27
    .line 28
    new-instance p1, LX8/t;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-direct {p1, p0, v0}, LX8/t;-><init>(Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->internalGroupingsLiveResult$delegate:Lai/k;

    .line 39
    .line 40
    new-instance p1, LRb/j;

    .line 41
    .line 42
    const/4 v0, 0x3

    .line 43
    invoke-direct {p1, v0}, LRb/j;-><init>(I)V

    .line 44
    .line 45
    .line 46
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->internalExtrasLiveResult$delegate:Lai/k;

    .line 51
    .line 52
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->internalGroupingsLiveResult_delegate$lambda$3(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getGroupingId$p(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->groupingId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getGroupingUrl$p(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->groupingUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getInternalExtrasLiveResult(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->getInternalExtrasLiveResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getInternalGroupingsLiveResult(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->getInternalGroupingsLiveResult()Landroidx/lifecycle/MutableLiveData;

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
    sget-object v0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic b(Lcom/apple/android/music/common/T0;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->internalGroupingsObs$lambda$1(Lcom/apple/android/music/common/T0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c()Landroid/os/Bundle;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->epoxyBundle_delegate$lambda$0()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic d()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->internalExtrasLiveResult_delegate$lambda$4()Landroidx/lifecycle/MutableLiveData;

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
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->epoxyBundle$delegate:Lai/k;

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

.method private final getInternalExtrasLiveResult()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->internalExtrasLiveResult$delegate:Lai/k;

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

.method private final getInternalGroupingsLiveResult()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->internalGroupingsLiveResult$delegate:Lai/k;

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

.method private static final internalExtrasLiveResult_delegate$lambda$4()Landroidx/lifecycle/MutableLiveData;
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

.method private static final internalGroupingsLiveResult_delegate$lambda$3(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->internalGroupingsObs:Landroidx/lifecycle/K;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroidx/lifecycle/H;->observeForever(Landroidx/lifecycle/K;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method private static final internalGroupingsObs$lambda$1(Lcom/apple/android/music/common/T0;)V
    .locals 1

    .line 1
    const-string v0, "groupingsResult"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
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
    invoke-direct {p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->getInternalExtrasLiveResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getGroupingsLiveResult()Landroidx/lifecycle/H;
    .locals 0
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
    invoke-direct {p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->getInternalGroupingsLiveResult()Landroidx/lifecycle/MutableLiveData;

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
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->groupingPageTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final loadGroupingsPageResponse()Landroidx/lifecycle/H;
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
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$b;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;)V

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
    new-instance v2, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$c;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$c;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 v4, 0x2

    .line 25
    invoke-static {v1, v0, v3, v2, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->getGroupingsLiveResult()Landroidx/lifecycle/H;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public onCleared()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->getGroupingsLiveResult()Landroidx/lifecycle/H;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->internalGroupingsObs:Landroidx/lifecycle/K;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onRestoreInstanceState(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->getEpoxyBundle()Landroid/os/Bundle;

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
    invoke-direct {p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->getEpoxyBundle()Landroid/os/Bundle;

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
    invoke-direct {p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->getEpoxyBundle()Landroid/os/Bundle;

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

.method public final withArguments(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    const-string v1, "item_id"

    .line 5
    .line 6
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v1, v0

    .line 12
    :goto_0
    iput-object v1, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->groupingId:Ljava/lang/String;

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    const-string v1, "url"

    .line 17
    .line 18
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move-object v1, v0

    .line 24
    :goto_1
    iput-object v1, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->groupingUrl:Ljava/lang/String;

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    const-string v0, "titleOfPage"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :cond_2
    iput-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->groupingPageTitle:Ljava/lang/String;

    .line 35
    .line 36
    return-void
.end method
