.class public Lcom/apple/android/music/model/TopChartRoomData;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field private chartRoom:Lcom/apple/android/music/model/PageModule;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/TopChartRoomTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "selectedChart"
    .end annotation
.end field

.field private metricsBase:Lcom/apple/android/music/model/MetricsBase;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "metricsBase"
    .end annotation
.end field

.field public selectedTopChartGenre:Lcom/apple/android/music/model/Link;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/GenreLinkTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "genre"
    .end annotation
.end field

.field public topChartGenreLinks:Lcom/apple/android/music/model/Link;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/GenreLinkTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "categoryList"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getChartRoom()Lcom/apple/android/music/model/PageModule;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/TopChartRoomData;->chartRoom:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    return-object p0
.end method

.method public getMetricsBase()Lcom/apple/android/music/model/MetricsBase;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/TopChartRoomData;->metricsBase:Lcom/apple/android/music/model/MetricsBase;

    .line 2
    .line 3
    return-object p0
.end method
