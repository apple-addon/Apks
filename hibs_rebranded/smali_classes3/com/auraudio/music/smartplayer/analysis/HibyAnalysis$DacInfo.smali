.class Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "DacInfo"
.end annotation


# instance fields
.field beginTime:J

.field endTime:J

.field pid:Ljava/lang/String;

.field product:Ljava/lang/String;

.field usbVersion:I

.field vid:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;->pid:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;->vid:Ljava/lang/String;

    .line 4
    iput p3, p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;->usbVersion:I

    .line 5
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;->product:Ljava/lang/String;

    .line 6
    iput-wide p5, p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;->beginTime:J

    return-void
.end method


# virtual methods
.method public getBeginTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;->beginTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getEndTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;->endTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;->pid:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getProduct()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;->product:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUsbVersion()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;->usbVersion:I

    .line 2
    .line 3
    return v0
.end method

.method public getVid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;->vid:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setBeginTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;->beginTime:J

    .line 2
    .line 3
    return-void
.end method

.method public setEndTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;->endTime:J

    .line 2
    .line 3
    return-void
.end method

.method public setPid(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;->pid:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setProduct(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;->product:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUsbVersion(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;->usbVersion:I

    .line 2
    .line 3
    return-void
.end method

.method public setVid(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;->vid:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
