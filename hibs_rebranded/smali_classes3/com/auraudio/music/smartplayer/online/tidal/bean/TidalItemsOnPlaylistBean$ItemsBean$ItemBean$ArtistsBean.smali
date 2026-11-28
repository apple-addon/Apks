.class public Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$ArtistsBean;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ArtistsBean"
.end annotation


# instance fields
.field private id:I

.field private name:Ljava/lang/String;

.field private type:Ljava/lang/String;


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
.method public getId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$ArtistsBean;->id:I

    .line 2
    .line 3
    return v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$ArtistsBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$ArtistsBean;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$ArtistsBean;->id:I

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$ArtistsBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$ArtistsBean;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
