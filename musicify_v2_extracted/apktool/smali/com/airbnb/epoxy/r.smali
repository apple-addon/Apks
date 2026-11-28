.class public abstract Lcom/airbnb/epoxy/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/X;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/airbnb/epoxy/r$f;,
        Lcom/airbnb/epoxy/r$e;,
        Lcom/airbnb/epoxy/r$d;
    }
.end annotation


# static fields
.field private static final DELAY_TO_CHECK_ADAPTER_COUNT_MS:I = 0xbb8

.field private static final NO_OP_TIMER:Lcom/airbnb/epoxy/k0;

.field public static defaultDiffingHandler:Landroid/os/Handler;

.field public static defaultModelBuildingHandler:Landroid/os/Handler;

.field private static filterDuplicatesDefault:Z

.field private static globalDebugLoggingEnabled:Z

.field private static globalExceptionHandler:Lcom/airbnb/epoxy/r$d;


# instance fields
.field private final adapter:Lcom/airbnb/epoxy/s;

.field private final buildModelsRunnable:Ljava/lang/Runnable;

.field private debugObserver:Lcom/airbnb/epoxy/t;

.field private volatile filterDuplicates:Z

.field private volatile hasBuiltModelsEver:Z

.field private final helper:Lcom/airbnb/epoxy/i;

.field private final interceptors:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/airbnb/epoxy/r$e;",
            ">;"
        }
    .end annotation
.end field

.field private final modelBuildHandler:Landroid/os/Handler;

.field private modelInterceptorCallbacks:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/airbnb/epoxy/r$f;",
            ">;"
        }
    .end annotation
.end field

.field private modelsBeingBuilt:Lcom/airbnb/epoxy/k;

.field private recyclerViewAttachCount:I

.field private volatile requestedModelBuildType:I

.field private stagedModel:Lcom/airbnb/epoxy/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/w<",
            "*>;"
        }
    .end annotation
.end field

.field private volatile threadBuildingModels:Ljava/lang/Thread;

.field private timer:Lcom/airbnb/epoxy/k0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LR6/b;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, LR6/b;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/airbnb/epoxy/r;->NO_OP_TIMER:Lcom/airbnb/epoxy/k0;

    .line 8
    .line 9
    sget-object v0, Lcom/airbnb/epoxy/W;->b:Lcom/airbnb/epoxy/W;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/airbnb/epoxy/O;->a:Landroid/os/Handler;

    .line 12
    .line 13
    sput-object v0, Lcom/airbnb/epoxy/r;->defaultModelBuildingHandler:Landroid/os/Handler;

    .line 14
    .line 15
    sput-object v0, Lcom/airbnb/epoxy/r;->defaultDiffingHandler:Landroid/os/Handler;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    sput-boolean v0, Lcom/airbnb/epoxy/r;->filterDuplicatesDefault:Z

    .line 19
    .line 20
    sput-boolean v0, Lcom/airbnb/epoxy/r;->globalDebugLoggingEnabled:Z

    .line 21
    .line 22
    new-instance v0, Lcom/airbnb/epoxy/r$b;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lcom/airbnb/epoxy/r;->globalExceptionHandler:Lcom/airbnb/epoxy/r$d;

    .line 28
    .line 29
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    sget-object v0, Lcom/airbnb/epoxy/r;->defaultModelBuildingHandler:Landroid/os/Handler;

    sget-object v1, Lcom/airbnb/epoxy/r;->defaultDiffingHandler:Landroid/os/Handler;

    invoke-direct {p0, v0, v1}, Lcom/airbnb/epoxy/r;-><init>(Landroid/os/Handler;Landroid/os/Handler;)V

    return-void
.end method

