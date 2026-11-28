.class public final Lcom/apple/android/music/listennow/ListenNowViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/listennow/ListenNowViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u001e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0010\t\n\u0002\u0010\u0011\n\u0002\u0008\u000c\u0008\u0007\u0018\u0000 i2\u00020\u0001:\u0001jB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u000b0\n0\t\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000f0\n0\t\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ!\u0010\u0013\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00110\n0\t\u00a2\u0006\u0004\u0008\u0013\u0010\u000eJ%\u0010\u0017\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00140\n0\t\u00a2\u0006\u0004\u0008\u0017\u0010\u000eJ\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\u0008\u001f\u0010\u001eJ\'\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u000b0\n0\t2\u0006\u0010!\u001a\u00020 \u00a2\u0006\u0004\u0008\"\u0010#J\u001b\u0010&\u001a\u00020\u00062\u000c\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\u00150$\u00a2\u0006\u0004\u0008&\u0010\'J\u0015\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(\u00a2\u0006\u0004\u0008*\u0010+J\u0015\u0010,\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 \u00a2\u0006\u0004\u0008,\u0010-J\r\u0010.\u001a\u00020\u0006\u00a2\u0006\u0004\u0008.\u0010\u0008J\u001a\u00100\u001a\u00020\u00062\u0008\u0008\u0002\u0010/\u001a\u00020 H\u0082@\u00a2\u0006\u0004\u00080\u00101J\u000f\u00102\u001a\u00020 H\u0002\u00a2\u0006\u0004\u00082\u00103J\u0010\u00104\u001a\u00020\u0006H\u0082@\u00a2\u0006\u0004\u00084\u00105R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00087\u00108R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008:\u0010;\u001a\u0004\u0008<\u0010=R-\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u000b0\n0?8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008@\u0010;\u001a\u0004\u0008A\u0010BR\"\u0010F\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010E0\t0D8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\'\u0010J\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000f0\n0\t8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008H\u0010;\u001a\u0004\u0008I\u0010\u000eR3\u0010O\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00140\n0K8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008L\u0010;\u001a\u0004\u0008M\u0010NR/\u0010R\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00110\n0K8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008P\u0010;\u001a\u0004\u0008Q\u0010NR\u001a\u0010U\u001a\u0008\u0012\u0004\u0012\u00020T0S8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008U\u0010;R\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008W\u0010;\u001a\u0004\u0008X\u0010YR7\u0010`\u001a\"\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020]\u0012\u0006\u0012\u0004\u0018\u00010^0\\\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00150_0[8\u0006\u00a2\u0006\u000c\n\u0004\u0008`\u0010a\u001a\u0004\u0008b\u0010cR\u001b\u0010h\u001a\u00020T8BX\u0082\u0084\u0002\u00a2\u0006\u000c\u001a\u0004\u0008d\u0010e*\u0004\u0008f\u0010g\u00a8\u0006k"
    }
    d2 = {
        "Lcom/apple/android/music/listennow/ListenNowViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "onCleared",
        "()V",
        "Landroidx/lifecycle/H;",
        "Lcom/apple/android/music/common/T0;",
        "",
        "Lcom/apple/android/music/mediaapi/models/Recommendation;",
        "getRecommendationsLiveResult",
        "()Landroidx/lifecycle/H;",
        "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        "getUserSocialProfileLiveResult",
        "LR7/a;",
        "Lcom/apple/android/music/common/w0;",
        "getUpsellBannerLiveResult",
        "",
        "",
        "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;",
        "getLiveEventInflectionPointsLiveResult",
        "id",
        "invalidateLiveEventInflectionPoints",
        "(Ljava/lang/String;)V",
        "Lcom/apple/android/music/listennow/ListenNowEpoxyController;",
        "epoxyCtrl",
        "onSaveInstanceState",
        "(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V",
        "onRestoreInstanceState",
        "",
        "forceEvictCache",
        "loadRecommendations",
        "(Z)Landroidx/lifecycle/H;",
        "",
        "ids",
        "lookupInflectionPoints",
        "(Ljava/util/Collection;)V",
        "Landroidx/lifecycle/C;",
        "owner",
        "refreshForUpsellBanner",
        "(Landroidx/lifecycle/C;)V",
        "reload",
        "(Z)V",
        "notifyRecommendationsUpdated",
        "forceRefresh",
        "loadUserSocialProfile",
        "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "canLoadContent",
        "()Z",
        "onSocialOnboardingStatusChanged",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "LNj/r0;",
        "socialJob",
        "LNj/r0;",
        "Lw9/a;",
        "mMediaApi$delegate",
        "Lai/k;",
        "getMMediaApi",
        "()Lw9/a;",
        "mMediaApi",
        "Landroidx/lifecycle/MediatorLiveData;",
        "mRecommendationsResult$delegate",
        "getMRecommendationsResult",
        "()Landroidx/lifecycle/MediatorLiveData;",
        "mRecommendationsResult",
        "",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "mRecommendationsSources",
        "Ljava/util/Set;",
        "mUserProfileResult$delegate",
        "getMUserProfileResult",
        "mUserProfileResult",
        "Landroidx/lifecycle/MutableLiveData;",
        "mInflectionPtsResult$delegate",
        "getMInflectionPtsResult",
        "()Landroidx/lifecycle/MutableLiveData;",
        "mInflectionPtsResult",
        "mUpsellBannerResult$delegate",
        "getMUpsellBannerResult",
        "mUpsellBannerResult",
        "Lai/k;",
        "LAh/a;",
        "mCompDisposableDelegate",
        "Landroid/os/Bundle;",
        "mEpoxyBundle$delegate",
        "getMEpoxyBundle",
        "()Landroid/os/Bundle;",
        "mEpoxyBundle",
        "",
        "Lkotlin/Pair;",
        "",
        "",
        "",
        "localMLArtworkURLCache",
        "Ljava/util/Map;",
        "getLocalMLArtworkURLCache",
        "()Ljava/util/Map;",
        "getMCompDisposable",
        "()LAh/a;",
        "getMCompDisposable$delegate",
        "(Lcom/apple/android/music/listennow/ListenNowViewModel;)Ljava/lang/Object;",
        "mCompDisposable",
        "Companion",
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

.field public static final Companion:Lcom/apple/android/music/listennow/ListenNowViewModel$b;

.field private static final TAG:Ljava/lang/String; = "ListenNowViewModel"


# instance fields
.field private final localMLArtworkURLCache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Long;",
            ">;[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final mCompDisposableDelegate:Lai/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lai/k<",
            "LAh/a;",
            ">;"
        }
    .end annotation
