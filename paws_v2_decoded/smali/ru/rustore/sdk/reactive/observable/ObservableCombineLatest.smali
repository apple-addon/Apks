.class final Lru/rustore/sdk/reactive/observable/ObservableCombineLatest;
.super Lru/rustore/sdk/reactive/observable/Observable;
.source "_"


# instance fields
.field public final B:Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;

.field public final В:[Lru/rustore/sdk/reactive/observable/Observable;


# direct methods
.method public constructor <init>([Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;)V
    .locals 1

    .line 1
    const-string v0, "sources"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "backpressureStrategy"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/reactive/observable/ObservableCombineLatest;->В:[Lru/rustore/sdk/reactive/observable/Observable;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/reactive/observable/ObservableCombineLatest;->B:Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final subscribe(Lru/rustore/sdk/reactive/observable/ObservableObserver;)V
    .locals 7

    .line 1
    const-string v0, "downstream"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/reactive/observable/CombineCollector;

    .line 7
    .line 8
    iget-object v1, p0, Lru/rustore/sdk/reactive/observable/ObservableCombineLatest;->В:[Lru/rustore/sdk/reactive/observable/Observable;

    .line 9
    .line 10
    array-length v2, v1

    .line 11
    iget-object v3, p0, Lru/rustore/sdk/reactive/observable/ObservableCombineLatest;->B:Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;

    .line 12
    .line 13
    invoke-direct {v0, v2, p1, v3}, Lru/rustore/sdk/reactive/observable/CombineCollector;-><init>(ILru/rustore/sdk/reactive/observable/ObservableObserver;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;)V

    .line 14
    .line 15
    .line 16
    array-length p1, v1

    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    :goto_0
    if-ge v2, p1, :cond_0

    .line 20
    .line 21
    aget-object v4, v1, v2

    .line 22
    .line 23
    add-int/lit8 v5, v3, 0x1

    .line 24
    .line 25
    new-instance v6, Lru/rustore/sdk/reactive/observable/ObservableCombineLatest$subscribe$1$1;

    .line 26
    .line 27
    invoke-direct {v6, v3}, Lru/rustore/sdk/reactive/observable/ObservableCombineLatest$subscribe$1$1;-><init>(I)V

    .line 28
    .line 29
    .line 30
    invoke-static {v4, v6}, Lru/rustore/sdk/reactive/observable/ObservableMapKt;->map(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v3, v0}, Lru/rustore/sdk/reactive/observable/Observable;->subscribe(Lru/rustore/sdk/reactive/observable/ObservableObserver;)V

    .line 35
    .line 36
    .line 37
    add-int/lit8 v2, v2, 0x1

    .line 38
    .line 39
    move v3, v5

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-void
.end method
