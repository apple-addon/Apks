.class public final Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u001e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010%\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0008\u0004\u0008\u0007\u0018\u0000 .2\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J9\u0010\u0010\u001a.\u0012*\u0012(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u000c\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e0\r0\u000b0\n0\t\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u00062\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u001a\u0010\u0008R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\"RG\u0010(\u001a.\u0012*\u0012(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u000c\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e0\r0\u000b0\n0$8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008%\u0010 \u001a\u0004\u0008&\u0010\'R4\u0010*\u001a\"\u0012\u0004\u0012\u00020\u000c\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e0\r0)8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010+R&\u0010-\u001a\u0014\u0012\u0004\u0012\u00020\u000c\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0,0)8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010+\u00a8\u00060"
    }
    d2 = {
        "Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "loadSocialBadgingMap",
        "()V",
        "Landroidx/lifecycle/H;",
        "Lcom/apple/android/music/common/T0;",
        "",
        "",
        "",
        "Lcom/apple/android/music/utils/t0;",
        "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        "getSocialBadgingLiveResult",
        "()Landroidx/lifecycle/H;",
        "",
        "ids",
        "lookupSocialProfiles",
        "(Ljava/util/Collection;)V",
        "",
        "forceEvictCache",
        "reload",
        "(Z)V",
        "onCleared",
        "LNj/r0;",
        "socialJob",
        "LNj/r0;",
        "Lw9/a;",
        "mMediaApi$delegate",
        "Lai/k;",
        "getMMediaApi",
        "()Lw9/a;",
        "mMediaApi",
        "Landroidx/lifecycle/MutableLiveData;",
        "mSocialBadgingResult$delegate",
        "getMSocialBadgingResult",
        "()Landroidx/lifecycle/MutableLiveData;",
        "mSocialBadgingResult",
        "",
        "mSocialBadgingMergeMap",
        "Ljava/util/Map;",
        "",
        "mProfileIdToAdamIdsBackMap",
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

.field public static final Companion:Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$b;

.field public static final SOCIAL_PROFILE_LOOKUP_LIMIT:I = 0xa

.field private static final TAG:Ljava/lang/String; = "SocialBadgingViewModel"


# instance fields
.field private final mMediaApi$delegate:Lai/k;

.field private final mProfileIdToAdamIdsBackMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private final mSocialBadgingMergeMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;"
        }
    .end annotation
.end field

.field private final mSocialBadgingResult$delegate:Lai/k;

.field private socialJob:LNj/r0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->Companion:Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 4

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
    sget-object p1, LNj/D$a;->a:LNj/D$a;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$g;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Lei/a;-><init>(Lei/e$b;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v1, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$a;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$a;-><init>(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    const/4 v3, 0x2

    .line 27
    invoke-static {p1, v0, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->socialJob:LNj/r0;

    .line 32
    .line 33
    new-instance p1, LN0/i;

    .line 34
    .line 35
    const/4 v0, 0x3

    .line 36
    invoke-direct {p1, v0}, LN0/i;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->mMediaApi$delegate:Lai/k;

    .line 44
    .line 45
    new-instance p1, LF7/f;

    .line 46
    .line 47
    const/16 v0, 0xb

    .line 48
    .line 49
    invoke-direct {p1, p0, v0}, LF7/f;-><init>(Ljava/lang/Object;I)V

    .line 50
    .line 51
    .line 52
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->mSocialBadgingResult$delegate:Lai/k;

    .line 57
    .line 58
    new-instance p1, Ljava/util/HashMap;

    .line 59
    .line 60
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-static {p1}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const-string v0, "synchronizedMap(...)"

    .line 68
    .line 69
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->mSocialBadgingMergeMap:Ljava/util/Map;

    .line 73
    .line 74
    new-instance p1, Ljava/util/HashMap;

    .line 75
    .line 76
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-static {p1}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->mProfileIdToAdamIdsBackMap:Ljava/util/Map;

    .line 87
    .line 88
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->mSocialBadgingResult_delegate$lambda$3(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMMediaApi(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Lw9/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->getMMediaApi()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMProfileIdToAdamIdsBackMap$p(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->mProfileIdToAdamIdsBackMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMSocialBadgingMergeMap$p(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->mSocialBadgingMergeMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMSocialBadgingResult(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->getMSocialBadgingResult()Landroidx/lifecycle/MutableLiveData;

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
    sget-object v0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic b()Lw9/a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->mMediaApi_delegate$lambda$1()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final getMMediaApi()Lw9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->mMediaApi$delegate:Lai/k;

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

.method private final getMSocialBadgingResult()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->mSocialBadgingResult$delegate:Lai/k;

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

.method private final loadSocialBadgingMap()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$c;-><init>(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)V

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
    new-instance v2, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$d;-><init>(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x2

    .line 25
    invoke-static {v1, v0, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private static final mMediaApi_delegate$lambda$1()Lw9/a;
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

.method private static final mSocialBadgingResult_delegate$lambda$3(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->loadSocialBadgingMap()V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getSocialBadgingLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;>;>;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->getMSocialBadgingResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final lookupSocialProfiles(Ljava/util/Collection;)V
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
    new-instance v0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$e;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$e;-><init>(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)V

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
    new-instance v2, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$f;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-direct {v2, p0, p1, v3}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$f;-><init>(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;Ljava/util/Collection;Lkotlin/coroutines/Continuation;)V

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

.method public onCleared()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->socialJob:LNj/r0;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->socialJob:LNj/r0;

    .line 13
    .line 14
    return-void
.end method

.method public final reload(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->loadSocialBadgingMap()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
