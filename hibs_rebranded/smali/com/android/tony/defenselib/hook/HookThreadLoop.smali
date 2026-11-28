.class public Lcom/android/tony/defenselib/hook/HookThreadLoop;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/tony/defenselib/hook/IHook;


# instance fields
.field private volatile isHooked:Z

.field private mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

.field private mOriginHandler:Ljava/lang/Thread$UncaughtExceptionHandler;


# direct methods
.method public constructor <init>(Lcom/android/tony/defenselib/handler/ExceptionDispatcher;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/android/tony/defenselib/hook/HookThreadLoop;->mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/android/tony/defenselib/hook/HookThreadLoop;Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/android/tony/defenselib/hook/HookThreadLoop;->lambda$hook$0(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    return-void
.end method

.method private synthetic lambda$hook$0(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-static {v0}, Lcom/android/tony/defenselib/hook/SafeMode;->setIsSafeMode(Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/android/tony/defenselib/hook/HookThreadLoop;->mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-static {p2}, Lcom/android/tony/defenselib/handler/ExceptionDispatcher;->hasExemptException(Ljava/lang/Throwable;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    :try_start_0
    iget-object v0, p0, Lcom/android/tony/defenselib/hook/HookThreadLoop;->mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

    .line 26
    .line 27
    invoke-virtual {v0, p1, p2}, Lcom/android/tony/defenselib/handler/ExceptionDispatcher;->uncaughtExceptionHappened(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catch_0
    iget-object v0, p0, Lcom/android/tony/defenselib/hook/HookThreadLoop;->mOriginHandler:Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 32
    .line 33
    invoke-interface {v0, p1, p2}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-ne p1, v0, :cond_2

    .line 45
    .line 46
    invoke-static {p2}, Lcom/android/tony/defenselib/handler/ExceptionDispatcher;->hasExemptException(Ljava/lang/Throwable;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    iget-object v0, p0, Lcom/android/tony/defenselib/hook/HookThreadLoop;->mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

    .line 53
    .line 54
    invoke-virtual {p0, v0}, Lcom/android/tony/defenselib/hook/HookThreadLoop;->enterSafeModeKeepLoop(Lcom/android/tony/defenselib/handler/ExceptionDispatcher;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    invoke-static {p2}, Lcom/android/tony/defenselib/handler/ExceptionDispatcher;->hasExemptException(Ljava/lang/Throwable;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    iget-object v0, p0, Lcom/android/tony/defenselib/hook/HookThreadLoop;->mOriginHandler:Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 64
    .line 65
    invoke-interface {v0, p1, p2}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    :cond_3
    return-void
.end method


# virtual methods
.method public enterSafeModeKeepLoop(Lcom/android/tony/defenselib/handler/ExceptionDispatcher;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/android/tony/defenselib/hook/SafeMode;->isIsSafeMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-static {v0}, Lcom/android/tony/defenselib/hook/SafeMode;->setIsSafeMode(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    :try_start_0
    invoke-static {}, Landroid/os/Looper;->loop()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    if-eqz p1, :cond_2

    .line 17
    .line 18
    invoke-static {v0}, Lcom/android/tony/defenselib/handler/ExceptionDispatcher;->hasExemptException(Ljava/lang/Throwable;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    :try_start_1
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {p1, v1, v0}, Lcom/android/tony/defenselib/handler/ExceptionDispatcher;->uncaughtExceptionHappened(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catch_0
    iget-object v1, p0, Lcom/android/tony/defenselib/hook/HookThreadLoop;->mOriginHandler:Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 37
    .line 38
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-interface {v1, v2, v0}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-object p1, p0, Lcom/android/tony/defenselib/hook/HookThreadLoop;->mOriginHandler:Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 51
    .line 52
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-interface {p1, v1, v0}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/android/tony/defenselib/hook/HookThreadLoop;->isHooked()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-nez v0, :cond_0

    .line 69
    .line 70
    :goto_1
    return-void
.end method

.method public hook()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/android/tony/defenselib/hook/HookThreadLoop;->isHooked()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/android/tony/defenselib/hook/HookThreadLoop;->mOriginHandler:Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 13
    .line 14
    new-instance v0, LF2/b;

    .line 15
    .line 16
    invoke-direct {v0, p0}, LF2/b;-><init>(Lcom/android/tony/defenselib/hook/HookThreadLoop;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    .line 20
    .line 21
    .line 22
    monitor-enter p0

    .line 23
    const/4 v0, 0x1

    .line 24
    :try_start_0
    iput-boolean v0, p0, Lcom/android/tony/defenselib/hook/HookThreadLoop;->isHooked:Z

    .line 25
    .line 26
    monitor-exit p0

    .line 27
    return-void

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw v0
.end method

.method public isHooked()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/android/tony/defenselib/hook/HookThreadLoop;->isHooked:Z

    .line 2
    .line 3
    return v0
.end method

.method public unHook()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/android/tony/defenselib/hook/HookThreadLoop;->isHooked()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/android/tony/defenselib/hook/HookThreadLoop;->mOriginHandler:Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 9
    .line 10
    invoke-static {v0}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    .line 11
    .line 12
    .line 13
    monitor-enter p0

    .line 14
    const/4 v0, 0x0

    .line 15
    :try_start_0
    iput-boolean v0, p0, Lcom/android/tony/defenselib/hook/HookThreadLoop;->isHooked:Z

    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw v0
.end method
