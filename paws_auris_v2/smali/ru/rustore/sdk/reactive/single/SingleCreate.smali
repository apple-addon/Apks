.class public final Lru/rustore/sdk/reactive/single/SingleCreate;
.super Lru/rustore/sdk/reactive/single/Single;
.source "_"


# instance fields
.field public final В:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lru/rustore/sdk/reactive/single/SingleCreate;->В:Lkotlin/jvm/functions/Function1;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final subscribe(Lru/rustore/sdk/reactive/single/SingleObserver;)V
    .locals 1

    .line 1
    const-string v0, "downstream"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/reactive/single/SingleEmitterImpl;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lru/rustore/sdk/reactive/single/SingleEmitterImpl;-><init>(Lru/rustore/sdk/reactive/single/SingleObserver;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, v0}, Lru/rustore/sdk/reactive/single/SingleObserver;->onSubscribe(Lru/rustore/sdk/reactive/core/Disposable;)V

    .line 12
    .line 13
    .line 14
    :try_start_0
    iget-object p1, p0, Lru/rustore/sdk/reactive/single/SingleCreate;->В:Lkotlin/jvm/functions/Function1;

    .line 15
    .line 16
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    invoke-virtual {v0, p1}, Lru/rustore/sdk/reactive/single/SingleEmitterImpl;->error(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
