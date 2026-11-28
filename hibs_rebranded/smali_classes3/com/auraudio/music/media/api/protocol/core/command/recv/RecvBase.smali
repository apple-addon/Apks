.class public Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;


# instance fields
.field private final cmd:I

.field protected final data:[B

.field private final mAllPack:[B

.field private final mRecvTime:J


# direct methods
.method public constructor <init>([B[BI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;->mAllPack:[B

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;->data:[B

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;->cmd:I

    .line 9
    .line 10
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    iput-wide p1, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;->mRecvTime:J

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public getAllPack()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;->mAllPack:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public getCmd()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;->cmd:I

    .line 2
    .line 3
    return v0
.end method

.method public getData()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;->data:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public getRecvTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;->mRecvTime:J

    .line 2
    .line 3
    return-wide v0
.end method