.end field

.field private final mEpoxyBundle$delegate:Lai/k;

.field private final mInflectionPtsResult$delegate:Lai/k;

.field private final mMediaApi$delegate:Lai/k;

.field private final mRecommendationsResult$delegate:Lai/k;

.field private final mRecommendationsSources:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;>;"
        }
    .end annotation
.end field

.field private final mUpsellBannerResult$delegate:Lai/k;

.field private final mUserProfileResult$delegate:Lai/k;

.field private socialJob:LNj/r0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowViewModel$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/listennow/ListenNowViewModel;->Companion:Lcom/apple/android/music/listennow/ListenNowViewModel$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 3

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
    new-instance p1, Lcom/apple/android/music/u;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-direct {p1, v0}, Lcom/apple/android/music/u;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mMediaApi$delegate:Lai/k;

    .line 20
    .line 21
    new-instance p1, LF7/k;

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    invoke-direct {p1, v0}, LF7/k;-><init>(I)V

    .line 25
    .line 26
    .line 27
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mRecommendationsResult$delegate:Lai/k;

    .line 32
    .line 33
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 34
    .line 35
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mRecommendationsSources:Ljava/util/Set;

    .line 39
    .line 40
    new-instance p1, LF7/l;

    .line 41
    .line 42
    const/4 v0, 0x7

    .line 43
    invoke-direct {p1, p0, v0}, LF7/l;-><init>(Ljava/lang/Object;I)V

    .line 44
    .line 45
    .line 46
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mUserProfileResult$delegate:Lai/k;

    .line 51
    .line 52
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/x;

    .line 53
    .line 54
    const/4 v0, 0x1

    .line 55
    invoke-direct {p1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/x;-><init>(I)V

    .line 56
    .line 57
    .line 58
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mInflectionPtsResult$delegate:Lai/k;

    .line 63
    .line 64
    new-instance p1, LK/V0;

    .line 65
    .line 66
    const/4 v0, 0x2

    .line 67
    invoke-direct {p1, v0}, LK/V0;-><init>(I)V

    .line 68
    .line 69
    .line 70
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mUpsellBannerResult$delegate:Lai/k;

    .line 75
    .line 76
    new-instance p1, LUa/Q;

    .line 77
    .line 78
    const/4 v0, 0x2

    .line 79
    invoke-direct {p1, v0}, LUa/Q;-><init>(I)V

    .line 80
    .line 81
    .line 82
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mCompDisposableDelegate:Lai/k;

    .line 87
    .line 88
    new-instance p1, LUa/S;

    .line 89
    .line 90
    const/4 v0, 0x4

    .line 91
    invoke-direct {p1, v0}, LUa/S;-><init>(I)V

    .line 92
    .line 93
    .line 94
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mEpoxyBundle$delegate:Lai/k;

    .line 99
    .line 100
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 101
    .line 102
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 103
    .line 104
    .line 105
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->localMLArtworkURLCache:Ljava/util/Map;

    .line 106
    .line 107
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowViewModel$a;

    .line 112
    .line 113
    const/4 v1, 0x0

    .line 114
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/listennow/ListenNowViewModel$a;-><init>(Lcom/apple/android/music/listennow/ListenNowViewModel;Lkotlin/coroutines/Continuation;)V

    .line 115
    .line 116
    .line 117
    const/4 v2, 0x3

    .line 118
    invoke-static {p1, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->socialJob:LNj/r0;

    .line 123
    .line 124
    return-void
.end method

.method public static synthetic a()Landroidx/lifecycle/MediatorLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowViewModel;->mRecommendationsResult_delegate$lambda$1()Landroidx/lifecycle/MediatorLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$canLoadContent(Lcom/apple/android/music/listennow/ListenNowViewModel;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->canLoadContent()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$getMInflectionPtsResult(Lcom/apple/android/music/listennow/ListenNowViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMInflectionPtsResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMMediaApi(Lcom/apple/android/music/listennow/ListenNowViewModel;)Lw9/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMMediaApi()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMRecommendationsResult(Lcom/apple/android/music/listennow/ListenNowViewModel;)Landroidx/lifecycle/MediatorLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMRecommendationsResult()Landroidx/lifecycle/MediatorLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMRecommendationsSources$p(Lcom/apple/android/music/listennow/ListenNowViewModel;)Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mRecommendationsSources:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/listennow/ListenNowViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$loadUserSocialProfile(Lcom/apple/android/music/listennow/ListenNowViewModel;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowViewModel;->loadUserSocialProfile(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$onSocialOnboardingStatusChanged(Lcom/apple/android/music/listennow/ListenNowViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->onSocialOnboardingStatusChanged(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b()Landroid/os/Bundle;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowViewModel;->mEpoxyBundle_delegate$lambda$7()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic c()LAh/a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowViewModel;->mCompDisposableDelegate$lambda$6()LAh/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final canLoadContent()Z
    .locals 2

    .line 1
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getUseCellularData(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lgc/d;->g()Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    if-eqz p0, :cond_1

    .line 46
    .line 47
    :cond_0
    const/4 p0, 0x1

    .line 48
    return p0

    .line 49
    :cond_1
    const/4 p0, 0x0

    .line 50
    return p0
.end method

.method public static synthetic d(Lcom/apple/android/music/listennow/ListenNowViewModel;)Landroidx/lifecycle/H;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->mUserProfileResult_delegate$lambda$3(Lcom/apple/android/music/listennow/ListenNowViewModel;)Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e()Lw9/a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowViewModel;->mMediaApi_delegate$lambda$0()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic f()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowViewModel;->mInflectionPtsResult_delegate$lambda$4()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic g(Lcom/apple/android/music/listennow/ListenNowViewModel;)LAh/b;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->refreshForUpsellBanner$lambda$14(Lcom/apple/android/music/listennow/ListenNowViewModel;)LAh/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getMCompDisposable()LAh/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mCompDisposableDelegate:Lai/k;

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

.method private static getMCompDisposable$delegate(Lcom/apple/android/music/listennow/ListenNowViewModel;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mCompDisposableDelegate:Lai/k;

    .line 2
    .line 3
    return-object p0
.end method

.method private final getMEpoxyBundle()Landroid/os/Bundle;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mEpoxyBundle$delegate:Lai/k;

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

.method private final getMInflectionPtsResult()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mInflectionPtsResult$delegate:Lai/k;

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

.method private final getMMediaApi()Lw9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mMediaApi$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/a;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getMRecommendationsResult()Landroidx/lifecycle/MediatorLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MediatorLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mRecommendationsResult$delegate:Lai/k;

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

.method private final getMUpsellBannerResult()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "LR7/a<",
            "Lcom/apple/android/music/common/w0;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mUpsellBannerResult$delegate:Lai/k;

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

.method private final getMUserProfileResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mUserProfileResult$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/lifecycle/H;

    .line 8
    .line 9
    return-object p0
.end method

.method public static synthetic h()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowViewModel;->mUpsellBannerResult_delegate$lambda$5()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final loadUserSocialProfile(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/listennow/ListenNowViewModel$f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/listennow/ListenNowViewModel$f;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$f;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$f;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowViewModel$f;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/listennow/ListenNowViewModel$f;-><init>(Lcom/apple/android/music/listennow/ListenNowViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$f;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$f;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-boolean p1, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$f;->b:Z

    .line 37
    .line 38
    iget-object p0, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$f;->a:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 39
    .line 40
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :try_start_1
    iput-object p0, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$f;->a:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 56
    .line 57
    iput-boolean p1, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$f;->b:Z

    .line 58
    .line 59
    iput v3, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$f;->e:I

    .line 60
    .line 61
    invoke-static {v0}, Lja/T0;->g(Lgi/c;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    if-ne p2, v1, :cond_3

    .line 66
    .line 67
    return-object v1

    .line 68
    :cond_3
    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result p2
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 74
    if-nez p2, :cond_4

    .line 75
    .line 76
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object p0

    .line 79
    :cond_4
    sget-object p2, LNj/D$a;->a:LNj/D$a;

    .line 80
    .line 81
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowViewModel$e;

    .line 82
    .line 83
    invoke-direct {v0, p2}, Lei/a;-><init>(Lei/e$b;)V

    .line 84
    .line 85
    .line 86
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 91
    .line 92
    sget-object p2, LXj/b;->b:LXj/b;

    .line 93
    .line 94
    invoke-virtual {p2, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowViewModel$g;

    .line 99
    .line 100
    const/4 v1, 0x0

    .line 101
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/listennow/ListenNowViewModel$g;-><init>(ZLkotlin/coroutines/Continuation;)V

    .line 102
    .line 103
    .line 104
    const/4 p1, 0x2

    .line 105
    invoke-static {p0, p2, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 106
    .line 107
    .line 108
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    .line 110
    return-object p0

    .line 111
    :catch_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    .line 113
    return-object p0
.end method

.method public static synthetic loadUserSocialProfile$default(Lcom/apple/android/music/listennow/ListenNowViewModel;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowViewModel;->loadUserSocialProfile(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final mCompDisposableDelegate$lambda$6()LAh/a;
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

.method private static final mEpoxyBundle_delegate$lambda$7()Landroid/os/Bundle;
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

.method private static final mInflectionPtsResult_delegate$lambda$4()Landroidx/lifecycle/MutableLiveData;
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

.method private static final mMediaApi_delegate$lambda$0()Lw9/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private static final mRecommendationsResult_delegate$lambda$1()Landroidx/lifecycle/MediatorLiveData;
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

.method private static final mUpsellBannerResult_delegate$lambda$5()Landroidx/lifecycle/MutableLiveData;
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

.method private static final mUserProfileResult_delegate$lambda$3(Lcom/apple/android/music/listennow/ListenNowViewModel;)Landroidx/lifecycle/H;
    .locals 4

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/listennow/ListenNowViewModel$j;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/listennow/ListenNowViewModel$j;-><init>(Lcom/apple/android/music/listennow/ListenNowViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 v3, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    sget-object v0, LXa/q;->a:LXa/q;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    sget-object v0, LXa/q;->e:LQj/l0;

    .line 21
    .line 22
    new-instance v1, Lcom/apple/android/music/listennow/ListenNowViewModel$k;

    .line 23
    .line 24
    invoke-direct {v1, v0}, Lcom/apple/android/music/listennow/ListenNowViewModel$k;-><init>(LQj/x0;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    const/4 v0, 0x2

    .line 32
    iget-object p0, p0, Lu3/a;->a:Lei/e;

    .line 33
    .line 34
    invoke-static {v1, p0, v0}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method

.method private final onSocialOnboardingStatusChanged(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/listennow/ListenNowViewModel$l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/listennow/ListenNowViewModel$l;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$l;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$l;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowViewModel$l;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/listennow/ListenNowViewModel$l;-><init>(Lcom/apple/android/music/listennow/ListenNowViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$l;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$l;->d:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$l;->a:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 52
    .line 53
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :try_start_1
    iput-object p0, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$l;->a:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 61
    .line 62
    iput v4, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$l;->d:I

    .line 63
    .line 64
    invoke-static {v0}, Lja/T0;->g(Lgi/c;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-ne p1, v1, :cond_4

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_4
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 72
    .line 73
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 74
    .line 75
    .line 76
    move-result p1
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 77
    const/4 v2, 0x0

    .line 78
    if-eqz p1, :cond_6

    .line 79
    .line 80
    iput-object v2, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$l;->a:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 81
    .line 82
    iput v3, v0, Lcom/apple/android/music/listennow/ListenNowViewModel$l;->d:I

    .line 83
    .line 84
    invoke-direct {p0, v4, v0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->loadUserSocialProfile(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    if-ne p0, v1, :cond_5

    .line 89
    .line 90
    :goto_2
    return-object v1

    .line 91
    :cond_5
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0

    .line 94
    :cond_6
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMUserProfileResult()Landroidx/lifecycle/H;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 103
    .line 104
    if-eqz p0, :cond_7

    .line 105
    .line 106
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 107
    .line 108
    move-object v2, p0

    .line 109
    check-cast v2, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 110
    .line 111
    :cond_7
    if-eqz v2, :cond_8

    .line 112
    .line 113
    sget-object p0, LXa/q;->a:LXa/q;

    .line 114
    .line 115
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    sput-boolean v4, LXa/q;->g:Z

    .line 119
    .line 120
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0

    .line 123
    :catch_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    .line 125
    return-object p0
.end method

.method private static final refreshForUpsellBanner$lambda$14(Lcom/apple/android/music/listennow/ListenNowViewModel;)LAh/b;
    .locals 3

    .line 1
    sget-object v0, LQ7/n;->a:LQ7/n$a;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMUpsellBannerResult()Landroidx/lifecycle/MutableLiveData;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Lcom/apple/android/music/common/T0;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v1, v1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v1, LR7/a;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x0

    .line 21
    :goto_0
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 22
    .line 23
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    invoke-static {v1, v2}, LQ7/n$a;->a(LR7/a;Landroid/content/Context;)V

    .line 31
    .line 32
    .line 33
    sget-object v0, Lcom/apple/android/music/listennow/ListenNowFragment;->d0:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 34
    .line 35
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMUpsellBannerResult()Landroidx/lifecycle/MutableLiveData;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-static {v0, v1}, LQ7/n$a;->d(Lcom/apple/android/music/model/notifications/BannerTargetLocation;Landroidx/lifecycle/MutableLiveData;)LAh/e;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMCompDisposable()LAh/a;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {p0, v0}, LAh/a;->c(LAh/b;)Z

    .line 48
    .line 49
    .line 50
    return-object v0
.end method


# virtual methods
.method public final getLiveEventInflectionPointsLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMInflectionPtsResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getLocalMLArtworkURLCache()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Long;",
            ">;[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->localMLArtworkURLCache:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRecommendationsLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMRecommendationsResult()Landroidx/lifecycle/MediatorLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getUpsellBannerLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "LR7/a<",
            "Lcom/apple/android/music/common/w0;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMUpsellBannerResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getUserSocialProfileLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMUserProfileResult()Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final invalidateLiveEventInflectionPoints(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "id"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMInflectionPtsResult()Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 15
    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Ljava/util/Map;

    .line 21
    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;->invalidate()V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public final loadRecommendations(Z)Landroidx/lifecycle/H;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowViewModel$c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/listennow/ListenNowViewModel$c;-><init>(Lcom/apple/android/music/listennow/ListenNowViewModel;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    new-instance v2, Lcom/apple/android/music/listennow/ListenNowViewModel$d;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v2, p0, p1, v3}, Lcom/apple/android/music/listennow/ListenNowViewModel$d;-><init>(Lcom/apple/android/music/listennow/ListenNowViewModel;ZLkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x2

    .line 17
    invoke-static {v1, v0, v3, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMRecommendationsResult()Landroidx/lifecycle/MediatorLiveData;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final lookupInflectionPoints(Ljava/util/Collection;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowViewModel$h;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/apple/android/music/listennow/ListenNowViewModel$h;-><init>(Lcom/apple/android/music/listennow/ListenNowViewModel;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 16
    .line 17
    sget-object v2, LXj/b;->b:LXj/b;

    .line 18
    .line 19
    invoke-virtual {v2, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v2, Lcom/apple/android/music/listennow/ListenNowViewModel$i;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-direct {v2, p0, p1, v3}, Lcom/apple/android/music/listennow/ListenNowViewModel$i;-><init>(Lcom/apple/android/music/listennow/ListenNowViewModel;Ljava/util/Collection;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    const/4 p0, 0x2

    .line 30
    invoke-static {v1, v0, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final notifyRecommendationsUpdated()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMRecommendationsResult()Landroidx/lifecycle/MediatorLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMRecommendationsResult()Landroidx/lifecycle/MediatorLiveData;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onCleared()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mRecommendationsSources:Ljava/util/Set;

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
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMRecommendationsResult()Landroidx/lifecycle/MediatorLiveData;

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
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->mCompDisposableDelegate:Lai/k;

    .line 34
    .line 35
    invoke-interface {v0}, Lai/k;->isInitialized()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMCompDisposable()LAh/a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, LAh/a;->d()V

    .line 46
    .line 47
    .line 48
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->localMLArtworkURLCache:Ljava/util/Map;

    .line 49
    .line 50
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->socialJob:LNj/r0;

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    if-eqz v0, :cond_2

    .line 57
    .line 58
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 59
    .line 60
    .line 61
    :cond_2
    iput-object v1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel;->socialJob:LNj/r0;

    .line 62
    .line 63
    return-void
.end method

.method public final onRestoreInstanceState(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMEpoxyBundle()Landroid/os/Bundle;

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
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMEpoxyBundle()Landroid/os/Bundle;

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
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMEpoxyBundle()Landroid/os/Bundle;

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

.method public final refreshForUpsellBanner(Landroidx/lifecycle/C;)V
    .locals 4

    .line 1
    const-string v0, "owner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LF7/j;

    .line 7
    .line 8
    const/4 v1, 0x6

    .line 9
    invoke-direct {v0, p0, v1}, LF7/j;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    sget-object v1, LQ7/n;->a:LQ7/n$a;

    .line 13
    .line 14
    sget-object v2, Lcom/apple/android/music/listennow/ListenNowFragment;->d0:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 15
    .line 16
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getMUpsellBannerResult()Landroidx/lifecycle/MutableLiveData;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 25
    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p0, LR7/a;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 p0, 0x0

    .line 34
    :goto_0
    sget-object v3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 35
    .line 36
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-static {v2, p0, v0, p1, v3}, LQ7/n$a;->c(Lcom/apple/android/music/model/notifications/BannerTargetLocation;LR7/a;Loi/a;Landroidx/lifecycle/C;Landroid/content/Context;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final reload(Z)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->loadRecommendations(Z)Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Lcom/apple/android/music/listennow/ListenNowViewModel$m;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/listennow/ListenNowViewModel$m;-><init>(Lcom/apple/android/music/listennow/ListenNowViewModel;ZLkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x3

    .line 15
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 16
    .line 17
    .line 18
    return-void
.end method
