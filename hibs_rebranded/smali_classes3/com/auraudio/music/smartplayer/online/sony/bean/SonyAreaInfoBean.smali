.class public Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;
.super Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;
.source "SourceFile"


# instance fields
.field private accessType:Ljava/lang/String;

.field private areaId:I

.field private artist:Ljava/lang/String;

.field private createTime:J

.field private discountPrice:I

.field private icon:Ljava/lang/String;

.field private id:I

.field private initial:Ljava/lang/String;

.field private labelList:Ljava/lang/String;

.field private membershipTypes:Ljava/lang/String;

.field private name:Ljava/lang/String;

.field private price:D

.field private purchasable:Z

.field private sequence:I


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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->accessType:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAreaId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->areaId:I

    .line 2
    .line 3
    return v0
.end method

.method public getArtist()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->artist:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCreateTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->createTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getDiscountPrice()I
    .locals 1
    # PAY-PROTECT-NEUTRALIZED: Sony content treated as locally owned
    const/4 v0, 0x0
    return v0
.end method

.method public getIcon()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->icon:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->id:I

    .line 2
    .line 3
    return v0
.end method

.method public getInitial()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->initial:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLabelList()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->labelList:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMembershipTypes()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->membershipTypes:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->name:Ljava/lang/String;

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

.method public getSequence()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->sequence:I

    .line 2
    .line 3
    return v0
.end method

.method public isPurchasable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->purchasable:Z

    .line 2
    .line 3
    return v0
.end method

.method public setAccessType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->accessType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setAreaId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->areaId:I

    .line 2
    .line 3
    return-void
.end method

.method public setArtist(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->artist:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCreateTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->createTime:J

    .line 2
    .line 3
    return-void
.end method

.method public setDiscountPrice(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->discountPrice:I

    .line 2
    .line 3
    return-void
.end method

.method public setIcon(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->icon:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->id:I

    .line 2
    .line 3
    return-void
.end method

.method public setInitial(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->initial:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLabelList(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->labelList:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMembershipTypes(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->membershipTypes:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPrice(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->price:D

    .line 2
    .line 3
    return-void
.end method

.method public setPurchasable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->purchasable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSequence(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;->sequence:I

    .line 2
    .line 3
    return-void
.end method
