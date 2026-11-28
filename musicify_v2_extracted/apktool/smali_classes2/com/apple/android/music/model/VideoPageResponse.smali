.class public Lcom/apple/android/music/model/VideoPageResponse;
.super Lcom/apple/android/music/model/BaseStorePlatformResponse;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/PageModuleResponse;


# instance fields
.field private pageData:Lcom/apple/android/music/model/VideoPageData;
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
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/model/VideoPageResponse;->pageData:Lcom/apple/android/music/model/VideoPageData;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/apple/android/music/model/VideoPageData;->getMoreMusicVideosInGenre()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/model/VideoPageResponse;->pageData:Lcom/apple/android/music/model/VideoPageData;

    .line 15
    .line 16
    invoke-virtual {v1}, Lcom/apple/android/music/model/VideoPageData;->getMoreMusicVideosInGenre()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v0, v1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/model/VideoPageResponse;->pageData:Lcom/apple/android/music/model/VideoPageData;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/apple/android/music/model/VideoPageData;->getMoreMusicVideosByArtist()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/model/VideoPageResponse;->pageData:Lcom/apple/android/music/model/VideoPageData;

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/model/VideoPageData;->getMoreMusicVideosByArtist()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-interface {v0, p0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 38
    .line 39
    .line 40
    :cond_1
    return-object v0
.end method

.method public getPageContentType()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getPageData()Lcom/apple/android/music/model/VideoPageData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/VideoPageResponse;->pageData:Lcom/apple/android/music/model/VideoPageData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRootPageModule()Lcom/apple/android/music/model/PageModule;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public queryForLibraryVideoInfo()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
