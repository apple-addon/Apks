.class final Lru/rustore/sdk/reactive/observable/ObservableTakeFirst;
.super Lru/rustore/sdk/reactive/observable/Observable;
.source "_"


# instance fields
.field public final B:I

.field public final В:Lru/rustore/sdk/reactive/observable/Observable;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/observable/Observable;I)V
    .locals 1

    .line 1
    const-string v0, "upstream"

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
    iput-object p1, p0, Lru/rustore/sdk/reactive/observable/ObservableTakeFirst;->В:Lru/rustore/sdk/reactive/observable/Observable;

    .line 10
    .line 11
    iput p2, p0, Lru/rustore/sdk/reactive/observable/ObservableTakeFirst;->B:I

    .line 12
    .line 13
    return-void
.end method

.method public static final synthetic access$getLimit$p(Lru/rustore/sdk/reactive/observable/ObservableTakeFirst;)I
    .locals 0

    .line 1
    iget p0, p0, Lru/rustore/sdk/reactive/observable/ObservableTakeFirst;->B:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public final subscribe(Lru/rustore/sdk/reactive/observable/ObservableObserver;)V
    .locals 1

    .line 1
    const-string v0, "downstream"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/reactive/observable/ObservableTakeFirst$subscribe$wrappedObserver$1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lru/rustore/sdk/reactive/observable/ObservableTakeFirst$subscribe$wrappedObserver$1;-><init>(Lru/rustore/sdk/reactive/observable/ObservableTakeFirst;Lru/rustore/sdk/reactive/observable/ObservableObserver;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lru/rustore/sdk/reactive/observable/ObservableTakeFirst;->В:Lru/rustore/sdk/reactive/observable/Observable;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lru/rustore/sdk/reactive/observable/Observable;->subscribe(Lru/rustore/sdk/reactive/observable/ObservableObserver;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
