.class final Lru/rustore/sdk/core/util/WithTimeoutOrThrowKt$withTimeoutOrThrow$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/core/util/WithTimeoutOrThrowKt;->withTimeoutOrThrow(JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "ru.rustore.sdk.core.util.WithTimeoutOrThrowKt"
    f = "WithTimeoutOrThrow.kt"
    l = {
        0xd
    }
    m = "withTimeoutOrThrow"
.end annotation


# instance fields
.field public synthetic A:Ljava/lang/Object;

.field public B:Lkotlin/jvm/functions/Function1;

.field public X:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/core/util/WithTimeoutOrThrowKt$withTimeoutOrThrow$1;->A:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lru/rustore/sdk/core/util/WithTimeoutOrThrowKt$withTimeoutOrThrow$1;->X:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lru/rustore/sdk/core/util/WithTimeoutOrThrowKt$withTimeoutOrThrow$1;->X:I

    .line 9
    .line 10
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    invoke-static {v0, v1, p1, p1, p0}, Lru/rustore/sdk/core/util/WithTimeoutOrThrowKt;->withTimeoutOrThrow(JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
