.class public Lcom/apple/android/music/model/BrowseNavigationPageResponse;
.super Lcom/apple/android/music/model/BaseStorePlatformResponse;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/GroupingPageDataInterface;


# instance fields
.field private pageData:Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;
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
    new-instance v0, Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/model/BrowseNavigationPageResponse;->pageData:Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;

    .line 10
    .line 11
    return-void
.end method

.method private static collectItemIds(Lcom/apple/android/music/model/PageModule;Ljava/util/Set;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/PageModule;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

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
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/apple/android/music/model/PageModule;

    .line 27
    .line 28
    invoke-static {v0, p1}, Lcom/apple/android/music/model/BrowseNavigationPageResponse;->collectItemIds(Lcom/apple/android/music/model/PageModule;Ljava/util/Set;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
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

.method public getGroupingPageData()Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BrowseNavigationPageResponse;->pageData:Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getItemIds()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BrowseNavigationPageResponse;->pageData:Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, Ljava/util/HashSet;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/model/BrowseNavigationPageResponse;->pageData:Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/model/GroupingPageData;->getRootPageModule()Lcom/apple/android/music/model/PageModule;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0, v0}, Lcom/apple/android/music/model/BrowseNavigationPageResponse;->collectItemIds(Lcom/apple/android/music/model/PageModule;Ljava/util/Set;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public getLinkForPath(Ljava/lang/String;)Lcom/apple/android/music/model/Link;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BrowseNavigationPageResponse;->pageData:Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;->getLinksPageModule()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lcom/apple/android/music/model/Link;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/apple/android/music/model/Link;->getPath()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    return-object v1

    .line 36
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/model/BrowseNavigationPageResponse;->pageData:Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;->getRadioLinks()Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Lcom/apple/android/music/model/Link;

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/apple/android/music/model/Link;->getPath()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_2

    .line 67
    .line 68
    return-object v0

    .line 69
    :cond_3
    const/4 p0, 0x0

    .line 70
    return-object p0
.end method

.method public getLinks()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BrowseNavigationPageResponse;->pageData:Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;->getLinksPageModule()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getPageData()Lcom/apple/android/music/model/GroupingPageData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BrowseNavigationPageResponse;->pageData:Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRootPageModule()Lcom/apple/android/music/model/PageModule;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BrowseNavigationPageResponse;->pageData:Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/GroupingPageData;->getRootPageModule()Lcom/apple/android/music/model/PageModule;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
