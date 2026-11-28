.class public Lcom/apple/android/music/model/FollowRecommendationsResponse;
.super Lcom/apple/android/music/model/BaseStorePlatformResponse;
.source "MusicApp"


# instance fields
.field private follows:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "recommendedEntities"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/FollowRecommendation;",
            ">;"
        }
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
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/model/FollowRecommendationsResponse;->follows:Ljava/util/List;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/model/PageModule;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/apple/android/music/model/FollowRecommendationsResponse;->rootPageModule:Lcom/apple/android/music/model/PageModule;

    .line 14
    .line 15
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

.method public getFollows()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/FollowRecommendation;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/FollowRecommendationsResponse;->follows:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getItemIds()Ljava/util/Collection;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/model/FollowRecommendationsResponse;->follows:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/model/FollowRecommendationsResponse;->follows:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Lcom/apple/android/music/model/FollowRecommendation;

    .line 29
    .line 30
    invoke-virtual {v2}, Lcom/apple/android/music/model/FollowRecommendation;->getId()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/FollowRecommendationsResponse;->rootPageModule:Lcom/apple/android/music/model/PageModule;

    .line 39
    .line 40
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/PageModule;->setContentIds(Ljava/util/List;)V

    .line 41
    .line 42
    .line 43
    return-object v0
.end method

.method public getRootPageModule()Lcom/apple/android/music/model/PageModule;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/FollowRecommendationsResponse;->rootPageModule:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    const-string v1, "Followed Genres"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/PageModule;->setTitle(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/model/FollowRecommendationsResponse;->rootPageModule:Lcom/apple/android/music/model/PageModule;

    .line 9
    .line 10
    return-object p0
.end method
