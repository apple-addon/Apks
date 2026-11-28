.class final Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "LoadTask"
.end annotation


# instance fields
.field volatile isCancele:Z

.field private final mDone:Ljava/util/concurrent/CountDownLatch;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;

.field waiting:Z


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/concurrent/CountDownLatch;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-direct {p1, v0}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->mDone:Ljava/util/concurrent/CountDownLatch;

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->isCancele:Z

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public cancel()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->isCancele:Z

    .line 3
    .line 4
    return v0
.end method

.method public doInBackground()Landroid/database/Cursor;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->onLoadInBackground()Landroid/database/Cursor;

    .line 4
    .line 5
    .line 6
    move-result-object v0
    :try_end_0
    .catch Landroid/os/OperationCanceledException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->isCancelled()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    return-object v0

    .line 17
    :cond_0
    throw v0
.end method

.method public isCancelled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->isCancele:Z

    .line 2
    .line 3
    return v0
.end method

.method public onCancelled(Landroid/database/Cursor;)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->dispatchOnCancelled(Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;Landroid/database/Cursor;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->mDone:Ljava/util/concurrent/CountDownLatch;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->mDone:Ljava/util/concurrent/CountDownLatch;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 16
    .line 17
    .line 18
    throw p1
.end method

.method public onPostExecute(Landroid/database/Cursor;)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->dispatchOnLoadComplete(Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;Landroid/database/Cursor;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->mDone:Ljava/util/concurrent/CountDownLatch;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->mDone:Ljava/util/concurrent/CountDownLatch;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 16
    .line 17
    .line 18
    throw p1
.end method

.method public run()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->waiting:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->executePendingTask()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public startLoad()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 4
    .line 5
    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask$2;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask$1;

    .line 35
    .line 36
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public waitForLoader()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->mDone:Ljava/util/concurrent/CountDownLatch;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->await()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    :catch_0
    return-void
.end method
