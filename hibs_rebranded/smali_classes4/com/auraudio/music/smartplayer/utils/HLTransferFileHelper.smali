.class public Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;
    }
.end annotation


# static fields
.field private static BATCH_LENGTH:I = 0xa00000


# instance fields
.field private final STATE_SEND_FILE_DATA_END:I

.field private final STATE_SEND_FILE_DATA_FAILED:I

.field private final STATE_SEND_FILE_DATA_START:I

.field private final STATE_SEND_FILE_INIT_END:I

.field private final STATE_SEND_FILE_INIT_FAILED:I

.field private final STATE_SEND_FILE_INIT_START:I

.field private final TAG:Ljava/lang/String;

.field private mDatas:[B

.field mOnTransferFileListener:Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;

.field private mState:I

.field private mTransferBatchLength:I

.field private mTransferCount:I

.field private mTransferCount_Current:I

.field private mTransferFileLength:I

.field private mTransferFilePath:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "HLTransferFileHelper"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mState:I

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->STATE_SEND_FILE_INIT_START:I

    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    iput v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->STATE_SEND_FILE_INIT_END:I

    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    iput v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->STATE_SEND_FILE_INIT_FAILED:I

    .line 19
    .line 20
    const/4 v0, 0x4

    .line 21
    iput v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->STATE_SEND_FILE_DATA_START:I

    .line 22
    .line 23
    const/4 v0, 0x5

    .line 24
    iput v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->STATE_SEND_FILE_DATA_END:I

    .line 25
    .line 26
    const/4 v0, 0x6

    .line 27
    iput v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->STATE_SEND_FILE_DATA_FAILED:I

    .line 28
    .line 29
    return-void
.end method

.method private getCopyOfRangeEnd()I
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->getCopyOfRangeStart()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferBatchLength:I

    .line 6
    .line 7
    add-int/2addr v0, v1

    .line 8
    iget v1, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferFileLength:I

    .line 9
    .line 10
    if-ge v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v1

    .line 14
    :goto_0
    return v0
.end method

.method private getCopyOfRangeStart()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferBatchLength:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferCount_Current:I

    .line 4
    .line 5
    mul-int v0, v0, v1

    .line 6
    .line 7
    iget v1, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferFileLength:I

    .line 8
    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v0, v1

    .line 13
    :goto_0
    return v0
.end method

.method private getLoopCount(II)I
    .locals 2

    .line 1
    int-to-double v0, p1

    .line 2
    int-to-double p1, p2

    .line 3
    div-double/2addr v0, p1

    .line 4
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 5
    .line 6
    .line 7
    move-result-wide p1

    .line 8
    double-to-int p1, p1

    .line 9
    return p1
.end method

.method private notifyOnSendFileDatasAction(III)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mOnTransferFileListener:Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;->onSendFileDatasAction(III)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private notifyOnSendFileDatasCallback(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mOnTransferFileListener:Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;->onSendFileDatasCallback(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private notifyOnSendFileInitAction(Ljava/lang/String;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mOnTransferFileListener:Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;->onSendFileInitAction(Ljava/lang/String;I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private notifyOnSendFileInitCallback(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mOnTransferFileListener:Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;->onSendFileInitCallback(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private sendFileDatas()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferFileLength:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferCount_Current:I

    .line 4
    .line 5
    iget v2, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferCount:I

    .line 6
    .line 7
    add-int/lit8 v2, v2, -0x1

    .line 8
    .line 9
    invoke-direct {p0, v0, v1, v2}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->notifyOnSendFileDatasAction(III)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x4

    .line 13
    iput v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mState:I

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->getCopyOfRangeStart()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->getCopyOfRangeEnd()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mDatas:[B

    .line 24
    .line 25
    invoke-static {v2, v0, v1}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    array-length v1, v0

    .line 30
    invoke-static {v0, v1}, Lcom/hiby/music/smartlink/controller/MediaControlService;->sendFileDatas([BI)Z

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method private sendFileInit(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->notifyOnSendFileInitAction(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p2}, Lcom/hiby/music/smartlink/controller/MediaControlService;->sendFileInit(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public isSending()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mState:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    return v1
.end method

.method public onSendFileDatas(I)V
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->notifyOnSendFileDatasCallback(I)V

    .line 2
    .line 3
    .line 4
    const-string v0, "HLTransferFileHelper"

    .line 5
    .line 6
    if-gez p1, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x6

    .line 9
    iput v1, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mState:I

    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "onSendFileDatas failed !!! "

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 33
    .line 34
    new-instance v1, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v2, "tag-n debug 10-10 onSendFileDatas() Max:"

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    iget v2, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferCount:I

    .line 45
    .line 46
    add-int/lit8 v2, v2, -0x1

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v2, "  Current:"

    .line 52
    .line 53
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget v2, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferCount_Current:I

    .line 57
    .line 58
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {p1, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget p1, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferCount_Current:I

    .line 69
    .line 70
    iget v1, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferCount:I

    .line 71
    .line 72
    add-int/lit8 v1, v1, -0x1

    .line 73
    .line 74
    if-ne p1, v1, :cond_1

    .line 75
    .line 76
    const/4 p1, 0x5

    .line 77
    iput p1, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mState:I

    .line 78
    .line 79
    const-string p1, "sendFileDatas() All send success !!!"

    .line 80
    .line 81
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 86
    .line 87
    iput p1, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferCount_Current:I

    .line 88
    .line 89
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->sendFileDatas()V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public onSendFileInit(I)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->notifyOnSendFileInitCallback(I)V

    .line 2
    .line 3
    .line 4
    if-gez p1, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x3

    .line 7
    iput v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mState:I

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v1, "onSendFileInit failed !!! "

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const-string v0, "HLTransferFileHelper"

    .line 27
    .line 28
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    const/4 p1, 0x2

    .line 33
    iput p1, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mState:I

    .line 34
    .line 35
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->sendFileDatas()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public sendFile(Ljava/lang/String;[B)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mState:I

    .line 3
    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mDatas:[B

    .line 5
    .line 6
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferFilePath:Ljava/lang/String;

    .line 7
    .line 8
    array-length p2, p2

    .line 9
    iput p2, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferFileLength:I

    .line 10
    .line 11
    sget v0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->BATCH_LENGTH:I

    .line 12
    .line 13
    iput v0, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferBatchLength:I

    .line 14
    .line 15
    invoke-direct {p0, p2, v0}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->getLoopCount(II)I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    iput p2, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferCount:I

    .line 20
    .line 21
    const/4 p2, 0x0

    .line 22
    iput p2, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferCount_Current:I

    .line 23
    .line 24
    iget p2, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mTransferFileLength:I

    .line 25
    .line 26
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->sendFileInit(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public setOnTransferFileListener(Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper;->mOnTransferFileListener:Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;

    .line 2
    .line 3
    return-void
.end method
