.class public final Lru/rustore/sdk/core/tasks/TaskHelper;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final INSTANCE:Lru/rustore/sdk/core/tasks/TaskHelper;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/core/tasks/TaskHelper;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lru/rustore/sdk/core/tasks/TaskHelper;->INSTANCE:Lru/rustore/sdk/core/tasks/TaskHelper;

    .line 7
    .line 8
    return-void
.end method

.method public static wrap$default(Lru/rustore/sdk/core/tasks/TaskHelper;Lׅ/cp;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/core/tasks/Task;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p1, Lׅ/zu;->В:Lׅ/ds;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2}, Lru/rustore/sdk/core/tasks/TaskHelper;->wrap(Lׅ/cp;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/core/tasks/Task;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final forException(Ljava/lang/Exception;)Lru/rustore/sdk/core/tasks/Task;
    .locals 2

    .line 1
    const-string v0, "exception"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lru/rustore/sdk/core/tasks/Task;->Companion:Lru/rustore/sdk/core/tasks/Task$Companion;

    .line 7
    .line 8
    new-instance v1, Lru/rustore/sdk/core/tasks/TaskHelper$forException$1;

    .line 9
    .line 10
    invoke-direct {v1, p1}, Lru/rustore/sdk/core/tasks/TaskHelper$forException$1;-><init>(Ljava/lang/Exception;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lru/rustore/sdk/core/tasks/Task$Companion;->create(Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/core/tasks/Task;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final wrap(Lׅ/cp;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/core/tasks/Task;
    .locals 2

    .line 1
    const-string v0, "taskDispatcher"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "task"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lׅ/kh0;

    .line 12
    .line 13
    invoke-direct {v0}, Lׅ/kh0;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-static {p1, v0}, Lkotlin/coroutines/CoroutineContext$DefaultImpls;->plus(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v0, Lׅ/oo;

    .line 21
    .line 22
    sget-object v1, Lׅ/ta0;->B:Lׅ/ta0;

    .line 23
    .line 24
    invoke-interface {p1, v1}, Lkotlin/coroutines/CoroutineContext;->get(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance v1, Lׅ/kh0;

    .line 32
    .line 33
    invoke-direct {v1}, Lׅ/kh0;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-interface {p1, v1}, Lkotlin/coroutines/CoroutineContext;->plus(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    :goto_0
    invoke-direct {v0, p1}, Lׅ/oo;-><init>(Lkotlin/coroutines/CoroutineContext;)V

    .line 41
    .line 42
    .line 43
    sget-object p1, Lru/rustore/sdk/core/tasks/Task;->Companion:Lru/rustore/sdk/core/tasks/Task$Companion;

    .line 44
    .line 45
    new-instance v1, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1;

    .line 46
    .line 47
    invoke-direct {v1, v0, p2}, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1;-><init>(Lׅ/oo;Lkotlin/jvm/functions/Function1;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v1}, Lru/rustore/sdk/core/tasks/Task$Companion;->create(Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/core/tasks/Task;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    new-instance p2, Lׅ/X;

    .line 55
    .line 56
    const/16 v1, 0xe

    .line 57
    .line 58
    invoke-direct {p2, v1, v0}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, p2}, Lru/rustore/sdk/core/tasks/Task;->addOnCompletionListener(Lru/rustore/sdk/core/tasks/OnCompletionListener;)Lru/rustore/sdk/core/tasks/Task;

    .line 62
    .line 63
    .line 64
    return-object p1
.end method
