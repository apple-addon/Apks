.class public Lcom/android/tony/defenselib/hook/HookHandler;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/tony/defenselib/hook/IHook;


# instance fields
.field private volatile isHooked:Z

.field private mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

.field private mOriginCallback:Landroid/os/Handler$Callback;


# direct methods
.method public constructor <init>(Lcom/android/tony/defenselib/handler/ExceptionDispatcher;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/android/tony/defenselib/hook/HookHandler;->mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/android/tony/defenselib/hook/HookHandler;Landroid/os/Handler;Landroid/os/Message;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/android/tony/defenselib/hook/HookHandler;->lambda$hook$0(Landroid/os/Handler;Landroid/os/Message;)Z

    move-result p0

    return p0
.end method

.method private synthetic lambda$hook$0(Landroid/os/Handler;Landroid/os/Message;)Z
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/android/tony/defenselib/hook/HookHandler;->mOriginCallback:Landroid/os/Handler$Callback;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p2}, Landroid/os/Handler$Callback;->handleMessage(Landroid/os/Message;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 12
    .line 13
    .line 14
    goto :goto_1

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p1, p2}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :goto_0
    iget-object p2, p0, Lcom/android/tony/defenselib/hook/HookHandler;->mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

    .line 22
    .line 23
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p2, v0, p1}, Lcom/android/tony/defenselib/handler/ExceptionDispatcher;->uncaughtExceptionHappened(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    :goto_1
    const/4 p1, 0x1

    .line 35
    return p1
.end method


# virtual methods
.method public hook()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/android/tony/defenselib/hook/HookHandler;->isHooked()Z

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
    const/4 v0, 0x0

    .line 9
    :try_start_0
    const-string v1, "android.app.ActivityThread"

    .line 10
    .line 11
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "currentActivityThread"

    .line 16
    .line 17
    new-array v3, v0, [Ljava/lang/Class;

    .line 18
    .line 19
    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const/4 v3, 0x1

    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 25
    .line 26
    .line 27
    new-array v4, v0, [Ljava/lang/Object;

    .line 28
    .line 29
    const/4 v5, 0x0

    .line 30
    invoke-virtual {v2, v5, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    const-string v4, "mH"

    .line 35
    .line 36
    invoke-virtual {v1, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Landroid/os/Handler;

    .line 48
    .line 49
    const-class v2, Landroid/os/Handler;

    .line 50
    .line 51
    const-string v4, "mCallback"

    .line 52
    .line 53
    invoke-virtual {v2, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v2, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    check-cast v4, Landroid/os/Handler$Callback;

    .line 65
    .line 66
    iput-object v4, p0, Lcom/android/tony/defenselib/hook/HookHandler;->mOriginCallback:Landroid/os/Handler$Callback;

    .line 67
    .line 68
    new-instance v4, LF2/a;

    .line 69
    .line 70
    invoke-direct {v4, p0, v1}, LF2/a;-><init>(Lcom/android/tony/defenselib/hook/HookHandler;Landroid/os/Handler;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2, v1, v4}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 77
    :try_start_1
    iput-boolean v3, p0, Lcom/android/tony/defenselib/hook/HookHandler;->isHooked:Z

    .line 78
    .line 79
    monitor-exit p0

    .line 80
    goto :goto_0

    .line 81
    :catchall_0
    move-exception v1

    .line 82
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 83
    :try_start_2
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 84
    :catchall_1
    move-exception v1

    .line 85
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 86
    .line 87
    .line 88
    monitor-enter p0

    .line 89
    :try_start_3
    iput-boolean v0, p0, Lcom/android/tony/defenselib/hook/HookHandler;->isHooked:Z

    .line 90
    .line 91
    monitor-exit p0

    .line 92
    :goto_0
    return-void

    .line 93
    :catchall_2
    move-exception v0

    .line 94
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 95
    throw v0
.end method

.method public isHooked()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/android/tony/defenselib/hook/HookHandler;->isHooked:Z

    .line 2
    .line 3
    return v0
.end method

.method public unHook()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/android/tony/defenselib/hook/HookHandler;->isHooked()Z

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
    const/4 v0, 0x1

    .line 9
    :try_start_0
    const-string v1, "android.app.ActivityThread"

    .line 10
    .line 11
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "currentActivityThread"

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    new-array v4, v3, [Ljava/lang/Class;

    .line 19
    .line 20
    invoke-virtual {v1, v2, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 25
    .line 26
    .line 27
    new-array v4, v3, [Ljava/lang/Object;

    .line 28
    .line 29
    const/4 v5, 0x0

    .line 30
    invoke-virtual {v2, v5, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    const-string v4, "mH"

    .line 35
    .line 36
    invoke-virtual {v1, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Landroid/os/Handler;

    .line 48
    .line 49
    const-class v2, Landroid/os/Handler;

    .line 50
    .line 51
    const-string v4, "mCallback"

    .line 52
    .line 53
    invoke-virtual {v2, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v2, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 58
    .line 59
    .line 60
    iget-object v4, p0, Lcom/android/tony/defenselib/hook/HookHandler;->mOriginCallback:Landroid/os/Handler$Callback;

    .line 61
    .line 62
    invoke-virtual {v2, v1, v4}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 66
    :try_start_1
    iput-boolean v3, p0, Lcom/android/tony/defenselib/hook/HookHandler;->isHooked:Z

    .line 67
    .line 68
    monitor-exit p0

    .line 69
    goto :goto_0

    .line 70
    :catchall_0
    move-exception v1

    .line 71
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    :try_start_2
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 73
    :catchall_1
    move-exception v1

    .line 74
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 75
    .line 76
    .line 77
    monitor-enter p0

    .line 78
    :try_start_3
    iput-boolean v0, p0, Lcom/android/tony/defenselib/hook/HookHandler;->isHooked:Z

    .line 79
    .line 80
    monitor-exit p0

    .line 81
    :goto_0
    return-void

    .line 82
    :catchall_2
    move-exception v0

    .line 83
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 84
    throw v0
.end method
