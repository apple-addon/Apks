.class public Lcom/apple/android/music/model/social/SocialCompositeResponse;
.super LZ6/c;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/PageModuleResponse;


# static fields
.field private static final MAX_BADGE_COUNT:I = 0x3


# instance fields
.field itemIds:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

.field socialBadgeResponse:Lcom/apple/android/music/model/social/SocialBadgeResponse;

.field socialProfileToContentMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/social/SocialBadgeResponse;Lcom/apple/android/music/model/PageModuleResponse;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LZ6/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->socialBadgeResponse:Lcom/apple/android/music/model/social/SocialBadgeResponse;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 7
    .line 8
    new-instance p1, LF/a;

    .line 9
    .line 10
    invoke-direct {p1}, LF/a;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->socialProfileToContentMap:Ljava/util/Map;

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/apple/android/music/model/social/SocialCompositeResponse;->combineIds()Ljava/util/Collection;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->itemIds:Ljava/util/Collection;

    .line 20
    .line 21
    return-void
.end method

.method private combineIds()Ljava/util/Collection;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/model/PageModuleResponse;->getItemIds()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 14
    .line 15
    invoke-interface {v1}, Lcom/apple/android/music/model/PageModuleResponse;->getItemIds()Ljava/util/Collection;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->socialBadgeResponse:Lcom/apple/android/music/model/social/SocialBadgeResponse;

    .line 23
    .line 24
    if-eqz v1, :cond_7

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/apple/android/music/model/social/SocialBadgeResponse;->getBadgingMap()Ljava/util/Map;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget-object v2, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 31
    .line 32
    invoke-interface {v2}, Lcom/apple/android/music/model/PageModuleResponse;->getAdditionalBadgingMap()Ljava/util/Map;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    if-nez v1, :cond_1

    .line 39
    .line 40
    move-object v1, v2

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-interface {v1, v2}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    :goto_0
    if-eqz v1, :cond_7

    .line 46
    .line 47
    new-instance v2, Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    :cond_3
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_6

    .line 61
    .line 62
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    check-cast v4, Ljava/lang/String;

    .line 67
    .line 68
    invoke-interface {v1, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-eqz v5, :cond_3

    .line 73
    .line 74
    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    check-cast v5, [Ljava/lang/String;

    .line 79
    .line 80
    array-length v6, v5

    .line 81
    const/4 v7, 0x0

    .line 82
    move v8, v7

    .line 83
    :goto_2
    if-ge v7, v6, :cond_3

    .line 84
    .line 85
    aget-object v9, v5, v7

    .line 86
    .line 87
    const/4 v10, 0x3

    .line 88
    if-ne v8, v10, :cond_4

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_4
    add-int/lit8 v8, v8, 0x1

    .line 92
    .line 93
    iget-object v10, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->socialProfileToContentMap:Ljava/util/Map;

    .line 94
    .line 95
    invoke-interface {v10, v9}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v10

    .line 99
    if-nez v10, :cond_5

    .line 100
    .line 101
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    iget-object v10, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->socialProfileToContentMap:Ljava/util/Map;

    .line 105
    .line 106
    new-instance v11, Ljava/util/ArrayList;

    .line 107
    .line 108
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-interface {v10, v9, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    :cond_5
    iget-object v10, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->socialProfileToContentMap:Ljava/util/Map;

    .line 115
    .line 116
    invoke-interface {v10, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v9

    .line 120
    check-cast v9, Ljava/util/List;

    .line 121
    .line 122
    invoke-interface {v9, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    add-int/lit8 v7, v7, 0x1

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_6
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 129
    .line 130
    .line 131
    :cond_7
    return-object v0
.end method


# virtual methods
.method public associateSocialInfoToContentItem()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/model/PageModuleResponse;->getContentItems()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->socialBadgeResponse:Lcom/apple/android/music/model/social/SocialBadgeResponse;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/apple/android/music/model/social/SocialBadgeResponse;->getStorePlatformData()Ljava/util/Map;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->socialProfileToContentMap:Ljava/util/Map;

    .line 14
    .line 15
    if-eqz v2, :cond_3

    .line 16
    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    invoke-interface {v2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_3

    .line 32
    .line 33
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Ljava/lang/String;

    .line 38
    .line 39
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    check-cast v4, Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    if-nez v4, :cond_1

    .line 46
    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    check-cast v4, Lcom/apple/android/music/model/CollectionItemView;

    .line 54
    .line 55
    :cond_1
    if-eqz v4, :cond_0

    .line 56
    .line 57
    iget-object v5, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->socialProfileToContentMap:Ljava/util/Map;

    .line 58
    .line 59
    invoke-interface {v5, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    check-cast v3, Ljava/util/List;

    .line 64
    .line 65
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    :cond_2
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    if-eqz v5, :cond_0

    .line 74
    .line 75
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    check-cast v5, Ljava/lang/String;

    .line 80
    .line 81
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    check-cast v5, Lcom/apple/android/music/model/CollectionItemView;

    .line 86
    .line 87
    if-eqz v5, :cond_2

    .line 88
    .line 89
    invoke-interface {v5, v4}, Lcom/apple/android/music/model/CollectionItemView;->addSocialProfile(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_3
    return-void
.end method

.method public getAdditionalBadgingMap()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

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
    iget-object p0, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PageModuleResponse;->getContentItems()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getFeaturedContentItemId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PageModuleResponse;->getFeaturedContentItemId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getFeaturedContentType()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PageModuleResponse;->getFeaturedContentType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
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
    iget-object p0, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->itemIds:Ljava/util/Collection;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPageContentItemId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PageModuleResponse;->getPageContentItemId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getPageContentType()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PageModuleResponse;->getPageContentType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getPageModuleResponse()Lcom/apple/android/music/model/PageModuleResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRootPageModule()Lcom/apple/android/music/model/PageModule;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PageModuleResponse;->getRootPageModule()Lcom/apple/android/music/model/PageModule;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public queryForEpisodeInfo()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PageModuleResponse;->queryForEpisodeInfo()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public queryForLibraryAlbumInfo()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PageModuleResponse;->queryForLibraryAlbumInfo()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public queryForLibraryPlaylistInfo()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PageModuleResponse;->queryForLibraryPlaylistInfo()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public queryForLibrarySongInfo()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PageModuleResponse;->queryForLibrarySongInfo()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public queryForLibraryVideoInfo()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PageModuleResponse;->queryForLibraryVideoInfo()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public queryForMatchedAlbumInfo()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PageModuleResponse;->queryForMatchedAlbumInfo()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public queryForMoviesInfo()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/social/SocialCompositeResponse;->pageModuleResponse:Lcom/apple/android/music/model/PageModuleResponse;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PageModuleResponse;->queryForMoviesInfo()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
