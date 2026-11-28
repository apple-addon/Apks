.class public abstract Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;
.super Landroid/content/Loader;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/content/Loader<",
        "Landroid/database/Cursor;",
        ">;"
    }
.end annotation


# static fields
.field static final DEBUG:Z = false

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field volatile mCancellingTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

.field mCursor:Landroid/database/Cursor;

.field mHandler:Landroid/os/Handler;

.field mLastLoadCompleteTime:J

.field protected mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

.field volatile mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

.field mUpdateThrottle:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Landroid/content/Loader;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, -0x2710

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mLastLoadCompleteTime:J

    .line 7
    .line 8
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public cancelLoadInBackground()V
    .locals 0

    return-void
.end method

.method public deliverResult(Landroid/database/Cursor;)V
    .locals 2

    .line 2
    invoke-virtual {p0}, Landroid/content/Loader;->isReset()Z

    move-result v0

    if-eqz v0, :cond_1

    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    :cond_0
    return-void

    .line 4
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mCursor:Landroid/database/Cursor;

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mCursor:Landroid/database/Cursor;

    .line 6
    invoke-virtual {p0}, Landroid/content/Loader;->isStarted()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 7
    invoke-super {p0, p1}, Landroid/content/Loader;->deliverResult(Ljava/lang/Object;)V

    :cond_2
    if-eqz v0, :cond_3

    if-eq v0, p1, :cond_3

    .line 8
    invoke-interface {v0}, Landroid/database/Cursor;->isClosed()Z

    move-result p1

    if-nez p1, :cond_3

    .line 9
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    :cond_3
    return-void
.end method

.method public bridge synthetic deliverResult(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/database/Cursor;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->deliverResult(Landroid/database/Cursor;)V

    return-void
.end method

.method public dispatchOnCancelled(Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;Landroid/database/Cursor;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->onCanceled(Landroid/database/Cursor;)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mCancellingTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 5
    .line 6
    if-ne p2, p1, :cond_0

    .line 7
    .line 8
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide p1

    .line 12
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mLastLoadCompleteTime:J

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mCancellingTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/content/Loader;->deliverCancellation()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->executePendingTask()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public dispatchOnLoadComplete(Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;Landroid/database/Cursor;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->dispatchOnCancelled(Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;Landroid/database/Cursor;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/content/Loader;->isAbandoned()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->onCanceled(Landroid/database/Cursor;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mLastLoadCompleteTime:J

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->deliverResult(Landroid/database/Cursor;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    return-void
.end method

.method public executePendingTask()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mCancellingTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 6
    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 10
    .line 11
    iget-boolean v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->waiting:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    iput-boolean v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->waiting:Z

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mHandler:Landroid/os/Handler;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mUpdateThrottle:J

    .line 28
    .line 29
    const-wide/16 v2, 0x0

    .line 30
    .line 31
    cmp-long v4, v0, v2

    .line 32
    .line 33
    if-lez v4, :cond_1

    .line 34
    .line 35
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    iget-wide v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mLastLoadCompleteTime:J

    .line 40
    .line 41
    iget-wide v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mUpdateThrottle:J

    .line 42
    .line 43
    add-long/2addr v2, v4

    .line 44
    cmp-long v4, v0, v2

    .line 45
    .line 46
    if-gez v4, :cond_1

    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 49
    .line 50
    const/4 v1, 0x1

    .line 51
    iput-boolean v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->waiting:Z

    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mHandler:Landroid/os/Handler;

    .line 54
    .line 55
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 56
    .line 57
    iget-wide v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mLastLoadCompleteTime:J

    .line 58
    .line 59
    iget-wide v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mUpdateThrottle:J

    .line 60
    .line 61
    add-long/2addr v2, v4

    .line 62
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postAtTime(Ljava/lang/Runnable;J)Z

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->startLoad()V

    .line 69
    .line 70
    .line 71
    :cond_2
    return-void
.end method

.method public isLoadInBackgroundCanceled()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mCancellingTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public onCancelLoad()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_4

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mCancellingTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 12
    .line 13
    iget-boolean v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->waiting:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 18
    .line 19
    iput-boolean v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->waiting:Z

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mHandler:Landroid/os/Handler;

    .line 22
    .line 23
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 24
    .line 25
    invoke-virtual {v0, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 29
    .line 30
    return v1

    .line 31
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 32
    .line 33
    iget-boolean v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->waiting:Z

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 38
    .line 39
    iput-boolean v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->waiting:Z

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mHandler:Landroid/os/Handler;

    .line 42
    .line 43
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 44
    .line 45
    invoke-virtual {v0, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 46
    .line 47
    .line 48
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 49
    .line 50
    return v1

    .line 51
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->cancel()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 60
    .line 61
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mCancellingTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->cancelLoadInBackground()V

    .line 64
    .line 65
    .line 66
    :cond_3
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 67
    .line 68
    return v0

    .line 69
    :cond_4
    return v1
.end method

.method public onCanceled(Landroid/database/Cursor;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Landroid/database/Cursor;->isClosed()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public onForceLoad()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/content/Loader;->onForceLoad()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/content/Loader;->cancelLoad()Z

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->executePendingTask()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public abstract onLoadInBackground()Landroid/database/Cursor;
.end method

.method public onReset()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/content/Loader;->onReset()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->onStopLoading()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mCursor:Landroid/database/Cursor;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Landroid/database/Cursor;->isClosed()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mCursor:Landroid/database/Cursor;

    .line 18
    .line 19
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 20
    .line 21
    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mCursor:Landroid/database/Cursor;

    .line 24
    .line 25
    return-void
.end method

.method public onStartLoading()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mCursor:Landroid/database/Cursor;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->deliverResult(Landroid/database/Cursor;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0}, Landroid/content/Loader;->takeContentChanged()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mCursor:Landroid/database/Cursor;

    .line 15
    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    :cond_1
    invoke-virtual {p0}, Landroid/content/Loader;->forceLoad()V

    .line 19
    .line 20
    .line 21
    :cond_2
    return-void
.end method

.method public onStopLoading()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/content/Loader;->cancelLoad()Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setUpdateThrottle(J)V
    .locals 3

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mUpdateThrottle:J

    .line 2
    .line 3
    const-wide/16 v0, 0x0

    .line 4
    .line 5
    cmp-long v2, p1, v0

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    new-instance p1, Landroid/os/Handler;

    .line 10
    .line 11
    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mHandler:Landroid/os/Handler;

    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public waitForLoader()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mTask:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->waitForLoader()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
