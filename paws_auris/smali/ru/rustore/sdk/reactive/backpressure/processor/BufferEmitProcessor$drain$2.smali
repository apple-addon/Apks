.class final Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor$drain$2;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->drain()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic B:Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor$drain$2;->B:Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor$drain$2;->invoke()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public final invoke()V
    .locals 1

    .line 2
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor$drain$2;->B:Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;

    .line 3
    invoke-virtual {v0}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->В()V

    return-void
.end method
