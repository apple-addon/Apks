.class public final Lru/rustore/sdk/reactive/single/SingleOnErrorReturnKt;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static final onErrorReturn(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mapper"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lru/rustore/sdk/reactive/single/SingleOnErrorReturn;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, Lru/rustore/sdk/reactive/single/SingleOnErrorReturn;-><init>(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
