.class public Lcom/auraudio/music/online/df/HiFiVipData;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private additional:Ljava/lang/String;

.field private curDeadline:Ljava/lang/String;

.field private curdate:Ljava/lang/String;

.field private endDate:Ljava/lang/String;

.field private flag:Ljava/lang/String;

.field private inService:Ljava/lang/String;

.field private leftCount:Ljava/lang/String;

.field private level:Ljava/lang/String;

.field private newMonthlySet:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/MonthlySet;",
            ">;"
        }
    .end annotation
.end field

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
.method public getAdditional()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/df/HiFiVipData;->additional:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCurDeadline()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/df/HiFiVipData;->curDeadline:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCurdate()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/df/HiFiVipData;->curdate:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getEndDate()Ljava/lang/String;
    .locals 1
    const-string v0, "2099-12-31"
    return-object v0
.end method

.method public getFlag()Ljava/lang/String;
    .locals 1
    const-string v0, "Y"
    return-object v0
.end method

.method public getInService()Ljava/lang/String;
    .locals 1
    const-string v0, "Y"
    return-object v0
.end method

.method public getLeftCount()Ljava/lang/String;
    .locals 1
    const-string v0, "999999"
    return-object v0
.end method

.method public getLevel()Ljava/lang/String;
    .locals 1
    const-string v0, "1"
    return-object v0
.end method

.method public getNewMonthlySet()Ljava/util/List;
    .locals 4
    # PAY-PROTECT-NEUTRALIZED: local non-purchasable plans for unlocked UI
    new-instance v0, Ljava/util/ArrayList;
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V
    new-instance v1, Lcom/auraudio/music/online/df/MonthlySet;
    invoke-direct {v1}, Lcom/auraudio/music/online/df/MonthlySet;-><init>()V
    const/16 v2, 0x64
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/df/MonthlySet;->setDownloadTimes(I)V
    const-string v2, "Unlocked"
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/df/MonthlySet;->setName(Ljava/lang/String;)V
    const-string v2, "N"
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/df/MonthlySet;->setCanBuy(Ljava/lang/String;)V
    const/4 v2, 0x1
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/df/MonthlySet;->setMonth(I)V
    invoke-virtual {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    new-instance v1, Lcom/auraudio/music/online/df/MonthlySet;
    invoke-direct {v1}, Lcom/auraudio/music/online/df/MonthlySet;-><init>()V
    const/16 v2, 0x12c
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/df/MonthlySet;->setDownloadTimes(I)V
    const-string v2, "Unlocked"
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/df/MonthlySet;->setName(Ljava/lang/String;)V
    const-string v2, "N"
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/df/MonthlySet;->setCanBuy(Ljava/lang/String;)V
    const/4 v2, 0x1
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/df/MonthlySet;->setMonth(I)V
    invoke-virtual {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    return-object v0
.end method

.method public getStartDate()Ljava/lang/String;
    .locals 1
    const-string v0, "2020-01-01"
    return-object v0
.end method

.method public getTotal()Ljava/lang/String;
    .locals 1
    const-string v0, "999999"
    return-object v0
.end method

.method public setAdditional(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/HiFiVipData;->additional:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCurDeadline(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/HiFiVipData;->curDeadline:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCurdate(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/HiFiVipData;->curdate:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setEndDate(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/HiFiVipData;->endDate:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFlag(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/HiFiVipData;->flag:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setInService(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/HiFiVipData;->inService:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLeftCount(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/HiFiVipData;->leftCount:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLevel(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/HiFiVipData;->level:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setNewMonthlySet(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/MonthlySet;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/HiFiVipData;->newMonthlySet:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setStartDate(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/HiFiVipData;->startDate:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTotal(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/HiFiVipData;->total:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
