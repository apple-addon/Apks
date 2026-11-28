.class public Lcom/hiby/music/smartlink/source/ScanInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private directroy:Ljava/lang/String;

.field private isFinish:Z

.field private isReady:Z

.field private isScanAll:I

.field private scanCount:I

.field private showName:Ljava/lang/String;

.field private startResult:Z

.field private stopResult:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/ScanInfo;->reset()V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public getDirectory()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->directroy:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsFinish()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->isFinish:Z

    .line 2
    .line 3
    return v0
.end method

.method public getIsReady()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->isReady:Z

    .line 2
    .line 3
    return v0
.end method

.method public getIsScanAll()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->isScanAll:I

    .line 2
    .line 3
    return v0
.end method

.method public getScanCount()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->scanCount:I

    .line 2
    .line 3
    return v0
.end method

.method public getShowName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->showName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStartResult()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->startResult:Z

    .line 2
    .line 3
    return v0
.end method

.method public getStopResult()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->stopResult:Z

    .line 2
    .line 3
    return v0
.end method

.method public reset()V
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->isScanAll:I

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->isReady:Z

    .line 6
    .line 7
    const-string v1, ""

    .line 8
    .line 9
    iput-object v1, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->directroy:Ljava/lang/String;

    .line 10
    .line 11
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->isFinish:Z

    .line 12
    .line 13
    iput v0, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->scanCount:I

    .line 14
    .line 15
    iput-object v1, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->showName:Ljava/lang/String;

    .line 16
    .line 17
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->startResult:Z

    .line 18
    .line 19
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->stopResult:Z

    .line 20
    .line 21
    return-void
.end method

.method public setDirectory(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->directroy:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setIsReady(I)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p1, 0x0

    .line 6
    :goto_0
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->isReady:Z

    .line 7
    .line 8
    return-void
.end method

.method public setIsScanAll(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->isScanAll:I

    .line 2
    .line 3
    return-void
.end method

.method public setScanState(IILjava/lang/String;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p1, 0x0

    .line 6
    :goto_0
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->isFinish:Z

    .line 7
    .line 8
    iput p2, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->scanCount:I

    .line 9
    .line 10
    iput-object p3, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->showName:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method

.method public setStartResult(I)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p1, 0x0

    .line 6
    :goto_0
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->startResult:Z

    .line 7
    .line 8
    return-void
.end method

.method public setStopResult(I)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p1, 0x0

    .line 6
    :goto_0
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/source/ScanInfo;->stopResult:Z

    .line 7
    .line 8
    return-void
.end method
