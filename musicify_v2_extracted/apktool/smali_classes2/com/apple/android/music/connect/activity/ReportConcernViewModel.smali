.class public final Lcom/apple/android/music/connect/activity/ReportConcernViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/connect/activity/ReportConcernViewModel$a;,
        Lcom/apple/android/music/connect/activity/ReportConcernViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0007\u0018\u0000 E2\u00020\u0001:\u0001FB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001b\u0010\u000c\u001a\u00020\u0008*\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\nJ\u0017\u0010\u0011\u001a\u00020\u00082\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00082\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0017\u0010\nJ9\u0010\u001d\u001a\u00020\u00082\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f2\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ-\u0010!\u001a\u00020\u00082\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f\u00a2\u0006\u0004\u0008!\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'R \u0010,\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020+0*0)8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u001a\u0010/\u001a\u0008\u0012\u0004\u0012\u00020.0)8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u0010-R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u001f\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f038\u0006\u00a2\u0006\u000c\n\u0004\u00084\u00105\u001a\u0004\u00086\u00107R/\u0010>\u001a\u0004\u0018\u00010\u000f2\u0008\u00108\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010<\"\u0004\u0008=\u0010\u0012R\u001d\u0010B\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020+0*0?8F\u00a2\u0006\u0006\u001a\u0004\u0008@\u0010AR\u0017\u0010D\u001a\u0008\u0012\u0004\u0012\u00020.0?8F\u00a2\u0006\u0006\u001a\u0004\u0008C\u0010A\u00a8\u0006G"
    }
    d2 = {
        "Lcom/apple/android/music/connect/activity/ReportConcernViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Ll8/c;",
        "params",
        "",
        "postConcernMediaApi",
        "(Ll8/c;)V",
        "Lgk/z;",
        "buildConcernForm",
        "(Lgk/z;Ll8/c;)V",
        "postConcernMZStoreElements",
        "",
        "id",
        "notifyConcernSelected",
        "(Ljava/lang/String;)V",
        "Ll8/a;",
        "concernItemType",
        "requestConcernsFromBag",
        "(Ll8/a;)V",
        "postConcern",
        "kind",
        "reason",
        "comments",
        "songId",
        "artistId",
        "postConcernForSongCredits",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
        "Lcom/apple/android/music/model/QueryContext;",
        "queryContext",
        "postConcernForQueryContext",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/model/QueryContext;)V",
        "Lw9/a;",
        "mediaApi$delegate",
        "Lai/k;",
        "getMediaApi",
        "()Lw9/a;",
        "mediaApi",
        "Landroidx/lifecycle/MutableLiveData;",
        "Lcom/apple/android/music/common/T0;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "_responseLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "Ll8/b;",
        "liveConcernBagResponse",
        "LQj/j0;",
        "selectedConcernState",
        "LQj/j0;",
        "LQj/x0;",
        "selectedConcernFlow",
        "LQj/x0;",
        "getSelectedConcernFlow",
        "()LQj/x0;",
        "<set-?>",
        "concernComments$delegate",
        "Lz0/t0;",
        "getConcernComments",
        "()Ljava/lang/String;",
        "setConcernComments",
        "concernComments",
        "Landroidx/lifecycle/H;",
        "getResponseLiveData",
        "()Landroidx/lifecycle/H;",
        "responseLiveData",
        "getConcernBagResponseLiveResult",
        "concernBagResponseLiveResult",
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

.field public static final BUNDLE_KEY_CONCERN_TYPE:Ljava/lang/String; = "concern_type"

.field public static final BUNDLE_KEY_ID:Ljava/lang/String; = "connect_post_id"

.field public static final BUNDLE_KEY_POST_COMMENT_ID:Ljava/lang/String; = "connect_post_comment_id"

.field public static final BUNDLE_KEY_POST_TARGET_AUC_TYPE:Ljava/lang/String; = "connect_post_target_auc_type"

.field public static final BUNDLE_KEY_POST_TARGET_ID:Ljava/lang/String; = "connect_post_target_id"

.field public static final BUNDLE_KEY_POST_TARGET_TYPE:Ljava/lang/String; = "connect_post_target_type"

