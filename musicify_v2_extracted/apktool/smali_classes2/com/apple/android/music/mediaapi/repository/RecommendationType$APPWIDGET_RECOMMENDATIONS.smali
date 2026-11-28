.class final Lcom/apple/android/music/mediaapi/repository/RecommendationType$APPWIDGET_RECOMMENDATIONS;
.super Lcom/apple/android/music/mediaapi/repository/RecommendationType;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/repository/RecommendationType;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "APPWIDGET_RECOMMENDATIONS"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003*\u0001\u0000\u0008\u00ca\u0001\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "com/apple/android/music/mediaapi/repository/RecommendationType.APPWIDGET_RECOMMENDATIONS",
        "Lcom/apple/android/music/mediaapi/repository/RecommendationType;",
        "moduleName",
        "",
        "getModuleName",
        "()Ljava/lang/String;",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, p1, p2, v0, v1}, Lcom/apple/android/music/mediaapi/repository/RecommendationType;-><init>(Ljava/lang/String;ILjava/lang/String;Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private static final _get_moduleName_$lambda$0(Lcom/apple/android/music/mediaapi/repository/RecommendationType;)Ljava/lang/CharSequence;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->getModuleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic a(Lcom/apple/android/music/mediaapi/repository/RecommendationType;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/mediaapi/repository/RecommendationType$APPWIDGET_RECOMMENDATIONS;->_get_moduleName_$lambda$0(Lcom/apple/android/music/mediaapi/repository/RecommendationType;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public getModuleName()Ljava/lang/String;
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->TOP_PICKS:Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->MADE_FOR_YOU:Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->MOODS_FOR_YOU:Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->NEW_RELEASES:Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->STATIONS_FOR_YOU:Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->FRIENDS_ARE_LISTENING_TO:Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    move-object v0, p0

    .line 22
    check-cast v0, Ljava/lang/Iterable;

    .line 23
    .line 24
    new-instance v4, Lcom/apple/android/music/mediaapi/repository/b;

    .line 25
    .line 26
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    const/4 v3, 0x0

    .line 31
    const-string v1, ","

    .line 32
    .line 33
    const/16 v5, 0x1e

    .line 34
    .line 35
    invoke-static/range {v0 .. v5}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method
