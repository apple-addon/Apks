.class public Lcom/auraudio/music/helpers/TimeRecordHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static mInstance:Lcom/auraudio/music/helpers/TimeRecordHelper;


# instance fields
.field mLastTime:J

.field mTimeStart:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/auraudio/music/helpers/TimeRecordHelper;->mLastTime:J

    .line 7
    .line 8
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/helpers/TimeRecordHelper;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/TimeRecordHelper;->mInstance:Lcom/auraudio/music/helpers/TimeRecordHelper;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/helpers/TimeRecordHelper;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/helpers/TimeRecordHelper;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/helpers/TimeRecordHelper;->mInstance:Lcom/auraudio/music/helpers/TimeRecordHelper;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/helpers/TimeRecordHelper;->mInstance:Lcom/auraudio/music/helpers/TimeRecordHelper;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public initTime()V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lcom/auraudio/music/helpers/TimeRecordHelper;->mTimeStart:J

    .line 6
    .line 7
    return-void
.end method

.method public printlnText(Ljava/lang/String;)V
    .locals 6

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 6
    .line 7
    new-instance v3, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v4, "tag-n debug 12-8 time: "

    .line 13
    .line 14
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    iget-wide v4, p0, Lcom/auraudio/music/helpers/TimeRecordHelper;->mTimeStart:J

    .line 18
    .line 19
    sub-long v4, v0, v4

    .line 20
    .line 21
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v4, " "

    .line 25
    .line 26
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    iget-wide v4, p0, Lcom/auraudio/music/helpers/TimeRecordHelper;->mLastTime:J

    .line 30
    .line 31
    sub-long v4, v0, v4

    .line 32
    .line 33
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v4, "  "

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {v2, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iput-wide v0, p0, Lcom/auraudio/music/helpers/TimeRecordHelper;->mLastTime:J

    .line 52
    .line 53
    return-void
.end method
