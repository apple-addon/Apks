.class final Lru/rustore/sdk/core/tasks/CompletionHandler;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:Ljava/util/concurrent/Executor;

.field public final В:Lru/rustore/sdk/core/tasks/OnCompletionListener;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/core/tasks/OnCompletionListener;Ljava/util/concurrent/Executor;)V
    .locals 1

    const-string v0, "onCompletionListener"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lru/rustore/sdk/core/tasks/CompletionHandler;->В:Lru/rustore/sdk/core/tasks/OnCompletionListener;

    .line 3
    iput-object p2, p0, Lru/rustore/sdk/core/tasks/CompletionHandler;->B:Ljava/util/concurrent/Executor;

    return-void
.end method

.method public synthetic constructor <init>(Lru/rustore/sdk/core/tasks/OnCompletionListener;Ljava/util/concurrent/Executor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 4
    :cond_0
    invoke-direct {p0, p1, p2}, Lru/rustore/sdk/core/tasks/CompletionHandler;-><init>(Lru/rustore/sdk/core/tasks/OnCompletionListener;Ljava/util/concurrent/Executor;)V

    return-void
.end method


# virtual methods
.method public final getExecutor()Ljava/util/concurrent/Executor;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/core/tasks/CompletionHandler;->B:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getOnCompletionListener()Lru/rustore/sdk/core/tasks/OnCompletionListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/core/tasks/CompletionHandler;->В:Lru/rustore/sdk/core/tasks/OnCompletionListener;

    .line 2
    .line 3
    return-object v0
.end method
