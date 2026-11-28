.class public Lcom/apple/android/music/model/LiveUrlData;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field private stationId:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "stationId"
    .end annotation
.end field

.field private upcomingShows:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "upcomingShows"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/MultiplyRadioShow;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/model/LiveUrlData;->upcomingShows:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getStationId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/LiveUrlData;->stationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUpcomingShows()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/model/RadioShow;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/LiveUrlData;->upcomingShows:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method
