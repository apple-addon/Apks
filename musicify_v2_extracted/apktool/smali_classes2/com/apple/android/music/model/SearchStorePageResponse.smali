.class public Lcom/apple/android/music/model/SearchStorePageResponse;
.super Lcom/apple/android/music/model/BaseStorePlatformResponse;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/PageModuleResponse;


# static fields
.field public static final FIELDS:Ljava/lang/String; = "fields"

.field public static final MAX_RESULTS:I = 0x3

.field public static final SEARCH_TERM:Ljava/lang/String; = "searchTerm"


# instance fields
.field private searchStorePageData:Lcom/apple/android/music/model/SearchStorePageData;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/SearchStoreTypeAdapter;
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
    new-instance v0, Lcom/apple/android/music/model/SearchStorePageData;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/apple/android/music/model/SearchStorePageData;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/model/SearchStorePageResponse;->searchStorePageData:Lcom/apple/android/music/model/SearchStorePageData;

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

.method public bridge synthetic getItemIds()Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/SearchStorePageResponse;->getItemIds()Ljava/util/LinkedHashSet;

    move-result-object p0

    return-object p0
.end method

.method public getItemIds()Ljava/util/LinkedHashSet;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/LinkedHashSet<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 2
    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/SearchStorePageResponse;->getStoreResults()Ljava/util/List;

    move-result-object v1

    .line 4
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/apple/android/music/model/search/StoreResults;

    .line 5
    invoke-virtual {v2}, Lcom/apple/android/music/model/search/StoreResults;->getResults()Ljava/util/List;

    move-result-object v2

    .line 6
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    invoke-virtual {p0}, Lcom/apple/android/music/model/SearchStorePageResponse;->getMaxResults()I

    move-result v4

    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    move-result v3

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v3, :cond_0

    .line 7
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/apple/android/music/model/search/Result;

    invoke-virtual {v5}, Lcom/apple/android/music/model/search/Result;->getId()Ljava/lang/String;

    move-result-object v5

    .line 8
    invoke-virtual {v0, v5}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method public getMaxResults()I
    .locals 0

    .line 1
    const/4 p0, 0x3

    .line 2
    return p0
.end method

.method public getMetrics()Lcom/google/gson/internal/LinkedTreeMap;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SearchStorePageResponse;->searchStorePageData:Lcom/apple/android/music/model/SearchStorePageData;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/model/SearchStorePageData;->pageData:Lcom/apple/android/music/model/search/PageData;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/model/search/PageData;->metrics:Lcom/google/gson/internal/LinkedTreeMap;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const-string v0, "fields"

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lcom/google/gson/internal/LinkedTreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lcom/google/gson/internal/LinkedTreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Lcom/google/gson/internal/LinkedTreeMap;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    return-object p0
.end method

.method public getMetricsBase()Lcom/apple/android/music/model/MetricsBase;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SearchStorePageResponse;->searchStorePageData:Lcom/apple/android/music/model/SearchStorePageData;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/model/SearchStorePageData;->pageData:Lcom/apple/android/music/model/search/PageData;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/model/search/PageData;->getMetricsBase()Lcom/apple/android/music/model/MetricsBase;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public getPageContentType()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public bridge synthetic getRootPageModule()Lcom/apple/android/music/model/PageModule;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/SearchStorePageResponse;->getRootPageModule()Lcom/apple/android/music/model/SearchStorePageData;

    move-result-object p0

    return-object p0
.end method

.method public getRootPageModule()Lcom/apple/android/music/model/SearchStorePageData;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/model/SearchStorePageResponse;->searchStorePageData:Lcom/apple/android/music/model/SearchStorePageData;

    return-object p0
.end method

.method public getSearchTermFromMetrics()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/SearchStorePageResponse;->getMetrics()Lcom/google/gson/internal/LinkedTreeMap;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const-string v0, "searchTerm"

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lcom/google/gson/internal/LinkedTreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lcom/google/gson/internal/LinkedTreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Ljava/lang/String;

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method

.method public getStoreResults()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/search/StoreResults;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/model/SearchStorePageResponse;->searchStorePageData:Lcom/apple/android/music/model/SearchStorePageData;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/model/SearchStorePageData;->pageData:Lcom/apple/android/music/model/search/PageData;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/model/search/PageData;->getBubbles()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    return-object v0
.end method

.method public queryForEpisodeInfo()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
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

.method public queryForLibraryVideoInfo()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public queryForMoviesInfo()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