.field public static final Companion:Lcom/apple/android/music/connect/activity/ReportConcernViewModel$a;

.field public static final RAC_REQUEST_PARAM_REVISION_ID:Ljava/lang/String; = "revisionID"

.field public static final RAC_REQUEST_PARAM_SESSION_ID:Ljava/lang/String; = "sessionID"

.field public static final REQUEST_PARAM_CREDITS_ARTIST_ID:Ljava/lang/String; = "artistId"

.field public static final REQUEST_PARAM_CREDITS_SONG_ID:Ljava/lang/String; = "songId"

.field private static final REQUEST_PARAM_DEVICE_ID:Ljava/lang/String; = "deviceId"

.field private static final REQUEST_PARAM_ITEM_ID:Ljava/lang/String; = "concernItemId"

.field private static final REQUEST_PARAM_LANG_TAG:Ljava/lang/String; = "languageTag"

.field public static final REQUEST_PARAM_LINE_ID:Ljava/lang/String; = "lyricsLineId"

.field private static final REQUEST_PARAM_LYRICS_TRANSLATION_LOCALE:Ljava/lang/String; = "lyricsTranslationLocale"

.field public static final REQUEST_PARAM_LYRICS_VER:Ljava/lang/String; = "lyricsVersion"

.field private static final REQUEST_PARAM_VA_MODEL_VER:Ljava/lang/String; = "vocalAttenuationModelVersion"

.field private static final TAG:Ljava/lang/String; = "ReportConcernViewModel"


# instance fields
.field private final _responseLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;>;"
        }
    .end annotation
.end field

.field private final concernComments$delegate:Lz0/t0;

.field private final liveConcernBagResponse:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ll8/b;",
            ">;"
        }
    .end annotation
.end field

.field private final mediaApi$delegate:Lai/k;

