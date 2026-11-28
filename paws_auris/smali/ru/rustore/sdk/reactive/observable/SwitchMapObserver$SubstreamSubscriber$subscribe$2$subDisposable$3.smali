.class final Lru/rustore/sdk/reactive/observable/SwitchMapObserver$SubstreamSubscriber$subscribe$2$subDisposable$3;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/reactive/observable/SwitchMapObserver$SubstreamSubscriber;->subscribe(Ljava/lang/Object;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic A:Lru/rustore/sdk/reactive/observable/SwitchMapObserver;

.field public final synthetic B:Lru/rustore/sdk/reactive/observable/SwitchMapObserver$SubstreamSubscriber;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/observable/SwitchMapObserver$SubstreamSubscriber;Lru/rustore/sdk/reactive/observable/SwitchMapObserver;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/reactive/observable/SwitchMapObserver$SubstreamSubscriber$subscribe$2$subDisposable$3;->B:Lru/rustore/sdk/reactive/observable/SwitchMapObserver$SubstreamSubscriber;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/reactive/observable/SwitchMapObserver$SubstreamSubscriber$subscribe$2$subDisposable$3;->A:Lru/rustore/sdk/reactive/observable/SwitchMapObserver;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lru/rustore/sdk/reactive/observable/SwitchMapObserver$SubstreamSubscriber$subscribe$2$subDisposable$3;->invoke(Ljava/lang/Object;)V

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)V
    .locals 2

    .line 2
    iget-object v0, p0, Lru/rustore/sdk/reactive/observable/SwitchMapObserver$SubstreamSubscriber$subscribe$2$subDisposable$3;->B:Lru/rustore/sdk/reactive/observable/SwitchMapObserver$SubstreamSubscriber;

    .line 3
    iget-object v0, v0, Lru/rustore/sdk/reactive/observable/SwitchMapObserver$SubstreamSubscriber;->B:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lru/rustore/sdk/reactive/observable/SwitchMapObserver$SubstreamSubscriber$subscribe$2$subDisposable$3;->A:Lru/rustore/sdk/reactive/observable/SwitchMapObserver;

    iget-object v1, v0, Lru/rustore/sdk/reactive/observable/SwitchMapObserver;->Х:Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;

    .line 6
    invoke-virtual {v1, p1}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->emit(Ljava/lang/Object;)V

    .line 7
    iget-object p1, v0, Lru/rustore/sdk/reactive/observable/SwitchMapObserver;->Х:Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;

    .line 8
    invoke-virtual {p1}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->drain()V

    :cond_0
    return-void
.end method
