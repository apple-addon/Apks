.class public final Lru/rustore/sdk/reactive/observable/ObservableTakeFirstKt;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static final takeFirst(Lru/rustore/sdk/reactive/observable/Observable;I)Lru/rustore/sdk/reactive/observable/Observable;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/reactive/observable/ObservableTakeFirst;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lru/rustore/sdk/reactive/observable/ObservableTakeFirst;-><init>(Lru/rustore/sdk/reactive/observable/Observable;I)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static synthetic takeFirst$default(Lru/rustore/sdk/reactive/observable/Observable;IILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;
    .locals 0

    .line 1
    const/4 p3, 0x1

    .line 2
    and-int/2addr p2, p3

    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    :cond_0
    invoke-static {p0, p1}, Lru/rustore/sdk/reactive/observable/ObservableTakeFirstKt;->takeFirst(Lru/rustore/sdk/reactive/observable/Observable;I)Lru/rustore/sdk/reactive/observable/Observable;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
