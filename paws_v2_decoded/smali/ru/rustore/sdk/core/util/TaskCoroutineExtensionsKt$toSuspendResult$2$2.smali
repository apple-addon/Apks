.class final Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$2$2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lru/rustore/sdk/core/tasks/OnFailureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt;->toSuspendResult(Lru/rustore/sdk/core/tasks/Task;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic В:Lׅ/jj;


# direct methods
.method public constructor <init>(Lׅ/jj;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$2$2;->В:Lׅ/jj;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onFailure(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const-string v0, "throwable"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p1}, Lkotlin/Result;->box-impl(Ljava/lang/Object;)Lkotlin/Result;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object v0, p0, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$2$2;->В:Lׅ/jj;

    .line 15
    .line 16
    invoke-static {v0, p1}, Lru/rustore/sdk/core/util/CancellableContinuationExtKt;->resumeIfActive(Lׅ/ij;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
