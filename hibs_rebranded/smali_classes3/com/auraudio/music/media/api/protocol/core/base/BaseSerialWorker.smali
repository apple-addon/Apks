.class public abstract Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/media/api/protocol/core/base/SerialWorker;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;
    }
.end annotation


# static fields
.field public static final ERROR_NO_SERIALPORT_OPENED:Ljava/lang/String; = "SerialPort hasn\'t been opened!"

.field public static final ERROR_OPEN_SERIAL_FAILED:Ljava/lang/String; = "Open SerialPort failed!"

.field public static final TAG:Ljava/lang/String; = "SerialWorker"


# instance fields
.field protected mInputStream:Ljava/io/InputStream;

.field private mLogRecv:Z

.field private mLogSend:Z

.field protected mOutputStream:Ljava/io/OutputStream;

.field private mReadThread:Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;

.field protected final mSerialExecutor:Ljava/util/concurrent/ExecutorService;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mLogSend:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mLogRecv:Z

    .line 8
    .line 9
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mSerialExecutor:Ljava/util/concurrent/ExecutorService;

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic a(Ljava/util/concurrent/Callable;Lja/D;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->lambda$getRxObservable$2(Ljava/util/concurrent/Callable;Lja/D;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Ljava/util/concurrent/Callable;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->lambda$asyncCallOnExecutor$1(Ljava/util/concurrent/Callable;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;[BII)Ljava/lang/Void;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->lambda$sendBytes$4([BII)Ljava/lang/Void;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic d(Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;Ljava/io/InputStream;Ljava/io/OutputStream;)Ljava/lang/Void;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->lambda$doProcess$0(Ljava/io/InputStream;Ljava/io/OutputStream;)Ljava/lang/Void;

    move-result-object p0

    return-object p0
.end method

.method private declared-synchronized doStartRead(Ljava/io/InputStream;Ljava/io/OutputStream;)Ljava/lang/Void;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/media/api/protocol/core/base/OpenSerialException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Ljava/io/BufferedInputStream;

    .line 3
    .line 4
    invoke-direct {v0, p1}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    .line 5
    .line 6
    .line 7
    iput-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mInputStream:Ljava/io/InputStream;

    .line 8
    .line 9
    new-instance p1, Ljava/io/BufferedOutputStream;

    .line 10
    .line 11
    invoke-direct {p1, p2}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mOutputStream:Ljava/io/OutputStream;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->startReadThread()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    monitor-exit p0

    .line 20
    const/4 p1, 0x0

    .line 21
    return-object p1

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception p1

    .line 25
    :try_start_1
    new-instance p2, Ljava/lang/Exception;

    .line 26
    .line 27
    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->close()V

    .line 34
    .line 35
    .line 36
    new-instance p2, Lcom/auraudio/music/media/api/protocol/core/base/OpenSerialException;

    .line 37
    .line 38
    const-string v0, "Open SerialPort failed!"

    .line 39
    .line 40
    invoke-direct {p2, v0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/OpenSerialException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    :goto_0
    monitor-exit p0

    .line 45
    throw p1
.end method

.method public static synthetic e(Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;[BII)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->lambda$syncSendBytes$3([BII)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static synthetic lambda$asyncCallOnExecutor$1(Ljava/util/concurrent/Callable;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-interface {p0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p0}, Lcom/auraudio/music/media/api/protocol/core/base/Callback;->onSuccess(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catch_0
    move-exception p0

    .line 12
    const-string v0, "###"

    .line 13
    .line 14
    const-string v1, "###asyncCallOnExecutor error###"

    .line 15
    .line 16
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-interface {p1, p0}, Lcom/auraudio/music/media/api/protocol/core/base/Callback;->onFailure(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    :goto_0
    return-void
.end method

.method private synthetic lambda$doProcess$0(Ljava/io/InputStream;Ljava/io/OutputStream;)Ljava/lang/Void;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->doStartRead(Ljava/io/InputStream;Ljava/io/OutputStream;)Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method private static synthetic lambda$getRxObservable$2(Ljava/util/concurrent/Callable;Lja/D;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    invoke-interface {p0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p1}, Lja/D;->isDisposed()Z

    .line 8
    .line 9
    .line 10
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 11
    if-nez v2, :cond_1

    .line 12
    .line 13
    :try_start_1
    invoke-interface {p1, p0}, Lja/k;->onNext(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1}, Lja/k;->onComplete()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_1

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    const/4 v2, 0x1

    .line 22
    goto :goto_0

    .line 23
    :catchall_1
    move-exception p0

    .line 24
    const/4 v2, 0x0

    .line 25
    :goto_0
    if-eqz v2, :cond_0

    .line 26
    .line 27
    invoke-static {p0}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    invoke-interface {p1}, Lja/D;->isDisposed()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_1

    .line 36
    .line 37
    :try_start_2
    invoke-interface {p1, p0}, Lja/k;->onError(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :catchall_2
    move-exception p1

    .line 42
    new-instance v2, Lpa/a;

    .line 43
    .line 44
    const/4 v3, 0x2

    .line 45
    new-array v3, v3, [Ljava/lang/Throwable;

    .line 46
    .line 47
    aput-object p0, v3, v1

    .line 48
    .line 49
    aput-object p1, v3, v0

    .line 50
    .line 51
    invoke-direct {v2, v3}, Lpa/a;-><init>([Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    invoke-static {v2}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    :cond_1
    :goto_1
    return-void
.end method

.method private synthetic lambda$sendBytes$4([BII)Ljava/lang/Void;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->rawSend([BII)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    return-object p1
.end method

.method private synthetic lambda$syncSendBytes$3([BII)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->rawSend([BII)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    return-object p1
.end method


# virtual methods
.method public asyncCallOnExecutor(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/Callable;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/ExecutorService;",
            "Ljava/util/concurrent/Callable<",
            "*>;",
            "Lcom/auraudio/music/media/api/protocol/core/base/Callback;",
            ")V"
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, Lcom/auraudio/music/media/api/protocol/core/base/c;

    .line 2
    .line 3
    invoke-direct {v0, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/base/c;-><init>(Ljava/util/concurrent/Callable;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catch_0
    move-exception p1

    .line 11
    if-eqz p3, :cond_0

    .line 12
    .line 13
    invoke-interface {p3, p1}, Lcom/auraudio/music/media/api/protocol/core/base/Callback;->onFailure(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    :goto_0
    return-void
.end method

.method public asyncCallOnSerialThread(Ljava/util/concurrent/Callable;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Callable<",
            "*>;",
            "Lcom/auraudio/music/media/api/protocol/core/base/Callback;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mSerialExecutor:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1, p2}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->asyncCallOnExecutor(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/Callable;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public callOnExecutor(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/Callable;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/ExecutorService;",
            "Ljava/util/concurrent/Callable<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;,
            Lcom/auraudio/music/media/api/protocol/core/base/OpenSerialException;,
            Ljava/io/IOException;,
            Ljava/util/concurrent/TimeoutException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p1, p2}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 2
    .line 3
    .line 4
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    :try_start_1
    invoke-interface {p1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_0

    .line 9
    return-object p1

    .line 10
    :catch_0
    move-exception p1

    .line 11
    goto :goto_0

    .line 12
    :catch_1
    move-exception p2

    .line 13
    goto :goto_1

    .line 14
    :goto_0
    throw p1

    .line 15
    :catch_2
    move-exception p2

    .line 16
    const/4 p1, 0x0

    .line 17
    :goto_1
    if-eqz p1, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-interface {p1, v0}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    throw p2
.end method

.method public callOnSerialThread(Ljava/util/concurrent/Callable;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;,
            Lcom/auraudio/music/media/api/protocol/core/base/OpenSerialException;,
            Ljava/io/IOException;,
            Ljava/util/concurrent/TimeoutException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mSerialExecutor:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->callOnExecutor(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public declared-synchronized close()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mReadThread:Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    :try_start_1
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    goto :goto_7

    .line 12
    :catch_0
    move-exception v0

    .line 13
    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 14
    .line 15
    .line 16
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mOutputStream:Ljava/io/OutputStream;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    :try_start_3
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 22
    .line 23
    .line 24
    :goto_1
    :try_start_4
    iput-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mOutputStream:Ljava/io/OutputStream;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 25
    .line 26
    goto :goto_3

    .line 27
    :catchall_1
    move-exception v0

    .line 28
    goto :goto_2

    .line 29
    :catch_1
    move-exception v0

    .line 30
    :try_start_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :goto_2
    :try_start_6
    iput-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mOutputStream:Ljava/io/OutputStream;

    .line 35
    .line 36
    throw v0

    .line 37
    :cond_1
    :goto_3
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mInputStream:Ljava/io/InputStream;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    :try_start_7
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 42
    .line 43
    .line 44
    :goto_4
    :try_start_8
    iput-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mInputStream:Ljava/io/InputStream;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 45
    .line 46
    goto :goto_6

    .line 47
    :catchall_2
    move-exception v0

    .line 48
    goto :goto_5

    .line 49
    :catch_2
    move-exception v0

    .line 50
    :try_start_9
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 51
    .line 52
    .line 53
    goto :goto_4

    .line 54
    :goto_5
    :try_start_a
    iput-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mInputStream:Ljava/io/InputStream;

    .line 55
    .line 56
    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 57
    :cond_2
    :goto_6
    monitor-exit p0

    .line 58
    return-void

    .line 59
    :goto_7
    monitor-exit p0

    .line 60
    throw v0
.end method

.method public doProcess(Ljava/io/InputStream;Ljava/io/OutputStream;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/media/api/protocol/core/base/e;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/media/api/protocol/core/base/e;-><init>(Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;Ljava/io/InputStream;Ljava/io/OutputStream;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, p3}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->asyncCallOnSerialThread(Ljava/util/concurrent/Callable;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public enableLog(ZZ)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mLogSend:Z

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mLogRecv:Z

    .line 4
    .line 5
    return-void
.end method

.method public getRxObservable(Ljava/util/concurrent/Callable;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/media/api/protocol/core/base/d;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/d;-><init>(Ljava/util/concurrent/Callable;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public abstract handleValidData(Lcom/auraudio/music/media/api/protocol/core/base/ValidData;Lcom/auraudio/music/media/api/protocol/core/base/DataReceiver;)V
.end method

.method public isLogRecv()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mLogRecv:Z

    .line 2
    .line 3
    return v0
.end method

.method public isLogSend()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mLogSend:Z

    .line 2
    .line 3
    return v0
.end method

.method public abstract newReceiver()Lcom/auraudio/music/media/api/protocol/core/base/DataReceiver;
    .annotation build Lf/Q;
    .end annotation
.end method

.method public notifyRunningReceive(Z)V
    .locals 0

    return-void
.end method

.method public abstract onReceiveData([BII)V
.end method

.method public rawSend([B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/auraudio/music/media/api/protocol/core/base/OpenSerialException;
        }
    .end annotation

    .line 7
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->rawSend([BII)V

    return-void
.end method

.method public rawSend([BII)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/auraudio/music/media/api/protocol/core/base/OpenSerialException;
        }
    .end annotation

    const/4 v0, 0x1

    if-ge p3, v0, :cond_0

    return-void

    .line 1
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->isLogSend()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Send="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v1, 0x0

    invoke-static {p1, v1, p3}, Lcom/auraudio/music/media/api/protocol/core/base/Util;->bytes2HexStr([BII)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "SerialWorker"

    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 3
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mOutputStream:Ljava/io/OutputStream;

    if-eqz v0, :cond_2

    .line 4
    invoke-virtual {v0, p1, p2, p3}, Ljava/io/OutputStream;->write([BII)V

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mOutputStream:Ljava/io/OutputStream;

    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V

    return-void

    .line 6
    :cond_2
    new-instance p1, Lcom/auraudio/music/media/api/protocol/core/base/OpenSerialException;

    const-string p2, "SerialPort hasn\'t been opened!"

    invoke-direct {p1, p2}, Lcom/auraudio/music/media/api/protocol/core/base/OpenSerialException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public declared-synchronized release()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->close()V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mSerialExecutor:Ljava/util/concurrent/ExecutorService;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdown()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    monitor-exit p0

    .line 14
    throw v0
.end method

.method public sendBytes([BIILcom/auraudio/music/media/api/protocol/core/base/Callback;)V
    .locals 1
    .param p4    # Lcom/auraudio/music/media/api/protocol/core/base/Callback;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII",
            "Lcom/auraudio/music/media/api/protocol/core/base/Callback<",
            "Ljava/lang/Void;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/media/api/protocol/core/base/a;

    invoke-direct {v0, p0, p1, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/base/a;-><init>(Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;[BII)V

    invoke-virtual {p0, v0, p4}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->asyncCallOnSerialThread(Ljava/util/concurrent/Callable;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V

    return-void
.end method

.method public sendBytes([BLcom/auraudio/music/media/api/protocol/core/base/Callback;)V
    .locals 2
    .param p2    # Lcom/auraudio/music/media/api/protocol/core/base/Callback;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Lcom/auraudio/music/media/api/protocol/core/base/Callback<",
            "Ljava/lang/Void;",
            ">;)V"
        }
    .end annotation

    .line 2
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0, p2}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->sendBytes([BIILcom/auraudio/music/media/api/protocol/core/base/Callback;)V

    return-void
.end method

.method public startReadThread()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;-><init>(Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mReadThread:Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public syncSendBytes([B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->syncSendBytes([BII)V

    return-void
.end method

.method public syncSendBytes([BII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/media/api/protocol/core/base/b;

    invoke-direct {v0, p0, p1, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/base/b;-><init>(Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;[BII)V

    invoke-virtual {p0, v0}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->callOnSerialThread(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    return-void
.end method

.method public syncSendBytesNoThrow([B)V
    .locals 2

    .line 2
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->syncSendBytesNoThrow([BII)V

    return-void
.end method

.method public syncSendBytesNoThrow([BII)V
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->syncSendBytes([BII)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method
