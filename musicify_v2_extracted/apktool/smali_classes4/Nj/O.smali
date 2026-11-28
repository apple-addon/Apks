.class public LNj/O;
.super LNj/a;
.source "MusicApp"

# interfaces
.implements LNj/N;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LNj/a<",
        "TT;>;",
        "LNj/N<",
        "TT;>;"
    }
.end annotation


# virtual methods
.method public final l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LNj/x0;->O(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 6
    .line 7
    return-object p0
.end method
