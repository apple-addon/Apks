.class public final Lcom/auraudio/music/media/api/protocol/core/base/MyClock;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "MyClock"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static sleep(J)V
    .locals 1

    const/4 v0, 0x0

    .line 5
    invoke-static {p0, p1, v0}, Lcom/auraudio/music/media/api/protocol/core/base/MyClock;->sleep(JZ)V

    return-void
.end method

.method private static sleep(JZ)V
    .locals 8

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/protocol/core/base/MyClock;->uptimeMillis()J

    move-result-wide v0

    const/4 v2, 0x0

    move-wide v3, p0

    .line 2
    :cond_0
    :try_start_0
    invoke-static {v3, v4}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/4 v2, 0x1

    :goto_0
    add-long v3, v0, p0

    .line 3
    invoke-static {}, Lcom/auraudio/music/media/api/protocol/core/base/MyClock;->uptimeMillis()J

    move-result-wide v5

    sub-long/2addr v3, v5

    if-eqz p2, :cond_1

    const-wide/16 v5, 0x0

    cmp-long v7, v3, v5

    if-gtz v7, :cond_0

    :cond_1
    if-eqz v2, :cond_2

    .line 4
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    :cond_2
    return-void
.end method

.method public static sleepUntil(J)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, p1, v0}, Lcom/auraudio/music/media/api/protocol/core/base/MyClock;->sleep(JZ)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private static uptimeMillis()J
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method
