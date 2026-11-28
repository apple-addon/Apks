.class final Lru/rustore/sdk/reactive/observable/ObservableSwitchMap;
.super Lru/rustore/sdk/reactive/observable/Observable;
.source "_"


# instance fields
.field public final B:Lkotlin/jvm/functions/Function1;

.field public final А:Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;

.field public final В:Lru/rustore/sdk/reactive/observable/Observable;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;)V
    .locals 1

    .line 1
    const-string v0, "upstream"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mapper"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "backpressureStrategy"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lru/rustore/sdk/reactive/observable/ObservableSwitchMap;->В:Lru/rustore/sdk/reactive/observable/Observable;

    .line 20
    .line 21
    iput-object p2, p0, Lru/rustore/sdk/reactive/observable/ObservableSwitchMap;->B:Lkotlin/jvm/functions/Function1;

    .line 22
    .line 23
    iput-object p3, p0, Lru/rustore/sdk/reactive/observable/ObservableSwitchMap;->А:Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final subscribe(Lru/rustore/sdk/reactive/observable/ObservableObserver;)V
    .locals 3

    .line 1
    const-string v0, "downstream"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/reactive/observable/SwitchMapObserver;

    .line 7
    .line 8
    iget-object v1, p0, Lru/rustore/sdk/reactive/observable/ObservableSwitchMap;->B:Lkotlin/jvm/functions/Function1;

    .line 9
    .line 10
    iget-object v2, p0, Lru/rustore/sdk/reactive/observable/ObservableSwitchMap;->А:Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;

    .line 11
    .line 12
    invoke-direct {v0, p1, v1, v2}, Lru/rustore/sdk/reactive/observable/SwitchMapObserver;-><init>(Lru/rustore/sdk/reactive/observable/ObservableObserver;Lkotlin/jvm/functions/Function1;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lru/rustore/sdk/reactive/observable/ObservableSwitchMap;->В:Lru/rustore/sdk/reactive/observable/Observable;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lru/rustore/sdk/reactive/observable/Observable;->subscribe(Lru/rustore/sdk/reactive/observable/ObservableObserver;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
