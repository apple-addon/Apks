.class public Lcom/apple/android/music/model/rooms/RoomResponse;
.super Lcom/apple/android/music/model/BaseStorePlatformResponse;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/PageModuleResponse;
.implements Lcom/apple/android/music/model/MetricsBaseResponse;


# instance fields
.field private final pageData:Lcom/apple/android/music/model/rooms/RoomPageData;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/model/rooms/RoomTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "pageData"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseStorePlatformResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/model/rooms/RoomPageData;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/apple/android/music/model/rooms/RoomPageData;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/model/rooms/RoomResponse;->pageData:Lcom/apple/android/music/model/rooms/RoomPageData;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getComponentName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/rooms/RoomResponse;->pageData:Lcom/apple/android/music/model/rooms/RoomPageData;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/model/rooms/RoomPageData;->componentName:Ljava/lang/String;

    .line 4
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
    iget-object p0, p0, Lcom/apple/android/music/model/rooms/RoomResponse;->pageData:Lcom/apple/android/music/model/rooms/RoomPageData;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/model/rooms/RoomPageData;->rootModule:Lcom/apple/android/music/model/PageModule;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getResponseMetricBase()Lcom/apple/android/music/model/MetricsBase;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/rooms/RoomResponse;->pageData:Lcom/apple/android/music/model/rooms/RoomPageData;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/model/rooms/RoomPageData;->metricsBase:Lcom/apple/android/music/model/MetricsBase;

    .line 4
    .line 5
    return-object p0
.end method

.method public getRootPageModule()Lcom/apple/android/music/model/PageModule;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/rooms/RoomResponse;->pageData:Lcom/apple/android/music/model/rooms/RoomPageData;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/model/rooms/RoomPageData;->rootModule:Lcom/apple/android/music/model/PageModule;

    .line 4
    .line 5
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

.method public shouldShowAsTracklist()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/rooms/RoomResponse;->pageData:Lcom/apple/android/music/model/rooms/RoomPageData;

    .line 2
    .line 3
    iget-boolean p0, p0, Lcom/apple/android/music/model/rooms/RoomPageData;->shouldShowAsTracklist:Z

    .line 4
    .line 5
    return p0
.end method
