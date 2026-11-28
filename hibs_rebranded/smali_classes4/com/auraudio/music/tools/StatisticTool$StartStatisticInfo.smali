.class public Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/StatisticTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "StartStatisticInfo"
.end annotation


# instance fields
.field private endTime:J

.field private startTime:J

.field final synthetic this$0:Lcom/auraudio/music/tools/StatisticTool;

.field private times:J


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/StatisticTool;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;->this$0:Lcom/auraudio/music/tools/StatisticTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-wide p2, p0, Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;->startTime:J

    .line 7
    .line 8
    const-wide/16 p1, 0x0

    .line 9
    .line 10
    iput-wide p1, p0, Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;->times:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public getEndTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;->endTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getStartTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;->startTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getTimes()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;->times:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public setEndTime(J)V
    .locals 2

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;->endTime:J

    .line 2
    .line 3
    iget-wide v0, p0, Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;->startTime:J

    .line 4
    .line 5
    sub-long/2addr p1, v0

    .line 6
    const-wide/16 v0, 0x3e8

    .line 7
    .line 8
    div-long/2addr p1, v0

    .line 9
    iput-wide p1, p0, Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;->times:J

    .line 10
    .line 11
    return-void
.end method

.method public setStartTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;->startTime:J

    .line 2
    .line 3
    return-void
.end method
