.class public final Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0010#\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 42\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0008H\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001f\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0\r\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00082\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00082\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u0008\u0017\u0010\u0016J\u001f\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0\r\u00a2\u0006\u0004\u0008\u0018\u0010\u0012J\u001f\u0010\u001b\u001a\u00020\u00082\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0019H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008\u001e\u0010 \"\u0004\u0008!\u0010\"R\"\u0010#\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008#\u0010\u001f\u001a\u0004\u0008$\u0010 \"\u0004\u0008%\u0010\"R\"\u0010\'\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00190&8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R-\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0)8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008*\u0010+\u001a\u0004\u0008,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00080\u0010+\u001a\u0004\u00081\u00102\u00a8\u00066"
    }
    d2 = {
        "Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;",
        "response",
        "",
        "checkIfCIPOffer",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;)V",
        "onCleared",
        "()V",
        "Landroidx/lifecycle/H;",
        "Lcom/apple/android/music/common/T0;",
        "",
        "Lcom/apple/android/music/mediaapi/models/MarketingItems;",
        "getMarketingItemsLiveResult",
        "()Landroidx/lifecycle/H;",
        "Lcom/apple/android/music/listennow/ListenNowEpoxyController;",
        "epoxyCtrl",
        "onSaveInstanceState",
        "(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V",
        "onRestoreInstanceState",
        "loadUnsubscribedMarketingItems",
        "Landroidx/lifecycle/MutableLiveData;",
        "liveEngagementResponse",
        "addSource",
        "(Landroidx/lifecycle/MutableLiveData;)V",
        "",
        "isCarrier",
        "Z",
        "()Z",
        "setCarrier",
        "(Z)V",
        "showTasteProfileUpsell",
        "getShowTasteProfileUpsell",
        "setShowTasteProfileUpsell",
        "",
        "mMarketingItemsSources",
        "Ljava/util/Set;",
        "Landroidx/lifecycle/MediatorLiveData;",
        "mMarketingItemsResult$delegate",
        "Lai/k;",
        "getMMarketingItemsResult",
        "()Landroidx/lifecycle/MediatorLiveData;",
        "mMarketingItemsResult",
        "Landroid/os/Bundle;",
        "mEpoxyBundle$delegate",
        "getMEpoxyBundle",
        "()Landroid/os/Bundle;",
        "mEpoxyBundle",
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

.field public static final Companion:Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$a;

.field private static final TAG:Ljava/lang/String; = "ListenNowUnsubscribedViewModel"


# instance fields
.field private isCarrier:Z

.field private final mEpoxyBundle$delegate:Lai/k;

.field private final mMarketingItemsResult$delegate:Lai/k;

.field private final mMarketingItemsSources:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;",
            ">;>;"
        }
    .end annotation
.end field

