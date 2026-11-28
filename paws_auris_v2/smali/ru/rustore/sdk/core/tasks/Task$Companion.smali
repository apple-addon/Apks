.class public final Lru/rustore/sdk/core/tasks/Task$Companion;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/core/tasks/Task;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final create()Lkotlin/Pair;
    .locals 3

    .line 3
    new-instance v0, Lru/rustore/sdk/core/tasks/Task;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lru/rustore/sdk/core/tasks/Task;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 4
    new-instance v1, Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;

    invoke-direct {v1, v0}, Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;-><init>(Lru/rustore/sdk/core/tasks/Task;)V

    .line 5
    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v2
.end method

.method public final create(Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/core/tasks/Task;
    .locals 2

    const-string v0, "block"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lru/rustore/sdk/core/tasks/Task;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lru/rustore/sdk/core/tasks/Task;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 2
    new-instance v1, Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;

    invoke-direct {v1, v0}, Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;-><init>(Lru/rustore/sdk/core/tasks/Task;)V

    invoke-interface {p1, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method
