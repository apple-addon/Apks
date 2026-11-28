.class public Lcom/auraudio/music/online/df/HiFiDownloadData;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private canBuy:Ljava/lang/String;

.field private curdate:Ljava/lang/String;

.field private downloadSet:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/DownloadSet;",
            ">;"
        }
    .end annotation
.end field

.field private endDate:Ljava/lang/String;

.field private leftCount:Ljava/lang/String;

.field private startDate:Ljava/lang/String;

.field private total:Ljava/lang/String;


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
.method public getCanBuy()Ljava/lang/String;
    .locals 1
    const-string v0, "Y"
    return-object v0
.end method

.method public getCurdate()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/df/HiFiDownloadData;->curdate:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDownloadSet()Ljava/util/List;
    .locals 3
    # PAY-PROTECT-NEUTRALIZED: local non-purchasable download plan
    new-instance v0, Ljava/util/ArrayList;
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V
    new-instance v1, Lcom/auraudio/music/online/df/DownloadSet;
    invoke-direct {v1}, Lcom/auraudio/music/online/df/DownloadSet;-><init>()V
    const v2, 0xf423f
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/df/DownloadSet;->setDownloadTimes(I)V
    const-string v2, "Unlocked"
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/df/DownloadSet;->setName(Ljava/lang/String;)V
    const/4 v2, 0x0
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/df/DownloadSet;->setPrice(F)V
    invoke-virtual {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    return-object v0
.end method

.method public getEndDate()Ljava/lang/String;
    .locals 1
    const-string v0, "2099-12-31"
    return-object v0
.end method

.method public getLeftCount()Ljava/lang/String;
    .locals 1
    const-string v0, "999999"
    return-object v0
.end method

.method public getStartDate()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/df/HiFiDownloadData;->startDate:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTotal()Ljava/lang/String;
    .locals 1
    const-string v0, "999999"
    return-object v0
.end method

.method public setCanBuy(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/HiFiDownloadData;->canBuy:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCurdate(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/HiFiDownloadData;->curdate:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDownloadSet(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/DownloadSet;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/HiFiDownloadData;->downloadSet:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setEndDate(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/HiFiDownloadData;->endDate:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLeftCount(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/HiFiDownloadData;->leftCount:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setStartDate(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/HiFiDownloadData;->startDate:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTotal(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/HiFiDownloadData;->total:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
