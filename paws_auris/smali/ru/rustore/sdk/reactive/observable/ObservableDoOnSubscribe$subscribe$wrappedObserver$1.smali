.class public final Lru/rustore/sdk/reactive/observable/ObservableDoOnSubscribe$subscribe$wrappedObserver$1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lru/rustore/sdk/reactive/observable/ObservableObserver;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/reactive/observable/ObservableDoOnSubscribe;->subscribe(Lru/rustore/sdk/reactive/observable/ObservableObserver;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic B:Lru/rustore/sdk/reactive/observable/ObservableObserver;

.field public final synthetic В:Lru/rustore/sdk/reactive/observable/ObservableDoOnSubscribe;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/observable/ObservableDoOnSubscribe;Lru/rustore/sdk/reactive/observable/ObservableObserver;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lru/rustore/sdk/reactive/observable/ObservableDoOnSubscribe$subscribe$wrappedObserver$1;->В:Lru/rustore/sdk/reactive/observable/ObservableDoOnSubscribe;

    .line 5
    .line 6
    iput-object p2, p0, Lru/rustore/sdk/reactive/observable/ObservableDoOnSubscribe$subscribe$wrappedObserver$1;->B:Lru/rustore/sdk/reactive/observable/ObservableObserver;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/observable/ObservableDoOnSubscribe$subscribe$wrappedObserver$1;->B:Lru/rustore/sdk/reactive/observable/ObservableObserver;

    .line 2
    .line 3
    invoke-interface {v0}, Lru/rustore/sdk/reactive/observable/ObservableObserver;->onComplete()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/reactive/observable/ObservableDoOnSubscribe$subscribe$wrappedObserver$1;->B:Lru/rustore/sdk/reactive/observable/ObservableObserver;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lru/rustore/sdk/reactive/observable/ObservableObserver;->onError(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/observable/ObservableDoOnSubscribe$subscribe$wrappedObserver$1;->B:Lru/rustore/sdk/reactive/observable/ObservableObserver;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lru/rustore/sdk/reactive/observable/ObservableObserver;->onNext(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onSubscribe(Lru/rustore/sdk/reactive/core/Disposable;)V
    .locals 3

    .line 1
    const-string v0, "d"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/reactive/observable/ObservableDoOnSubscribe$subscribe$wrappedObserver$1;->В:Lru/rustore/sdk/reactive/observable/ObservableDoOnSubscribe;

    .line 7
    .line 8
    :try_start_0
    iget-object v0, v0, Lru/rustore/sdk/reactive/observable/ObservableDoOnSubscribe;->B:Lkotlin/jvm/functions/Function1;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    invoke-static {v0}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lru/rustore/sdk/reactive/observable/ObservableDoOnSubscribe$subscribe$wrappedObserver$1;->B:Lru/rustore/sdk/reactive/observable/ObservableObserver;

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-interface {p1}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 30
    .line 31
    .line 32
    invoke-interface {v2, p1}, Lru/rustore/sdk/reactive/observable/ObservableObserver;->onSubscribe(Lru/rustore/sdk/reactive/core/Disposable;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v2, v1}, Lru/rustore/sdk/reactive/observable/ObservableObserver;->onError(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    instance-of v1, v0, Lkotlin/Result$Failure;

    .line 39
    .line 40
    if-nez v1, :cond_1

    .line 41
    .line 42
    check-cast v0, Lkotlin/Unit;

    .line 43
    .line 44
    invoke-interface {v2, p1}, Lru/rustore/sdk/reactive/observable/ObservableObserver;->onSubscribe(Lru/rustore/sdk/reactive/core/Disposable;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    return-void
.end method
