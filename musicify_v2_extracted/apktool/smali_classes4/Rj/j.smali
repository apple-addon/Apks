.class public final LRj/j;
.super LRj/i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LRj/i<",
        "TT;TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(LQj/g;Lei/e;ILPj/a;I)V
    .locals 1

    .line 1
    and-int/lit8 v0, p5, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p2, Lei/f;->a:Lei/f;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 v0, p5, 0x4

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    const/4 p3, -0x3

    .line 12
    :cond_1
    and-int/lit8 p5, p5, 0x8

    .line 13
    .line 14
    if-eqz p5, :cond_2

    .line 15
    .line 16
    sget-object p4, LPj/a;->SUSPEND:LPj/a;

    .line 17
    .line 18
    :cond_2
    invoke-direct {p0, p3, p4, p1, p2}, LRj/i;-><init>(ILPj/a;LQj/g;Lei/e;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final g(Lei/e;ILPj/a;)LRj/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lei/e;",
            "I",
            "LPj/a;",
            ")",
            "LRj/g<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LRj/j;

    .line 2
    .line 3
    iget-object p0, p0, LRj/i;->d:LQj/g;

    .line 4
    .line 5
    invoke-direct {v0, p2, p3, p0, p1}, LRj/i;-><init>(ILPj/a;LQj/g;Lei/e;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final i()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LRj/i;->d:LQj/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final k(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQj/h<",
            "-TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LRj/i;->d:LQj/g;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 8
    .line 9
    if-ne p0, p1, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    return-object p0
.end method
