.class final Lru/rustore/sdk/core/tasks/ListenerHandler;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:Lru/rustore/sdk/core/tasks/OnFailureListener;

.field public final А:Ljava/util/concurrent/Executor;

.field public final В:Lru/rustore/sdk/core/tasks/OnSuccessListener;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lru/rustore/sdk/core/tasks/ListenerHandler;-><init>(Lru/rustore/sdk/core/tasks/OnSuccessListener;Lru/rustore/sdk/core/tasks/OnFailureListener;Ljava/util/concurrent/Executor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lru/rustore/sdk/core/tasks/OnSuccessListener;Lru/rustore/sdk/core/tasks/OnFailureListener;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lru/rustore/sdk/core/tasks/ListenerHandler;->В:Lru/rustore/sdk/core/tasks/OnSuccessListener;

    .line 4
    iput-object p2, p0, Lru/rustore/sdk/core/tasks/ListenerHandler;->B:Lru/rustore/sdk/core/tasks/OnFailureListener;

    .line 5
    iput-object p3, p0, Lru/rustore/sdk/core/tasks/ListenerHandler;->А:Ljava/util/concurrent/Executor;

    return-void
.end method

.method public synthetic constructor <init>(Lru/rustore/sdk/core/tasks/OnSuccessListener;Lru/rustore/sdk/core/tasks/OnFailureListener;Ljava/util/concurrent/Executor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p5, p4, 0x1

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    move-object p3, v0

    .line 6
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lru/rustore/sdk/core/tasks/ListenerHandler;-><init>(Lru/rustore/sdk/core/tasks/OnSuccessListener;Lru/rustore/sdk/core/tasks/OnFailureListener;Ljava/util/concurrent/Executor;)V

    return-void
.end method


# virtual methods
.method public final getExecutor()Ljava/util/concurrent/Executor;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/core/tasks/ListenerHandler;->А:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getOnFailure()Lru/rustore/sdk/core/tasks/OnFailureListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/core/tasks/ListenerHandler;->B:Lru/rustore/sdk/core/tasks/OnFailureListener;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getOnSuccess()Lru/rustore/sdk/core/tasks/OnSuccessListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/core/tasks/ListenerHandler;->В:Lru/rustore/sdk/core/tasks/OnSuccessListener;

    .line 2
    .line 3
    return-object v0
.end method
