.class public final Lru/rustore/sdk/reactive/observable/ObservableDoOnSubscribeKt;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static final doOnSubscribe(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/observable/Observable;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "block"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lru/rustore/sdk/reactive/observable/ObservableDoOnSubscribe;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, Lru/rustore/sdk/reactive/observable/ObservableDoOnSubscribe;-><init>(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
