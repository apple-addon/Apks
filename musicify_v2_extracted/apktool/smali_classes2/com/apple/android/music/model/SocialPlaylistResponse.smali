.class public Lcom/apple/android/music/model/SocialPlaylistResponse;
.super Lcom/apple/android/music/model/BaseStorePlatformResponse;
.source "MusicApp"


# instance fields
.field private ids:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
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
    iput-object v0, p0, Lcom/apple/android/music/model/SocialPlaylistResponse;->ids:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic getItemIds()Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/SocialPlaylistResponse;->getItemIds()Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public getItemIds()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/model/SocialPlaylistResponse;->ids:Ljava/util/List;

    return-object p0
.end method

.method public queryForLibraryPlaylistInfo()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
