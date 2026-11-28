.class public final Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/core/tasks/Task;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "TaskResultProvider"
.end annotation


# instance fields
.field public final synthetic В:Lru/rustore/sdk/core/tasks/Task;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/core/tasks/Task;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;->В:Lru/rustore/sdk/core/tasks/Task;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final setTaskErrorResult(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;->В:Lru/rustore/sdk/core/tasks/Task;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lru/rustore/sdk/core/tasks/Task;->A(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setTaskSuccessResult(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;->В:Lru/rustore/sdk/core/tasks/Task;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lru/rustore/sdk/core/tasks/Task;->access$setTaskResult(Lru/rustore/sdk/core/tasks/Task;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