.field private showTasteProfileUpsell:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->Companion:Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$a;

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
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 10
    .line 11
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->mMarketingItemsSources:Ljava/util/Set;

    .line 15
    .line 16
    new-instance p1, LSa/G;

    .line 17
    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-direct {p1, v0}, LSa/G;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->mMarketingItemsResult$delegate:Lai/k;

    .line 27
    .line 28
    new-instance p1, LF7/i;

    .line 29
    .line 30
    const/4 v0, 0x4

    .line 31
    invoke-direct {p1, v0}, LF7/i;-><init>(I)V

    .line 32
    .line 33
    .line 34
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->mEpoxyBundle$delegate:Lai/k;

    .line 39
    .line 40
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->addSource$lambda$4(Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$checkIfCIPOffer(Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->checkIfCIPOffer(Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getMMarketingItemsSources$p(Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;)Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->mMarketingItemsSources:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final addSource$lambda$4(Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;)Lkotlin/Unit;
    .locals 5

    .line 1
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_1

    .line 5
    .line 6
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;->getMarketingItemsResults()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    if-eqz p2, :cond_1

    .line 17
    .line 18
    array-length v0, p2

    .line 19
    new-instance v1, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 22
    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    :goto_0
    if-ge v2, v0, :cond_0

    .line 26
    .line 27
    aget-object v3, p2, v2

    .line 28
    .line 29
    const-string v4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.MarketingItems"

    .line 30
    .line 31
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MarketingItems;

    .line 35
    .line 36
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    add-int/lit8 v2, v2, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->getMMarketingItemsResult()Landroidx/lifecycle/MediatorLiveData;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 50
    .line 51
    sget-object v2, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 52
    .line 53
    const/4 v3, 0x0

    .line 54
    invoke-direct {v0, v2, v1, v3}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->getMMarketingItemsResult()Landroidx/lifecycle/MediatorLiveData;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {p2, p1}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 65
    .line 66
    .line 67
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->mMarketingItemsSources:Ljava/util/Set;

    .line 68
    .line 69
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    .line 74
    return-object p0
.end method

.method public static synthetic b()Landroidx/lifecycle/MediatorLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->mMarketingItemsResult_delegate$lambda$0()Landroidx/lifecycle/MediatorLiveData;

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
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->mEpoxyBundle_delegate$lambda$1()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final checkIfCIPOffer(Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;->getMarketingItemsResults()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-static {p1, p0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getOffers()Ljava/util/Map;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-eqz p0, :cond_0

    .line 33
    .line 34
    const-string p1, "link"

    .line 35
    .line 36
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;

    .line 41
    .line 42
    if-eqz p0, :cond_0

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getProductCode()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 p0, 0x0

    .line 50
    :goto_0
    invoke-static {p0}, Lja/a1;->l(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method private final getMEpoxyBundle()Landroid/os/Bundle;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->mEpoxyBundle$delegate:Lai/k;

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

.method private final getMMarketingItemsResult()Landroidx/lifecycle/MediatorLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MediatorLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MarketingItems;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->mMarketingItemsResult$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/lifecycle/MediatorLiveData;

    .line 8
    .line 9
    return-object p0
.end method

.method private static final mEpoxyBundle_delegate$lambda$1()Landroid/os/Bundle;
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

.method private static final mMarketingItemsResult_delegate$lambda$0()Landroidx/lifecycle/MediatorLiveData;
    .locals 1

    .line 1
    new-instance v0, Landroidx/lifecycle/MediatorLiveData;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/MediatorLiveData;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public final addSource(Landroidx/lifecycle/MutableLiveData;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "liveEngagementResponse"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->getMMarketingItemsResult()Landroidx/lifecycle/MediatorLiveData;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, LI/F0;

    .line 11
    .line 12
    const/4 v2, 0x3

    .line 13
    invoke-direct {v1, p0, v2, p1}, LI/F0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    new-instance p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$sam$androidx_lifecycle_Observer$0;

    .line 17
    .line 18
    invoke-direct {p0, v1}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p1, p0}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final getMarketingItemsLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MarketingItems;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->getMMarketingItemsResult()Landroidx/lifecycle/MediatorLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getShowTasteProfileUpsell()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->showTasteProfileUpsell:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isCarrier()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->isCarrier:Z

    .line 2
    .line 3
    return p0
.end method

.method public final loadUnsubscribedMarketingItems()Landroidx/lifecycle/H;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MarketingItems;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/Pair;

    .line 2
    .line 3
    const-string v1, "platform"

    .line 4
    .line 5
    const-string v2, "android"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lkotlin/Pair;

    .line 11
    .line 12
    const-string v2, "placement"

    .line 13
    .line 14
    const-string v3, "musicListenNowUpsell"

    .line 15
    .line 16
    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    new-instance v2, Lkotlin/Pair;

    .line 20
    .line 21
    const-string v3, "serviceType"

    .line 22
    .line 23
    const-string v4, "music"

    .line 24
    .line 25
    invoke-direct {v2, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    sget-object v3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 29
    .line 30
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    new-instance v4, Lkotlin/Pair;

    .line 39
    .line 40
    const-string v5, "appPackage"

    .line 41
    .line 42
    invoke-direct {v4, v5, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    new-instance v3, Lkotlin/Pair;

    .line 46
    .line 47
    const-string v5, "externalDistributor"

    .line 48
    .line 49
    const-string v6, "EXTERNAL_STORE_PARTNER_GOOGLE_PLAY"

    .line 50
    .line 51
    invoke-direct {v3, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    filled-new-array {v0, v1, v2, v4, v3}, [Lkotlin/Pair;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-static {v0}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iget-boolean v1, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->isCarrier:Z

    .line 63
    .line 64
    if-eqz v1, :cond_0

    .line 65
    .line 66
    const-string v1, "offerHints"

    .line 67
    .line 68
    const-string v2, "CARRIER"

    .line 69
    .line 70
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 78
    .line 79
    sget-object v2, LXj/b;->b:LXj/b;

    .line 80
    .line 81
    new-instance v3, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b;

    .line 82
    .line 83
    const/4 v4, 0x0

    .line 84
    invoke-direct {v3, v0, p0, v4}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b;-><init>(Ljava/util/LinkedHashMap;Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;Lkotlin/coroutines/Continuation;)V

    .line 85
    .line 86
    .line 87
    const/4 v0, 0x2

    .line 88
    invoke-static {v1, v2, v4, v3, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 89
    .line 90
    .line 91
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->getMMarketingItemsResult()Landroidx/lifecycle/MediatorLiveData;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0
.end method

.method public onCleared()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->mMarketingItemsSources:Ljava/util/Set;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->getMMarketingItemsResult()Landroidx/lifecycle/MediatorLiveData;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Landroidx/lifecycle/H;

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method public final onRestoreInstanceState(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->getMEpoxyBundle()Landroid/os/Bundle;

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
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->getMEpoxyBundle()Landroid/os/Bundle;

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

.method public final onSaveInstanceState(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->getMEpoxyBundle()Landroid/os/Bundle;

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

.method public final setCarrier(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->isCarrier:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setShowTasteProfileUpsell(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->showTasteProfileUpsell:Z

    .line 2
    .line 3
    return-void
.end method
