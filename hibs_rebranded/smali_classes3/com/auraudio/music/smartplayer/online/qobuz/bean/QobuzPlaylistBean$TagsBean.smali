.class public Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "TagsBean"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean$GenreTagBean;
    }
.end annotation


# instance fields
.field private color:Ljava/lang/String;

.field private featured_tag_id:Ljava/lang/String;

.field private genre_tag:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean$GenreTagBean;

.field private is_discover:Z

.field private name_json:Ljava/lang/String;

.field private slug:Ljava/lang/String;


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
.method public getColor()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean;->color:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFeatured_tag_id()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean;->featured_tag_id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getGenre_tag()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean$GenreTagBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean;->genre_tag:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean$GenreTagBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName_json()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean;->name_json:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSlug()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean;->slug:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isIs_discover()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean;->is_discover:Z

    .line 2
    .line 3
    return v0
.end method

.method public setColor(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean;->color:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFeatured_tag_id(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean;->featured_tag_id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setGenre_tag(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean$GenreTagBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean;->genre_tag:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean$GenreTagBean;

    .line 2
    .line 3
    return-void
.end method

.method public setIs_discover(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean;->is_discover:Z

    .line 2
    .line 3
    return-void
.end method

.method public setName_json(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean;->name_json:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSlug(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TagsBean;->slug:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
