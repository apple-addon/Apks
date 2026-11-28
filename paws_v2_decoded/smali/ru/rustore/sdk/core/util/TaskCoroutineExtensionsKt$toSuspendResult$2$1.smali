.class final Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$2$1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lru/rustore/sdk/core/tasks/OnSuccessListener;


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
    iput-object p1, p0, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$2$1;->В:Lׅ/jj;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onSuccess(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/core/util/TaskCoroutineExtensionsKt$toSuspendResult$2$1;->В:Lׅ/jj;

    .line 2
    .line 3
    invoke-static {p1}, Lkotlin/Result;->box-impl(Ljava/lang/Object;)Lkotlin/Result;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, Lru/rustore/sdk/core/util/CancellableContinuationExtKt;->resumeIfActive(Lׅ/ij;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
