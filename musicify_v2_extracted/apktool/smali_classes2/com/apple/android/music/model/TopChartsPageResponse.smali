.class public Lcom/apple/android/music/model/TopChartsPageResponse;
.super Lcom/apple/android/music/model/BaseStorePlatformResponse;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/PageModuleResponse;


# instance fields
.field private pageData:Lcom/apple/android/music/model/TopChartsPageData;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "pageData"
    .end annotation
.end field

.field private rootPageModule:Lcom/apple/android/music/model/PageModule;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseStorePlatformResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/model/PageModule;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/model/TopChartsPageResponse;->rootPageModule:Lcom/apple/android/music/model/PageModule;

    .line 10
    .line 11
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
    .locals 6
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
    iget-object p0, p0, Lcom/apple/android/music/model/TopChartsPageResponse;->pageData:Lcom/apple/android/music/model/TopChartsPageData;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/model/TopChartsPageData;->getTopCharts()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lcom/apple/android/music/model/PageModule;

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    const/16 v3, 0x32

    .line 37
    .line 38
    if-le v2, v3, :cond_1

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getId()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    const-string v5, "119"

    .line 45
    .line 46
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-eqz v4, :cond_0

    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    const/16 v4, 0xc

    .line 57
    .line 58
    invoke-interface {v3, v4, v2}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-interface {v4, v3, v2}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 75
    .line 76
    .line 77
    :cond_1
    :goto_1
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-interface {v0, v1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    return-object v0
.end method

.method public getPageContentItemId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getPageData()Lcom/apple/android/music/model/TopChartsPageData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/TopChartsPageResponse;->pageData:Lcom/apple/android/music/model/TopChartsPageData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRootPageModule()Lcom/apple/android/music/model/PageModule;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/TopChartsPageResponse;->rootPageModule:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/model/TopChartsPageResponse;->rootPageModule:Lcom/apple/android/music/model/PageModule;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/model/TopChartsPageResponse;->pageData:Lcom/apple/android/music/model/TopChartsPageData;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/apple/android/music/model/TopChartsPageData;->getTopCharts()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/PageModule;->setChildren(Ljava/util/List;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/TopChartsPageResponse;->rootPageModule:Lcom/apple/android/music/model/PageModule;

    .line 25
    .line 26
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
