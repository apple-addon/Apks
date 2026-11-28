.class final Lru/rustore/sdk/reactive/observable/ObservableDistinctUntilChangeBy;
.super Lru/rustore/sdk/reactive/observable/Observable;
.source "_"


# instance fields
.field public final B:Lkotlin/jvm/functions/Function2;

.field public final В:Lru/rustore/sdk/reactive/observable/Observable;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function2;)V
    .locals 1

    .line 1
    const-string v0, "upstream"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "comparator"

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
    iput-object p1, p0, Lru/rustore/sdk/reactive/observable/ObservableDistinctUntilChangeBy;->В:Lru/rustore/sdk/reactive/observable/Observable;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/reactive/observable/ObservableDistinctUntilChangeBy;->B:Lkotlin/jvm/functions/Function2;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final subscribe(Lru/rustore/sdk/reactive/observable/ObservableObserver;)V
    .locals 2

    .line 1
    const-string v0, "downstream"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/reactive/observable/DistinctUntilChangeByObserver;

    .line 7
    .line 8
    iget-object v1, p0, Lru/rustore/sdk/reactive/observable/ObservableDistinctUntilChangeBy;->B:Lkotlin/jvm/functions/Function2;

    .line 9
    .line 10
    invoke-direct {v0, p1, v1}, Lru/rustore/sdk/reactive/observable/DistinctUntilChangeByObserver;-><init>(Lru/rustore/sdk/reactive/observable/ObservableObserver;Lkotlin/jvm/functions/Function2;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lru/rustore/sdk/reactive/observable/ObservableDistinctUntilChangeBy;->В:Lru/rustore/sdk/reactive/observable/Observable;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Lru/rustore/sdk/reactive/observable/Observable;->subscribe(Lru/rustore/sdk/reactive/observable/ObservableObserver;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
