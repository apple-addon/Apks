.class public Lcom/android/tony/defenselib/handler/ExceptionDispatcher;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private mIExceptionHandler:Lcom/android/tony/defenselib/handler/IExceptionHandler;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static hasExemptException(Ljava/lang/Throwable;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p0, Lcom/android/tony/defenselib/exception/ExemptCaughtException;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    return v0

    .line 22
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-static {p0}, Lcom/android/tony/defenselib/handler/ExceptionDispatcher;->hasExemptException(Ljava/lang/Throwable;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    return p0
.end method

.method private maybeChoreographerException(Ljava/lang/Throwable;)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-nez p1, :cond_1

    .line 10
    .line 11
    return v0

    .line 12
    :cond_1
    array-length v1, p1

    .line 13
    const/4 v2, 0x1

    .line 14
    sub-int/2addr v1, v2

    .line 15
    :goto_0
    const/4 v3, -0x1

    .line 16
    if-le v1, v3, :cond_4

    .line 17
    .line 18
    array-length v3, p1

    .line 19
    sub-int/2addr v3, v1

    .line 20
    const/16 v4, 0x14

    .line 21
    .line 22
    if-le v3, v4, :cond_2

    .line 23
    .line 24
    return v0

    .line 25
    :cond_2
    aget-object v3, p1, v1

    .line 26
    .line 27
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    const-string v5, "android.view.Choreographer"

    .line 32
    .line 33
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_3

    .line 38
    .line 39
    const-string v4, "Choreographer.java"

    .line 40
    .line 41
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_3

    .line 50
    .line 51
    const-string v4, "doFrame"

    .line 52
    .line 53
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-eqz v3, :cond_3

    .line 62
    .line 63
    return v2

    .line 64
    :cond_3
    add-int/lit8 v1, v1, -0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_4
    return v0
.end method


# virtual methods
.method public setIExceptionHandler(Lcom/android/tony/defenselib/handler/IExceptionHandler;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/android/tony/defenselib/handler/ExceptionDispatcher;->mIExceptionHandler:Lcom/android/tony/defenselib/handler/IExceptionHandler;

    .line 2
    .line 3
    return-void
.end method

.method public final uncaughtExceptionHappened(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/android/tony/defenselib/exception/ExemptCaughtException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/android/tony/defenselib/handler/ExceptionDispatcher;->mIExceptionHandler:Lcom/android/tony/defenselib/handler/IExceptionHandler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    invoke-static {}, Lcom/android/tony/defenselib/hook/SafeMode;->isIsSafeMode()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-direct {p0, p2}, Lcom/android/tony/defenselib/handler/ExceptionDispatcher;->maybeChoreographerException(Ljava/lang/Throwable;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-interface {v0, p1, p2, v1, v2}, Lcom/android/tony/defenselib/handler/IExceptionHandler;->onCaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;ZZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    new-instance p2, Lcom/android/tony/defenselib/exception/ExemptCaughtException;

    .line 20
    .line 21
    invoke-direct {p2, p1}, Lcom/android/tony/defenselib/exception/ExemptCaughtException;-><init>(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    throw p2
.end method
