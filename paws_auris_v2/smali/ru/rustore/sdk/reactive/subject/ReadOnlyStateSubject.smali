.class public final Lru/rustore/sdk/reactive/subject/ReadOnlyStateSubject;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lru/rustore/sdk/reactive/subject/StateSubject;


# instance fields
.field public final В:Lru/rustore/sdk/reactive/subject/StateSubject;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/subject/StateSubject;)V
    .locals 1

    .line 1
    const-string v0, "stateSubject"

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
    iput-object p1, p0, Lru/rustore/sdk/reactive/subject/ReadOnlyStateSubject;->В:Lru/rustore/sdk/reactive/subject/StateSubject;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getValue()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/subject/ReadOnlyStateSubject;->В:Lru/rustore/sdk/reactive/subject/StateSubject;

    .line 2
    .line 3
    invoke-interface {v0}, Lru/rustore/sdk/reactive/subject/StateSubject;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final observe(Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;)Lru/rustore/sdk/reactive/observable/Observable;
    .locals 1

    .line 1
    const-string v0, "backpressureStrategy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/reactive/subject/ReadOnlyStateSubject;->В:Lru/rustore/sdk/reactive/subject/StateSubject;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lru/rustore/sdk/reactive/subject/Subject;->observe(Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method
