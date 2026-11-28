.class public Lcom/apple/android/music/model/TopChartRoomResponse;
.super Lcom/apple/android/music/model/BaseStorePlatformResponse;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/PageModuleResponse;
.implements Lcom/apple/android/music/model/MetricsBaseResponse;


# instance fields
.field public pageData:Lcom/apple/android/music/model/TopChartRoomData;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "pageData"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseStorePlatformResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getContentItems()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseStorePlatformResponse;->getStorePlatformData()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getItemIds()Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/TopChartRoomResponse;->pageData:Lcom/apple/android/music/model/TopChartRoomData;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/TopChartRoomData;->getChartRoom()Lcom/apple/android/music/model/PageModule;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public getPageContentType()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getResponseMetricBase()Lcom/apple/android/music/model/MetricsBase;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/TopChartRoomResponse;->pageData:Lcom/apple/android/music/model/TopChartRoomData;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/TopChartRoomData;->getMetricsBase()Lcom/apple/android/music/model/MetricsBase;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getRootPageModule()Lcom/apple/android/music/model/PageModule;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/TopChartRoomResponse;->pageData:Lcom/apple/android/music/model/TopChartRoomData;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/TopChartRoomData;->getChartRoom()Lcom/apple/android/music/model/PageModule;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public queryForLibraryAlbumInfo()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public queryForLibraryPlaylistInfo()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public queryForLibrarySongInfo()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public queryForLibraryVideoInfo()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
