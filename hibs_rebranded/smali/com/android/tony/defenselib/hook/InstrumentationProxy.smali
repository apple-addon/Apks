.class public Lcom/android/tony/defenselib/hook/InstrumentationProxy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/cglib/proxy/MethodInterceptor;


# instance fields
.field private mContext:Landroid/content/Context;

.field private mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

.field private mInstrumentation:Landroid/app/Instrumentation;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/app/Instrumentation;Lcom/android/tony/defenselib/handler/ExceptionDispatcher;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/android/tony/defenselib/hook/InstrumentationProxy;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/android/tony/defenselib/hook/InstrumentationProxy;->mInstrumentation:Landroid/app/Instrumentation;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/android/tony/defenselib/hook/InstrumentationProxy;->mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getProxy(Ljava/lang/Class;)Landroid/app/Instrumentation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Landroid/app/Instrumentation;",
            ">;)",
            "Landroid/app/Instrumentation;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/android/cglib/proxy/Enhancer;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/android/tony/defenselib/hook/InstrumentationProxy;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/android/cglib/proxy/Enhancer;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/android/cglib/proxy/Enhancer;->setSuperclass(Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Lcom/android/cglib/proxy/Enhancer;->setInterceptor(Lcom/android/cglib/proxy/MethodInterceptor;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/android/cglib/proxy/Enhancer;->create()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Landroid/app/Instrumentation;

    .line 19
    .line 20
    return-object p1
.end method

.method public intercept(Ljava/lang/Object;[Ljava/lang/Object;Lcom/android/cglib/proxy/MethodProxy;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, Lcom/android/cglib/proxy/MethodProxy;->getMethodName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "onException"

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    aget-object v0, p2, p1

    .line 15
    .line 16
    check-cast v0, Ljava/lang/Throwable;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/android/tony/defenselib/handler/ExceptionDispatcher;->hasExemptException(Ljava/lang/Throwable;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    iget-object p3, p0, Lcom/android/tony/defenselib/hook/InstrumentationProxy;->mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

    .line 25
    .line 26
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    aget-object p1, p2, p1

    .line 35
    .line 36
    check-cast p1, Ljava/lang/Throwable;

    .line 37
    .line 38
    invoke-virtual {p3, v0, p1}, Lcom/android/tony/defenselib/handler/ExceptionDispatcher;->uncaughtExceptionHappened(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 42
    .line 43
    return-object p1

    .line 44
    :cond_0
    :try_start_0
    iget-object p1, p0, Lcom/android/tony/defenselib/hook/InstrumentationProxy;->mInstrumentation:Landroid/app/Instrumentation;

    .line 45
    .line 46
    invoke-virtual {p3, p1, p2}, Lcom/android/cglib/proxy/MethodProxy;->invokeSuper(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    return-object p1

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    instance-of p2, p1, Ljava/lang/reflect/InvocationTargetException;

    .line 53
    .line 54
    if-eqz p2, :cond_1

    .line 55
    .line 56
    move-object p2, p1

    .line 57
    check-cast p2, Ljava/lang/reflect/InvocationTargetException;

    .line 58
    .line 59
    invoke-virtual {p2}, Ljava/lang/reflect/InvocationTargetException;->getTargetException()Ljava/lang/Throwable;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    if-eqz p2, :cond_1

    .line 64
    .line 65
    move-object p1, p2

    .line 66
    :cond_1
    invoke-static {p1}, Lcom/android/tony/defenselib/handler/ExceptionDispatcher;->hasExemptException(Ljava/lang/Throwable;)Z

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    if-nez p2, :cond_2

    .line 71
    .line 72
    iget-object p2, p0, Lcom/android/tony/defenselib/hook/InstrumentationProxy;->mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

    .line 73
    .line 74
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 75
    .line 76
    .line 77
    move-result-object p3

    .line 78
    invoke-virtual {p3}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 79
    .line 80
    .line 81
    move-result-object p3

    .line 82
    invoke-virtual {p2, p3, p1}, Lcom/android/tony/defenselib/handler/ExceptionDispatcher;->uncaughtExceptionHappened(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 83
    .line 84
    .line 85
    :cond_2
    const/4 p1, 0x0

    .line 86
    return-object p1
.end method
