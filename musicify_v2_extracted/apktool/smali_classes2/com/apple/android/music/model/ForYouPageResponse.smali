.class public Lcom/apple/android/music/model/ForYouPageResponse;
.super Lcom/apple/android/music/model/BaseStorePlatformResponse;
.source "MusicApp"


# static fields
.field public static final PAGE_SHELF_ITEM_SIZE:I = 0x10


# instance fields
.field private date:Ljava/util/Date;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "timestamp"
    .end annotation
.end field

.field private pageData:Lcom/apple/android/music/model/PageModule;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/RecommendationsTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "recommendations"
    .end annotation
.end field

.field public socialNetworks:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "socialNetworkData"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/SocialNetwork;",
            ">;"
        }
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

.method private static collectItemIds(Lcom/apple/android/music/model/PageModule;Ljava/util/Set;)V
    .locals 3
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
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/16 v2, 0x10

    .line 14
    .line 15
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-interface {v0, v2, v1}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {p1, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Lcom/apple/android/music/model/PageModule;

    .line 46
    .line 47
    invoke-static {v0, p1}, Lcom/apple/android/music/model/ForYouPageResponse;->collectItemIds(Lcom/apple/android/music/model/PageModule;Ljava/util/Set;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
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

.method public getDate()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ForYouPageResponse;->date:Ljava/util/Date;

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
    iget-object v0, p0, Lcom/apple/android/music/model/ForYouPageResponse;->pageData:Lcom/apple/android/music/model/PageModule;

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
    iget-object p0, p0, Lcom/apple/android/music/model/ForYouPageResponse;->pageData:Lcom/apple/android/music/model/PageModule;

    .line 14
    .line 15
    invoke-static {p0, v0}, Lcom/apple/android/music/model/ForYouPageResponse;->collectItemIds(Lcom/apple/android/music/model/PageModule;Ljava/util/Set;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public getRootPageModule()Lcom/apple/android/music/model/PageModule;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ForYouPageResponse;->pageData:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    return-object p0
.end method

.method public queryForLibraryPlaylistInfo()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public queryForMatchedAlbumInfo()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public removeSocialContent()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/ForYouPageResponse;->pageData:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/model/ForYouPageResponse;->pageData:Lcom/apple/android/music/model/PageModule;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lcom/apple/android/music/model/PageModule;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getKind()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const/16 v2, 0x6f

    .line 38
    .line 39
    if-eq v1, v2, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getKind()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    const/16 v1, 0x71

    .line 46
    .line 47
    if-ne v0, v1, :cond_0

    .line 48
    .line 49
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    return-void
.end method

.method public removeSocialUpsell()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/ForYouPageResponse;->pageData:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/model/ForYouPageResponse;->pageData:Lcom/apple/android/music/model/PageModule;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lcom/apple/android/music/model/PageModule;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getKind()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/16 v1, 0x70

    .line 38
    .line 39
    if-ne v0, v1, :cond_0

    .line 40
    .line 41
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-void
.end method

.method public replaceSocialFriendRecommendation(Lcom/apple/android/music/model/RecommendedFriendsResponse;)V
    .locals 4

    .line 1
    iget-object v0, p1, Lcom/apple/android/music/model/RecommendedFriendsResponse;->recommendedFriends:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p1, Lcom/apple/android/music/model/RecommendedFriendsResponse;->recommendedFriends:Lcom/apple/android/music/model/PageModule;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v0, v2

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    move v0, v1

    .line 27
    :goto_1
    iget-object v3, p1, Lcom/apple/android/music/model/RecommendedFriendsResponse;->recommendedFriends:Lcom/apple/android/music/model/PageModule;

    .line 28
    .line 29
    invoke-virtual {v3}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    if-eqz v3, :cond_3

    .line 34
    .line 35
    iget-object v3, p1, Lcom/apple/android/music/model/RecommendedFriendsResponse;->recommendedFriends:Lcom/apple/android/music/model/PageModule;

    .line 36
    .line 37
    invoke-virtual {v3}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_2

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    move v1, v2

    .line 49
    :cond_3
    :goto_2
    iget-object v2, p0, Lcom/apple/android/music/model/ForYouPageResponse;->pageData:Lcom/apple/android/music/model/PageModule;

    .line 50
    .line 51
    if-eqz v2, :cond_5

    .line 52
    .line 53
    invoke-virtual {v2}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    if-eqz v2, :cond_5

    .line 58
    .line 59
    if-nez v0, :cond_5

    .line 60
    .line 61
    if-nez v1, :cond_5

    .line 62
    .line 63
    iget-object p0, p0, Lcom/apple/android/music/model/ForYouPageResponse;->pageData:Lcom/apple/android/music/model/PageModule;

    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    :cond_4
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_5

    .line 78
    .line 79
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Lcom/apple/android/music/model/PageModule;

    .line 84
    .line 85
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getKind()I

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    const/16 v2, 0x6f

    .line 90
    .line 91
    if-ne v1, v2, :cond_4

    .line 92
    .line 93
    iget-object v1, p1, Lcom/apple/android/music/model/RecommendedFriendsResponse;->recommendedFriends:Lcom/apple/android/music/model/PageModule;

    .line 94
    .line 95
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/PageModule;->setContentIds(Ljava/util/List;)V

    .line 100
    .line 101
    .line 102
    iget-object v1, p1, Lcom/apple/android/music/model/RecommendedFriendsResponse;->recommendedFriends:Lcom/apple/android/music/model/PageModule;

    .line 103
    .line 104
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/PageModule;->setContentItems(Ljava/util/List;)V

    .line 109
    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_5
    return-void
.end method
