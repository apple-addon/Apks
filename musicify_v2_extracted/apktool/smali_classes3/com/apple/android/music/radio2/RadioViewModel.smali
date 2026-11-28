.class public final Lcom/apple/android/music/radio2/RadioViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/radio2/RadioViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0018\u0008\u0007\u0018\u0000 z2\u00020\u0001:\u0001{B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J!\u0010\r\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000b0\n0\t\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000f\u0010\u0008J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J/\u0010\u0018\u001a\u001a\u0012\u0006\u0008\u0001\u0012\u00020\u0016\u0018\u00010\u0015j\u000c\u0012\u0006\u0008\u0001\u0012\u00020\u0016\u0018\u0001`\u00172\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00062\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0004\u0008\u001e\u0010\u001dJ\u0015\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0008\u0010#\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010\'\u001a\u00020\u00062\u0008\u0010&\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\'\u0010%J\r\u0010(\u001a\u00020\u0010\u00a2\u0006\u0004\u0008(\u0010)J\u001f\u0010+\u001a\u00020\u00062\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008+\u0010,JE\u00105\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-2\u000c\u00100\u001a\u0008\u0012\u0004\u0012\u00020-0/2\u001e\u00104\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00120201H\u0002\u00a2\u0006\u0004\u00085\u00106J\u000f\u00107\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u00087\u0010\u0008R\u001b\u0010=\u001a\u0002088BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008?\u0010:\u001a\u0004\u0008@\u0010AR!\u0010E\u001a\u0008\u0012\u0004\u0012\u00020\u00100\t8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008C\u0010:\u001a\u0004\u0008D\u0010\u000eR\u001b\u0010J\u001a\u00020F8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008G\u0010:\u001a\u0004\u0008H\u0010IR,\u0010K\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u001202018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008K\u0010LR(\u0010N\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000b0\n0M8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010OR/\u0010T\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000b0\n0P8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008Q\u0010:\u001a\u0004\u0008R\u0010SR/\u0010W\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020-\u0018\u00010/0\n0P8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008U\u0010:\u001a\u0004\u0008V\u0010SR/\u0010\\\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020Y\u0018\u00010X0\n0P8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008Z\u0010:\u001a\u0004\u0008[\u0010SR\u001a\u0010^\u001a\u0008\u0012\u0004\u0012\u00020]0P8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008^\u0010_R\"\u0010`\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010-0\n0P8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008`\u0010_R\u001a\u0010c\u001a\u0008\u0012\u0004\u0012\u00020b0a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008c\u0010:R$\u0010e\u001a\u0004\u0018\u00010d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008e\u0010f\u001a\u0004\u0008g\u0010h\"\u0004\u0008i\u0010jR%\u0010l\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000b0\n0\t8F\u00a2\u0006\u0006\u001a\u0004\u0008k\u0010\u000eR%\u0010n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020-\u0018\u00010/0\n0\t8F\u00a2\u0006\u0006\u001a\u0004\u0008m\u0010\u000eR%\u0010p\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020Y\u0018\u00010X0\n0\t8F\u00a2\u0006\u0006\u001a\u0004\u0008o\u0010\u000eR\u001f\u0010r\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010-0\n0P8F\u00a2\u0006\u0006\u001a\u0004\u0008q\u0010SR\u0017\u0010t\u001a\u0008\u0012\u0004\u0012\u00020]0\t8F\u00a2\u0006\u0006\u001a\u0004\u0008s\u0010\u000eR\u001b\u0010y\u001a\u00020b8BX\u0082\u0084\u0002\u00a2\u0006\u000c\u001a\u0004\u0008u\u0010v*\u0004\u0008w\u0010x\u00a8\u0006|"
    }
    d2 = {
        "Lcom/apple/android/music/radio2/RadioViewModel;",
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
        "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
        "loadRadioGroupings",
        "()Landroidx/lifecycle/H;",
        "fetchRadioRecentlyPlayed",
        "",
        "stationId",
        "Lcom/apple/android/music/mediaapi/models/StationEvent;",
        "getCurrentlyPlayingShow",
        "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/StationEvent;",
        "Ljava/util/ArrayList;",
        "Lcom/apple/android/music/model/RadioShow;",
        "Lkotlin/collections/ArrayList;",
        "getUpcomingShows",
        "(Ljava/lang/String;)Ljava/util/ArrayList;",
        "Lcom/apple/android/music/radio2/RadioEpoxyController;",
        "epoxyCtrl",
        "onSaveInstanceState",
        "(Lcom/apple/android/music/radio2/RadioEpoxyController;)V",
        "onRestoreInstanceState",
        "Landroidx/lifecycle/C;",
        "owner",
        "refreshForBanner",
        "(Landroidx/lifecycle/C;)V",
        "url",
        "getPersonalStationItem",
        "(Ljava/lang/String;)V",
        "genreStationUrl",
        "getGenreStationId",
        "getMediaApiDefaultDomain",
        "()Ljava/lang/String;",
        "groupings",
        "buildMultiplyRadioShowsMap",
        "(Ljava/util/List;)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "station",
        "",
        "eventsArray",
        "",
        "Lcom/apple/android/music/utils/z0;",
        "",
        "stationIdToShowsMap",
        "populateShowsForStation",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)V",
        "purgeSubscriptionUpsell",
        "Lcom/apple/android/music/common/Q0;",
        "mStateInterpreter$delegate",
        "Lai/k;",
        "getMStateInterpreter",
        "()Lcom/apple/android/music/common/Q0;",
        "mStateInterpreter",
        "Lw9/a;",
        "mMediaApi$delegate",
        "getMMediaApi",
        "()Lw9/a;",
        "mMediaApi",
        "mCipEligibleLiveData$delegate",
        "getMCipEligibleLiveData",
        "mCipEligibleLiveData",
        "Landroid/os/Bundle;",
        "mEpoxyBundle$delegate",
        "getMEpoxyBundle",
        "()Landroid/os/Bundle;",
        "mEpoxyBundle",
        "mMultiplyStationIdToShowsMap",
        "Ljava/util/Map;",
        "Landroidx/lifecycle/K;",
        "mInternalGroupingsObs",
        "Landroidx/lifecycle/K;",
        "Landroidx/lifecycle/MutableLiveData;",
        "mInternalGroupingsLiveResult$delegate",
        "getMInternalGroupingsLiveResult",
        "()Landroidx/lifecycle/MutableLiveData;",
        "mInternalGroupingsLiveResult",
        "mInternalRecentsLiveResult$delegate",
        "getMInternalRecentsLiveResult",
        "mInternalRecentsLiveResult",
        "LR7/a;",
        "Lcom/apple/android/music/common/w0;",
        "mInternalBannerResult$delegate",
        "getMInternalBannerResult",
        "mInternalBannerResult",
        "LX8/o0;",
        "mInternalPageIdResult",
        "Landroidx/lifecycle/MutableLiveData;",
        "mInternalGenreStationItemResult",
        "Lai/k;",
        "LAh/a;",
        "mCompDisposableDelegate",
        "Ljava/util/Date;",
        "nextLiveRadioUpdateTime",
        "Ljava/util/Date;",
        "getNextLiveRadioUpdateTime",
        "()Ljava/util/Date;",
        "setNextLiveRadioUpdateTime",
        "(Ljava/util/Date;)V",
        "getRadioGroupingsLiveResult",
        "radioGroupingsLiveResult",
        "getRadioRecentsLiveResult",
        "radioRecentsLiveResult",
        "getBannerLiveResult",
        "bannerLiveResult",
        "getPersonalGenreStationItemResult",
        "personalGenreStationItemResult",
        "getPageIdResult",
        "pageIdResult",
        "getMCompDisposable",
        "()LAh/a;",
        "getMCompDisposable$delegate",
        "(Lcom/apple/android/music/radio2/RadioViewModel;)Ljava/lang/Object;",
        "mCompDisposable",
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

.field public static final Companion:Lcom/apple/android/music/radio2/RadioViewModel$a;

.field private static final DEBUG:Z = false

.field private static final MAX_FUTURE_SHOWS_RETURNED:I = 0xc

.field private static final TAG:Ljava/lang/String; = "RadioViewModel"


# instance fields
.field private final mCipEligibleLiveData$delegate:Lai/k;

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

.field private final mInternalBannerResult$delegate:Lai/k;

.field private final mInternalGenreStationItemResult:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private final mInternalGroupingsLiveResult$delegate:Lai/k;

.field private final mInternalGroupingsObs:Landroidx/lifecycle/K;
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

.field private final mInternalPageIdResult:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "LX8/o0;",
            ">;"
        }
    .end annotation
.end field

.field private final mInternalRecentsLiveResult$delegate:Lai/k;

.field private final mMediaApi$delegate:Lai/k;

.field private final mMultiplyStationIdToShowsMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/utils/z0<",
            "Ljava/lang/Long;",
            "Lcom/apple/android/music/mediaapi/models/StationEvent;",
            ">;>;"
        }
    .end annotation
.end field

.field private final mStateInterpreter$delegate:Lai/k;

.field private nextLiveRadioUpdateTime:Ljava/util/Date;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/radio2/RadioViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/radio2/RadioViewModel;->Companion:Lcom/apple/android/music/radio2/RadioViewModel$a;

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
    new-instance p1, LSa/f;

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    invoke-direct {p1, v0}, LSa/f;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mStateInterpreter$delegate:Lai/k;

    .line 20
    .line 21
    new-instance p1, LCk/p;

    .line 22
    .line 23
    const/4 v0, 0x5

    .line 24
    invoke-direct {p1, v0}, LCk/p;-><init>(I)V

    .line 25
    .line 26
    .line 27
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mMediaApi$delegate:Lai/k;

    .line 32
    .line 33
    new-instance p1, LSa/g;

    .line 34
    .line 35
    const/4 v0, 0x3

    .line 36
    invoke-direct {p1, v0}, LSa/g;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mCipEligibleLiveData$delegate:Lai/k;

    .line 44
    .line 45
    new-instance p1, LSa/h;

    .line 46
    .line 47
    const/4 v0, 0x4

    .line 48
    invoke-direct {p1, v0}, LSa/h;-><init>(I)V

    .line 49
    .line 50
    .line 51
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mEpoxyBundle$delegate:Lai/k;

    .line 56
    .line 57
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 58
    .line 59
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mMultiplyStationIdToShowsMap:Ljava/util/Map;

    .line 63
    .line 64
    new-instance p1, Lcom/apple/android/music/radio2/y;

    .line 65
    .line 66
    invoke-direct {p1, p0}, Lcom/apple/android/music/radio2/y;-><init>(Lcom/apple/android/music/radio2/RadioViewModel;)V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mInternalGroupingsObs:Landroidx/lifecycle/K;

    .line 70
    .line 71
    new-instance p1, LBa/J;

    .line 72
    .line 73
    const/4 v0, 0x6

    .line 74
    invoke-direct {p1, p0, v0}, LBa/J;-><init>(Ljava/lang/Object;I)V

    .line 75
    .line 76
    .line 77
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mInternalGroupingsLiveResult$delegate:Lai/k;

    .line 82
    .line 83
    new-instance p1, LBa/K;

    .line 84
    .line 85
    const/4 v0, 0x4

    .line 86
    invoke-direct {p1, p0, v0}, LBa/K;-><init>(Ljava/lang/Object;I)V

    .line 87
    .line 88
    .line 89
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mInternalRecentsLiveResult$delegate:Lai/k;

    .line 94
    .line 95
    new-instance p1, LG5/h;

    .line 96
    .line 97
    const/4 v0, 0x4

    .line 98
    invoke-direct {p1, v0}, LG5/h;-><init>(I)V

    .line 99
    .line 100
    .line 101
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mInternalBannerResult$delegate:Lai/k;

    .line 106
    .line 107
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 108
    .line 109
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 110
    .line 111
    .line 112
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mInternalPageIdResult:Landroidx/lifecycle/MutableLiveData;

    .line 113
    .line 114
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 115
    .line 116
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 117
    .line 118
    .line 119
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mInternalGenreStationItemResult:Landroidx/lifecycle/MutableLiveData;

    .line 120
    .line 121
    new-instance p1, LSa/d;

    .line 122
    .line 123
    const/4 v0, 0x4

    .line 124
    invoke-direct {p1, v0}, LSa/d;-><init>(I)V

    .line 125
    .line 126
    .line 127
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mCompDisposableDelegate:Lai/k;

    .line 132
    .line 133
    return-void
.end method

.method public static synthetic a()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/radio2/RadioViewModel;->mInternalBannerResult_delegate$lambda$9()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$getMInternalGroupingsLiveResult(Lcom/apple/android/music/radio2/RadioViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMInternalGroupingsLiveResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMInternalPageIdResult$p(Lcom/apple/android/music/radio2/RadioViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mInternalPageIdResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMInternalRecentsLiveResult(Lcom/apple/android/music/radio2/RadioViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMInternalRecentsLiveResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMMediaApi(Lcom/apple/android/music/radio2/RadioViewModel;)Lw9/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMMediaApi()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMStateInterpreter(Lcom/apple/android/music/radio2/RadioViewModel;)Lcom/apple/android/music/common/Q0;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMStateInterpreter()Lcom/apple/android/music/common/Q0;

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
    sget-object v0, Lcom/apple/android/music/radio2/RadioViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic b(Lcom/apple/android/music/radio2/RadioViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->mInternalGroupingsLiveResult_delegate$lambda$6(Lcom/apple/android/music/radio2/RadioViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final buildMultiplyRadioShowsMap(Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_4

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const/16 v2, 0x1e8

    .line 30
    .line 31
    if-ne v1, v2, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    const/16 v2, 0x13c

    .line 45
    .line 46
    if-ne v1, v2, :cond_0

    .line 47
    .line 48
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-eqz p1, :cond_4

    .line 53
    .line 54
    const-string v0, "children"

    .line 55
    .line 56
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 61
    .line 62
    if-eqz p1, :cond_4

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-eqz p1, :cond_4

    .line 69
    .line 70
    array-length v0, p1

    .line 71
    const/4 v1, 0x0

    .line 72
    :goto_1
    if-ge v1, v0, :cond_4

    .line 73
    .line 74
    aget-object v2, p1, v1

    .line 75
    .line 76
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    if-eqz v3, :cond_2

    .line 81
    .line 82
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    const/16 v4, 0x1e9

    .line 87
    .line 88
    if-ne v3, v4, :cond_2

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_2
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    if-eqz v3, :cond_3

    .line 96
    .line 97
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    const/16 v4, 0x17f

    .line 102
    .line 103
    if-ne v3, v4, :cond_3

    .line 104
    .line 105
    :goto_2
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    if-eqz v2, :cond_3

    .line 110
    .line 111
    const-string v3, "contents"

    .line 112
    .line 113
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 118
    .line 119
    if-eqz v2, :cond_3

    .line 120
    .line 121
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    if-eqz v2, :cond_3

    .line 126
    .line 127
    invoke-static {v2}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 132
    .line 133
    if-eqz v2, :cond_3

    .line 134
    .line 135
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    if-eqz v3, :cond_3

    .line 140
    .line 141
    const-string v4, "events"

    .line 142
    .line 143
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 148
    .line 149
    if-eqz v3, :cond_3

    .line 150
    .line 151
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    if-eqz v3, :cond_3

    .line 156
    .line 157
    iget-object v4, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mMultiplyStationIdToShowsMap:Ljava/util/Map;

    .line 158
    .line 159
    invoke-direct {p0, v2, v3, v4}, Lcom/apple/android/music/radio2/RadioViewModel;->populateShowsForStation(Lcom/apple/android/music/mediaapi/models/MediaEntity;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)V

    .line 160
    .line 161
    .line 162
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_4
    return-void
.end method

.method public static synthetic c()LAh/a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/radio2/RadioViewModel;->mCompDisposableDelegate$lambda$10()LAh/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic d(Lcom/apple/android/music/radio2/RadioViewModel;)LAh/b;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->refreshForBanner$lambda$30(Lcom/apple/android/music/radio2/RadioViewModel;)LAh/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lcom/apple/android/music/radio2/RadioViewModel;Lcom/apple/android/music/common/T0;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/radio2/RadioViewModel;->mInternalGroupingsObs$lambda$4(Lcom/apple/android/music/radio2/RadioViewModel;Lcom/apple/android/music/common/T0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f()Landroidx/lifecycle/H;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/radio2/RadioViewModel;->mCipEligibleLiveData_delegate$lambda$2()Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic g()Lw9/a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/radio2/RadioViewModel;->mMediaApi_delegate$lambda$1()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final getMCipEligibleLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mCipEligibleLiveData$delegate:Lai/k;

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

.method private final getMCompDisposable()LAh/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mCompDisposableDelegate:Lai/k;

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

.method private static getMCompDisposable$delegate(Lcom/apple/android/music/radio2/RadioViewModel;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mCompDisposableDelegate:Lai/k;

    .line 2
    .line 3
    return-object p0
.end method

.method private final getMEpoxyBundle()Landroid/os/Bundle;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mEpoxyBundle$delegate:Lai/k;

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

.method private final getMInternalBannerResult()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mInternalBannerResult$delegate:Lai/k;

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

.method private final getMInternalGroupingsLiveResult()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mInternalGroupingsLiveResult$delegate:Lai/k;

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

.method private final getMInternalRecentsLiveResult()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mInternalRecentsLiveResult$delegate:Lai/k;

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
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mMediaApi$delegate:Lai/k;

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

.method private final getMStateInterpreter()Lcom/apple/android/music/common/Q0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mStateInterpreter$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/Q0;

    .line 8
    .line 9
    return-object p0
.end method

.method public static synthetic h()Lcom/apple/android/music/common/Q0;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/radio2/RadioViewModel;->mStateInterpreter_delegate$lambda$0()Lcom/apple/android/music/common/Q0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic i(Lcom/apple/android/music/radio2/RadioViewModel;Landroidx/lifecycle/C;Ljava/lang/String;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/radio2/RadioViewModel;->refreshForBanner$lambda$26(Lcom/apple/android/music/radio2/RadioViewModel;Landroidx/lifecycle/C;Ljava/lang/String;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j()Landroid/os/Bundle;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/radio2/RadioViewModel;->mEpoxyBundle_delegate$lambda$3()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic k(Lcom/apple/android/music/radio2/RadioViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->mInternalRecentsLiveResult_delegate$lambda$8(Lcom/apple/android/music/radio2/RadioViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final mCipEligibleLiveData_delegate$lambda$2()Landroidx/lifecycle/H;
    .locals 3

    .line 1
    sget-object v0, Lja/a1;->a:Lja/a1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/a1;->a()LQj/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x3

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {v0, v2, v1}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method private static final mCompDisposableDelegate$lambda$10()LAh/a;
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

.method private static final mEpoxyBundle_delegate$lambda$3()Landroid/os/Bundle;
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

.method private static final mInternalBannerResult_delegate$lambda$9()Landroidx/lifecycle/MutableLiveData;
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

.method private static final mInternalGroupingsLiveResult_delegate$lambda$6(Lcom/apple/android/music/radio2/RadioViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mInternalGroupingsObs:Landroidx/lifecycle/K;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroidx/lifecycle/H;->observeForever(Landroidx/lifecycle/K;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method private static final mInternalGroupingsObs$lambda$4(Lcom/apple/android/music/radio2/RadioViewModel;Lcom/apple/android/music/common/T0;)V
    .locals 2

    .line 1
    const-string v0, "groupingsResult"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 7
    .line 8
    iget-object v1, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 9
    .line 10
    if-ne v1, v0, :cond_0

    .line 11
    .line 12
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p1, Ljava/util/List;

    .line 15
    .line 16
    invoke-direct {p0, p1}, Lcom/apple/android/music/radio2/RadioViewModel;->buildMultiplyRadioShowsMap(Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method private static final mInternalRecentsLiveResult_delegate$lambda$8(Lcom/apple/android/music/radio2/RadioViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->fetchRadioRecentlyPlayed()V

    .line 7
    .line 8
    .line 9
    return-object v0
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

.method private static final mStateInterpreter_delegate$lambda$0()Lcom/apple/android/music/common/Q0;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/common/Q0;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method private final populateShowsForStation(Lcom/apple/android/music/mediaapi/models/MediaEntity;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/utils/z0<",
            "Ljava/lang/Long;",
            "Lcom/apple/android/music/mediaapi/models/StationEvent;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    array-length p0, p2

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    goto/16 :goto_11

    .line 5
    .line 6
    :cond_0
    array-length p0, p2

    .line 7
    const/4 v0, 0x1

    .line 8
    if-le p0, v0, :cond_1

    .line 9
    .line 10
    new-instance p0, Lcom/apple/android/music/radio2/RadioViewModel$j;

    .line 11
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-static {p2, p0}, Lla/f0;->H([Ljava/lang/Object;Ljava/util/Comparator;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    array-length p0, p2

    .line 19
    const/4 v0, 0x0

    .line 20
    move v1, v0

    .line 21
    :goto_0
    const/4 v2, -0x1

    .line 22
    if-ge v1, p0, :cond_3

    .line 23
    .line 24
    aget-object v3, p2, v1

    .line 25
    .line 26
    instance-of v3, v3, Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 27
    .line 28
    if-eqz v3, :cond_2

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_3
    move v1, v2

    .line 35
    :goto_1
    array-length p0, p2

    .line 36
    add-int/2addr p0, v2

    .line 37
    if-ltz p0, :cond_6

    .line 38
    .line 39
    :goto_2
    add-int/lit8 v3, p0, -0x1

    .line 40
    .line 41
    aget-object v4, p2, p0

    .line 42
    .line 43
    instance-of v4, v4, Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 44
    .line 45
    if-eqz v4, :cond_4

    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_4
    if-gez v3, :cond_5

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_5
    move p0, v3

    .line 52
    goto :goto_2

    .line 53
    :cond_6
    :goto_3
    move p0, v2

    .line 54
    :goto_4
    if-eq v1, v2, :cond_16

    .line 55
    .line 56
    if-eq p0, v2, :cond_16

    .line 57
    .line 58
    aget-object v2, p2, v1

    .line 59
    .line 60
    instance-of v3, v2, Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 61
    .line 62
    const/4 v4, 0x0

    .line 63
    if-eqz v3, :cond_7

    .line 64
    .line 65
    check-cast v2, Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 66
    .line 67
    goto :goto_5

    .line 68
    :cond_7
    move-object v2, v4

    .line 69
    :goto_5
    if-eqz v2, :cond_8

    .line 70
    .line 71
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getStartTime()Ljava/util/Date;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    if-eqz v2, :cond_8

    .line 76
    .line 77
    invoke-virtual {v2}, Ljava/util/Date;->getTime()J

    .line 78
    .line 79
    .line 80
    move-result-wide v2

    .line 81
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    goto :goto_6

    .line 86
    :cond_8
    move-object v2, v4

    .line 87
    :goto_6
    aget-object v1, p2, v1

    .line 88
    .line 89
    instance-of v3, v1, Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 90
    .line 91
    if-eqz v3, :cond_9

    .line 92
    .line 93
    check-cast v1, Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 94
    .line 95
    goto :goto_7

    .line 96
    :cond_9
    move-object v1, v4

    .line 97
    :goto_7
    if-eqz v1, :cond_a

    .line 98
    .line 99
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getEndTime()Ljava/util/Date;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    if-eqz v1, :cond_a

    .line 104
    .line 105
    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    .line 106
    .line 107
    .line 108
    move-result-wide v5

    .line 109
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    goto :goto_8

    .line 114
    :cond_a
    move-object v1, v4

    .line 115
    :goto_8
    aget-object v3, p2, p0

    .line 116
    .line 117
    instance-of v5, v3, Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 118
    .line 119
    if-eqz v5, :cond_b

    .line 120
    .line 121
    check-cast v3, Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 122
    .line 123
    goto :goto_9

    .line 124
    :cond_b
    move-object v3, v4

    .line 125
    :goto_9
    if-eqz v3, :cond_c

    .line 126
    .line 127
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getStartTime()Ljava/util/Date;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    if-eqz v3, :cond_c

    .line 132
    .line 133
    invoke-virtual {v3}, Ljava/util/Date;->getTime()J

    .line 134
    .line 135
    .line 136
    move-result-wide v5

    .line 137
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    goto :goto_a

    .line 142
    :cond_c
    move-object v3, v4

    .line 143
    :goto_a
    aget-object p0, p2, p0

    .line 144
    .line 145
    instance-of v5, p0, Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 146
    .line 147
    if-eqz v5, :cond_d

    .line 148
    .line 149
    check-cast p0, Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 150
    .line 151
    goto :goto_b

    .line 152
    :cond_d
    move-object p0, v4

    .line 153
    :goto_b
    if-eqz p0, :cond_e

    .line 154
    .line 155
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getEndTime()Ljava/util/Date;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    if-eqz p0, :cond_e

    .line 160
    .line 161
    invoke-virtual {p0}, Ljava/util/Date;->getTime()J

    .line 162
    .line 163
    .line 164
    move-result-wide v5

    .line 165
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    goto :goto_c

    .line 170
    :cond_e
    move-object p0, v4

    .line 171
    :goto_c
    if-eqz v2, :cond_14

    .line 172
    .line 173
    if-eqz v1, :cond_14

    .line 174
    .line 175
    if-eqz v3, :cond_14

    .line 176
    .line 177
    if-eqz p0, :cond_14

    .line 178
    .line 179
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    invoke-interface {p3, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    check-cast v5, Lcom/apple/android/music/utils/z0;

    .line 188
    .line 189
    if-eqz v5, :cond_11

    .line 190
    .line 191
    iget-object v5, v5, Lcom/apple/android/music/utils/z0;->a:Ljava/util/TreeMap;

    .line 192
    .line 193
    invoke-virtual {v5}, Ljava/util/TreeMap;->firstEntry()Ljava/util/Map$Entry;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    if-eqz v5, :cond_f

    .line 198
    .line 199
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v6

    .line 203
    check-cast v6, Ljava/lang/Comparable;

    .line 204
    .line 205
    goto :goto_d

    .line 206
    :cond_f
    move-object v6, v4

    .line 207
    :goto_d
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v6

    .line 211
    if-eqz v6, :cond_11

    .line 212
    .line 213
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v5

    .line 217
    check-cast v5, Lcom/apple/android/music/utils/z0$b;

    .line 218
    .line 219
    iget-object v5, v5, Lcom/apple/android/music/utils/z0$b;->a:Ljava/lang/Comparable;

    .line 220
    .line 221
    invoke-virtual {v5, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v5

    .line 225
    if-eqz v5, :cond_11

    .line 226
    .line 227
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    invoke-interface {p3, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v5

    .line 235
    check-cast v5, Lcom/apple/android/music/utils/z0;

    .line 236
    .line 237
    if-eqz v5, :cond_11

    .line 238
    .line 239
    iget-object v5, v5, Lcom/apple/android/music/utils/z0;->a:Ljava/util/TreeMap;

    .line 240
    .line 241
    invoke-virtual {v5}, Ljava/util/TreeMap;->lastEntry()Ljava/util/Map$Entry;

    .line 242
    .line 243
    .line 244
    move-result-object v5

    .line 245
    if-eqz v5, :cond_10

    .line 246
    .line 247
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v4

    .line 251
    check-cast v4, Ljava/lang/Comparable;

    .line 252
    .line 253
    :cond_10
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v4

    .line 257
    if-eqz v4, :cond_11

    .line 258
    .line 259
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v4

    .line 263
    check-cast v4, Lcom/apple/android/music/utils/z0$b;

    .line 264
    .line 265
    iget-object v4, v4, Lcom/apple/android/music/utils/z0$b;->a:Ljava/lang/Comparable;

    .line 266
    .line 267
    invoke-virtual {v4, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result v4

    .line 271
    if-eqz v4, :cond_11

    .line 272
    .line 273
    goto/16 :goto_10

    .line 274
    .line 275
    :cond_11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    new-instance p0, Lcom/apple/android/music/utils/z0;

    .line 279
    .line 280
    invoke-direct {p0}, Lcom/apple/android/music/utils/z0;-><init>()V

    .line 281
    .line 282
    .line 283
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    invoke-interface {p3, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    array-length p3, p2

    .line 294
    :goto_e
    if-ge v0, p3, :cond_15

    .line 295
    .line 296
    aget-object v1, p2, v0

    .line 297
    .line 298
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 299
    .line 300
    if-eqz v2, :cond_13

    .line 301
    .line 302
    move-object v2, v1

    .line 303
    check-cast v2, Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 304
    .line 305
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getStartTime()Ljava/util/Date;

    .line 306
    .line 307
    .line 308
    move-result-object v3

    .line 309
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getEndTime()Ljava/util/Date;

    .line 310
    .line 311
    .line 312
    move-result-object v4

    .line 313
    new-instance v5, Ljava/text/SimpleDateFormat;

    .line 314
    .line 315
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 316
    .line 317
    .line 318
    move-result-object v6

    .line 319
    const-string v7, "h:mm a"

    .line 320
    .line 321
    invoke-static {v6, v7}, Landroid/text/format/DateFormat;->getBestDateTimePattern(Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v6

    .line 325
    invoke-direct {v5, v6}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    if-eqz v3, :cond_12

    .line 329
    .line 330
    if-eqz v4, :cond_12

    .line 331
    .line 332
    invoke-virtual {v3}, Ljava/util/Date;->getTime()J

    .line 333
    .line 334
    .line 335
    move-result-wide v6

    .line 336
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 337
    .line 338
    .line 339
    move-result-object v6

    .line 340
    invoke-virtual {v4}, Ljava/util/Date;->getTime()J

    .line 341
    .line 342
    .line 343
    move-result-wide v7

    .line 344
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 345
    .line 346
    .line 347
    move-result-object v7

    .line 348
    iget-object v8, p0, Lcom/apple/android/music/utils/z0;->a:Ljava/util/TreeMap;

    .line 349
    .line 350
    new-instance v9, Lcom/apple/android/music/utils/z0$b;

    .line 351
    .line 352
    invoke-direct {v9, v7, v1}, Lcom/apple/android/music/utils/z0$b;-><init>(Ljava/lang/Comparable;Ljava/io/Serializable;)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v8, v6, v9}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v1

    .line 359
    check-cast v1, Lcom/apple/android/music/utils/z0$b;

    .line 360
    .line 361
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    invoke-virtual {v5, v3}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v5, v4}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    goto :goto_f

    .line 377
    :cond_12
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    invoke-virtual {v5, v3}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    invoke-virtual {v5, v4}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    :cond_13
    :goto_f
    add-int/lit8 v0, v0, 0x1

    .line 390
    .line 391
    goto :goto_e

    .line 392
    :cond_14
    :goto_10
    if-eqz v2, :cond_15

    .line 393
    .line 394
    if-eqz v1, :cond_15

    .line 395
    .line 396
    if-eqz v3, :cond_15

    .line 397
    .line 398
    if-eqz p0, :cond_15

    .line 399
    .line 400
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    :cond_15
    :goto_11
    return-void

    .line 404
    :cond_16
    invoke-static {p2}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object p0

    .line 408
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    return-void
.end method

.method private final purgeSubscriptionUpsell()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMInternalBannerResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, v0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, LR7/a;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/common/g;->getItemCount()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-lez v1, :cond_0

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/g;->f(I)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/16 v1, 0x458

    .line 31
    .line 32
    if-ne v0, v1, :cond_0

    .line 33
    .line 34
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMInternalBannerResult()Landroidx/lifecycle/MutableLiveData;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method private static final refreshForBanner$lambda$26(Lcom/apple/android/music/radio2/RadioViewModel;Landroidx/lifecycle/C;Ljava/lang/String;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/utils/i;->s()Lcom/apple/android/music/utils/x;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    sget-object v0, Lcom/apple/android/music/utils/x;->CIP_CHECK_IN_PROGRESS:Lcom/apple/android/music/utils/x;

    .line 6
    .line 7
    if-eq p2, v0, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMCipEligibleLiveData()Landroidx/lifecycle/H;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p2, p1}, Landroidx/lifecycle/H;->removeObservers(Landroidx/lifecycle/C;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lcom/apple/android/music/radio2/RadioViewModel;->refreshForBanner(Landroidx/lifecycle/C;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0
.end method

.method private static final refreshForBanner$lambda$30(Lcom/apple/android/music/radio2/RadioViewModel;)LAh/b;
    .locals 3

    .line 1
    sget-object v0, LQ7/n;->a:LQ7/n$a;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMInternalBannerResult()Landroidx/lifecycle/MutableLiveData;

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
    sget-object v0, Lcom/apple/android/music/radio2/w;->U:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 34
    .line 35
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMInternalBannerResult()Landroidx/lifecycle/MutableLiveData;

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
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMCompDisposable()LAh/a;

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
.method public final fetchRadioRecentlyPlayed()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMStateInterpreter()Lcom/apple/android/music/common/Q0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object v0, LQb/a;->a:LQb/a;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-static {}, LQb/a;->h()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    new-instance v0, Lcom/apple/android/music/radio2/RadioViewModel$b;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Lcom/apple/android/music/radio2/RadioViewModel$b;-><init>(Lcom/apple/android/music/radio2/RadioViewModel;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 29
    .line 30
    sget-object v2, LXj/b;->b:LXj/b;

    .line 31
    .line 32
    invoke-virtual {v2, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v2, Lcom/apple/android/music/radio2/RadioViewModel$c;

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/radio2/RadioViewModel$c;-><init>(Lcom/apple/android/music/radio2/RadioViewModel;Lkotlin/coroutines/Continuation;)V

    .line 40
    .line 41
    .line 42
    const/4 p0, 0x2

    .line 43
    invoke-static {v1, v0, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMStateInterpreter()Lcom/apple/android/music/common/Q0;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    invoke-static {}, LQb/a;->h()Z

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final getBannerLiveResult()Landroidx/lifecycle/H;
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
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMInternalBannerResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getCurrentlyPlayingShow(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/StationEvent;
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 4
    .line 5
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "h:mm a"

    .line 10
    .line 11
    invoke-static {v1, v2}, Landroid/text/format/DateFormat;->getBestDateTimePattern(Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance v1, Ljava/util/Date;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mMultiplyStationIdToShowsMap:Ljava/util/Map;

    .line 27
    .line 28
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Lcom/apple/android/music/utils/z0;

    .line 33
    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/z0;->a(Ljava/lang/Comparable;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 49
    .line 50
    return-object p0

    .line 51
    :cond_0
    const/4 p0, 0x0

    .line 52
    return-object p0
.end method

.method public final getGenreStationId(Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/radio2/RadioViewModel$d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/radio2/RadioViewModel$d;-><init>(Lcom/apple/android/music/radio2/RadioViewModel;)V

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
    new-instance v2, Lcom/apple/android/music/radio2/RadioViewModel$e;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v2, p1, p0, v3}, Lcom/apple/android/music/radio2/RadioViewModel$e;-><init>(Ljava/lang/String;Lcom/apple/android/music/radio2/RadioViewModel;Lkotlin/coroutines/Continuation;)V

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

.method public final getMediaApiDefaultDomain()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMMediaApi()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lw9/a;->Z()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final getNextLiveRadioUpdateTime()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel;->nextLiveRadioUpdateTime:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPageIdResult()Landroidx/lifecycle/H;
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
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mInternalPageIdResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPersonalGenreStationItemResult()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mInternalGenreStationItemResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPersonalStationItem(Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/radio2/RadioViewModel$f;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/radio2/RadioViewModel$f;-><init>(Lcom/apple/android/music/radio2/RadioViewModel;)V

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
    new-instance v2, Lcom/apple/android/music/radio2/RadioViewModel$g;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v2, p1, p0, v3}, Lcom/apple/android/music/radio2/RadioViewModel$g;-><init>(Ljava/lang/String;Lcom/apple/android/music/radio2/RadioViewModel;Lkotlin/coroutines/Continuation;)V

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

.method public final getRadioGroupingsLiveResult()Landroidx/lifecycle/H;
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
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMInternalGroupingsLiveResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getRadioRecentsLiveResult()Landroidx/lifecycle/H;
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
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMInternalRecentsLiveResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getUpcomingShows(Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/ArrayList<",
            "+",
            "Lcom/apple/android/music/model/RadioShow;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_4

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mMultiplyStationIdToShowsMap:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/apple/android/music/utils/z0;

    .line 11
    .line 12
    if-eqz p0, :cond_4

    .line 13
    .line 14
    new-instance v1, Ljava/util/ArrayList;

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/utils/z0;->a:Ljava/util/TreeMap;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/util/TreeMap;->size()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 26
    .line 27
    .line 28
    move-result-wide v2

    .line 29
    invoke-virtual {p0}, Ljava/util/TreeMap;->entrySet()Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const-string v4, "<get-entries>(...)"

    .line 34
    .line 35
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_3

    .line 47
    .line 48
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    check-cast v4, Ljava/util/Map$Entry;

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    const/16 v6, 0xc

    .line 59
    .line 60
    if-ge v5, v6, :cond_3

    .line 61
    .line 62
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    check-cast v5, Ljava/lang/Number;

    .line 67
    .line 68
    invoke-virtual {v5}, Ljava/lang/Number;->longValue()J

    .line 69
    .line 70
    .line 71
    move-result-wide v5

    .line 72
    cmp-long v5, v5, v2

    .line 73
    .line 74
    if-gtz v5, :cond_1

    .line 75
    .line 76
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    check-cast v5, Lcom/apple/android/music/utils/z0$b;

    .line 81
    .line 82
    iget-object v5, v5, Lcom/apple/android/music/utils/z0$b;->a:Ljava/lang/Comparable;

    .line 83
    .line 84
    check-cast v5, Ljava/lang/Number;

    .line 85
    .line 86
    invoke-virtual {v5}, Ljava/lang/Number;->longValue()J

    .line 87
    .line 88
    .line 89
    move-result-wide v5

    .line 90
    cmp-long v5, v5, v2

    .line 91
    .line 92
    if-ltz v5, :cond_0

    .line 93
    .line 94
    :cond_1
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    check-cast v4, Lcom/apple/android/music/utils/z0$b;

    .line 99
    .line 100
    iget-object v4, v4, Lcom/apple/android/music/utils/z0$b;->b:Ljava/io/Serializable;

    .line 101
    .line 102
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 103
    .line 104
    const/4 v5, 0x1

    .line 105
    invoke-static {v4, v0, v5, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    instance-of v5, v4, Lcom/apple/android/music/model/RadioShow;

    .line 110
    .line 111
    if-eqz v5, :cond_2

    .line 112
    .line 113
    check-cast v4, Lcom/apple/android/music/model/RadioShow;

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_2
    move-object v4, v0

    .line 117
    :goto_1
    if-eqz v4, :cond_0

    .line 118
    .line 119
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    invoke-virtual {v4, p1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_3
    return-object v1

    .line 127
    :cond_4
    return-object v0
.end method

.method public final loadRadioGroupings()Landroidx/lifecycle/H;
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
    new-instance v0, Lcom/apple/android/music/radio2/RadioViewModel$h;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/radio2/RadioViewModel$h;-><init>(Lcom/apple/android/music/radio2/RadioViewModel;)V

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
    new-instance v2, Lcom/apple/android/music/radio2/RadioViewModel$i;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/radio2/RadioViewModel$i;-><init>(Lcom/apple/android/music/radio2/RadioViewModel;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 v4, 0x2

    .line 25
    invoke-static {v1, v0, v3, v2, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getRadioGroupingsLiveResult()Landroidx/lifecycle/H;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public onCleared()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getRadioGroupingsLiveResult()Landroidx/lifecycle/H;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mInternalGroupingsObs:Landroidx/lifecycle/K;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioViewModel;->mCompDisposableDelegate:Lai/k;

    .line 14
    .line 15
    invoke-interface {v0}, Lai/k;->isInitialized()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMCompDisposable()LAh/a;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, LAh/a;->d()V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final onRestoreInstanceState(Lcom/apple/android/music/radio2/RadioEpoxyController;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMEpoxyBundle()Landroid/os/Bundle;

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
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMEpoxyBundle()Landroid/os/Bundle;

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

.method public final onSaveInstanceState(Lcom/apple/android/music/radio2/RadioEpoxyController;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMEpoxyBundle()Landroid/os/Bundle;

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

.method public final refreshForBanner(Landroidx/lifecycle/C;)V
    .locals 5

    .line 1
    const-string v0, "owner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/utils/i;->s()Lcom/apple/android/music/utils/x;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lcom/apple/android/music/utils/x;->CIP_CHECK_IN_PROGRESS:Lcom/apple/android/music/utils/x;

    .line 11
    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMCipEligibleLiveData()Landroidx/lifecycle/H;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lcom/apple/android/music/common/e0;

    .line 19
    .line 20
    const/4 v2, 0x2

    .line 21
    invoke-direct {v1, p0, v2, p1}, Lcom/apple/android/music/common/e0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    new-instance p0, Lcom/apple/android/music/radio2/RadioViewModel$sam$androidx_lifecycle_Observer$0;

    .line 25
    .line 26
    invoke-direct {p0, v1}, Lcom/apple/android/music/radio2/RadioViewModel$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p1, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    invoke-static {}, Lcom/apple/android/music/utils/i;->s()Lcom/apple/android/music/utils/x;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sget-object v1, Lcom/apple/android/music/utils/x;->NOT_CIP_ELIGIBLE:Lcom/apple/android/music/utils/x;

    .line 38
    .line 39
    const/4 v2, 0x1

    .line 40
    const/4 v3, 0x0

    .line 41
    if-ne v0, v1, :cond_1

    .line 42
    .line 43
    move v0, v2

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    move v0, v3

    .line 46
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMStateInterpreter()Lcom/apple/android/music/common/Q0;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, Lcom/apple/android/music/common/Q0;->a()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    const/4 v4, 0x0

    .line 55
    if-eqz v1, :cond_2

    .line 56
    .line 57
    sget-object v1, LQb/a;->a:LQb/a;

    .line 58
    .line 59
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    invoke-static {}, LQb/a;->i()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_6

    .line 67
    .line 68
    invoke-static {}, LQb/a;->j()Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_6

    .line 73
    .line 74
    :cond_2
    if-eqz v0, :cond_6

    .line 75
    .line 76
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMInternalBannerResult()Landroidx/lifecycle/MutableLiveData;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 85
    .line 86
    if-eqz p1, :cond_4

    .line 87
    .line 88
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast p1, LR7/a;

    .line 91
    .line 92
    if-eqz p1, :cond_4

    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/apple/android/music/common/g;->getItemCount()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-lez v0, :cond_3

    .line 99
    .line 100
    invoke-virtual {p1, v3}, Lcom/apple/android/music/common/g;->f(I)I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    const/16 v0, 0x458

    .line 105
    .line 106
    if-ne p1, v0, :cond_3

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_3
    move v2, v3

    .line 110
    :goto_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    :cond_4
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 115
    .line 116
    invoke-static {v4, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-nez p1, :cond_5

    .line 121
    .line 122
    sget-object p1, LQ7/n;->a:LQ7/n$a;

    .line 123
    .line 124
    sget-object v0, Lcom/apple/android/music/radio2/w;->U:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 125
    .line 126
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMInternalBannerResult()Landroidx/lifecycle/MutableLiveData;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    invoke-static {v0, v1}, LQ7/n$a;->d(Lcom/apple/android/music/model/notifications/BannerTargetLocation;Landroidx/lifecycle/MutableLiveData;)LAh/e;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMCompDisposable()LAh/a;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    invoke-virtual {p0, p1}, LAh/a;->c(LAh/b;)Z

    .line 142
    .line 143
    .line 144
    :cond_5
    return-void

    .line 145
    :cond_6
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->purgeSubscriptionUpsell()V

    .line 146
    .line 147
    .line 148
    new-instance v0, LAa/e;

    .line 149
    .line 150
    const/4 v1, 0x7

    .line 151
    invoke-direct {v0, p0, v1}, LAa/e;-><init>(Ljava/lang/Object;I)V

    .line 152
    .line 153
    .line 154
    sget-object v1, LQ7/n;->a:LQ7/n$a;

    .line 155
    .line 156
    sget-object v2, Lcom/apple/android/music/radio2/w;->U:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 157
    .line 158
    invoke-direct {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMInternalBannerResult()Landroidx/lifecycle/MutableLiveData;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 167
    .line 168
    if-eqz p0, :cond_7

    .line 169
    .line 170
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 171
    .line 172
    move-object v4, p0

    .line 173
    check-cast v4, LR7/a;

    .line 174
    .line 175
    :cond_7
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 176
    .line 177
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    invoke-static {v2, v4, v0, p1, p0}, LQ7/n$a;->c(Lcom/apple/android/music/model/notifications/BannerTargetLocation;LR7/a;Loi/a;Landroidx/lifecycle/C;Landroid/content/Context;)V

    .line 185
    .line 186
    .line 187
    return-void
.end method

.method public final setNextLiveRadioUpdateTime(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioViewModel;->nextLiveRadioUpdateTime:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method
