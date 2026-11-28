.class final Lru/rustore/sdk/reactive/observable/ObservableCombineLatestKt$combineLatest$4;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/reactive/observable/ObservableCombineLatestKt;->combineLatest(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;Lkotlin/jvm/functions/Function5;)Lru/rustore/sdk/reactive/observable/Observable;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# virtual methods
.method public final bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    invoke-virtual {p0, p1}, Lru/rustore/sdk/reactive/observable/ObservableCombineLatestKt$combineLatest$4;->invoke([Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x0

    throw p1
.end method

.method public final invoke([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    const-string v0, "array"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 2
    aget-object v0, p1, v0

    const/4 v0, 0x1

    .line 3
    aget-object v0, p1, v0

    const/4 v0, 0x2

    .line 4
    aget-object v0, p1, v0

    const/4 v0, 0x3

    .line 5
    aget-object v0, p1, v0

    const/4 v0, 0x4

    .line 6
    aget-object p1, p1, v0

    const/4 p1, 0x0

    .line 7
    throw p1
.end method
