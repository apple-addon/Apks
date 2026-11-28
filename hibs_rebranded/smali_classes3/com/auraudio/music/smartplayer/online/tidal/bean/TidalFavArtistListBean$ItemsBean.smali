.class public Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavArtistListBean$ItemsBean;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavArtistListBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ItemsBean"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavArtistListBean$ItemsBean$ItemBean;
    }
.end annotation


# instance fields
.field private created:Ljava/lang/String;

.field private item:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavArtistListBean$ItemsBean$ItemBean;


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
.method public getCreated()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavArtistListBean$ItemsBean;->created:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItem()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavArtistListBean$ItemsBean$ItemBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavArtistListBean$ItemsBean;->item:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavArtistListBean$ItemsBean$ItemBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public setCreated(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavArtistListBean$ItemsBean;->created:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setItem(Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavArtistListBean$ItemsBean$ItemBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavArtistListBean$ItemsBean;->item:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavArtistListBean$ItemsBean$ItemBean;

    .line 2
    .line 3
    return-void
.end method
