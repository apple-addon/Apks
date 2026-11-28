.class public final Lru/rustore/sdk/reactive/observable/ObservableFilterNotNullKt;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static final filterNotNull(Lru/rustore/sdk/reactive/observable/Observable;)Lru/rustore/sdk/reactive/observable/Observable;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/reactive/observable/ObservableFilterNotNull;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lru/rustore/sdk/reactive/observable/ObservableFilterNotNull;-><init>(Lru/rustore/sdk/reactive/observable/Observable;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
