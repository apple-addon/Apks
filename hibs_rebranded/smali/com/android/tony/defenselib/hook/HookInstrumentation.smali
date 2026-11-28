.class public Lcom/android/tony/defenselib/hook/HookInstrumentation;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/tony/defenselib/hook/IHook;


# instance fields
.field private volatile isHooked:Z

.field private mContext:Landroid/content/Context;

.field private mEvilInstrumentation:Landroid/app/Instrumentation;

.field private mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

.field private mOriginInstrumentation:Landroid/app/Instrumentation;


# direct methods
.method public constructor <init>(Lcom/android/tony/defenselib/handler/ExceptionDispatcher;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/android/tony/defenselib/hook/HookInstrumentation;->mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/android/tony/defenselib/hook/HookInstrumentation;->mContext:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public hook()V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/android/tony/defenselib/hook/HookInstrumentation;->isHooked()Z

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
    const-string v4, "mInstrumentation"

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
    move-result-object v4

    .line 47
    check-cast v4, Landroid/app/Instrumentation;

    .line 48
    .line 49
    iput-object v4, p0, Lcom/android/tony/defenselib/hook/HookInstrumentation;->mOriginInstrumentation:Landroid/app/Instrumentation;

    .line 50
    .line 51
    new-instance v4, Lcom/android/tony/defenselib/hook/InstrumentationProxy;

    .line 52
    .line 53
    iget-object v5, p0, Lcom/android/tony/defenselib/hook/HookInstrumentation;->mContext:Landroid/content/Context;

    .line 54
    .line 55
    iget-object v6, p0, Lcom/android/tony/defenselib/hook/HookInstrumentation;->mOriginInstrumentation:Landroid/app/Instrumentation;

    .line 56
    .line 57
    iget-object v7, p0, Lcom/android/tony/defenselib/hook/HookInstrumentation;->mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

    .line 58
    .line 59
    invoke-direct {v4, v5, v6, v7}, Lcom/android/tony/defenselib/hook/InstrumentationProxy;-><init>(Landroid/content/Context;Landroid/app/Instrumentation;Lcom/android/tony/defenselib/handler/ExceptionDispatcher;)V

    .line 60
    .line 61
    .line 62
    const-class v5, Landroid/app/Instrumentation;

    .line 63
    .line 64
    invoke-virtual {v4, v5}, Lcom/android/tony/defenselib/hook/InstrumentationProxy;->getProxy(Ljava/lang/Class;)Landroid/app/Instrumentation;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    iput-object v4, p0, Lcom/android/tony/defenselib/hook/HookInstrumentation;->mEvilInstrumentation:Landroid/app/Instrumentation;

    .line 69
    .line 70
    invoke-virtual {v1, v2, v4}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 74
    :try_start_1
    iput-boolean v3, p0, Lcom/android/tony/defenselib/hook/HookInstrumentation;->isHooked:Z

    .line 75
    .line 76
    monitor-exit p0

    .line 77
    goto :goto_0

    .line 78
    :catchall_0
    move-exception v1

    .line 79
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 80
    :try_start_2
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 81
    :catchall_1
    move-exception v1

    .line 82
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 83
    .line 84
    .line 85
    monitor-enter p0

    .line 86
    :try_start_3
    iput-boolean v0, p0, Lcom/android/tony/defenselib/hook/HookInstrumentation;->isHooked:Z

    .line 87
    .line 88
    monitor-exit p0

    .line 89
    :goto_0
    return-void

    .line 90
    :catchall_2
    move-exception v0

    .line 91
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 92
    throw v0
.end method

.method public isHooked()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/android/tony/defenselib/hook/HookInstrumentation;->isHooked:Z

    .line 2
    .line 3
    return v0
.end method

.method public unHook()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/android/tony/defenselib/hook/HookInstrumentation;->isHooked()Z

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
    const-string v4, "mInstrumentation"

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
    iget-object v4, p0, Lcom/android/tony/defenselib/hook/HookInstrumentation;->mOriginInstrumentation:Landroid/app/Instrumentation;

    .line 44
    .line 45
    invoke-virtual {v1, v2, v4}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 49
    :try_start_1
    iput-boolean v3, p0, Lcom/android/tony/defenselib/hook/HookInstrumentation;->isHooked:Z

    .line 50
    .line 51
    monitor-exit p0

    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception v1

    .line 54
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    :try_start_2
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 56
    :catchall_1
    move-exception v1

    .line 57
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 58
    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iput-boolean v0, p0, Lcom/android/tony/defenselib/hook/HookInstrumentation;->isHooked:Z

    .line 62
    .line 63
    monitor-exit p0

    .line 64
    :goto_0
    return-void

    .line 65
    :catchall_2
    move-exception v0

    .line 66
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 67
    throw v0
.end method
