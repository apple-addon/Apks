.class public Lcom/apple/android/music/model/SocialNetworkFriendsResponse;
.super Lcom/apple/android/music/model/BaseStorePlatformResponse;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/SocialNetworkFriendsResponse$SocialNetworkConnections;
    }
.end annotation


# instance fields
.field private fromNetwork:Lcom/apple/android/music/model/SocialNetwork;

.field private socialNetworkConnections:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "socialNetworkConnections"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/SocialNetworkFriendsResponse$SocialNetworkConnections;",
            ">;"
        }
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
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/model/SocialNetworkFriendsResponse;->socialNetworkConnections:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getFromNetwork()Lcom/apple/android/music/model/SocialNetwork;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialNetworkFriendsResponse;->fromNetwork:Lcom/apple/android/music/model/SocialNetwork;

    .line 2
    .line 3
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
    iget-object v0, p0, Lcom/apple/android/music/model/SocialNetworkFriendsResponse;->socialNetworkConnections:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/model/SocialNetworkFriendsResponse;->socialNetworkConnections:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/model/SocialNetworkFriendsResponse;->socialNetworkConnections:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Lcom/apple/android/music/model/SocialNetworkFriendsResponse$SocialNetworkConnections;

    .line 33
    .line 34
    invoke-virtual {v1}, Lcom/apple/android/music/model/SocialNetworkFriendsResponse$SocialNetworkConnections;->getId()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    return-object v0

    .line 43
    :cond_1
    const/4 p0, 0x0

    .line 44
    return-object p0
.end method

.method public getListOfSocialProfiles()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/SocialProfile;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/model/SocialNetworkFriendsResponse;->socialNetworkConnections:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lcom/apple/android/music/model/SocialNetworkFriendsResponse$SocialNetworkConnections;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseStorePlatformResponse;->getContentItems()Ljava/util/Map;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v2}, Lcom/apple/android/music/model/SocialNetworkFriendsResponse$SocialNetworkConnections;->getId()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Lcom/apple/android/music/model/SocialProfile;

    .line 37
    .line 38
    iget-object v4, p0, Lcom/apple/android/music/model/SocialNetworkFriendsResponse;->fromNetwork:Lcom/apple/android/music/model/SocialNetwork;

    .line 39
    .line 40
    invoke-virtual {v4}, Lcom/apple/android/music/model/SocialNetwork;->getImageUrl()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v3, v4}, Lcom/apple/android/music/model/SocialProfile;->setNetworkBadgeUrl(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget-object v2, v2, Lcom/apple/android/music/model/SocialNetworkFriendsResponse$SocialNetworkConnections;->stringForDisplay:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v3, v2}, Lcom/apple/android/music/model/BaseContentItem;->setSecondarySubTitle(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    return-object v0
.end method

.method public setFromNetwork(Lcom/apple/android/music/model/SocialNetwork;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/SocialNetworkFriendsResponse;->fromNetwork:Lcom/apple/android/music/model/SocialNetwork;

    .line 2
    .line 3
    return-void
.end method
