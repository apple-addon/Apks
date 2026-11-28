.class public Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/onlinesource/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$OwnerBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$FeaturedArtistsBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$GenresBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean;
    }
.end annotation


# instance fields
.field private created_at:J

.field private description:Ljava/lang/String;

.field private duration:I

.field private featured_artists:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$FeaturedArtistsBean;",
            ">;"
        }
    .end annotation
.end field

.field private genres:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$GenresBean;",
            ">;"
        }
    .end annotation
.end field

.field private id:J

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

.field private owner:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$OwnerBean;

.field private public_at:J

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
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean;",
            ">;"
        }
    .end annotation
.end field

.field private timestamp_position:J

.field private tracks:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean;

.field private tracks_count:I

.field private updated_at:J

.field private users_count:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getCreated_at()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->created_at:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->description:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDuration()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->duration:I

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
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$FeaturedArtistsBean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->featured_artists:Ljava/util/List;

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
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$GenresBean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->genres:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->id:J

    .line 2
    .line 3
    return-wide v0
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->image_rectangle:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->image_rectangle_mini:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->images:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->images150:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->images300:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItem(I)Lcom/auraudio/music/online/onlinesource/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->getTracks()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean;->getItems()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/auraudio/music/online/onlinesource/a;

    .line 14
    .line 15
    return-object p1
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOwner()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$OwnerBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->owner:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$OwnerBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPublic_at()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->public_at:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSize()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->getTracks()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean;->getItems()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->stores:Ljava/util/List;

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
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->tags:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTimestamp_position()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->timestamp_position:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getTotalNumberOfItems()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->getTracks_count()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public getTracks()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->tracks:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTracks_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->tracks_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getUpdated_at()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->updated_at:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getUsers_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->users_count:I

    .line 2
    .line 3
    return v0
.end method

.method public isIs_collaborative()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->is_collaborative:Z

    .line 2
    .line 3
    return v0
.end method

.method public isIs_featured()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->is_featured:Z

    .line 2
    .line 3
    return v0
.end method

.method public isIs_public()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->is_public:Z

    .line 2
    .line 3
    return v0
.end method

.method public setCreated_at(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->created_at:J

    .line 2
    .line 3
    return-void
.end method

.method public setDescription(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->description:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDuration(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->duration:I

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
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$FeaturedArtistsBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->featured_artists:Ljava/util/List;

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
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$GenresBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->genres:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->id:J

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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->image_rectangle:Ljava/util/List;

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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->image_rectangle_mini:Ljava/util/List;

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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->images:Ljava/util/List;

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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->images150:Ljava/util/List;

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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->images300:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setIs_collaborative(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->is_collaborative:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIs_featured(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->is_featured:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIs_public(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->is_public:Z

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setOwner(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$OwnerBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->owner:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$OwnerBean;

    .line 2
    .line 3
    return-void
.end method

.method public setPublic_at(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->public_at:J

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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->stores:Ljava/util/List;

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
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->tags:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setTimestamp_position(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->timestamp_position:J

    .line 2
    .line 3
    return-void
.end method

.method public setTracks(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->tracks:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean;

    .line 2
    .line 3
    return-void
.end method

.method public setTracks_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->tracks_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setUpdated_at(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->updated_at:J

    .line 2
    .line 3
    return-void
.end method

.method public setUsers_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->users_count:I

    .line 2
    .line 3
    return-void
.end method
