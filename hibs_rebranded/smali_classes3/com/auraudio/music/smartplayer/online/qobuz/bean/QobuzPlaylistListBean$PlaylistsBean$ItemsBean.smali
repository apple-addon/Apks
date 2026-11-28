.class public Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;
.super Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ItemsBean"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$OwnerBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$GenresBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$TagsBean;
    }
.end annotation


# instance fields
.field private created_at:I

.field private description:Ljava/lang/String;

.field private duration:I

.field private featured_artists:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "*>;"
        }
    .end annotation
.end field

.field private genres:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$GenresBean;",
            ">;"
        }
    .end annotation
.end field

.field private id:I

.field private image_rectangle:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private image_rectangle_mini:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private images:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private images150:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private images300:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private is_collaborative:Z

.field private is_featured:Z

.field private is_public:Z

.field private name:Ljava/lang/String;

.field private owner:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$OwnerBean;

.field private public_at:I

.field private stores:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private tags:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$TagsBean;",
            ">;"
        }
    .end annotation
.end field

.field private tracks_count:I

.field private updated_at:I

.field private users_count:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getAlbumId()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;->getAlbumId()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getAlbumName()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;->getAlbumName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getArtistId()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getOwner()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$OwnerBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getOwner()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$OwnerBean;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$OwnerBean;->getId()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    int-to-long v0, v0

    .line 19
    return-wide v0
.end method

.method public getArtistName()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getOwner()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$OwnerBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, ""

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getOwner()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$OwnerBean;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$OwnerBean;->getName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public getContentId()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getId()Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ""

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public getCover()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getImage_rectangle()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getImage_rectangle()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-lez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getImage_rectangle()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Ljava/lang/String;

    .line 27
    .line 28
    goto/16 :goto_0

    .line 29
    .line 30
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getImages300()Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getImages300()Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-lez v0, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getImages300()Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Ljava/lang/String;

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getImages150()Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getImages150()Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-lez v0, :cond_2

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getImages150()Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Ljava/lang/String;

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getImage_rectangle_mini()Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    if-eqz v0, :cond_3

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getImage_rectangle_mini()Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-lez v0, :cond_3

    .line 99
    .line 100
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getImage_rectangle_mini()Ljava/util/List;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Ljava/lang/String;

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getImages()Ljava/util/List;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    if-eqz v0, :cond_4

    .line 116
    .line 117
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getImages()Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-lez v0, :cond_4

    .line 126
    .line 127
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getImages()Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    check-cast v0, Ljava/lang/String;

    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_4
    const-string v0, ""

    .line 139
    .line 140
    :goto_0
    return-object v0
.end method

.method public getCreated_at()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->created_at:I

    .line 2
    .line 3
    return v0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->description:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDuration()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->duration:I

    .line 2
    .line 3
    return v0
.end method

.method public getFeatured_artists()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->featured_artists:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getGenres()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$GenresBean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->genres:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->id:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getImage_rectangle()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->image_rectangle:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getImage_rectangle_mini()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->image_rectangle_mini:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getImages()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->images:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getImages150()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->images150:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getImages300()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->images300:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItemId()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->id:I

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, ""

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOwner()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$OwnerBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->owner:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$OwnerBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPublic_at()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->public_at:I

    .line 2
    .line 3
    return v0
.end method

.method public getStores()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->stores:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTags()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$TagsBean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->tags:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getTrackNumber()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getTracks_count()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public getTracks_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->tracks_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "playlists"

    .line 2
    .line 3
    return-object v0
.end method

.method public getUpdated_at()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->updated_at:I

    .line 2
    .line 3
    return v0
.end method

.method public getUsers_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->users_count:I

    .line 2
    .line 3
    return v0
.end method

.method public isIs_collaborative()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->is_collaborative:Z

    .line 2
    .line 3
    return v0
.end method

.method public isIs_featured()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->is_featured:Z

    .line 2
    .line 3
    return v0
.end method

.method public isIs_public()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->is_public:Z

    .line 2
    .line 3
    return v0
.end method

.method public setCreated_at(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->created_at:I

    .line 2
    .line 3
    return-void
.end method

.method public setDescription(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->description:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDuration(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->duration:I

    .line 2
    .line 3
    return-void
.end method

.method public setFeatured_artists(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->featured_artists:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setGenres(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$GenresBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->genres:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->id:I

    .line 2
    .line 3
    return-void
.end method

.method public setImage_rectangle(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->image_rectangle:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setImage_rectangle_mini(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->image_rectangle_mini:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setImages(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->images:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setImages150(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->images150:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setImages300(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->images300:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setIs_collaborative(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->is_collaborative:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIs_featured(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->is_featured:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIs_public(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->is_public:Z

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setOwner(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$OwnerBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->owner:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$OwnerBean;

    .line 2
    .line 3
    return-void
.end method

.method public setPublic_at(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->public_at:I

    .line 2
    .line 3
    return-void
.end method

.method public setStores(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->stores:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setTags(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$TagsBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->tags:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setTracks_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->tracks_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setUpdated_at(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->updated_at:I

    .line 2
    .line 3
    return-void
.end method

.method public setUsers_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->users_count:I

    .line 2
    .line 3
    return-void
.end method
