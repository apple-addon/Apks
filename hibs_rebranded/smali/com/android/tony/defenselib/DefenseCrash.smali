.class public final Lcom/android/tony/defenselib/DefenseCrash;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final TAG:Ljava/lang/String; = "DefenseCrash"

.field private static hookHandler:Lcom/android/tony/defenselib/hook/IHook; = null

.field private static hookInstrumentation:Lcom/android/tony/defenselib/hook/IHook; = null

.field private static hookThread:Lcom/android/tony/defenselib/hook/IHook; = null

.field private static volatile initialized:Z = false

.field private static volatile installed:Z = false

.field private static mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static initialize(Landroid/content/Context;)V
    .locals 2

    .line 1
    sget-boolean v0, Lcom/android/tony/defenselib/DefenseCrash;->initialized:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    const/16 v1, 0x1c

    .line 9
    .line 10
    if-lt v0, v1, :cond_1

    .line 11
    .line 12
    const-string v0, "L"

    .line 13
    .line 14
    filled-new-array {v0}, [Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lcom/android/hidden/pass/HiddenApiBypass;->addHiddenApiExemptions([Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    :cond_1
    const/4 v0, 0x1

    .line 22
    sput-boolean v0, Lcom/android/tony/defenselib/DefenseCrash;->initialized:Z

    .line 23
    .line 24
    new-instance v0, Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

    .line 25
    .line 26
    invoke-direct {v0}, Lcom/android/tony/defenselib/handler/ExceptionDispatcher;-><init>()V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/android/tony/defenselib/DefenseCrash;->mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

    .line 30
    .line 31
    new-instance v1, Lcom/android/tony/defenselib/hook/HookThreadLoop;

    .line 32
    .line 33
    invoke-direct {v1, v0}, Lcom/android/tony/defenselib/hook/HookThreadLoop;-><init>(Lcom/android/tony/defenselib/handler/ExceptionDispatcher;)V

    .line 34
    .line 35
    .line 36
    sput-object v1, Lcom/android/tony/defenselib/DefenseCrash;->hookThread:Lcom/android/tony/defenselib/hook/IHook;

    .line 37
    .line 38
    new-instance v0, Lcom/android/tony/defenselib/hook/HookInstrumentation;

    .line 39
    .line 40
    sget-object v1, Lcom/android/tony/defenselib/DefenseCrash;->mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

    .line 41
    .line 42
    invoke-direct {v0, v1, p0}, Lcom/android/tony/defenselib/hook/HookInstrumentation;-><init>(Lcom/android/tony/defenselib/handler/ExceptionDispatcher;Landroid/content/Context;)V

    .line 43
    .line 44
    .line 45
    sput-object v0, Lcom/android/tony/defenselib/DefenseCrash;->hookInstrumentation:Lcom/android/tony/defenselib/hook/IHook;

    .line 46
    .line 47
    new-instance p0, Lcom/android/tony/defenselib/hook/HookHandler;

    .line 48
    .line 49
    sget-object v0, Lcom/android/tony/defenselib/DefenseCrash;->mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

    .line 50
    .line 51
    invoke-direct {p0, v0}, Lcom/android/tony/defenselib/hook/HookHandler;-><init>(Lcom/android/tony/defenselib/handler/ExceptionDispatcher;)V

    .line 52
    .line 53
    .line 54
    sput-object p0, Lcom/android/tony/defenselib/DefenseCrash;->hookHandler:Lcom/android/tony/defenselib/hook/IHook;

    .line 55
    .line 56
    return-void
.end method

.method public static install(Lcom/android/tony/defenselib/handler/IExceptionHandler;)Z
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-static {p0, v0, v0, v0}, Lcom/android/tony/defenselib/DefenseCrash;->install(Lcom/android/tony/defenselib/handler/IExceptionHandler;ZZZ)Z

    move-result p0

    return p0
.end method

.method public static install(Lcom/android/tony/defenselib/handler/IExceptionHandler;ZZZ)Z
    .locals 2

    .line 2
    sget-boolean v0, Lcom/android/tony/defenselib/DefenseCrash;->initialized:Z

    if-nez v0, :cond_0

    .line 3
    const-string p0, "DefenseCrash"

    const-string p1, "need call DefenseCrash.initialize() first"

    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const/4 p0, 0x0

    return p0

    .line 4
    :cond_0
    sget-boolean v0, Lcom/android/tony/defenselib/DefenseCrash;->installed:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    return v1

    .line 5
    :cond_1
    sput-boolean v1, Lcom/android/tony/defenselib/DefenseCrash;->installed:Z

    .line 6
    sget-object v0, Lcom/android/tony/defenselib/DefenseCrash;->mExceptionDispatcher:Lcom/android/tony/defenselib/handler/ExceptionDispatcher;

    invoke-virtual {v0, p0}, Lcom/android/tony/defenselib/handler/ExceptionDispatcher;->setIExceptionHandler(Lcom/android/tony/defenselib/handler/IExceptionHandler;)V

    if-eqz p1, :cond_2

    .line 7
    sget-object p0, Lcom/android/tony/defenselib/DefenseCrash;->hookInstrumentation:Lcom/android/tony/defenselib/hook/IHook;

    invoke-interface {p0}, Lcom/android/tony/defenselib/hook/IHook;->hook()V

    :cond_2
    if-eqz p2, :cond_3

    .line 8
    sget-object p0, Lcom/android/tony/defenselib/DefenseCrash;->hookThread:Lcom/android/tony/defenselib/hook/IHook;

    invoke-interface {p0}, Lcom/android/tony/defenselib/hook/IHook;->hook()V

    :cond_3
    if-eqz p3, :cond_4

    .line 9
    sget-object p0, Lcom/android/tony/defenselib/DefenseCrash;->hookHandler:Lcom/android/tony/defenselib/hook/IHook;

    invoke-interface {p0}, Lcom/android/tony/defenselib/hook/IHook;->hook()V

    :cond_4
    return v1
.end method

.method public static isIsSafeMode()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/android/tony/defenselib/hook/SafeMode;->isIsSafeMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static unInstall()Z
    .locals 3

    .line 1
    sget-boolean v0, Lcom/android/tony/defenselib/DefenseCrash;->initialized:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const-string v0, "DefenseCrash"

    .line 7
    .line 8
    const-string v2, "need call DefenseCrash.initialize() first"

    .line 9
    .line 10
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    sget-boolean v0, Lcom/android/tony/defenselib/DefenseCrash;->installed:Z

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    return v1

    .line 19
    :cond_1
    sput-boolean v1, Lcom/android/tony/defenselib/DefenseCrash;->installed:Z

    .line 20
    .line 21
    sget-object v0, Lcom/android/tony/defenselib/DefenseCrash;->hookInstrumentation:Lcom/android/tony/defenselib/hook/IHook;

    .line 22
    .line 23
    invoke-interface {v0}, Lcom/android/tony/defenselib/hook/IHook;->unHook()V

    .line 24
    .line 25
    .line 26
    sget-object v0, Lcom/android/tony/defenselib/DefenseCrash;->hookThread:Lcom/android/tony/defenselib/hook/IHook;

    .line 27
    .line 28
    invoke-interface {v0}, Lcom/android/tony/defenselib/hook/IHook;->unHook()V

    .line 29
    .line 30
    .line 31
    sget-object v0, Lcom/android/tony/defenselib/DefenseCrash;->hookHandler:Lcom/android/tony/defenselib/hook/IHook;

    .line 32
    .line 33
    invoke-interface {v0}, Lcom/android/tony/defenselib/hook/IHook;->unHook()V

    .line 34
    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    return v0
.end method
