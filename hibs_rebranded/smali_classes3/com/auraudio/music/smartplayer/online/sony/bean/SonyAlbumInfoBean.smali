.class public Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;
.super Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;
.source "SourceFile"


# instance fields
.field private accessType:Ljava/lang/String;

.field private artist:Ljava/lang/String;

.field private discountPrice:D

.field private id:Ljava/lang/String;

.field private labelList:Ljava/lang/String;

.field private labelList4Download:Ljava/lang/String;

.field private membershipTypes:Ljava/lang/String;

.field private name:Ljava/lang/String;

.field private price:D

.field private purchasable:Z

.field private small:Ljava/lang/String;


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
.method public getAccessType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->accessType:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getArtist()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->artist:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDiscountPrice()D
    .locals 2
    # PAY-PROTECT-NEUTRALIZED: Sony content treated as locally owned
    const-wide/16 v0, 0x0
    return-wide v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLabelList()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->labelList:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLabelList4Download()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->labelList4Download:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMembershipTypes()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->membershipTypes:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPrice()D
    .locals 2
    # PAY-PROTECT-NEUTRALIZED: Sony content treated as locally owned
    const-wide/16 v0, 0x0
    return-wide v0
.end method

.method public getSmall()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->small:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isPurchasable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->purchasable:Z

    .line 2
    .line 3
    return v0
.end method

.method public setAccessType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->accessType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setArtist(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->artist:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDiscountPrice(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->discountPrice:D

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLabelList(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->labelList:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLabelList4Download(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->labelList4Download:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMembershipTypes(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->membershipTypes:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPrice(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->price:D

    .line 2
    .line 3
    return-void
.end method

.method public setPurchasable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->purchasable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSmall(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->small:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