.method public constructor <init>(Landroid/os/Handler;Landroid/os/Handler;)V
    .locals 4

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Lcom/airbnb/epoxy/r;->recyclerViewAttachCount:I

    .line 4
    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v1, p0, Lcom/airbnb/epoxy/r;->interceptors:Ljava/util/List;

    .line 5
    sget-boolean v1, Lcom/airbnb/epoxy/r;->filterDuplicatesDefault:Z

    iput-boolean v1, p0, Lcom/airbnb/epoxy/r;->filterDuplicates:Z

    const/4 v1, 0x0

    .line 6
    iput-object v1, p0, Lcom/airbnb/epoxy/r;->threadBuildingModels:Ljava/lang/Thread;

    .line 7
    sget-object v1, Lcom/airbnb/epoxy/r;->NO_OP_TIMER:Lcom/airbnb/epoxy/k0;

    iput-object v1, p0, Lcom/airbnb/epoxy/r;->timer:Lcom/airbnb/epoxy/k0;

    .line 8
    sget-object v1, Lcom/airbnb/epoxy/j;->a:Ljava/util/LinkedHashMap;

    .line 9
    const-string v1, "Unable to invoke "

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-static {v2}, Lcom/airbnb/epoxy/j;->a(Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v2

    if-nez v2, :cond_0

    .line 10
    sget-object v1, Lcom/airbnb/epoxy/j;->b:Lcom/airbnb/epoxy/NoOpControllerHelper;

    goto :goto_0

    .line 11
    :cond_0
    :try_start_0
    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/airbnb/epoxy/i;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_2

    move-object v1, v3

    .line 12
    :goto_0
    iput-object v1, p0, Lcom/airbnb/epoxy/r;->helper:Lcom/airbnb/epoxy/i;

    .line 13
    iput v0, p0, Lcom/airbnb/epoxy/r;->requestedModelBuildType:I

    .line 14
    new-instance v0, Lcom/airbnb/epoxy/r$a;

    invoke-direct {v0, p0}, Lcom/airbnb/epoxy/r$a;-><init>(Lcom/airbnb/epoxy/r;)V

    iput-object v0, p0, Lcom/airbnb/epoxy/r;->buildModelsRunnable:Ljava/lang/Runnable;

    .line 15
    new-instance v0, Lcom/airbnb/epoxy/s;

    invoke-direct {v0, p0, p2}, Lcom/airbnb/epoxy/s;-><init>(Lcom/airbnb/epoxy/r;Landroid/os/Handler;)V

    iput-object v0, p0, Lcom/airbnb/epoxy/r;->adapter:Lcom/airbnb/epoxy/s;

    .line 16
    iput-object p1, p0, Lcom/airbnb/epoxy/r;->modelBuildHandler:Landroid/os/Handler;

    .line 17
    sget-boolean p1, Lcom/airbnb/epoxy/r;->globalDebugLoggingEnabled:Z

    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->setDebugLoggingEnabled(Z)V

    return-void

    :catch_0
    move-exception p0

    goto :goto_1

    :catch_1
    move-exception p0

    goto :goto_2

    :catch_2
    move-exception p0

    .line 18
    invoke-virtual {p0}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    .line 19
    instance-of p1, p0, Ljava/lang/RuntimeException;

    if-nez p1, :cond_2

    .line 20
    instance-of p1, p0, Ljava/lang/Error;

    if-eqz p1, :cond_1

    .line 21
    check-cast p0, Ljava/lang/Error;

    throw p0

    .line 22
    :cond_1
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "Unable to get Epoxy helper class."

    invoke-direct {p1, p2, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    .line 23
    :cond_2
    check-cast p0, Ljava/lang/RuntimeException;

    throw p0

    .line 24
    :goto_1
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    .line 25
    :goto_2
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public static synthetic access$002(Lcom/airbnb/epoxy/r;Ljava/lang/Thread;)Ljava/lang/Thread;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/airbnb/epoxy/r;->threadBuildingModels:Ljava/lang/Thread;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$100(Lcom/airbnb/epoxy/r;)Lcom/airbnb/epoxy/i;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->helper:Lcom/airbnb/epoxy/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1000(Lcom/airbnb/epoxy/r;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/airbnb/epoxy/r;->recyclerViewAttachCount:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$200(Lcom/airbnb/epoxy/r;)Lcom/airbnb/epoxy/k;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->modelsBeingBuilt:Lcom/airbnb/epoxy/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$202(Lcom/airbnb/epoxy/r;Lcom/airbnb/epoxy/k;)Lcom/airbnb/epoxy/k;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/airbnb/epoxy/r;->modelsBeingBuilt:Lcom/airbnb/epoxy/k;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$300(Lcom/airbnb/epoxy/r;)I
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/r;->getExpectedModelCount()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$400(Lcom/airbnb/epoxy/r;)Lcom/airbnb/epoxy/k0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->timer:Lcom/airbnb/epoxy/k0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$502(Lcom/airbnb/epoxy/r;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/airbnb/epoxy/r;->hasBuiltModelsEver:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$602(Lcom/airbnb/epoxy/r;Lcom/airbnb/epoxy/w;)Lcom/airbnb/epoxy/w;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/airbnb/epoxy/r;->stagedModel:Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$700(Lcom/airbnb/epoxy/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/r;->runInterceptors()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/airbnb/epoxy/r;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/airbnb/epoxy/r;->filterDuplicatesIfNeeded(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/airbnb/epoxy/r;)Lcom/airbnb/epoxy/s;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->adapter:Lcom/airbnb/epoxy/s;

    .line 2
    .line 3
    return-object p0
.end method

.method private assertIsBuildingModels()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->isBuildingModels()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p0, Lcom/airbnb/epoxy/S;

    .line 9
    .line 10
    const-string v0, "Can only call this when inside the `buildModels` method"

    .line 11
    .line 12
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p0
.end method

.method private assertNotBuildingModels()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->isBuildingModels()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p0, Lcom/airbnb/epoxy/S;

    .line 9
    .line 10
    const-string v0, "Cannot call this from inside `buildModels`"

    .line 11
    .line 12
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p0
.end method

.method private filterDuplicatesIfNeeded(Ljava/util/List;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/airbnb/epoxy/r;->filterDuplicates:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->timer:Lcom/airbnb/epoxy/k0;

    .line 7
    .line 8
    const-string v1, "Duplicates filtered"

    .line 9
    .line 10
    invoke-interface {v0, v1}, Lcom/airbnb/epoxy/k0;->b(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance v0, Ljava/util/HashSet;

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/List;->listIterator()Ljava/util/ListIterator;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/ListIterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_3

    .line 31
    .line 32
    invoke-interface {v1}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Lcom/airbnb/epoxy/w;

    .line 37
    .line 38
    iget-wide v3, v2, Lcom/airbnb/epoxy/w;->a:J

    .line 39
    .line 40
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-nez v3, :cond_1

    .line 49
    .line 50
    invoke-interface {v1}, Ljava/util/ListIterator;->previousIndex()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    invoke-interface {v1}, Ljava/util/ListIterator;->remove()V

    .line 55
    .line 56
    .line 57
    invoke-direct {p0, p1, v2}, Lcom/airbnb/epoxy/r;->findPositionOfDuplicate(Ljava/util/List;Lcom/airbnb/epoxy/w;)I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    check-cast v5, Lcom/airbnb/epoxy/w;

    .line 66
    .line 67
    if-gt v3, v4, :cond_2

    .line 68
    .line 69
    add-int/lit8 v4, v4, 0x1

    .line 70
    .line 71
    :cond_2
    new-instance v6, Lcom/airbnb/epoxy/S;

    .line 72
    .line 73
    new-instance v7, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    const-string v8, "Two models have the same ID. ID\'s must be unique!\nOriginal has position "

    .line 76
    .line 77
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v4, ":\n"

    .line 84
    .line 85
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v5, "\nDuplicate has position "

    .line 92
    .line 93
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-direct {v6, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0, v6}, Lcom/airbnb/epoxy/r;->onExceptionSwallowed(Ljava/lang/RuntimeException;)V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_3
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->timer:Lcom/airbnb/epoxy/k0;

    .line 117
    .line 118
    invoke-interface {p0}, Lcom/airbnb/epoxy/k0;->stop()V

    .line 119
    .line 120
    .line 121
    return-void
.end method

.method private findPositionOfDuplicate(Ljava/util/List;Lcom/airbnb/epoxy/w;)I
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;",
            "Lcom/airbnb/epoxy/w<",
            "*>;)I"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    if-ge v0, p0, :cond_1

    .line 7
    .line 8
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lcom/airbnb/epoxy/w;

    .line 13
    .line 14
    iget-wide v1, v1, Lcom/airbnb/epoxy/w;->a:J

    .line 15
    .line 16
    iget-wide v3, p2, Lcom/airbnb/epoxy/w;->a:J

    .line 17
    .line 18
    cmp-long v1, v1, v3

    .line 19
    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    return v0

    .line 23
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 27
    .line 28
    const-string p1, "No duplicates in list"

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0
.end method

.method private getExpectedModelCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->adapter:Lcom/airbnb/epoxy/s;

    .line 2
    .line 3
    iget p0, p0, Lcom/airbnb/epoxy/s;->l:I

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return p0

    .line 8
    :cond_0
    const/16 p0, 0x19

    .line 9
    .line 10
    return p0
.end method

.method private runInterceptors()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->interceptors:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->modelInterceptorCallbacks:Ljava/util/List;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lcom/airbnb/epoxy/r$f;

    .line 28
    .line 29
    invoke-interface {v1}, Lcom/airbnb/epoxy/r$f;->b()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->timer:Lcom/airbnb/epoxy/k0;

    .line 34
    .line 35
    const-string v1, "Interceptors executed"

    .line 36
    .line 37
    invoke-interface {v0, v1}, Lcom/airbnb/epoxy/k0;->b(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->interceptors:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Lcom/airbnb/epoxy/r$e;

    .line 57
    .line 58
    invoke-interface {v1}, Lcom/airbnb/epoxy/r$e;->a()V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->timer:Lcom/airbnb/epoxy/k0;

    .line 63
    .line 64
    invoke-interface {v0}, Lcom/airbnb/epoxy/k0;->stop()V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->modelInterceptorCallbacks:Ljava/util/List;

    .line 68
    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_2

    .line 80
    .line 81
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Lcom/airbnb/epoxy/r$f;

    .line 86
    .line 87
    invoke-interface {v1}, Lcom/airbnb/epoxy/r$f;->a()V

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_2
    const/4 v0, 0x0

    .line 92
    iput-object v0, p0, Lcom/airbnb/epoxy/r;->modelInterceptorCallbacks:Ljava/util/List;

    .line 93
    .line 94
    return-void
.end method

.method public static setGlobalDebugLoggingEnabled(Z)V
    .locals 0

    .line 1
    sput-boolean p0, Lcom/airbnb/epoxy/r;->globalDebugLoggingEnabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public static setGlobalDuplicateFilteringDefault(Z)V
    .locals 0

    .line 1
    sput-boolean p0, Lcom/airbnb/epoxy/r;->filterDuplicatesDefault:Z

    .line 2
    .line 3
    return-void
.end method

.method public static setGlobalExceptionHandler(Lcom/airbnb/epoxy/r$d;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/airbnb/epoxy/r;->globalExceptionHandler:Lcom/airbnb/epoxy/r$d;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public add(Lcom/airbnb/epoxy/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p0}, Lcom/airbnb/epoxy/w;->d(Lcom/airbnb/epoxy/r;)V

    return-void
.end method

.method public add(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;)V"
        }
    .end annotation

    .line 5
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->modelsBeingBuilt:Lcom/airbnb/epoxy/k;

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    move-result v1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    add-int/2addr v2, v1

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->ensureCapacity(I)V

    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/airbnb/epoxy/w;

    .line 7
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/r;->add(Lcom/airbnb/epoxy/w;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public varargs add([Lcom/airbnb/epoxy/w;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->modelsBeingBuilt:Lcom/airbnb/epoxy/k;

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    move-result v1

    array-length v2, p1

    add-int/2addr v1, v2

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->ensureCapacity(I)V

    .line 3
    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget-object v2, p1, v1

    .line 4
    invoke-virtual {p0, v2}, Lcom/airbnb/epoxy/r;->add(Lcom/airbnb/epoxy/w;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public addAfterInterceptorCallback(Lcom/airbnb/epoxy/r$f;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/r;->assertIsBuildingModels()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->modelInterceptorCallbacks:Ljava/util/List;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/airbnb/epoxy/r;->modelInterceptorCallbacks:Ljava/util/List;

    .line 14
    .line 15
    :cond_0
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->modelInterceptorCallbacks:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public addCurrentlyStagedModelIfExists()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->stagedModel:Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lcom/airbnb/epoxy/w;->d(Lcom/airbnb/epoxy/r;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/airbnb/epoxy/r;->stagedModel:Lcom/airbnb/epoxy/w;

    .line 10
    .line 11
    return-void
.end method

.method public addInterceptor(Lcom/airbnb/epoxy/r$e;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->interceptors:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addInternal(Lcom/airbnb/epoxy/w;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/r;->assertIsBuildingModels()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p1, Lcom/airbnb/epoxy/w;->g:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->clearModelFromStaging(Lcom/airbnb/epoxy/w;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p1, Lcom/airbnb/epoxy/w;->d:Lcom/airbnb/epoxy/r;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->modelsBeingBuilt:Lcom/airbnb/epoxy/k;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/Z;->Q(Lcom/airbnb/epoxy/w;)Z

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    new-instance p0, Lcom/airbnb/epoxy/S;

    .line 21
    .line 22
    const-string p1, "You must set an id on a model before adding it. Use the @AutoModel annotation if you want an id to be automatically generated for you."

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0
.end method

.method public addModelBuildListener(Lcom/airbnb/epoxy/c0;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->adapter:Lcom/airbnb/epoxy/s;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/airbnb/epoxy/s;->m:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public abstract buildModels()V
.end method

.method public declared-synchronized cancelPendingModelBuild()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lcom/airbnb/epoxy/r;->requestedModelBuildType:I

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lcom/airbnb/epoxy/r;->requestedModelBuildType:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->modelBuildHandler:Landroid/os/Handler;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/airbnb/epoxy/r;->buildModelsRunnable:Ljava/lang/Runnable;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    :goto_0
    monitor-exit p0

    .line 20
    return-void

    .line 21
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw v0
.end method

.method public clearModelFromStaging(Lcom/airbnb/epoxy/w;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->stagedModel:Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->addCurrentlyStagedModelIfExists()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lcom/airbnb/epoxy/r;->stagedModel:Lcom/airbnb/epoxy/w;

    .line 10
    .line 11
    return-void
.end method

.method public getAdapter()Lcom/airbnb/epoxy/s;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->adapter:Lcom/airbnb/epoxy/s;

    .line 2
    .line 3
    return-object p0
.end method

.method public getFirstIndexOfModelInBuildingList(Lcom/airbnb/epoxy/w;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w<",
            "*>;)I"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/r;->assertIsBuildingModels()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->modelsBeingBuilt:Lcom/airbnb/epoxy/k;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_1

    .line 12
    .line 13
    iget-object v2, p0, Lcom/airbnb/epoxy/r;->modelsBeingBuilt:Lcom/airbnb/epoxy/k;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    if-ne v2, p1, :cond_0

    .line 20
    .line 21
    return v1

    .line 22
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 p0, -0x1

    .line 26
    return p0
.end method

.method public getModelCountBuiltSoFar()I
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/r;->assertIsBuildingModels()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->modelsBeingBuilt:Lcom/airbnb/epoxy/k;

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public getSpanCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->adapter:Lcom/airbnb/epoxy/s;

    .line 2
    .line 3
    iget p0, p0, Lcom/airbnb/epoxy/f;->d:I

    .line 4
    .line 5
    return p0
.end method

.method public getSpanSizeLookup()Landroidx/recyclerview/widget/GridLayoutManager$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->adapter:Lcom/airbnb/epoxy/s;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/airbnb/epoxy/f;->h:Lcom/airbnb/epoxy/f$a;

    .line 4
    .line 5
    return-object p0
.end method

.method public hasPendingModelBuild()Z
    .locals 4

    .line 1
    iget v0, p0, Lcom/airbnb/epoxy/r;->requestedModelBuildType:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_2

    .line 5
    .line 6
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->threadBuildingModels:Ljava/lang/Thread;

    .line 7
    .line 8
    if-nez v0, :cond_2

    .line 9
    .line 10
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->adapter:Lcom/airbnb/epoxy/s;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/airbnb/epoxy/s;->j:Lcom/airbnb/epoxy/e;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/airbnb/epoxy/e;->d:Lcom/airbnb/epoxy/e$b;

    .line 15
    .line 16
    monitor-enter p0

    .line 17
    :try_start_0
    iget v0, p0, Lcom/airbnb/epoxy/e$b;->a:I

    .line 18
    .line 19
    iget v2, p0, Lcom/airbnb/epoxy/e$b;->b:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    if-le v0, v2, :cond_0

    .line 23
    .line 24
    move v0, v1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v0, v3

    .line 27
    :goto_0
    monitor-exit p0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    return v3

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    throw v0

    .line 35
    :cond_2
    :goto_1
    return v1
.end method

.method public isBuildingModels()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->threadBuildingModels:Ljava/lang/Thread;

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public isDebugLoggingEnabled()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->timer:Lcom/airbnb/epoxy/k0;

    .line 2
    .line 3
    sget-object v0, Lcom/airbnb/epoxy/r;->NO_OP_TIMER:Lcom/airbnb/epoxy/k0;

    .line 4
    .line 5
    if-eq p0, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public isDuplicateFilteringEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/airbnb/epoxy/r;->filterDuplicates:Z

    .line 2
    .line 3
    return p0
.end method

.method public isModelAddedMultipleTimes(Lcom/airbnb/epoxy/w;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/r;->assertIsBuildingModels()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->modelsBeingBuilt:Lcom/airbnb/epoxy/k;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    move v2, v1

    .line 12
    move v3, v2

    .line 13
    :goto_0
    if-ge v2, v0, :cond_1

    .line 14
    .line 15
    iget-object v4, p0, Lcom/airbnb/epoxy/r;->modelsBeingBuilt:Lcom/airbnb/epoxy/k;

    .line 16
    .line 17
    invoke-virtual {v4, v2}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    if-ne v4, p1, :cond_0

    .line 22
    .line 23
    add-int/lit8 v3, v3, 0x1

    .line 24
    .line 25
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p0, 0x1

    .line 29
    if-le v3, p0, :cond_2

    .line 30
    .line 31
    return p0

    .line 32
    :cond_2
    return v1
.end method

.method public isMultiSpan()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->adapter:Lcom/airbnb/epoxy/s;

    .line 2
    .line 3
    iget p0, p0, Lcom/airbnb/epoxy/f;->d:I

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-le p0, v0, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public isStickyHeader(I)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public moveModel(II)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/r;->assertNotBuildingModels()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->adapter:Lcom/airbnb/epoxy/s;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    .line 11
    iget-object v2, v0, Lcom/airbnb/epoxy/s;->j:Lcom/airbnb/epoxy/e;

    .line 12
    .line 13
    iget-object v2, v2, Lcom/airbnb/epoxy/e;->f:Ljava/util/List;

    .line 14
    .line 15
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lcom/airbnb/epoxy/w;

    .line 23
    .line 24
    invoke-virtual {v1, p2, v2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object v2, v0, Lcom/airbnb/epoxy/s;->i:Lcom/airbnb/epoxy/a0;

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    iput-boolean v3, v2, Lcom/airbnb/epoxy/a0;->a:Z

    .line 31
    .line 32
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView$f;->a:Landroidx/recyclerview/widget/RecyclerView$g;

    .line 33
    .line 34
    invoke-virtual {v2, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$g;->c(II)V

    .line 35
    .line 36
    .line 37
    iget-object p1, v0, Lcom/airbnb/epoxy/s;->i:Lcom/airbnb/epoxy/a0;

    .line 38
    .line 39
    const/4 p2, 0x0

    .line 40
    iput-boolean p2, p1, Lcom/airbnb/epoxy/a0;->a:Z

    .line 41
    .line 42
    iget-object p1, v0, Lcom/airbnb/epoxy/s;->j:Lcom/airbnb/epoxy/e;

    .line 43
    .line 44
    invoke-virtual {p1, v1}, Lcom/airbnb/epoxy/e;->a(Ljava/util/ArrayList;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    iget-object p1, v0, Lcom/airbnb/epoxy/s;->k:Lcom/airbnb/epoxy/r;

    .line 51
    .line 52
    invoke-virtual {p1}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 53
    .line 54
    .line 55
    :cond_0
    const/16 p1, 0x1f4

    .line 56
    .line 57
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->requestDelayedModelBuild(I)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public notifyModelChanged(I)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/r;->assertNotBuildingModels()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->adapter:Lcom/airbnb/epoxy/s;

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/airbnb/epoxy/s;->j:Lcom/airbnb/epoxy/e;

    .line 12
    .line 13
    iget-object v1, v1, Lcom/airbnb/epoxy/e;->f:Ljava/util/List;

    .line 14
    .line 15
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/airbnb/epoxy/s;->i:Lcom/airbnb/epoxy/a0;

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    iput-boolean v2, v1, Lcom/airbnb/epoxy/a0;->a:Z

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/airbnb/epoxy/s;->i:Lcom/airbnb/epoxy/a0;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    iput-boolean v1, p1, Lcom/airbnb/epoxy/a0;->a:Z

    .line 30
    .line 31
    iget-object p1, p0, Lcom/airbnb/epoxy/s;->j:Lcom/airbnb/epoxy/e;

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Lcom/airbnb/epoxy/e;->a(Ljava/util/ArrayList;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    iget-object p0, p0, Lcom/airbnb/epoxy/s;->k:Lcom/airbnb/epoxy/r;

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public onAttachedToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onAttachedToRecyclerViewInternal(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/airbnb/epoxy/r;->recyclerViewAttachCount:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, Lcom/airbnb/epoxy/r;->recyclerViewAttachCount:I

    .line 6
    .line 7
    if-le v0, v1, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/airbnb/epoxy/W;->b:Lcom/airbnb/epoxy/W;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/airbnb/epoxy/O;->a:Landroid/os/Handler;

    .line 12
    .line 13
    new-instance v1, Lcom/airbnb/epoxy/r$c;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/airbnb/epoxy/r$c;-><init>(Lcom/airbnb/epoxy/r;)V

    .line 16
    .line 17
    .line 18
    const-wide/16 v2, 0xbb8

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->onAttachedToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public onDetachedFromRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onDetachedFromRecyclerViewInternal(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/airbnb/epoxy/r;->recyclerViewAttachCount:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/airbnb/epoxy/r;->recyclerViewAttachCount:I

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->onDetachedFromRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onExceptionSwallowed(Ljava/lang/RuntimeException;)V
    .locals 0

    .line 1
    sget-object p0, Lcom/airbnb/epoxy/r;->globalExceptionHandler:Lcom/airbnb/epoxy/r$d;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/J;",
            "Lcom/airbnb/epoxy/w<",
            "*>;I",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public onModelUnbound(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/J;",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public onRestoreInstanceState(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->adapter:Lcom/airbnb/epoxy/s;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/airbnb/epoxy/f;->f:Lcom/airbnb/epoxy/h;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/airbnb/epoxy/h;->a:LF/u;

    .line 6
    .line 7
    invoke-virtual {v0}, LF/u;->k()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-gtz v0, :cond_2

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    const-string v0, "saved_state_view_holders"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/airbnb/epoxy/m0;

    .line 22
    .line 23
    iput-object p1, p0, Lcom/airbnb/epoxy/f;->g:Lcom/airbnb/epoxy/m0;

    .line 24
    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string p1, "Tried to restore instance state, but onSaveInstanceState was never called."

    .line 31
    .line 32
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0

    .line 36
    :cond_1
    :goto_0
    return-void

    .line 37
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    const-string p1, "State cannot be restored once views have been bound. It should be done before adding the adapter to the recycler view."

    .line 40
    .line 41
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->adapter:Lcom/airbnb/epoxy/s;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/airbnb/epoxy/f;->f:Lcom/airbnb/epoxy/h;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    new-instance v1, Lcom/airbnb/epoxy/h$a;

    .line 9
    .line 10
    invoke-direct {v1, v0}, Lcom/airbnb/epoxy/h$a;-><init>(Lcom/airbnb/epoxy/h;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    invoke-virtual {v1}, Lcom/airbnb/epoxy/h$a;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/airbnb/epoxy/h$a;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcom/airbnb/epoxy/J;

    .line 24
    .line 25
    iget-object v2, p0, Lcom/airbnb/epoxy/f;->g:Lcom/airbnb/epoxy/m0;

    .line 26
    .line 27
    invoke-virtual {v2, v0}, Lcom/airbnb/epoxy/m0;->m(Lcom/airbnb/epoxy/J;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v0, p0, Lcom/airbnb/epoxy/f;->g:Lcom/airbnb/epoxy/m0;

    .line 32
    .line 33
    invoke-virtual {v0}, LF/u;->k()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-lez v0, :cond_2

    .line 38
    .line 39
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView$f;->b:Z

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "Must have stable ids when saving view holder state"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    :goto_1
    const-string v0, "saved_state_view_holders"

    .line 53
    .line 54
    iget-object p0, p0, Lcom/airbnb/epoxy/f;->g:Lcom/airbnb/epoxy/m0;

    .line 55
    .line 56
    invoke-virtual {p1, v0, p0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public onViewAttachedToWindow(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/J;",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public onViewDetachedFromWindow(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/J;",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public removeInterceptor(Lcom/airbnb/epoxy/r$e;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->interceptors:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeModelBuildListener(Lcom/airbnb/epoxy/c0;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->adapter:Lcom/airbnb/epoxy/s;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/airbnb/epoxy/s;->m:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public declared-synchronized requestDelayedModelBuild(I)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->isBuildingModels()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_3

    .line 7
    .line 8
    iget v0, p0, Lcom/airbnb/epoxy/r;->requestedModelBuildType:I

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    const/4 v2, 0x2

    .line 12
    if-ne v0, v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->cancelPendingModelBuild()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto :goto_2

    .line 20
    :cond_0
    iget v0, p0, Lcom/airbnb/epoxy/r;->requestedModelBuildType:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    if-ne v0, v1, :cond_1

    .line 23
    .line 24
    monitor-exit p0

    .line 25
    return-void

    .line 26
    :cond_1
    :goto_0
    if-nez p1, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    move v1, v2

    .line 30
    :goto_1
    :try_start_1
    iput v1, p0, Lcom/airbnb/epoxy/r;->requestedModelBuildType:I

    .line 31
    .line 32
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->modelBuildHandler:Landroid/os/Handler;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/airbnb/epoxy/r;->buildModelsRunnable:Ljava/lang/Runnable;

    .line 35
    .line 36
    int-to-long v2, p1

    .line 37
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    .line 39
    .line 40
    monitor-exit p0

    .line 41
    return-void

    .line 42
    :cond_3
    :try_start_2
    new-instance p1, Lcom/airbnb/epoxy/S;

    .line 43
    .line 44
    const-string v0, "Cannot call `requestDelayedModelBuild` from inside `buildModels`"

    .line 45
    .line 46
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :goto_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 51
    throw p1
.end method

.method public requestModelBuild()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->isBuildingModels()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/airbnb/epoxy/r;->hasBuiltModelsEver:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/r;->requestDelayedModelBuild(I)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->buildModelsRunnable:Ljava/lang/Runnable;

    .line 17
    .line 18
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    new-instance p0, Lcom/airbnb/epoxy/S;

    .line 23
    .line 24
    const-string v0, "Cannot call `requestModelBuild` from inside `buildModels`"

    .line 25
    .line 26
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0
.end method

.method public setDebugLoggingEnabled(Z)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/r;->assertNotBuildingModels()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    new-instance p1, Lcom/airbnb/epoxy/m;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    const-wide/16 v0, -0x1

    .line 12
    .line 13
    iput-wide v0, p1, Lcom/airbnb/epoxy/m;->a:J

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-object v0, p1, Lcom/airbnb/epoxy/m;->b:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p1, p0, Lcom/airbnb/epoxy/r;->timer:Lcom/airbnb/epoxy/k0;

    .line 19
    .line 20
    iget-object p1, p0, Lcom/airbnb/epoxy/r;->debugObserver:Lcom/airbnb/epoxy/t;

    .line 21
    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    new-instance p1, Lcom/airbnb/epoxy/t;

    .line 25
    .line 26
    invoke-direct {p1}, Landroidx/recyclerview/widget/RecyclerView$h;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/airbnb/epoxy/r;->debugObserver:Lcom/airbnb/epoxy/t;

    .line 30
    .line 31
    :cond_0
    iget-object p1, p0, Lcom/airbnb/epoxy/r;->adapter:Lcom/airbnb/epoxy/s;

    .line 32
    .line 33
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->debugObserver:Lcom/airbnb/epoxy/t;

    .line 34
    .line 35
    invoke-virtual {p1, p0}, Landroidx/recyclerview/widget/RecyclerView$f;->t(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    sget-object p1, Lcom/airbnb/epoxy/r;->NO_OP_TIMER:Lcom/airbnb/epoxy/k0;

    .line 40
    .line 41
    iput-object p1, p0, Lcom/airbnb/epoxy/r;->timer:Lcom/airbnb/epoxy/k0;

    .line 42
    .line 43
    iget-object p1, p0, Lcom/airbnb/epoxy/r;->debugObserver:Lcom/airbnb/epoxy/t;

    .line 44
    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->adapter:Lcom/airbnb/epoxy/s;

    .line 48
    .line 49
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$f;->v(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 50
    .line 51
    .line 52
    :cond_2
    return-void
.end method

.method public setFilterDuplicates(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/airbnb/epoxy/r;->filterDuplicates:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSpanCount(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/r;->adapter:Lcom/airbnb/epoxy/s;

    .line 2
    .line 3
    iput p1, p0, Lcom/airbnb/epoxy/f;->d:I

    .line 4
    .line 5
    return-void
.end method

.method public setStagedModel(Lcom/airbnb/epoxy/w;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/r;->stagedModel:Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->addCurrentlyStagedModelIfExists()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, Lcom/airbnb/epoxy/r;->stagedModel:Lcom/airbnb/epoxy/w;

    .line 9
    .line 10
    return-void
.end method

.method public setupStickyHeaderView(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public teardownStickyHeaderView(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method
