.class public Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lio/objectbox/annotation/Entity;
.end annotation


# instance fields
.field public album:Ljava/lang/String;

.field public albumArtist:Ljava/lang/String;

.field public albumCount:Ljava/lang/Integer;

.field public albumId:Ljava/lang/String;

.field public bitrate:Ljava/lang/Integer;

.field public childCount:Ljava/lang/Integer;

.field public collectionType:Ljava/lang/String;

.field public container:Ljava/lang/String;

.field public displayOrder:Ljava/lang/String;

.field public etag:Ljava/lang/String;

.field public fileName:Ljava/lang/String;

.field public forcedSortName:Ljava/lang/String;

.field public id:Ljava/lang/String;

.field public name:Ljava/lang/String;

.field public namespace:Ljava/lang/String;
    .annotation build LU9/n;
    .end annotation
.end field

.field public objId:J
    .annotation build LU9/l;
    .end annotation
.end field

.field public originalTitle:Ljava/lang/String;

.field public partCount:Ljava/lang/Integer;

.field public path:Ljava/lang/String;

.field public productionYear:Ljava/lang/Integer;

.field public seasonName:Ljava/lang/String;

.field public seriesCount:Ljava/lang/Integer;

.field public serverId:Ljava/lang/String;

.field public size:Ljava/lang/Long;

.field public songCount:Ljava/lang/Integer;

.field public sortName:Ljava/lang/String;

.field public status:Ljava/lang/String;

.field public type:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->name:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->originalTitle:Ljava/lang/String;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->serverId:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->id:Ljava/lang/String;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->etag:Ljava/lang/String;

    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->container:Ljava/lang/String;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->sortName:Ljava/lang/String;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->forcedSortName:Ljava/lang/String;

    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->path:Ljava/lang/String;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->size:Ljava/lang/Long;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->fileName:Ljava/lang/String;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->bitrate:Ljava/lang/Integer;

    .line 30
    .line 31
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->productionYear:Ljava/lang/Integer;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->type:Ljava/lang/String;

    .line 34
    .line 35
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->status:Ljava/lang/String;

    .line 36
    .line 37
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->album:Ljava/lang/String;

    .line 38
    .line 39
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->collectionType:Ljava/lang/String;

    .line 40
    .line 41
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->displayOrder:Ljava/lang/String;

    .line 42
    .line 43
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->albumId:Ljava/lang/String;

    .line 44
    .line 45
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->albumArtist:Ljava/lang/String;

    .line 46
    .line 47
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->seasonName:Ljava/lang/String;

    .line 48
    .line 49
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->partCount:Ljava/lang/Integer;

    .line 50
    .line 51
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->seriesCount:Ljava/lang/Integer;

    .line 52
    .line 53
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->albumCount:Ljava/lang/Integer;

    .line 54
    .line 55
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->songCount:Ljava/lang/Integer;

    .line 56
    .line 57
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->childCount:Ljava/lang/Integer;

    .line 58
    .line 59
    return-void
.end method

.method public static a(Ly4/d;Ljava/lang/String;)Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ly4/d;->getId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iput-object v1, v0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->id:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p0}, Ly4/d;->getName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iput-object v1, v0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->name:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p0}, Ly4/d;->j0()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iput-object v1, v0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->albumArtist:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p0}, Ly4/d;->C0()Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iput-object p0, v0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->childCount:Ljava/lang/Integer;

    .line 29
    .line 30
    iput-object p1, v0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->namespace:Ljava/lang/String;

    .line 31
    .line 32
    return-object v0
.end method

.method public static b(Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;)Ly4/d;
    .locals 2

    .line 1
    new-instance v0, Ly4/d;

    .line 2
    .line 3
    invoke-direct {v0}, Ly4/d;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->id:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ly4/d;->d5(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->name:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ly4/d;->G5(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->album:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ly4/d;->l4(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->albumArtist:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ly4/d;->m4(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->childCount:Ljava/lang/Integer;

    .line 27
    .line 28
    invoke-virtual {v0, p0}, Ly4/d;->F4(Ljava/lang/Integer;)V

    .line 29
    .line 30
    .line 31
    return-object v0
.end method
