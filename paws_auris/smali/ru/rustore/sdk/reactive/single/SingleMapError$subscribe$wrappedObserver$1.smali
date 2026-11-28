.class public final Lru/rustore/sdk/reactive/single/SingleMapError$subscribe$wrappedObserver$1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lru/rustore/sdk/reactive/single/SingleObserver;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/reactive/single/SingleMapError;->subscribe(Lru/rustore/sdk/reactive/single/SingleObserver;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic B:Lru/rustore/sdk/reactive/single/SingleMapError;

.field public final synthetic В:Lru/rustore/sdk/reactive/single/SingleObserver;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/single/SingleObserver;Lru/rustore/sdk/reactive/single/SingleMapError;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lru/rustore/sdk/reactive/single/SingleMapError$subscribe$wrappedObserver$1;->В:Lru/rustore/sdk/reactive/single/SingleObserver;

    .line 5
    .line 6
    iput-object p2, p0, Lru/rustore/sdk/reactive/single/SingleMapError$subscribe$wrappedObserver$1;->B:Lru/rustore/sdk/reactive/single/SingleMapError;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onError(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lru/rustore/sdk/reactive/single/SingleMapError$subscribe$wrappedObserver$1;->B:Lru/rustore/sdk/reactive/single/SingleMapError;

    .line 7
    .line 8
    iget-object v0, v0, Lru/rustore/sdk/reactive/single/SingleMapError;->B:Lkotlin/jvm/functions/Function1;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/Throwable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    new-instance v1, Lru/rustore/sdk/reactive/core/CompositeException;

    .line 19
    .line 20
    invoke-static {v0}, Lkotlin/LazyKt;->A(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v2, 0x1

    .line 25
    new-array v2, v2, [Ljava/lang/Throwable;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    aput-object p1, v2, v3

    .line 29
    .line 30
    invoke-direct {v1, v0, v2}, Lru/rustore/sdk/reactive/core/CompositeException;-><init>(Ljava/lang/String;[Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    move-object v0, v1

    .line 34
    :goto_0
    iget-object p1, p0, Lru/rustore/sdk/reactive/single/SingleMapError$subscribe$wrappedObserver$1;->В:Lru/rustore/sdk/reactive/single/SingleObserver;

    .line 35
    .line 36
    invoke-interface {p1, v0}, Lru/rustore/sdk/reactive/single/SingleObserver;->onError(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final onSubscribe(Lru/rustore/sdk/reactive/core/Disposable;)V
    .locals 1

    .line 1
    const-string v0, "d"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/reactive/single/SingleMapError$subscribe$wrappedObserver$1;->В:Lru/rustore/sdk/reactive/single/SingleObserver;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lru/rustore/sdk/reactive/single/SingleObserver;->onSubscribe(Lru/rustore/sdk/reactive/core/Disposable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onSuccess(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/single/SingleMapError$subscribe$wrappedObserver$1;->В:Lru/rustore/sdk/reactive/single/SingleObserver;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lru/rustore/sdk/reactive/single/SingleObserver;->onSuccess(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