.field private final selectedConcernFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final selectedConcernState:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->Companion:Lcom/apple/android/music/connect/activity/ReportConcernViewModel$a;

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
    new-instance p1, LN5/U;

    .line 10
    .line 11
    const/4 v0, 0x4

    .line 12
    invoke-direct {p1, v0}, LN5/U;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->mediaApi$delegate:Lai/k;

    .line 20
    .line 21
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 22
    .line 23
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->_responseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 27
    .line 28
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->liveConcernBagResponse:Landroidx/lifecycle/MutableLiveData;

    .line 34
    .line 35
    const/4 p1, 0x0

    .line 36
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->selectedConcernState:LQj/j0;

    .line 41
    .line 42
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->selectedConcernFlow:LQj/x0;

    .line 47
    .line 48
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput-object p1, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->concernComments$delegate:Lz0/t0;

    .line 53
    .line 54
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;Ljava/lang/Throwable;LNj/G;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->requestConcernsFromBag$lambda$5$lambda$4(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;Ljava/lang/Throwable;LNj/G;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMediaApi(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;)Lw9/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->getMediaApi()Lw9/a;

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
    sget-object v0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_responseLiveData$p(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->_responseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b()Lw9/a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->mediaApi_delegate$lambda$0()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final buildConcernForm(Lgk/z;Ll8/c;)V
    .locals 1

    .line 1
    iget-object p0, p2, Ll8/c;->a:Ll8/a;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$b;->a:[I

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    aget p0, v0, p0

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    if-eq p0, v0, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x7

    .line 15
    if-ne p0, v0, :cond_0

    .line 16
    .line 17
    const-string p0, "sessionID"

    .line 18
    .line 19
    iget-object v0, p2, Ll8/c;->m:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {p1, p0, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string p0, "revisionID"

    .line 25
    .line 26
    iget-object p2, p2, Ll8/c;->n:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {p1, p0, p2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 33
    .line 34
    new-instance p1, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    const-string v0, "Concern type ("

    .line 37
    .line 38
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object p2, p2, Ll8/c;->a:Ll8/a;

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string p2, ") not yet supported for MediaApi Concerns endpoint (POST /v1/catalog/us/concerns)"

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {p0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->storeFrontLanguageOrDefault()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    const-string v0, "languageTag"

    .line 72
    .line 73
    invoke-static {p1, v0, p0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    const-string p0, "lyricsVersion"

    .line 77
    .line 78
    iget-object v0, p2, Ll8/c;->f:Ljava/lang/String;

    .line 79
    .line 80
    invoke-static {p1, p0, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const-string p0, "lyricsLineId"

    .line 84
    .line 85
    iget-object v0, p2, Ll8/c;->g:Ljava/lang/String;

    .line 86
    .line 87
    invoke-static {p1, p0, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    sget-object p0, Lcom/apple/mediaservices/amsfacade/MetricsClientId;->INSTANCE:Lcom/apple/mediaservices/amsfacade/MetricsClientId;

    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsfacade/MetricsClientId;->getCachedId()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    if-nez p0, :cond_2

    .line 97
    .line 98
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    invoke-virtual {p0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    const-string v0, "toString(...)"

    .line 107
    .line 108
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    :cond_2
    const-string v0, "deviceId"

    .line 112
    .line 113
    invoke-static {p1, v0, p0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    const-string p0, "lyricsTranslationLocale"

    .line 117
    .line 118
    iget-object p2, p2, Ll8/c;->h:Ljava/lang/String;

    .line 119
    .line 120
    invoke-static {p1, p0, p2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-static {}, LQd/b;->g()Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi;->b()Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi$a;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    if-nez p0, :cond_3

    .line 132
    .line 133
    return-void

    .line 134
    :cond_3
    const/4 p0, 0x0

    .line 135
    throw p0
.end method

.method public static synthetic c(Lcom/apple/android/music/connect/activity/a;Lcom/apple/android/music/storeapi/model/BagConfig;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->requestConcernsFromBag$lambda$5$lambda$3(Loi/l;Lcom/apple/android/music/storeapi/model/BagConfig;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Ljava/lang/String;Lcom/apple/android/music/connect/activity/ReportConcernViewModel;ILkotlin/jvm/internal/F;Lcom/apple/android/music/storeapi/model/BagConfig;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->requestConcernsFromBag$lambda$1(Ljava/lang/String;Lcom/apple/android/music/connect/activity/ReportConcernViewModel;ILkotlin/jvm/internal/F;Lcom/apple/android/music/storeapi/model/BagConfig;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getMediaApi()Lw9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->mediaApi$delegate:Lai/k;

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

.method private static final mediaApi_delegate$lambda$0()Lw9/a;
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

.method private final postConcernMZStoreElements(Ll8/c;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->getConcernBagResponseLiveResult()Landroidx/lifecycle/H;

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
    check-cast v0, Ll8/b;

    .line 10
    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    iget-object v2, v0, Ll8/b;->a:Ljava/lang/String;

    .line 14
    .line 15
    if-eqz v2, :cond_2

    .line 16
    .line 17
    iget-object v0, p1, Ll8/c;->a:Ll8/a;

    .line 18
    .line 19
    sget-object v1, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$b;->a:[I

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    aget v0, v1, v0

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    const/4 v7, 0x2

    .line 29
    if-eq v0, v1, :cond_1

    .line 30
    .line 31
    if-ne v0, v7, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 35
    .line 36
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    const-string v1, "Concern type unrecognized: "

    .line 39
    .line 40
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p1, Ll8/c;->a:Ll8/a;

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string p1, "    postConcernMediaApi() should have been used instead?"

    .line 49
    .line 50
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_1
    :goto_0
    new-instance v0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$e;

    .line 62
    .line 63
    invoke-direct {v0, p0}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$e;-><init>(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 67
    .line 68
    .line 69
    move-result-object v8

    .line 70
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 71
    .line 72
    sget-object v1, LXj/b;->b:LXj/b;

    .line 73
    .line 74
    invoke-virtual {v1, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    new-instance v1, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$f;

    .line 79
    .line 80
    const/4 v6, 0x0

    .line 81
    iget-object v5, p1, Ll8/c;->b:Ljava/lang/String;

    .line 82
    .line 83
    move-object v4, p0

    .line 84
    move-object v3, p1

    .line 85
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$f;-><init>(Ljava/lang/String;Ll8/c;Lcom/apple/android/music/connect/activity/ReportConcernViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 86
    .line 87
    .line 88
    const/4 p0, 0x0

    .line 89
    invoke-static {v8, v0, p0, v1, v7}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 94
    .line 95
    const-string p1, "ReportConcernUrl not found in the bag. Check requestConcernsFromBag() for errors."

    .line 96
    .line 97
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p0
.end method

.method private final postConcernMediaApi(Ll8/c;)V
    .locals 3

    .line 1
    new-instance v0, Lgk/z;

    .line 2
    .line 3
    invoke-direct {v0}, Lgk/z;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lgk/e;

    .line 7
    .line 8
    invoke-direct {v1}, Lgk/e;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1, v1}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->postConcernMediaApi$lambda$12$lambda$9(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;Ll8/c;Lgk/e;)Lkotlin/Unit;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1}, Lgk/e;->b()Lgk/d;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "contents"

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 21
    .line 22
    .line 23
    new-instance v1, Lgk/z;

    .line 24
    .line 25
    invoke-direct {v1}, Lgk/z;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-static {p1, p0, v1}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->postConcernMediaApi$lambda$12$lambda$10(Ll8/c;Lcom/apple/android/music/connect/activity/ReportConcernViewModel;Lgk/z;)Lkotlin/Unit;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Lgk/z;->a()Lgk/y;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const-string v2, "concern"

    .line 36
    .line 37
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 38
    .line 39
    .line 40
    new-instance v1, Lgk/z;

    .line 41
    .line 42
    invoke-direct {v1}, Lgk/z;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-static {p0, p1, v1}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->postConcernMediaApi$lambda$12$lambda$11(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;Ll8/c;Lgk/z;)Lkotlin/Unit;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Lgk/z;->a()Lgk/y;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    const-string v1, "form"

    .line 53
    .line 54
    invoke-virtual {v0, p1, v1}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Lgk/z;->a()Lgk/y;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Lgk/y;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    new-instance v1, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$g;

    .line 69
    .line 70
    const/4 v2, 0x0

    .line 71
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$g;-><init>(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;Lgk/y;Lkotlin/coroutines/Continuation;)V

    .line 72
    .line 73
    .line 74
    const/4 p0, 0x3

    .line 75
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method private static final postConcernMediaApi$lambda$12$lambda$10(Ll8/c;Lcom/apple/android/music/connect/activity/ReportConcernViewModel;Lgk/z;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$putJsonObject"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ll8/c;->a:Ll8/a;

    .line 7
    .line 8
    invoke-virtual {p0}, Ll8/a;->a()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v0, "toLowerCase(...)"

    .line 19
    .line 20
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v0, "kind"

    .line 24
    .line 25
    invoke-static {p2, v0, p0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p1, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->selectedConcernFlow:LQj/x0;

    .line 29
    .line 30
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Ljava/lang/String;

    .line 35
    .line 36
    const-string v0, "reason"

    .line 37
    .line 38
    invoke-static {p2, v0, p0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->getConcernComments()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-nez p0, :cond_0

    .line 46
    .line 47
    const-string p0, ""

    .line 48
    .line 49
    :cond_0
    const-string p1, "comments"

    .line 50
    .line 51
    invoke-static {p2, p1, p0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0
.end method

.method private static final postConcernMediaApi$lambda$12$lambda$11(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;Ll8/c;Lgk/z;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$putJsonObject"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->buildConcernForm(Lgk/z;Ll8/c;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method

.method private static final postConcernMediaApi$lambda$12$lambda$9(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;Ll8/c;Lgk/e;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$putJsonArray"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lgk/z;

    .line 7
    .line 8
    invoke-direct {v0}, Lgk/z;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->postConcernMediaApi$lambda$12$lambda$9$lambda$8(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;Ll8/c;Lgk/z;)Lkotlin/Unit;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Lgk/z;->a()Lgk/y;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p2, p0}, Lgk/e;->a(Lgk/l;)V

    .line 19
    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0
.end method

.method private static final postConcernMediaApi$lambda$12$lambda$9$lambda$8(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;Ll8/c;Lgk/z;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$addJsonObject"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    iget v0, p1, Ll8/c;->e:I

    .line 15
    .line 16
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/L0;->b(Landroid/content/Context;I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const-string v0, "type"

    .line 21
    .line 22
    invoke-static {p2, v0, p0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string p0, "id"

    .line 26
    .line 27
    iget-object p1, p1, Ll8/c;->b:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {p2, p0, p1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method

.method private static final requestConcernsFromBag$lambda$1(Ljava/lang/String;Lcom/apple/android/music/connect/activity/ReportConcernViewModel;ILkotlin/jvm/internal/F;Lcom/apple/android/music/storeapi/model/BagConfig;)Lkotlin/Unit;
    .locals 7

    .line 1
    const-string v0, "bagConfig"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4}, Lcom/apple/android/music/storeapi/model/BagConfig;->getReportConcernUrl()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p4, p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getReportConcernCategories(Ljava/lang/String;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    move-object p4, p0

    .line 15
    check-cast p4, Ljava/util/Collection;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    if-eqz p4, :cond_5

    .line 19
    .line 20
    invoke-interface {p4}, Ljava/util/Collection;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    goto :goto_3

    .line 27
    :cond_0
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 28
    .line 29
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-interface {p4}, Ljava/util/Collection;->size()I

    .line 33
    .line 34
    .line 35
    move-result p4

    .line 36
    const/4 v3, 0x0

    .line 37
    :goto_0
    if-ge v3, p4, :cond_4

    .line 38
    .line 39
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    check-cast v4, Ljava/util/Map;

    .line 44
    .line 45
    const-string v5, "id"

    .line 46
    .line 47
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    if-eqz v5, :cond_1

    .line 52
    .line 53
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    move-object v5, v1

    .line 59
    :goto_1
    const-string v6, "label"

    .line 60
    .line 61
    invoke-interface {v4, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    if-eqz v4, :cond_2

    .line 66
    .line 67
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    goto :goto_2

    .line 72
    :cond_2
    move-object v4, v1

    .line 73
    :goto_2
    if-eqz v5, :cond_3

    .line 74
    .line 75
    if-eqz v4, :cond_3

    .line 76
    .line 77
    invoke-interface {v2, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_4
    iget-object p0, p1, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->liveConcernBagResponse:Landroidx/lifecycle/MutableLiveData;

    .line 84
    .line 85
    new-instance p1, Ll8/b;

    .line 86
    .line 87
    iget-object p3, p3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast p3, Ljava/lang/Integer;

    .line 90
    .line 91
    invoke-direct {p1, v0, p2, p3, v2}, Ll8/b;-><init>(Ljava/lang/String;ILjava/lang/Integer;Ljava/util/Map;)V

    .line 92
    .line 93
    .line 94
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    goto :goto_4

    .line 98
    :cond_5
    :goto_3
    iget-object p0, p1, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->_responseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 99
    .line 100
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 101
    .line 102
    sget-object p2, Lcom/apple/android/music/common/U0;->NONE:Lcom/apple/android/music/common/U0;

    .line 103
    .line 104
    invoke-direct {p1, p2, v1, v1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 105
    .line 106
    .line 107
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    .line 112
    return-object p0
.end method

.method private static final requestConcernsFromBag$lambda$5$lambda$3(Loi/l;Lcom/apple/android/music/storeapi/model/BagConfig;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "config"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method

.method private static final requestConcernsFromBag$lambda$5$lambda$4(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;Ljava/lang/Throwable;LNj/G;)Lkotlin/Unit;
    .locals 2

    .line 1
    const-string v0, "ex"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "lifecycleScope"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->_responseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 12
    .line 13
    new-instance p2, Lcom/apple/android/music/common/T0;

    .line 14
    .line 15
    sget-object v0, Lcom/apple/android/music/common/U0;->NONE:Lcom/apple/android/music/common/U0;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-direct {p2, v0, v1, p1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p0, p2}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0
.end method


# virtual methods
.method public final getConcernBagResponseLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ll8/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->liveConcernBagResponse:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getConcernComments()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->concernComments$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getResponseLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->_responseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSelectedConcernFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->selectedConcernFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final notifyConcernSelected(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->selectedConcernState:LQj/j0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final postConcern(Ll8/c;)V
    .locals 9

    .line 1
    const-string v0, "params"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->_responseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    new-instance v1, Lcom/apple/android/music/common/T0;

    .line 9
    .line 10
    sget-object v2, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v1, v2, v3, v3}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    sget-object v0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$b;->a:[I

    .line 20
    .line 21
    iget-object v1, p1, Ll8/c;->a:Ll8/a;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    aget v0, v0, v1

    .line 28
    .line 29
    const/4 v1, 0x3

    .line 30
    if-eq v0, v1, :cond_0

    .line 31
    .line 32
    const/4 v1, 0x4

    .line 33
    const-string v2, ""

    .line 34
    .line 35
    if-eq v0, v1, :cond_5

    .line 36
    .line 37
    const/4 v1, 0x5

    .line 38
    if-eq v0, v1, :cond_5

    .line 39
    .line 40
    const/4 v1, 0x6

    .line 41
    if-eq v0, v1, :cond_1

    .line 42
    .line 43
    const/4 v1, 0x7

    .line 44
    if-eq v0, v1, :cond_0

    .line 45
    .line 46
    invoke-direct {p0, p1}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->postConcernMZStoreElements(Ll8/c;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    move-object v3, p0

    .line 51
    goto :goto_3

    .line 52
    :cond_1
    iget-object p1, p1, Ll8/c;->l:Lcom/apple/android/music/model/QueryContext;

    .line 53
    .line 54
    if-eqz p1, :cond_4

    .line 55
    .line 56
    iget-object v0, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->selectedConcernFlow:LQj/x0;

    .line 57
    .line 58
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Ljava/lang/String;

    .line 63
    .line 64
    if-nez v0, :cond_2

    .line 65
    .line 66
    move-object v0, v2

    .line 67
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->getConcernComments()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    if-nez v1, :cond_3

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    move-object v2, v1

    .line 75
    :goto_0
    const-string v1, "query-context"

    .line 76
    .line 77
    invoke-virtual {p0, v1, v0, v2, p1}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->postConcernForQueryContext(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/model/QueryContext;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 82
    .line 83
    const-class p1, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;

    .line 84
    .line 85
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    const-string v0, "Mandatory (intent_key_report_a_concern_item) argument missing from arguments passed into "

    .line 90
    .line 91
    const-string v1, "!"

    .line 92
    .line 93
    invoke-static {v0, p1, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p0

    .line 101
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->selectedConcernFlow:LQj/x0;

    .line 102
    .line 103
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    check-cast v0, Ljava/lang/String;

    .line 108
    .line 109
    if-nez v0, :cond_6

    .line 110
    .line 111
    move-object v5, v2

    .line 112
    goto :goto_1

    .line 113
    :cond_6
    move-object v5, v0

    .line 114
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->getConcernComments()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    if-nez v0, :cond_7

    .line 119
    .line 120
    move-object v6, v2

    .line 121
    goto :goto_2

    .line 122
    :cond_7
    move-object v6, v0

    .line 123
    :goto_2
    iget-object v7, p1, Ll8/c;->j:Ljava/lang/String;

    .line 124
    .line 125
    iget-object v8, p1, Ll8/c;->k:Ljava/lang/String;

    .line 126
    .line 127
    const-string v4, "credits"

    .line 128
    .line 129
    move-object v3, p0

    .line 130
    invoke-virtual/range {v3 .. v8}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->postConcernForSongCredits(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :goto_3
    invoke-direct {v3, p1}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->postConcernMediaApi(Ll8/c;)V

    .line 135
    .line 136
    .line 137
    return-void
.end method

.method public final postConcernForQueryContext(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/model/QueryContext;)V
    .locals 2

    .line 1
    const-string v0, "kind"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "reason"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "comments"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "queryContext"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 22
    .line 23
    new-instance v1, Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody;

    .line 24
    .line 25
    invoke-direct {v1, p1, p2, p3, p4}, Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/model/QueryContext;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    sget-object p1, Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody;->Companion:Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody$Companion;

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody$Companion;->serializer()Lbk/c;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {v0, p1, v1}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    new-instance p3, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$c;

    .line 46
    .line 47
    const/4 p4, 0x0

    .line 48
    invoke-direct {p3, p0, p1, p4}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$c;-><init>(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 49
    .line 50
    .line 51
    const/4 p0, 0x3

    .line 52
    invoke-static {p2, p4, p4, p3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final postConcernForSongCredits(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 1
    const-string v0, "kind"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "reason"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "comments"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 17
    .line 18
    new-instance v1, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;

    .line 19
    .line 20
    move-object v2, p1

    .line 21
    move-object v3, p2

    .line 22
    move-object v4, p3

    .line 23
    move-object v5, p4

    .line 24
    move-object v6, p5

    .line 25
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    sget-object p1, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;->Companion:Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody$Companion;

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody$Companion;->serializer()Lbk/c;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {v0, p1, v1}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    new-instance p3, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$d;

    .line 46
    .line 47
    const/4 p4, 0x0

    .line 48
    invoke-direct {p3, p0, p1, p4}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$d;-><init>(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 49
    .line 50
    .line 51
    const/4 p0, 0x3

    .line 52
    invoke-static {p2, p4, p4, p3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final requestConcernsFromBag(Ll8/a;)V
    .locals 10

    .line 1
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 v1, -0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object v1, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$b;->a:[I

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    aget v1, v1, v2

    .line 17
    .line 18
    :goto_0
    const v2, 0x7f1408ae

    .line 19
    .line 20
    .line 21
    const v3, 0x7f1408ab

    .line 22
    .line 23
    .line 24
    packed-switch v1, :pswitch_data_0

    .line 25
    .line 26
    .line 27
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    new-instance v0, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string v1, "concernItemType not recognized: "

    .line 32
    .line 33
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string p1, "!"

    .line 40
    .line 41
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :pswitch_0
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iput-object p1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 57
    .line 58
    const-string p1, "reasonsForIntelligentPlaylistEdit"

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :pswitch_1
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iput-object p1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 66
    .line 67
    const-string p1, "reasonsForQueryContext"

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :pswitch_2
    const-string p1, "reasonForCreditsOnArtistCTA"

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :pswitch_3
    const-string p1, "reasonForCreditsOnSongCTA"

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :pswitch_4
    const v3, 0x7f1408ac

    .line 77
    .line 78
    .line 79
    const-string p1, "reasonsForLyrics"

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :pswitch_5
    const-string p1, "reasonsForSocialProfile"

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :pswitch_6
    const-string p1, "reasonsForSharedPlaylist"

    .line 86
    .line 87
    :goto_1
    new-instance v1, Lcom/apple/android/music/connect/activity/a;

    .line 88
    .line 89
    invoke-direct {v1, p1, p0, v3, v0}, Lcom/apple/android/music/connect/activity/a;-><init>(Ljava/lang/String;Lcom/apple/android/music/connect/activity/ReportConcernViewModel;ILkotlin/jvm/internal/F;)V

    .line 90
    .line 91
    .line 92
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-eqz p1, :cond_1

    .line 97
    .line 98
    invoke-virtual {v1, p1}, Lcom/apple/android/music/connect/activity/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    new-instance v4, LFj/n;

    .line 115
    .line 116
    const/4 p1, 0x5

    .line 117
    invoke-direct {v4, v1, p1}, LFj/n;-><init>(Ljava/lang/Object;I)V

    .line 118
    .line 119
    .line 120
    new-instance v5, Lcom/apple/android/music/connect/activity/b;

    .line 121
    .line 122
    const/4 p1, 0x0

    .line 123
    invoke-direct {v5, p0, p1}, Lcom/apple/android/music/connect/activity/b;-><init>(Ljava/lang/Object;I)V

    .line 124
    .line 125
    .line 126
    const/4 v9, 0x0

    .line 127
    const-wide/16 v6, 0x0

    .line 128
    .line 129
    const/16 v8, 0x8

    .line 130
    .line 131
    invoke-static/range {v2 .. v9}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->awaitBagConfigWithTimeout$default(Lcom/apple/android/music/storeapi/stores/ConfigurationStore;LNj/G;Loi/l;Loi/p;JILjava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final setConcernComments(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->concernComments$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
